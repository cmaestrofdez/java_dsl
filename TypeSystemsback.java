package cmf.pdf;

import java.util.LinkedHashMap;
import java.util.Map;





    

   
public class TypeSystems{
    TypeSystems(){}
    
    
    static  class Symbol{
        TypeT type;
        Symbol(String symbolName){
            this.symbolName = symbolName;
        }
        Symbol(String symbolName, TypeT type){
            this.symbolName = symbolName;
        }
         String symbolName;
        String getName(){
            return this.symbolName;
        }
    }

    // for example : int a => VarSyn{name:a,type:int};
    static class VariableSymbol extends  Symbol{
        VariableSymbol(String name, TypeT type){
            super(name, type);

        }
        VariableSymbol(String name){
            super(name);

        }

    }
    static abstract class ScopeSymbol extends Symbol implements Scope{
        Scope enclosingScope;
        abstract Map<String, Symbol> getMembers();

         
        ScopeSymbol(String symbolName , TypeT type){
            super(symbolName, type);
        }
        ScopeSymbol(String symbolName , TypeT type, Scope enclosing){
            super(symbolName, type);
            this.enclosingScope = enclosing;
        }
         @Override
         public Symbol resolve(String name) {
            Symbol sym =  getMembers().get(name);
            if(sym!=null)return sym;
            if(getEnclosingScope()!=null) getEnclosingScope().resolve(name);
            return null;
         }
         @Override
         public void define(Symbol symbol) {
            getMembers().put(symbol.symbolName,symbol );
         }
    }
    static class StructSymbol   extends ScopeSymbol implements TypeT, Scope{
        Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol> ();

        StructSymbol(String symbolName , TypeT type){
            super(symbolName, type);
        }
        StructSymbol(String symbolName , TypeT type, Scope enclosing){
            super(symbolName, type, enclosing);
        }
        @Override
        Map<String, Symbol> getMembers() {
            return symbols;
        }

        @Override
        public int getTypeName() {
            return SymbolTable.DEF_USER_TYPE;
        }
        @Override
        public Scope getEnclosingScope() {
            return enclosingScope;
        }
    }
    static class MethodSymbol extends ScopeSymbol implements TypeT, Scope{
        Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol> ();
        MethodSymbol(String symbolName , TypeT type){
            super(symbolName, type);
        }
        MethodSymbol(String symbolName , TypeT type, Scope parentScope){
            super(symbolName, type);
            enclosingScope = parentScope;
        }
        @Override
        public Scope getEnclosingScope() {
            return null;
        }
        @Override
        public int getTypeName() {
            return SymbolTable.DEF_USER_TYPE;
        }
        @Override
        Map<String, Symbol> getMembers() {
            return symbols;
        }
    }





    static interface TypeT{
        int  getTypeName();
    }
    static  class BuiltInTypeSymbol  extends Symbol implements TypeT{
        int  typename;
        
        BuiltInTypeSymbol(int  typename, String symbolName){
            super(symbolName);
            this.typename = typename;
            
        }

        @Override
        public int getTypeName() {
            return typename;
        }
        
    }


    static  abstract class ScopeBase implements Scope{
        Scope enclosingScope;
         Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol> ();
         ScopeBase(Scope enclosing){
             this.enclosingScope = enclosing;
         }
         @Override
         public void define(Symbol symbol) {
             symbols.put(symbol.getName(), symbol);
         }
        @Override
        public Symbol resolve(String name) {
            Symbol sym =  symbols.get(name);
            if(sym!=null)return sym;
            boolean isNotNull = getEnclosingScope()!=null;
            if(isNotNull) {
                Scope scopeEnclosing  =  getEnclosingScope(); 
                 sym =scopeEnclosing.resolve(name);
                 return sym;
            }
            return null;
        }
        @Override
        public Scope getEnclosingScope() {
            return enclosingScope;
        }

    }
    static  class GlobalScope extends ScopeBase{
        GlobalScope(){
            super(null);
        }
     }

     static class LocalScope extends ScopeBase{
        LocalScope (Scope enclosing){
            super(enclosing);
        }
        
     }
      
    static class SymbolTable{
        
        public static final int DEF_USER_TYPE= 1;
        public static final int INT_TYPE = 1;
        public static final int FLOAT_TYPE = 2;
        public static final int STRING_TYPE = 3;
        public static final int VOID_TYPE = 4;
        BuiltInTypeSymbol []  getInittypeSystem(){
             BuiltInTypeSymbol[] ty  = {
                new BuiltInTypeSymbol(DEF_USER_TYPE, "DEF_USER"),
                new BuiltInTypeSymbol(INT_TYPE, "INT"),
                new BuiltInTypeSymbol(FLOAT_TYPE, "FLOAT"),
                new BuiltInTypeSymbol(VOID_TYPE, "VOID"),
             };
             return ty;
        }
        GlobalScope global;
        void InitTypeSystem(){

             BuiltInTypeSymbol  []  initType = getInittypeSystem();
            for(TypeT t : initType){
                global.define((Symbol)t);
            }

            
        }
        public SymbolTable(){
            global = new  GlobalScope();
            InitTypeSystem();
        }
        @Override
        public String toString() {
            return super.toString();
        }

        

    }


    static  interface Scope{
        Scope getEnclosingScope();
        Symbol  resolve(String name);
        void   define(Symbol symbol);
    }
    static void TEST() {
        
        // Scope currentScope ;
        //  SymbolTable symTable = new TypeSystems.SymbolTable();
        //  currentScope = symTable.global;
        //  VariableSymbol variableSymbol = new VariableSymbol("a", (TypeT)new BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        //  currentScope.define(variableSymbol);
        //  LocalScope localScope = new  LocalScope(currentScope);
        //  VariableSymbol nVarS = new VariableSymbol("n", (TypeT)new BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        //  localScope.define(nVarS);
        //  currentScope = localScope;
        //  // salimos del localScope: hacemos 
        //  currentScope = currentScope.getEnclosingScope();
        //  /*
        //   struct MIStr{
        //       int a;
        //       int b
        //   };
        //   MIStr miStr;
        //   miStr.a = 1;

        //  */
        //  MethodSymbol methodScope = new MethodSymbol("MIStr", (TypeT)new BuiltInTypeSymbol(SymbolTable.DEF_USER_TYPE, "DEF_USER"), currentScope);
        //  currentScope = methodScope;
        //  VariableSymbol aIntVar = new VariableSymbol("a", (TypeT)new BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        //  VariableSymbol bIntVar = new VariableSymbol("b", (TypeT)new BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        //  currentScope.define(aIntVar);
        //  currentScope.define(bIntVar);
         


         
          







        return ;
    }
}