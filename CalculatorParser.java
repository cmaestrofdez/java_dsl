package cmf.pdf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.awt.color.*;

import cmf.pdf.TypeSystems;
import cmf.pdf.TokenizerParserSpeculative.NodeASTTe;
import cmf.pdf.TypeSystems.MethodSymbol;
import cmf.pdf.TypeSystems.Symbol;
import cmf.pdf.TypeSystems.SymbolTable;
import cmf.pdf.TypeCheck;
import cmf.pdf.TokenizerParserSpeculativeBase.NoMatchException;

class ASTTreeContainerImpl extends ASTTreeContainer {
    Stack<Integer> registers;
    Integer registerCnt;

    ASTTreeContainerImpl(TokenizeLexer lexer, TokenizerParserSpeculativeBase base) {
        super(lexer, base);
        registers = new Stack<Integer>();
        registerCnt = 0;

    }

    void dispatch(NodeASTTe node) {

        switch (node.name) {
        case "root":
            dispatch(node.children.get(0));
            break;
        case "root_elements":
            dispatch(node.children.get(0));
            break;
        case "block":
            dispatch(node.children.get(0));
            if (node.children.size() > 1) {
                dispatch(node.children.get(1));

                int rleft = registers.pop();
                int rright = registers.pop();
                registerCnt++;

                System.out.println(node.name + " " + registerCnt + " " + rleft + " " + rright);
                registers.push(registerCnt);

            }

            break;
        case "log":
            dispatch(node.children.get(0));
            break;
        case "+":
            dispatch(node.children.get(0));
            dispatch(node.children.get(1));
            int s = registers.size();
            registerCnt++;
            System.out.println("calc registers : OPERATION  " + s);
            System.out.println("add " + registerCnt + " " + registers.pop() + " " + registers.pop());

            registers.push(registerCnt);
            registerCnt++;
            break;
        case "^":
            dispatch(node.children.get(0));
            dispatch(node.children.get(1));
            int spower = registers.size();
            registerCnt++;
            System.out.println("calc registers : OPERATION  " + spower);
            System.out.println(" power " + registerCnt + " " + registers.pop() + " " + registers.pop());

            registers.push(registerCnt);
            registerCnt++;
            break;
        case "VECTOR":
            dispatch(node.children.get(0));
            dispatch(node.children.get(1));
            dispatch(node.children.get(2));
            break;

        case "ATOMIC_ELEMENT":

            registerCnt++;
            registers.push(registerCnt);
            System.out.println("NUM " + node.name + " reg " + registerCnt);
            break;
        default:
            return;

        }

    }

    @Override
    void traverseTree() {
        dispatch(current);
        return;
    }
}

public class CalculatorParser extends TokenizerParserSpeculativeBase {
    ASTTreeContainer treeBuilder;
    TokenizeLexer tokenizerlexer;
    TokenizerParserSpeculative tokenizerParserSpeculative;

    CalculatorParser(TokenizeLexer lexer, int sizeBuffer, List<String> keywordList) {

        // List<String> listKeywords = new ArrayList<String>();
        // listKeywords.add("==");
        // tokenizerlexer = new TokenizeLexer(startSSSSTestAST, listKeywords);
        // tokenizerParserSpeculative = new TokenizerParserSpeculative(tokenizerlexer,
        // 0);
        super(lexer, sizeBuffer, keywordList);
        treeBuilder = new ASTTreeContainerImpl(lexer, (TokenizerParserSpeculativeBase) this);

        fill(1);
    }

    void StatementRoot() throws Exception {
        treeBuilder.createRoot();
        NodeASTTe StatementRoot_node = treeBuilder.createNode("root_elements");
        // auxStack.push(StatementRoot_node);
        StatementInit();
        while (LA(1) != TokenizerTokens.EOF) {
            StatementInit();
        }
        // auxStack.pop();

    }

    /*
    parse string  like {{1,1,1},{1,1,1},{1,1,1}}
    */
    void BlockMatr() throws  Exception{
        
        match(TokenizerTokens.iLOpeningBrace);
        NodeASTTe root_bracket = treeBuilder.createNode("MATRX_VECTORS");
        Expression();
        NodeASTTe node_0 = auxStack.pop();
        root_bracket.children.add(node_0);
        
        while(LA(1)==TokenizerTokens.iComma){
            match(TokenizerTokens.iComma);
            Expression();
            // gather consumed tokens and  add to root
            NodeASTTe node = auxStack.pop();
            root_bracket.children.add(node);

        }
        match(TokenizerTokens.iRClosingBrace);
        // finish process fill the stack
        auxStack.push(root_bracket);

    }



    void StatementInit() throws Exception {
        
        if (LA(1) == TokenizerTokens.LParenthesis) {

            Block();

        }else if (LA(1) == TokenizerTokens.iLOpeningBrace) {
            BlockMatr();

        } else {
            Statements();
        }

    }

    void Block() throws Exception {

        
        match(TokenizerTokens.LParenthesis);
        // System.out.println("Block");
        this.treeBuilder.createNewScope("BLOCK_SCOPE");
        NodeASTTe node_block = treeBuilder.createAsChildandSwap("block");
        StatementInit();
        int ii = auxStack.capacity();
        if (!auxStack.empty()) {

            node_block.children.add(auxStack.pop());
        }
        if (!auxStack.empty())
            node_block.children.add(auxStack.pop());

        auxStack.push(node_block);

        // hay block en funcionameiemto
        if (LA(1) != TokenizerTokens.RParenthesis) {
            StatementInit();
        }
        match(TokenizerTokens.RParenthesis);
        System.out.println("BlockEnd");
        this.treeBuilder.recoverCurrentScope();
        // treeBuilder.recoverAsChildandSwap(node_block);
    }

    // parse things like [1,2,3]
    void BlockBracktets() throws Exception {
        match(TokenizerTokens.iLBrackt);

        NodeASTTe root_bracket = treeBuilder.createNode("VECTOR");

        // auxStack.push(root_bracket);
        Expression();
        NodeASTTe node_0 = auxStack.pop();
        root_bracket.children.add(node_0);

        // NodeASTTe node_block = treeBuilder.createAsChildandSwap("block");
        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            Expression();
            NodeASTTe node = auxStack.pop();
            root_bracket.children.add(node);
        }
        match(TokenizerTokens.iRBrackt);
        auxStack.push(root_bracket);

    }

    void Statements() throws Exception {
        AssignOperationOrDeclaration();
        while (LA(1) == TokenizerTokens.iSeparator) {
            AssignOperationOrDeclaration();
        }

    }

    Stack<NodeASTTe> auxStack;

    void AssignOperationOrDeclaration() throws Exception {

        Expression();

        if (LA(1) == TokenizerTokens.iPLUS && LA(2) == TokenizerTokens.LParenthesis) {
            NodeASTTe node_parent_block_newOperation = treeBuilder.createNode("+");
            // NodeASTTe node_parent_block_newOperation = treeBuilder.createNode("operation
            // +");
            match(TokenizerTokens.iPLUS);
            NodeASTTe c0 = null;
            if (!auxStack.empty()) {
                c0 = auxStack.pop();
            }

            Block();

            if (c0 != null) {
                NodeASTTe p0 = auxStack.pop();

                node_parent_block_newOperation.children.add(c0);
                node_parent_block_newOperation.children.add(p0);
                auxStack.push(node_parent_block_newOperation);

            }

        } else if (LA(1) == TokenizerTokens.iCaretCircumflex && LA(2) == TokenizerTokens.LParenthesis) {
            NodeASTTe node_parent_block_newOperation = treeBuilder.createNode("^");
            // NodeASTTe node_parent_block_newOperation = treeBuilder.createNode("operation
            // +");
            match(TokenizerTokens.iCaretCircumflex);
            NodeASTTe c0 = null;
            if (!auxStack.empty()) {
                c0 = auxStack.pop();
            }

            Block();

            if (c0 != null) {
                NodeASTTe p0 = auxStack.pop();

                node_parent_block_newOperation.children.add(c0);
                node_parent_block_newOperation.children.add(p0);
                auxStack.push(node_parent_block_newOperation);

            }

        }

        else if (LA(1) == TokenizerTokens.iForwardSlash) {
            match(TokenizerTokens.iForwardSlash);
            Expression();
        } else if (LA(1) == TokenizerTokens.iCaretCircumflex) {
            match(TokenizerTokens.iCaretCircumflex);
            Expression();

        } else if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
            NodeASTTe node_p = treeBuilder.createNode("+");
            Expression();
            node_p.children.add(auxStack.pop());
            node_p.children.add(auxStack.pop());
            auxStack.push(node_p);

        } else if (LA(1) == TokenizerTokens.iMULT) {
            match(TokenizerTokens.iMULT);
            NodeASTTe node_p = treeBuilder.createNode("*");
            Expression();
            node_p.children.add(auxStack.pop());
            node_p.children.add(auxStack.pop());
            auxStack.push(node_p);

        } else if (LA(1) == TokenizerTokens.LParenthesis) {
            Block();
        }

    }

    void BlockParamsFuncionCall() throws Exception {
        match(TokenizerTokens.LParenthesis);
        Token tknCall = treeBuilder.getTokenMatchIndex(-1);

        NodeASTTe blockParamsFuncionCall_node_block_Parent = new NodeASTTe(
                "call @" + ((TokenName) tknCall).buffer.toString(), 0);

        AssignOperationOrDeclaration();

        match(TokenizerTokens.RParenthesis);

        NodeASTTe c0 = auxStack.pop();
        blockParamsFuncionCall_node_block_Parent.children.add(c0);
        auxStack.push(blockParamsFuncionCall_node_block_Parent);

    }

    void Expression() throws Exception {

        if (LA(1) == TokenizerTokens.iNumber && LA(2) == TokenizerTokens.iPoint && LA(3) == TokenizerTokens.iNumber) {

            match(TokenizerTokens.iNumber); // decimal point
            Token tkn0 = treeBuilder.getTokenMatch();
            match(TokenizerTokens.iPoint);
            match(TokenizerTokens.iNumber);
            Token tkn1 = treeBuilder.getTokenMatch();
            auxStack.push(new NodeASTTe("ATOMIC_ELEMENT", 0));

        } else if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
            auxStack.push(new NodeASTTe("ATOMIC_ELEMENT", 0));
        }
        // fn call
        else if (LA(1) == TokenizerTokens.iName
                && (isKeyWord_LL1("cos") || isKeyWord_LL1("fft") || isKeyWord_LL1("log"))) {
            match(TokenizerTokens.iName);

            BlockParamsFuncionCall();
            NodeASTTe node = auxStack.pop();
            if (!auxStack.empty()) {
                NodeASTTe nodeP = auxStack.pop();

                ;
                nodeP.children.add(node);
                auxStack.push(nodeP);

            } else {
                auxStack.push(node);
            }

        }

        else if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
            Token tokrn = treeBuilder.getTokenMatch();
            tokrn.print();
            NodeASTTe nodeAST = new NodeASTTe("VARIABLE", 0);
            // record this leaf scope
            cmf.pdf.TypeSystems.Scope currentScope = this.treeBuilder.peekCurrentScope();
            nodeAST.scope = currentScope;
            auxStack.push(nodeAST);
            
             treeBuilder.addSymboltoCurrent(new Symbol("VAR "+((TokenName)tokrn).buffer.toString()));
             
        } else if (LA(1) == TokenizerTokens.iLBrackt) {

            BlockBracktets();
        }
        else if (LA(1) == TokenizerTokens.iLOpeningBrace) {

            BlockMatr();
        }

    }





    // read String StartSSSSTestAST= "{{1,1,1},{1,1,1},{1,1,1}}"; //matrix


    void Statements1()throws Exception{
        match(TokenizerTokens.iNumber);
        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            match(TokenizerTokens.iNumber);
        }

    }
    void Block1() throws Exception{
        match(TokenizerTokens.iLOpeningBrace);
        StatementInit1();
        match(TokenizerTokens.iRClosingBrace);
        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            match(TokenizerTokens.iLOpeningBrace);
            StatementInit1();
            match(TokenizerTokens.iRClosingBrace);   
        }
        

    }
    void StatementInit1() throws Exception{
        if (LA(1) == TokenizerTokens.iLOpeningBrace) {

            Block1();

        } else {
            Statements1();
        }
    }
    void StatementRoot1()  throws Exception{
        StatementInit1();
    }

    @Override
    void doParser() throws Exception {
        /*

        this.treeBuilder.newRootScope();
        this.treeBuilder.createNewScope("local_1");
        cmf.pdf.TypeSystems.Symbol  symbol = new  cmf.pdf.TypeSystems.VariableSymbol("a");
        cmf.pdf.TypeSystems.Symbol  symbol1 = new  cmf.pdf.TypeSystems.VariableSymbol("b");
        this.treeBuilder.addSymboltoCurrent(symbol1);
        this.treeBuilder.addSymboltoCurrent(symbol);
        this.treeBuilder.createNewScope("local_2");
        cmf.pdf.TypeSystems.Symbol  symbolA = this.treeBuilder.getSymboltoCurrent("b");




        this.treeBuilder.recoverCurrentScope();
        this.treeBuilder.recoverCurrentScope();
        */








        







        






 


        this.treeBuilder.newRootScope();
        auxStack = new Stack<>();
        // StatementRoot();
        StatementRoot();
        NodeASTTe finalRoot = auxStack.pop();
        this.treeBuilder.current = finalRoot;
        this.treeBuilder.traverseTree();
        return;
    }
}
