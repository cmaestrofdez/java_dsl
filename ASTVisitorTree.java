package cmf.pdf;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;


















class ScopesAndSimbols {
    ScopesAndSimbols(){}
    interface Symbol{}




    interface Scope{
        public  Scope getScopeName();
        public  void resolve (); // get
        public  void define(); // put symbol
    }

    interface VisitorAST{
        void visit(ASTNode astnode);
    }
    class InterpreterVisitor implements VisitorAST{
        @Override
        public void visit(ASTNode astnode) {
            if(astnode.tokentype == ASTNode.ROOT){
                astnode.childs.get(0).visit(this);
            }else if(astnode.tokentype == ASTNode.ADD){
                astnode.childs.get(0).visit(this);
                System.out.println("ADD");
                astnode.childs.get(1).visit(this);
            }else if(astnode.tokentype == ASTNode.NUM){
                System.out.println("NUM "+(Integer)astnode.payload.get(0));
                 
            }else{
                System.out.println();
            }
            
        }
    }


    abstract class ASTNode {
        final static int SUBS =  1;
        final static int ADD =  2;
        final static int NUM =  3;
        final static int ROOT =  4;
        List<Object> payload;
        Scope scope;
        int tokentype;
        List<ASTNode> childs;
        ASTNode(int type, Object payloadobject){
            this.tokentype  =type;
            this.payload  = new ArrayList< Object>();
            this.payload.add(payloadobject);
            
        }
        ASTNode(int type){
            this.tokentype  =type;
        }
        void addChild(ASTNode astNode){
            if(childs == null ){
                childs = new ArrayList<ASTNode>();
            }
            childs.add(astNode);

        }
        abstract void visit(VisitorAST visit) ;
     }
     class ASTNodeReg extends ASTNode{

        ASTNodeReg(int type){
             super(type);
         }
         ASTNodeReg(int type, Object payload){
            super(type, payload);
        }
         @Override
         void visit(VisitorAST visit) {
             visit.visit(this);
         }
     }


      void TestAST(){

        ASTNodeReg root = new ASTNodeReg(ASTNode.ROOT);
        ASTNodeReg add = new ASTNodeReg(ASTNode.ADD);
        add.addChild(new ASTNodeReg(ASTNode.NUM, (Object)1));
        add.addChild(new ASTNodeReg(ASTNode.NUM,  (Object)2));
        root.addChild(add);
        InterpreterVisitor printVisit = new InterpreterVisitor();

        printVisit.visit(root);


      }




    abstract class SymbolScopeBase implements Scope{
        
        Scope  enclosingScope;
        SymbolScopeBase(Scope  parentScope){
            this.enclosingScope = parentScope;
        }
        public Scope getScopeName(){
            return this.enclosingScope;
        }
        public  void resolve (){}
        public  void define(){}
    }



     class MethodSymbolScopeBase extends SymbolScopeBase implements  Symbol{
        Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol>();
        Scope  enclosingScope;
        MethodSymbolScopeBase(Scope  parentScope){
            super(parentScope);
        }

      
    }





    abstract class ScopeBase implements Scope{
        Map<String, Symbol> symbols = new LinkedHashMap<String, Symbol>();
        Scope  enclosingScope;
        ScopeBase(Scope scopeName){
            this.enclosingScope = scopeName;
        }
        public Scope getScopeName(){
            return this.enclosingScope;
        }
        public  void resolve (){}
        public  void define(){}
    }
    class ScopeGlobal extends ScopeBase{
        ScopeGlobal(){
            super(null);
        }

    }
    class ScopeLocal {
        ScopeLocal(){}
    }
     void ScopesAndSimbolsMain(){
        ScopeBase  globalScope = new ScopeGlobal();
        
    }
}




interface Visitor{
   void visit(Accept accept); 
}
class VisitorBaseImpl implements Visitor{
    @Override
    public void visit(Accept accept) {
        ElementTypeBase base =  (ElementTypeBase)accept;
         switch (base.type) {
             case 0:
                 
                 break;
            case 1:
                AddNodeElement add= (AddNodeElement)accept;
                float a = add.A;
                float b = add.B;
                System.out.println( a + b);
                

                

         
             default:
                 break;
         }
        System.out.println(base.type);
    }
}
interface Accept{
    
    void accept(Visitor visitor);
}
abstract class ElementTypeBase{
    int type;
    ElementTypeBase(int type){
        this.type = type;

    }
}
class NodeElement extends ElementTypeBase implements Accept {
    NodeElement(){
        super(0);
    }
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
class AddNodeElement  extends ElementTypeBase implements Accept{
    float A, B;
    String op;
    
    AddNodeElement(float a, float b, String op){
        
        super(1);
        this.A = a;
        this.B = b;
        this.op = op;
    }
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
class AcceptNodeElement implements Accept{
    List<Accept> acceptelements;
    AcceptNodeElement(){
        this.acceptelements = new ArrayList<>();
    }
    void addElements(Accept accept){
        this.acceptelements.add(accept);

    }
    @Override
    public void accept(Visitor visitor) {
        for(Accept a : this.acceptelements){
            visitor.visit(a);
        }
        
    }
}




class ElementNode {
    char type;

    ElementNode L;
    ElementNode R;

    ElementNode(char type) {
        this.type = type;
        L = R = null;

    }

}

class ASTTree {
    ElementNode root;
    Stack<ElementNode> stackNodes;
    Queue <ElementNode> queueNodes;
    ASTTree(ElementNode root){
        this.root = root;
        stackNodes = new Stack<ElementNode>();
        queueNodes = new LinkedList<ElementNode>();
    }
    private void  walk(ElementNode node) {
        if (node == null)            {return;}
        System.out.print(node.type);
        walk(node.L);
        walk(node.R);

    }
     public void walk() {
        walk(this.root);

     }

     public void walkStackCool(){
        stackNodes.push(this.root);
        while(!stackNodes.empty()){
            ElementNode node =  stackNodes.pop(); 
            System.out.print(node.type);
            if(node.L!=null){
                stackNodes.push(node.L);
            }
            if(node.R!=null){
                stackNodes.push(node.R);
            }
        }

     }
     public void walkQueuekCool(){
        queueNodes.add(this.root);
        while(!queueNodes.isEmpty()){
            ElementNode node =  queueNodes.remove();
            System.out.print(node.type);
            if(node.L!=null){
                queueNodes.add(node.L);
            }
            if(node.R!=null){
                queueNodes.add(node.R);
            }
        }

     }
     

}

public class ASTVisitorTree {

    ASTVisitorTree() {
    }

    static void Main() {

        ScopesAndSimbols scopesAndSimbols = new ScopesAndSimbols();
        scopesAndSimbols.TestAST();;

        
 }
    static void Main1() {
        AcceptNodeElement acceptNodeElement = new AcceptNodeElement();
        NodeElement nodeAcp = new  NodeElement();
        acceptNodeElement.addElements((Accept)nodeAcp);
        acceptNodeElement.addElements((Accept)new AddNodeElement(1,2, "+"));
        acceptNodeElement.addElements((Accept)new AddNodeElement(1,2, "+"));

        VisitorBaseImpl visitorImp = new VisitorBaseImpl();
        acceptNodeElement.accept(visitorImp);


        ElementNode root = new ElementNode('R');
        root.L = new ElementNode('A');
        root.R = new ElementNode('B');
        root.R.R = new ElementNode('D');
        root.R.R.R = new ElementNode('E');
        ASTTree tree = new ASTTree(root);
        tree.walkQueuekCool();

    }
}