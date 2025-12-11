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
import cmf.pdf.TypeCheck;;
public class SvgParser extends TokenizerParserSpeculativeBase{

    ASTTreeContainer treeBuilder;
    TokenizeLexer tokenizerlexer;
    TokenizerParserSpeculative tokenizerParserSpeculative;
    SvgParser(TokenizeLexer lexer, int sizeBuffer){
                
                super(lexer, sizeBuffer);
                treeBuilder= new ASTTreeContainerImpl(lexer, (TokenizerParserSpeculativeBase)this);
        
        // List<String> listKeywords = new ArrayList<String>();
        // listKeywords.add("==");
        // tokenizerlexer = new TokenizeLexer(startSSSSTestAST, listKeywords);
           // tokenizerParserSpeculative = new TokenizerParserSpeculative(tokenizerlexer, 0);
           fill(1);
    }
    @Override
    void doParser() throws Exception {
        // match(TokenizerTokens.iLT);
        // match(TokenizerTokens.iName);
        // match(TokenizerTokens.iGT);
        // match(TokenizerTokens.iLT);
        // match(TokenizerTokens.iForwardSlash);
        // match(TokenizerTokens.iName);
        // match(TokenizerTokens.iGT);
        Start();
    }
    // tagstart listtags tagend
    void TagStart() throws Exception{
        match(TokenizerTokens.iLT);
        match(TokenizerTokens.iName);
        // treeBuilder.AddCurrentTokenInCurrentNode();
        match(TokenizerTokens.iGT);
    }
    void TagEnd()  throws Exception{
        match(TokenizerTokens.iLT);
        match(TokenizerTokens.iForwardSlash);
        match(TokenizerTokens.iName);
        // treeBuilder.AddCurrentTokenInCurrentNode();
        match(TokenizerTokens.iGT);

    }
    void AttrElements()throws Exception{
        if(LA(1)==TokenizerTokens.iNumber && LA(2)==TokenizerTokens.iComma && LA(3)==TokenizerTokens.iNumber){
            match(TokenizerTokens.iNumber);
            Token iNumberX  = treeBuilder.getTokenMatch();
            match(TokenizerTokens.iComma);
            match(TokenizerTokens.iNumber); 
            Token iNumberY  = treeBuilder.getTokenMatch();

            treeBuilder.createAsChildAndAddToken( "VALUE_PAIR_COMP_0", iNumberX);
            treeBuilder.createAsChildAndAddToken( "VALUE_PAIR_COMP_1", iNumberY);



        }
        else if(LA(1)==TokenizerTokens.iName){
            match(TokenizerTokens.iName);
            Token tokeniName =  treeBuilder.getTokenMatch();
            treeBuilder.createAsChildAndAddToken( "VALUE", tokeniName);
        }else if(LA(1)==TokenizerTokens.iNumber){
            match(TokenizerTokens.iNumber);
            Token tokeniNumber =  treeBuilder.getTokenMatch();
            treeBuilder.createAsChildAndAddToken( "VALUE", tokeniNumber);
            


        }else{
//             throw new TokenizerParserSpeculativeBase.NoMatchException("NO MATCH EXCEPTION");

        }
    }
    void AttributeList()throws Exception{
        NodeASTTe node = treeBuilder.createAsChildandSwap("LIST_ATTR");
        AttrElements();
        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            AttrElements();
        }
        // this is case : [1,2 2,3 3,4]
        while (LA(1) == TokenizerTokens.iNumber) {
            
            AttrElements();
        }
        treeBuilder.recoverAsChildandSwap(node);
    }
    void AttributeValue()throws Exception{
        if(LA(1)==TokenizerTokens.LBrackt){
            match(TokenizerTokens.LBrackt);
            AttributeList(); 
            match(TokenizerTokens.RBrackt);
        }


    }
    // size=attr = ->size + attr
    void Attribute() throws Exception{
         NodeASTTe node = treeBuilder.createAsChildandSwap("PAIR");
        match(TokenizerTokens.iName);
         Token tokenN =  treeBuilder.getTokenMatch();
        treeBuilder.createAsChildAndAddToken( "NAME",  tokenN);
        
        if(LA(1)==TokenizerTokens.iEQUALS){
            match(TokenizerTokens.iEQUALS);
            // treeBuilder.createAsChild(node, "VALUE");
           // treeBuilder.createAsChildandSwap("pair_attr_val");
           
            AttributeValue();
            //treeBuilder.recoverAsChildandSwap();
               
        }
         treeBuilder.recoverAsChildandSwap(node);
    }
    void Attributes ()throws Exception{
        
          NodeASTTe node = treeBuilder.createAsChildandSwap("attr_v");
        Attribute();
          treeBuilder.recoverAsChildandSwap(node);
        while (LA(1) == TokenizerTokens.iName) {
           
            NodeASTTe node0 = treeBuilder.createAsChildandSwap("attr_v");
            
            Attribute();
             treeBuilder.recoverAsChildandSwap(node0);
        }

    }
    void Element()throws Exception{
        
       //  NodeASTTe node0 = treeBuilder.createAsChildandSwap("Element", false);

        // <tag></tag>
        if (LA(1)==TokenizerTokens.iLT && LA(2)==TokenizerTokens.iName && LA(3)==TokenizerTokens.iGT){
            TagStart();
            Token token = treeBuilder.getTokenMatchIndex(-1); 
            NodeASTTe node_1 = treeBuilder.createAsChildandSwapAndAddToken("Element", token);
            Element();
            treeBuilder.recoverAsChildandSwap(node_1);
            TagEnd();
        }  
        // <tag attri=bla></tag>
        else if(LA(1)==TokenizerTokens.iLT && LA(2)==TokenizerTokens.iName && LA(3)==TokenizerTokens.iName){
            match(TokenizerTokens.iLT);
            match(TokenizerTokens.iName);
            Token token_1 = treeBuilder.getTokenMatch();
            NodeASTTe node1 = treeBuilder.createAsChildandSwapAndAddToken("Element", token_1);
            NodeASTTe node = treeBuilder.createAsChildandSwap("attr");
            Attributes();
            
            match(TokenizerTokens.iGT);
            treeBuilder.recoverAsChildandSwap(node);

            
            Element();
             treeBuilder.recoverAsChildandSwap(node1);
            TagEnd();

        }
        // treeBuilder.recoverAsChildandSwap(node0);
    }
    void Elements()throws Exception{
        // NodeASTTe node = treeBuilder.createAsChildandSwap("Elements");
        Element();
       //  treeBuilder.recoverAsChildandSwap(node);
    }
   
    void Start() throws Exception{
        // tstTree();
        
        treeBuilder.createRoot();
        NodeASTTe node = treeBuilder.createAsChildandSwap("root_elements");
        // NodeASTTe node_1 = treeBuilder.createAsChildandSwap("node_1");
        // treeBuilder.recoverAsChildandSwap(node_1);
        // NodeASTTe node_2 = treeBuilder.createAsChildandSwap("node_2");
        // treeBuilder.recoverAsChildandSwap(node_2);
        // treeBuilder.recoverAsChildandSwap(node);
        


        Elements();

        
        
        
       
        while (LA(2) != TokenizerTokens.EOF) {
       //       treeBuilder.createAsChild();
             Elements();
             
            // treeBuilder.recoverAsChildandSwap();
        }
        treeBuilder.recoverAsChildandSwap(node);
        return;

    }

}