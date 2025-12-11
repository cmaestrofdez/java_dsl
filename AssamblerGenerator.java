package cmf.pdf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map;
import cmf.pdf.TokenizerParserSpeculative.NodeASTTeI;
import cmf.pdf.TypeSystems.SymbolTable;
import cmf.pdf.TokenizerParserSpeculative.NodeASTTe;


public class AssamblerGenerator {
    static class GlobalItem {
        String name;
        int globalRegisterNum;
        GlobalItem(String name, int globalRegisterNum){
            this.name =  name;
            this.globalRegisterNum =globalRegisterNum;
        }

    }
    static class GlobalRegister {
        Map< String,GlobalItem> globals =  new HashMap< String,GlobalItem>(); 
        int globalRegisterNum ;
        GlobalRegister(){
            this.globalRegisterNum  = 0;
        
        
        }
        int  define(String name){
            int ret = this.globalRegisterNum;
            globals.put(name, new GlobalItem(name, this.globalRegisterNum));
            this.globalRegisterNum ++;
             
            return  ret;

        }
        GlobalItem lookup(String key){
            GlobalItem item =   globals.get(key);
            return item;
        }
    }
    SymbolTable symTable;
    GlobalRegister globalRegisters;
    Assambler sAssambler;
    NodeASTTeI treeendPoint;
    Deque<NodeASTTe> stacknode;
     int registerNum;

    AssamblerGenerator(Assambler sAssambler, NodeASTTeI treeendPoint, SymbolTable st) {
        this.globalRegisters = new  GlobalRegister();
        this.symTable = st;
        this.registerNum = 1;
        this.sAssambler = sAssambler;
        this.treeendPoint = treeendPoint;
        stacknode = new ArrayDeque<NodeASTTe>();
    };

    void genMain() {
        traverse((NodeASTTe) this.treeendPoint);

    }

    void gen() {
    }

    void emit() {
        System.out.println("emit()");
    }

    void emit(NodeASTTe node) {
        System.out.println("emit()");
    }

    void emit(NodeASTTe node0, NodeASTTe node1) {
        System.out.println("emit()");
    }

    void emit(NodeASTTe node0, NodeASTTe node1, NodeASTTe node2) {
        System.out.println("emit()");
    }



    void emit_BINARY_ARITMETIC_OPERATION(NodeASTTe node0, NodeASTTe node1, NodeASTTe node2) {
        System.out.println("emit()");
        // if node0.PLUS :
        // if node0,typepromote == int
        // iconst r3 node0.value
        // iconst r4 node0.value
        // iadd   r11 r3  r4
        // if node0,typepromote == float
        // iconst r0 node0.value
        // iconst r1 node0.value
        // fadd   r11 r3  r4
        // if node0,typepromote == double
        // iconst r0 node0.value
        // iconst r1 node0.value
        // dadd   r11 r3  r4
        // if(node0.SUBS )

        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "3"),
                new TokenInstr("", ParserTypes.PARSER_INT, "31415"));
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "4"),
                new TokenInstr("", ParserTypes.PARSER_INT, "111131415"));
        sAssambler.gen(new TokenInstr("iadd_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "3"), new TokenInstr("", ParserTypes.PARSER_INT, "4"));
        sAssambler.gen(new TokenInstr("return", 0));
    }




    // System.out.println("emit()");
    //     sAssambler.gen(new TokenInstr("load", 0), new TokenInstr("", ParserTypes.PARSER_INT, "0"));
    //     sAssambler.gen(new TokenInstr("load", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"));
    void emit_ASSIGN(NodeASTTe node0) {
        
        NodeASTTe  n1 = node0.children.get(1);
        traverse(n1);
        // en una assign la lhs siempre es una variable expresion tipo b= entonces siempre sera un gstore 
        int reg = n1.registerNum;
        // esto deberia tener un campo mostrando el nombre de la varaible
        node0.children.get(0);

        int globalReg = globalRegisters.lookup("nameA").globalRegisterNum;
        

        // traverse();
        System.out.println("gstore @global "+globalReg + " r"+reg );
        
        
    }
    void emit_ELEMENT(NodeASTTe node) {

        System.out.println("iconst : " + registerNum);
        node.registerNum = registerNum;
        registerNum ++;

    }
    void emit_BINARY_OPERATION(NodeASTTe node) {

        NodeASTTe  n0 = node.children.get(0);
        NodeASTTe  n1 =node.children.get(1);
        traverse(n0);
        traverse(n1);
        node.registerNum = registerNum;
        registerNum++;
        System.out.println("iadd " + "r"+node.registerNum + "  r"+ n0.registerNum + "  r" + n1.registerNum);

    }
    void emit_VARIALE_DECLARATION(NodeASTTe node) {
        String nameA = node.name;
        
    

        this.globalRegisters.define("nameA");
        System.out.println("");
        

    }

    private void traverse(NodeASTTe node) {

         //  System.out.print("\033[H\033[2J");
          // System.out.flush();
         // System.out.println("currentnodetype: " + node.name);
        switch(node.name){

            case  NodeASTTeI.GLOBAL_ROOT:{
                traverse(node.children.get(0));
                return;
            }
            case  NodeASTTeI.PROGRAM_ROOT:{
                traverse(node.children.get(0));
                return;

            }
            case  NodeASTTeI.STATEMENT_ROOT:{
                // array : left to right
                // st1 :int a; stm2: int b; a = 1; a=3; 4 statements
                

                traverse(node.children.get(0));
                traverse(node.children.get(1));
                return;
            }
            case NodeASTTeI.BLOCK:{

            }
            case NodeASTTeI.STATEMENTS:{
                

                traverse(node.children.get(0));
                
                return;
            }
            case NodeASTTeI.ASSIGN:{
                emit_ASSIGN(node);        
                return;
            }
            case NodeASTTeI.ELES:{
                traverse(node.children.get(0));
                return;
            }
            case NodeASTTeI.ELEMENT:{
                emit_ELEMENT(node);
                return;
            }
            case NodeASTTeI.VARIALE_DECLARATION:{
                emit_VARIALE_DECLARATION(node);
                return;
            }
            case NodeASTTeI.BINARY_ARITMETIC_OPERATION:{
                emit_BINARY_OPERATION(node);
                return;
            }
            default:{
                new Exception("unsupported operation");
            };


        }
     

    }

}

/*
   if (node.name == NodeASTTeI.GLOBAL_ROOT) {


        } else if (node.name == NodeASTTeI.PROGRAM_ROOT) {
            stacknode.push(node);
            traverse(node.children.get(0));
            stacknode.pop();

        } else if (node.name == NodeASTTeI.STATEMENT_ROOT) {
            for (NodeASTTe n : node.children) {
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate = stacknode.pop();
                // typeReturns.add(nodestate.typeCheck);
            }
        }

        else if (node.name == NodeASTTeI.BLOCK) {
            for (NodeASTTe n : node.children) {
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate = stacknode.pop();
                // typeReturns.add(nodestate.typeCheck);
            }
        }

        else if (node.name == NodeASTTeI.STATEMENTS) {
            ArrayList<Integer> typeReturns = new ArrayList<>();
            for (NodeASTTe n : node.children) {
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate = stacknode.pop();
                typeReturns.add(nodestate.typeCheck);
            }
            // recover the types from bottom and compute the statements type
            for (Integer itype : typeReturns) {
                // NodeASTTe nodestate = stacknode.pop();
                System.out.println(itype);
            }

        }

        else if (node.name == NodeASTTeI.ASSIGN) {
            for (NodeASTTe n : node.children) {
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate = stacknode.pop();

            }

        }

        else if (node.name == NodeASTTeI.ELES) {
            for (NodeASTTe n : node.children) {
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate = stacknode.pop();

            }

        }

        else if (node.name == NodeASTTeI.ELEMENT) {
            for (NodeASTTe n : node.children) {
                stacknode.push(node);
                traverse(n);
                NodeASTTe nodestate = stacknode.pop();

            }

        } else if (node.name == NodeASTTeI.BINARY_OPERATION) {

            // traverse(node.children.get(0));
            // traverse(node.children.get(1));

            // NodeASTTe c0= stacknode.pop();
            // NodeASTTe c1= stacknode.pop();

            NodeASTTe c0 = node.children.get(0);
            NodeASTTe c1 = node.children.get(1);
            emit_BINARY_ARITMETIC_OPERATION(node, c0, c1);
            // int typeCheck = st.resolveTypeBinary(node, c0, c1);
            // node.typeCheck = typeCheck;
        }

        else if (node.name == NodeASTTeI.VARIALE_DECLARATION) {
            stacknode.push(node);
            // traverse(node.children.get(0));
            stacknode.pop();

        }

        else if (node.name == NodeASTTeI.STATEMENT) {
            stacknode.push(node);
            traverse(node.children.get(0));
            NodeASTTe c0 = stacknode.pop();
            node.typeCheck = c0.typeCheck;

        } else if (node.name == NodeASTTeI.SUM) {
            stacknode.push(node);
            traverse(node.children.get(0));
            traverse(node.children.get(1));

            NodeASTTe c0 = stacknode.pop();
            NodeASTTe c1 = stacknode.pop();
            // caompute the type;
            if (c0.typeCheck == 1 && c1.typeCheck == 1) {
                node.typeCheck = 1;
            }

        } else if (node.name == NodeASTTeI.TERM) {
            stacknode.push(node);
            node.typeCheck = 1;

        }
*/