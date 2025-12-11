package cmf.pdf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import cmf.pdf.TokenizerParserSpeculative.NodeASTTe;
import cmf.pdf.TokenizerParserSpeculative.NodeASTTeI;

public class TypeSystems {

    TypeSystems() {
    }

    static class Symbol {
        TypeT type;

        Symbol(String symbolName) {
            this.symbolName = symbolName;
        }

        Symbol(String symbolName, TypeT type) {
            this.symbolName = symbolName;
        }

        String symbolName;

        String getName() {
            return this.symbolName;
        }
    }

    // for example : int a => VarSyn{name:a,type:int};
    static class VariableSymbol extends Symbol {
        VariableSymbol(String name, TypeT type) {
            super(name, type);

        }

        VariableSymbol(String name) {
            super(name);

        }

    }

    static abstract class ScopeSymbol extends Symbol implements Scope {
        Scope enclosingScope;

        abstract Map<String, Symbol> getMembers();

        ScopeSymbol(String symbolName, TypeT type) {
            super(symbolName, type);
        }

        ScopeSymbol(String symbolName, TypeT type, Scope enclosing) {
            super(symbolName, type);
            this.enclosingScope = enclosing;
        }

        @Override
        public Symbol resolve(String name) {
            Symbol sym = getMembers().get(name);
            if (sym != null)
                return sym;
            if (getEnclosingScope() != null)
                getEnclosingScope().resolve(name);
            return null;
        }

        @Override
        public void define(Symbol symbol) {
            getMembers().put(symbol.symbolName, symbol);
        }
    }

    static class StructSymbol extends ScopeSymbol implements TypeT, Scope {
        Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol>();

        StructSymbol(String symbolName, TypeT type) {
            super(symbolName, type);
        }

        StructSymbol(String symbolName, TypeT type, Scope enclosing) {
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

    static class MethodSymbol extends ScopeSymbol implements TypeT, Scope {
        Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol>();

        MethodSymbol(String symbolName, TypeT type) {
            super(symbolName, type);
        }

        MethodSymbol(String symbolName, TypeT type, Scope parentScope) {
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

    static interface TypeT {
        int getTypeName();
    }

    static class BuiltInTypeSymbol extends Symbol implements TypeT {
        int typename;

        BuiltInTypeSymbol(int typename, String symbolName) {
            super(symbolName);
            this.typename = typename;
            this.type = this;
        }

        @Override
        public int getTypeName() {
            return typename;
        }

        @Override
        public String toString() {
            return symbolName + " " + typename;
        }
    }

    static abstract class ScopeBase implements Scope {
        List<Scope> children;
        String scopeName;
        Scope enclosingScope;
        Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol>();

        ScopeBase(Scope enclosing) {
            this.children = new ArrayList<>();
            this.enclosingScope = enclosing;
        }

        @Override
        public void define(Symbol symbol) {
            symbols.put(symbol.getName(), symbol);
        }

        @Override
        public Symbol resolve(String name) {
            Symbol sym = symbols.get(name);
            if (sym != null)
                return sym;
            boolean isNotNull = getEnclosingScope() != null;
            if (isNotNull) {
                Scope scopeEnclosing = getEnclosingScope();
                sym = scopeEnclosing.resolve(name);
                return sym;
            }
            return null;
        }

        @Override
        public Scope getEnclosingScope() {
            return enclosingScope;
        }

    }

    static class GlobalScope extends ScopeBase {
        GlobalScope() {
            super(null);
        }
    }

    static class LocalScope extends ScopeBase {
        LocalScope(Scope enclosing) {
            super(enclosing);
        }

    }

    static class SymbolTable {

        public static final int DEF_USER_TYPE = 1;
        public static final int INT_TYPE = 1;
        public static final int FLOAT_TYPE = 2;
        public static final int STRING_TYPE = 3;
        public static final int VOID_TYPE = 4;

        BuiltInTypeSymbol[] getInittypeSystem() {
            BuiltInTypeSymbol[] ty = { 
                    new BuiltInTypeSymbol(DEF_USER_TYPE, "DEF_USER"),
                    new BuiltInTypeSymbol(INT_TYPE, "INT"), 
                    new BuiltInTypeSymbol(FLOAT_TYPE, "FLOAT"),
                    new BuiltInTypeSymbol(VOID_TYPE, "VOID"), };
            return ty;
        }

        BuiltInTypeSymbol getTypeBuild(int typenameBuild) {
            for (BuiltInTypeSymbol defSym : getInittypeSystem()) {

                if (defSym.getTypeName() == typenameBuild) {
                    return (BuiltInTypeSymbol) defSym;
                }
            }

            return new BuiltInTypeSymbol(INT_TYPE, "INT");

        }

        GlobalScope global;

        void InitTypeSystem() {

            BuiltInTypeSymbol[] initType = getInittypeSystem();
            for (TypeT t : initType) {
                global.define((Symbol) t);
            }

        }

        public SymbolTable() {
            global = new GlobalScope();
            InitTypeSystem();
        }
         public  int resolveTypeBinary(NodeASTTe nodeRoot, NodeASTTe nodeLeft,  NodeASTTe nodeRight){
            return INT_TYPE;

         }




        @Override
        public String toString() {
            return super.toString();
        }

    }

    static interface Scope {
        
        Scope getEnclosingScope();

        Symbol resolve(String name);

        void define(Symbol symbol);
    }

    static void TEST() {

        // Scope currentScope ;
        // SymbolTable symTable = new TypeSystems.SymbolTable();
        // currentScope = symTable.global;
        // VariableSymbol variableSymbol = new VariableSymbol("a", (TypeT)new
        // BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        // currentScope.define(variableSymbol);
        // LocalScope localScope = new LocalScope(currentScope);
        // VariableSymbol nVarS = new VariableSymbol("n", (TypeT)new
        // BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        // localScope.define(nVarS);
        // currentScope = localScope;
        // // salimos del localScope: hacemos
        // currentScope = currentScope.getEnclosingScope();
        // /*
        // struct MIStr{
        // int a;
        // int b
        // };
        // MIStr miStr;
        // miStr.a = 1;

        // */
        // MethodSymbol methodScope = new MethodSymbol("MIStr", (TypeT)new
        // BuiltInTypeSymbol(SymbolTable.DEF_USER_TYPE, "DEF_USER"), currentScope);
        // currentScope = methodScope;
        // VariableSymbol aIntVar = new VariableSymbol("a", (TypeT)new
        // BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        // VariableSymbol bIntVar = new VariableSymbol("b", (TypeT)new
        // BuiltInTypeSymbol(SymbolTable.INT_TYPE, "INT"));
        // currentScope.define(aIntVar);
        // currentScope.define(bIntVar);

        return;
    }

    static class TypeSystemsCheck {
        SymbolTable st;

        TypeSystemsCheck(SymbolTable st) {
            this.st = st;
        }

        
        Deque<NodeASTTe> stacknode;

        private    void travereseInit(NodeASTTe node) {
            stacknode = new ArrayDeque<NodeASTTe>();
            
            traverse(node);

        }
       
        void testTree(NodeASTTe currentASTte) {

            travereseInit(currentASTte);

        }

        
    

        
   private void  traverse(NodeASTTe node){
        System.out.println("currentnodetype: "+node.name);
        if(node.name == NodeASTTeI.GLOBAL_ROOT){
            stacknode.push(node);
            traverse(node.children.get(0));
            stacknode.pop();
            
        }else if(node.name == NodeASTTeI.PROGRAM_ROOT){
            stacknode.push(node);
            traverse(node.children.get(0));
            stacknode.pop();
            
        }
        else if(node.name ==NodeASTTeI.STATEMENT_ROOT){
            for(NodeASTTe n :  node.children){
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate =  stacknode.pop();
               //  typeReturns.add(nodestate.typeCheck);
            }  
        }
        
        else if(node.name ==NodeASTTeI.BLOCK){
            for(NodeASTTe n :  node.children){
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate =  stacknode.pop();
               //  typeReturns.add(nodestate.typeCheck);
            }  
        }
        
        else if(node.name ==NodeASTTeI.STATEMENTS){
             ArrayList<Integer> typeReturns = new  ArrayList<>();
            for(NodeASTTe n :  node.children){
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate =  stacknode.pop();
                typeReturns.add(nodestate.typeCheck);
            }            
            //recover the types from bottom and compute the statements type
            for (Integer itype : typeReturns) {
                // NodeASTTe nodestate =  stacknode.pop();
                System.out.println(itype);
            }
            
            
        }
        
        else if(node.name ==NodeASTTeI.ASSIGN){
            for(NodeASTTe n :  node.children){
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate =  stacknode.pop();
             
            }
            
        }
        
        else if(node.name ==NodeASTTeI.ELES){
            for(NodeASTTe n :  node.children){
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate =  stacknode.pop();
             
            }
            
        }
        
        else if(node.name ==NodeASTTeI.ELEMENT){
            for(NodeASTTe n :  node.children){
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate =  stacknode.pop();
             
            }
            
        }
        else if(node.name ==NodeASTTeI.BINARY_OPERATION){

            // traverse(node.children.get(0));
            // traverse(node.children.get(1));

            // NodeASTTe c0=  stacknode.pop();
            // NodeASTTe c1= stacknode.pop();
            
            NodeASTTe c0=  node.children.get(0);
            NodeASTTe c1= node.children.get(1);
            
            int typeCheck =  st.resolveTypeBinary(node, c0, c1);
            node.typeCheck = typeCheck; 
        }
        
        else if(node.name ==NodeASTTeI.VARIALE_DECLARATION){
            stacknode.push(node);
            //traverse(node.children.get(0));
            stacknode.pop();
            
        }
        
        else if(node.name ==NodeASTTeI.STATEMENT){
            stacknode.push(node);
            traverse(node.children.get(0));
            NodeASTTe c0=  stacknode.pop();
            node.typeCheck = c0.typeCheck;

            
        }else if(node.name ==NodeASTTeI.SUM){
            stacknode.push(node);
            traverse(node.children.get(0));
            traverse(node.children.get(1));
            
            NodeASTTe c0=  stacknode.pop();
            NodeASTTe c1= stacknode.pop();
            // caompute the type;
             if(c0.typeCheck ==  1  && c1.typeCheck ==  1 ){
                 node.typeCheck = 1; 
             }
           
            
             
        }else if(node.name ==NodeASTTeI.TERM){
            stacknode.push(node);
            node.typeCheck = 1;
            
            
        }

        

    }

    }
}