package cmf.pdf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import cmf.pdf.TypeSystems;
import cmf.pdf.TokenizerParserSpeculative.ASTNodeV;
import cmf.pdf.TokenizerParserSpeculative.NodeASTTe;
import cmf.pdf.TokenizerParserSpeculative.NodeASTTeI;
import cmf.pdf.TokenizerParserSpeculative.Scope;

import cmf.pdf.TypeSystems.GlobalScope;
import cmf.pdf.TypeSystems.MethodSymbol;
import cmf.pdf.TypeSystems.Symbol;
import cmf.pdf.TypeSystems.SymbolTable;
import cmf.pdf.TypeCheck;;

class Token {
    char c;
    int type;
    int startIndex;
    int endIndex;

    void initIndexPosition() {
        this.startIndex = 0;
        this.endIndex = 0;
    }

    Token() {
        initIndexPosition();
    }

    Token(char c) {
        this.c = c;
        initIndexPosition();
    }

    Token(char c, int type) {
        this.c = c;
        this.type = type;
        initIndexPosition();
    }

    Token(int type) {

        this.type = type;
        initIndexPosition();
    }

    void print() {
        System.out.println(this.c + " " + this.startIndex + " " + this.endIndex + " type: " + type);

    }

}

class TokenName extends Token {
    StringBuffer buffer;

    TokenName(StringBuffer buffer) {
        super();
        this.buffer = buffer;

    }

    TokenName(StringBuffer buffer, int type) {
        super(type);
        this.buffer = buffer;

    }

    void print() {
        System.out.println(
                " " + this.buffer.toString() + this.c + " " + this.startIndex + " " + this.endIndex + " type: " + type);

    }

}

class TokenizerTokens {
    final static char EOF = (char) -1;
    final static char LBrackt = '[';// 91
    final static char RBrackt = ']';
    final static char Comma = ','; // 44
    final static char Name = 'a'; // 97
    final static int iLOpeningBrace = (int) '{';//
    final static int iRClosingBrace = (int) '}';//
    final static int iLBrackt = (int) '[';// 91
    final static int iRBrackt = (int) ']';
    final static int iSeparator = (int) ';';
    final static int iComma = (int) ','; // 44
    final static int iPoint = (int) '.'; // 44
    final static int iName = (int) 'a'; // 97
    final static int iEQUALS = (int) '=';
    final static int iPLUS = (int) '+';
    final static int iMINUS = (int) '-';
    // final static int iDIV = (int)'/'; aka iForwardSlash
    final static int iMULT = (int) '*';
    final static int iLT = (int) '<';
    final static int iGT = (int) '>';
    final static int iForwardSlash = (int) '/';
    final static int iNumber = (int) '1';
    final static int RParenthesis = (int) ')';
    final static int LParenthesis = (int) '(';
    final static int iAmpersand = (int) '&';
    final static int iPercentil = (int) '%';
    final static int iExclamation = (int) '!';
    final static int iCaretCircumflex = (int) '^';
    
    // final static int iApostrophe = (int) '"';
    
    // final static int ifpoint = (int) 'f';

}

class TokenizeLexer {

    char c;
    List<Token> lookBuffer;
    int currentPosition;
    String input;
    List<String> keyWords;
    Token currentToken ;
    Token currentAuxToken ;

    Token  getCurrentToken(){
        return this.currentToken;
    }

    TokenizeLexer(String input, List<String> keyWords) {
        this.keyWords = keyWords;
        this.input = input;
        this.currentPosition = 0;
        this.c = input.charAt(this.currentPosition);

    }

    public void advance() {
        this.currentPosition++;

        if (this.currentPosition >= input.length()) {
            this.c = TokenizerTokens.EOF;
        } else {
            this.c = input.charAt(this.currentPosition);

        }

    }

    int getCurrentPosition() {
        return this.currentPosition;
    }

    public void WS() {
        // if(c==' '|| c=='\n' || c=='\r' || c=='\t'){
        if (c == '\n' || c == '\r' || c == '\t') {
            advance();
        }
    }

    public boolean isWS() {

        if (c == ' ') {
            return true;
        } else {
            return false;
        }
    }

    public void consume() {

        advance();
        WS();
    }

    public boolean isLetter() {
        return ((this.c >= 'a' && this.c <= 'z') || (this.c >= 'A' && this.c <= 'Z'));
    }

    public boolean isNumber() {
        return (((int) this.c) >= 48 && ((int) this.c) <= 57);
    }

    public Token consumeName() {
        StringBuffer buffer = new StringBuffer(0);
        int startIndexTemp = getCurrentPosition();
        do {

            buffer.append(this.c);

            consume();

        } while (isLetter());
        

        Token token = new TokenName(buffer, TokenizerTokens.Name);

        token.startIndex = startIndexTemp;
        token.endIndex = getCurrentPosition();
        return token;
    }
    public Token consumeNumber() {
        StringBuffer buffer = new StringBuffer(0);
        int startIndexTemp = getCurrentPosition();
        do {

            buffer.append(this.c);

            consume();

        } while (isNumber());
        

        Token token = new TokenName(buffer, TokenizerTokens.iNumber);

        token.startIndex = startIndexTemp;
        token.endIndex = getCurrentPosition();
        return token;
    }

    public Token nextToken() {
        Token token;
        char cty = this.c;

        if (this.c == TokenizerTokens.EOF) {

             token =   new Token(this.c, TokenizerTokens.EOF);
            return token;
        }
        while (isWS()) {
            advance();
            // consume();
        }
        switch (this.c) {
        case TokenizerTokens.EOF:
            token = new Token(this.c, TokenizerTokens.EOF);
            
            consume();
            return token;
        case TokenizerTokens.LBrackt:
            token = new Token(this.c, TokenizerTokens.iLBrackt);
            
            consume();
            return token;
        case TokenizerTokens.RParenthesis:
            token = new Token(this.c, TokenizerTokens.RParenthesis);
            
            consume();
            return token;
        case TokenizerTokens.LParenthesis:
            token = new Token(this.c, TokenizerTokens.LParenthesis);
            
            consume();
            return token;
        case TokenizerTokens.RBrackt:
            token = new Token(this.c, TokenizerTokens.iRBrackt);
            
            consume();
            return token;
        case TokenizerTokens.Comma:
            token = new Token(this.c, TokenizerTokens.iComma);
            
            consume();
            return token;

        case TokenizerTokens.iEQUALS:
            token = new Token(this.c, TokenizerTokens.iEQUALS);
            
            consume();
            return token;
        case TokenizerTokens.iPLUS:
            token = new Token(this.c, TokenizerTokens.iPLUS);
            
            consume();
            return token;
        case TokenizerTokens.iMULT:
            token = new Token(this.c, TokenizerTokens.iMULT);
            
            consume();
            return token;
        case TokenizerTokens.iMINUS:
            token = new Token(this.c, TokenizerTokens.iMINUS);
            
            consume();
            return token;

        case TokenizerTokens.iLT:
            token = new Token(this.c, TokenizerTokens.iLT);
            
            consume();
            return token;
        case TokenizerTokens.iGT:
            token = new Token(this.c, TokenizerTokens.iGT);
            
            consume();
            return token;
        case TokenizerTokens.iForwardSlash:
            token = new Token(this.c, TokenizerTokens.iForwardSlash);
            
            consume();
            return token;
        case TokenizerTokens.iPoint:
            token = new Token(this.c, TokenizerTokens.iPoint);
            
            consume();
            return token;
        case TokenizerTokens.iLOpeningBrace:
            token = new Token(this.c, TokenizerTokens.iLOpeningBrace);
            
            consume();
            token.startIndex = token.endIndex = getCurrentPosition();
            return token;
        case TokenizerTokens.iRClosingBrace:
            token = new Token(this.c, TokenizerTokens.iRClosingBrace);
            
            consume();
            return token;
        case TokenizerTokens.iAmpersand:
            token = new Token(this.c, TokenizerTokens.iAmpersand);
            token.startIndex = token.endIndex = getCurrentPosition();
            
            consume();
            return token;
        case TokenizerTokens.iPercentil:
            token = new Token(this.c, TokenizerTokens.iPercentil);
            token.startIndex = token.endIndex = getCurrentPosition();
            
            consume();
            return token;
        case TokenizerTokens.iExclamation:
            token = new Token(this.c, TokenizerTokens.iExclamation);
            token.startIndex = token.endIndex = getCurrentPosition();
            
            consume();
            return token;
        
        case TokenizerTokens.iSeparator: // ;
            token = new Token(this.c, TokenizerTokens.iSeparator);
            token.startIndex = token.endIndex = getCurrentPosition();
            
            consume();
            return token;
        case TokenizerTokens.iCaretCircumflex: // ;
            token = new Token(this.c, TokenizerTokens.iCaretCircumflex);
            token.startIndex = token.endIndex = getCurrentPosition();
            
            consume();
            return token;
        default:

            if (isNumber()) {
                token = new Token(this.c, TokenizerTokens.iNumber);
                token = consumeNumber();
                
                // consume();
            } else if (isLetter()) {
                token = consumeName();
                

            } else {
                throw new Error();
            }

            return token;
        }
    }

}

class TokenizerParser {
    TokenizeLexer lexer;
    List<Token> bufferLook;
    int sizeBuffer;
    int pointerBuffer;

    TokenizerParser(TokenizeLexer lexer, int sizeBuffer) {
        this.sizeBuffer = sizeBuffer;
        this.lexer = lexer;
        this.bufferLook = new ArrayList<Token>(this.sizeBuffer);

        for (int i = 0; i <= this.sizeBuffer; i++) {
            consumeInit();
        }
        this.pointerBuffer = -1;

    }

    void consumeInit() {
        this.bufferLook.add(this.pointerBuffer, this.lexer.nextToken());
        this.pointerBuffer = (this.pointerBuffer + 1);// %(this.sizeBuffer-1);
    }

    void consume() {

        // this.bufferLook.add(this.pointerBuffer, this.lexer.nextToken());
        this.pointerBuffer = (this.pointerBuffer + 1);// %(this.sizeBuffer-1);
    }

    Token LT(int i) {
        int p = (this.pointerBuffer + i); // % this.sizeBuffer;
        return this.bufferLook.get(p);
    }

    int LA(int i) {
        Token tt = LT(i);
        return tt.type;
    }

    void match(int searchTokenPosition, int itype) {
        if (LA(searchTokenPosition) == itype) {
            consume();

        } else {
            throw new Error();
        }
    }

    void match(int itype) {
        match(1, itype);
    }

    /**
     * @return the bufferLook
     */
    public List<Token> getBufferLook() {
        return bufferLook;
    }

}
abstract class  ASTTreeContainer {
    NodeASTTe root;
    NodeASTTe temp;
    NodeASTTe current;
    TokenizeLexer lexer; 
    TokenizerParserSpeculativeBase base;
    Stack<cmf.pdf.TypeSystems.Scope> stackCurrentScope ;
     

/*
 
*/

    void newRootScope(){
        stackCurrentScope = new Stack<>();
       GlobalScope newScope =  new GlobalScope();
       newScope.scopeName = "root_scope";
       stackCurrentScope.push(newScope) ;
    }
    void createNewScope(String nameScope){
        cmf.pdf.TypeSystems.ScopeBase currentScope =(cmf.pdf.TypeSystems.ScopeBase)stackCurrentScope.pop();
        cmf.pdf.TypeSystems.ScopeBase localScope =  new cmf.pdf.TypeSystems.LocalScope(currentScope);
        currentScope.children.add(localScope);
        localScope.scopeName = nameScope;
        stackCurrentScope.push(localScope);
    }
    void addSymboltoCurrent(Symbol symbol){
        cmf.pdf.TypeSystems.Scope scope = stackCurrentScope.peek();
        scope.define(symbol);
    }
    cmf.pdf.TypeSystems.Scope peekCurrentScope(){
        return stackCurrentScope.peek();
    }
    Symbol  getSymboltoCurrent(String name){
        cmf.pdf.TypeSystems.Scope scope = stackCurrentScope.peek();
        return scope.resolve(name);
    }
    cmf.pdf.TypeSystems.Scope  recoverCurrentScope(){
        cmf.pdf.TypeSystems.Scope scope = stackCurrentScope.pop();
        stackCurrentScope.push(scope.getEnclosingScope());
        return scope;
    }







    
    public Token getTokenMatch()  {
        return   base.tokenAccepts.get(base.tokenAccepts.size()-1);
    }
    public Token getTokenMatchIndex(int index)  {
        return   base.tokenAccepts.get(base.tokenAccepts.size()-1+index);
    }
    ASTTreeContainer(TokenizeLexer lexer, TokenizerParserSpeculativeBase base){
        this.lexer = lexer;
        this.base = base;
        
    }
    NodeASTTe createNode(){
        return new NodeASTTe();
    }
    void   createRoot(){
        NodeASTTe NewNode = createNode();
        NewNode.name="root";
        root = NewNode;
        current = root;
    }
    void   createAsChild( String name){
            NodeASTTe childNewNode =new NodeASTTe(name, 0);
       //     childNewNode.token = this.base.tokenAccepts.get(this.base.tokenAccepts.size()-1);
            current.children.add(childNewNode);
            return  ;
    }
    void   createAsChildAndAddToken( String name, Token token){
        NodeASTTe childNewNode =new NodeASTTe(name, 0);
        childNewNode.token = token;
        current.children.add(childNewNode);
        return  ;
}

    NodeASTTe   createAsChildandSwap(String s, boolean storeCurrentToken){
        return createAsChildandSwap(s, storeCurrentToken,0);

    }
    NodeASTTe   createAsChildandSwap(String s){
        return createAsChildandSwap(s, false,0);

    }
    NodeASTTe getCurrentNode(){
        return current;
    }
    NodeASTTe createNode(String name){
        return  new NodeASTTe(name,0);
    }
    void AddCurrentTokenInCurrentNode(){
        getCurrentNode().token = this.base.tokenAccepts.get(this.base.tokenAccepts.size()-1);;
    }

    NodeASTTe   createAsChildandSwap(String s, boolean storeCurrentToken, int num){
        NodeASTTe newnode = new NodeASTTe(s, 0);
      
        newnode.startPositionIdx = this.lexer.getCurrentPosition();
        newnode.parent = current;

        NodeASTTe  nodeTemp = current;
        current = newnode;
        if(storeCurrentToken){
            nodeTemp.token = this.base.tokenAccepts.get(this.base.tokenAccepts.size()-1+num);
        }
        
        return nodeTemp ;
        
    }
    NodeASTTe   createAsChildandSwapAndAddToken(String s, Token token){
        NodeASTTe newnode = new NodeASTTe(s, 0);
      
        newnode.startPositionIdx = this.lexer.getCurrentPosition();
        newnode.parent = current;

        NodeASTTe  nodeTemp = current;
        current = newnode;
        
        nodeTemp.token = token;
        
        
        
        return nodeTemp ;
        
    }
    NodeASTTe   createAsChildandSwap(){
         
        return  createAsChildandSwap("node");
    }
    void  recoverAsChildandSwap(NodeASTTe saveNode){
        saveNode.children.add(current);
        current = saveNode;
        current.endPositionIdx = this.lexer.getCurrentPosition();
        return  ;
    }
   
    abstract void traverseTree();

}



abstract class  TokenizerParserSpeculativeBase {
    
    TokenizeLexer lexer;
    List<Integer> markers;
    List<Token> lookAhead;
    List<String> keywordList;
    int sizeBuffer;
    int pointerBuffer;
    List<Token> tokenAccepts;
    public TokenizerParserSpeculativeBase(TokenizeLexer lexer, int sizeBuffer, List<String> keywordList){
        this.sizeBuffer = sizeBuffer;
        this.lexer = lexer;
        this.lookAhead = new ArrayList<>();
        this.markers = new ArrayList<Integer>();
        this.tokenAccepts = new ArrayList<Token>();
        this.keywordList = keywordList;

        fill(1);

    }

    public TokenizerParserSpeculativeBase(TokenizeLexer lexer, int sizeBuffer){
        this.sizeBuffer = sizeBuffer;
        this.lexer = lexer;
        this.lookAhead = new ArrayList<>();
        this.markers = new ArrayList<Integer>();
        this.tokenAccepts = new ArrayList<Token>();
        ;

        fill(1);

    }

    void sync(int i) {
        if (pointerBuffer + i - 1 > lookAhead.size() - 1) {
            int n = (pointerBuffer + i - 1) - (lookAhead.size() - 1);
            fill(n);
        }

    }

    void fill(int n) {
        for (int i = 1; i <= n; i++) {
            this.lookAhead.add(this.lexer.nextToken());
        }

    }

    boolean isSpec() {
        return markers.size() > 0;
    }

    void consume() {
        Token token =  this.lookAhead.get(pointerBuffer);
        tokenAccepts.add(token);
        token.print();
        pointerBuffer++;

        if (pointerBuffer == lookAhead.size() && !isSpec()) {
            pointerBuffer = 0;
            lookAhead.clear();

        }
        fill(1);

        // System.out.println("lexer.getCurrentPosition() " + );
    }

    Token LT(int i) {
        sync(i);
        return lookAhead.get(pointerBuffer + i - 1);
    }

    boolean isKeyWord_LL1(String ss) {
        boolean cmp = false;
        if (LT(1) instanceof TokenName) {
            TokenName nameBuffer = (TokenName) LT(1);
            StringBuffer buffer = nameBuffer.buffer;
            buffer.trimToSize();
            cmp = buffer.toString().equals(ss);

        }
        return cmp;

    }

    boolean isKeyWord_LLk(String ss, int k) {
        boolean cmp = false;
        if (LT(k) instanceof TokenName) {
            TokenName nameBuffer = (TokenName) LT(k);
            StringBuffer buffer = nameBuffer.buffer;
            buffer.trimToSize();
            cmp = buffer.toString().equals(ss);

        }
        return cmp;

    }

    int LA(int x) {
        return LT(x).type;
    }

    boolean match(int type) throws Exception {

        if (LA(1) == type) {
            consume();
            return true;
        }
        ;
        throw new Exception("no MATCH  exception");

    }


    void mark() {
        this.markers.add(pointerBuffer);
    }

    void release() {
        int n = this.markers.get(this.markers.size() - 1);
        int newblacktrackpoint = this.markers.remove(n);
        seek(newblacktrackpoint);
    }

    void seek(int newblacktrackpoint) {
        pointerBuffer = newblacktrackpoint;

    }
    
    abstract void   doParser() throws Exception;
    
    public static class NoMatchException extends Exception {
        private static final long serialVersionUID = 1L;
        NoMatchException(String msn){
            super(msn);
        }
        
    }
}
class TokenizerParserSpeculative {

    TokenizeLexer lexer;
    List<Integer> markers;
    List<Token> lookAhead;
    int sizeBuffer;
    int pointerBuffer;
    List<Token> tokenAccepts;

    TokenizerParserSpeculative(TokenizeLexer lexer, int sizeBuffer) {
        this.sizeBuffer = sizeBuffer;
        this.lexer = lexer;
        this.lookAhead = new ArrayList<>();
        this.markers = new ArrayList<Integer>();
        this.tokenAccepts = new ArrayList<Token>();
        ;

        fill(1);

    }

    void sync(int i) {
        if (pointerBuffer + i - 1 > lookAhead.size() - 1) {
            int n = (pointerBuffer + i - 1) - (lookAhead.size() - 1);
            fill(n);
        }

    }

    void fill(int n) {
        for (int i = 1; i <= n; i++) {
            this.lookAhead.add(this.lexer.nextToken());
        }

    }

    boolean isSpec() {
        return markers.size() > 0;
    }

    void consume() {
        tokenAccepts.add(this.lookAhead.get(pointerBuffer));
        pointerBuffer++;

        if (pointerBuffer == lookAhead.size() && !isSpec()) {
            pointerBuffer = 0;
            lookAhead.clear();

        }
        fill(1);

        // System.out.println("lexer.getCurrentPosition() " + );
    }

    Token LT(int i) {
        sync(i);
        return lookAhead.get(pointerBuffer + i - 1);
    }

    boolean isKeyWord_LL1(String ss) {
        boolean cmp = false;
        if (LT(1) instanceof TokenName) {
            TokenName nameBuffer = (TokenName) LT(1);
            StringBuffer buffer = nameBuffer.buffer;
            buffer.trimToSize();
            cmp = buffer.toString().equals(ss);

        }
        return cmp;

    }

    boolean isKeyWord_LLk(String ss, int k) {
        boolean cmp = false;
        if (LT(k) instanceof TokenName) {
            TokenName nameBuffer = (TokenName) LT(k);
            StringBuffer buffer = nameBuffer.buffer;
            buffer.trimToSize();
            cmp = buffer.toString().equals(ss);

        }
        return cmp;

    }

    int LA(int x) {
        return LT(x).type;
    }

    boolean match(int type) throws Exception {

        if (LA(1) == type) {
            consume();
            return true;
        }
        ;
        throw new Exception("no MATCH  exception");

    }

    void mark() {
        this.markers.add(pointerBuffer);
    }

    void release() {
        int n = this.markers.get(this.markers.size() - 1);
        int newblacktrackpoint = this.markers.remove(n);
        seek(newblacktrackpoint);
    }

    void seek(int newblacktrackpoint) {
        pointerBuffer = newblacktrackpoint;

    }

    void list() throws Exception {

        match(TokenizerTokens.iLBrackt);
        elements();
        match(TokenizerTokens.iRBrackt);
    }

    void elements() throws Exception {

        if (LA(1) == TokenizerTokens.iName && LA(2) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iComma);
            elements();
        } else if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
            elements();
        }
        throw new Exception("NO MATCH");
    }

    void tagStart() throws Exception {
        if (LA(1) == TokenizerTokens.iLT && LA(2) == TokenizerTokens.iName && LA(3) == TokenizerTokens.iGT) {
            match(TokenizerTokens.iLT);
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iGT);

        } else {
            throw new Exception();
        }

    }

    void tagEnd() throws Exception {
        if (LA(1) == TokenizerTokens.iLT && LA(2) == TokenizerTokens.iForwardSlash && LA(3) == TokenizerTokens.iName
                && LA(4) == TokenizerTokens.iGT) {
            match(TokenizerTokens.iLT);
            match(TokenizerTokens.iForwardSlash);
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iGT);

        }
    }

    void elements_in() throws Exception {
        if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);

        } else if (LA(1) == TokenizerTokens.iLT) {
            listtag();
        }
    }

    void listtag() throws Exception {
        tagStart();
        elements_in();
        tagEnd();

    }

    void assign() throws Exception {
        if (LA(1) == TokenizerTokens.iName && LA(2) == TokenizerTokens.iEQUALS && LA(3) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iEQUALS);
            match(TokenizerTokens.iName);
        }

    }

    void listtagassign() throws Exception {
        if (LA(1) == TokenizerTokens.iLT && LA(2) == TokenizerTokens.iName) {
            match(TokenizerTokens.iLT);
            match(TokenizerTokens.iName);
            assigns();
        } else if (LA(1) == TokenizerTokens.iLT && LA(2) == TokenizerTokens.iName && LA(2) == TokenizerTokens.iGT) {
            match(TokenizerTokens.iLT);
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iGT);

        }
        elements_in();
        tagEnd();

    }
    // }
    // void tagStart() throws Exception{
    // if(LA(1)==TokenizerTokens.iLT && LA(2)==TokenizerTokens.iName &&
    // LA(3)==TokenizerTokens.iGT && LA(4)==TokenizerTokens.iLT
    // &&LA(5)==TokenizerTokens.iForwardSlash&& LA(6)==TokenizerTokens.iName &&
    // LA(7)==TokenizerTokens.iGT){
    // //<tag>
    // match(TokenizerTokens.iLT);
    // match(TokenizerTokens.iName );
    // match(TokenizerTokens.iGT);
    // // </tag>
    // tagEnd();

    // }else if(LA(1)==TokenizerTokens.iLT && LA(2)==TokenizerTokens.iName &&
    // LA(3)==TokenizerTokens.iGT){
    // //<tag>
    // match(TokenizerTokens.iLT);
    // match(TokenizerTokens.iName );
    // match(TokenizerTokens.iGT);
    // tagStart();

    // }
    // }

    // void tagEnd() throws Exception{
    // match(TokenizerTokens.iLT);
    // match(TokenizerTokens.iForwardSlash);
    // match(TokenizerTokens.iName );
    // match(TokenizerTokens.iGT);
    // }
    // void startTAG() throws Exception{
    // tagStart();
    // tagEnd();
    // }
    boolean spec_1_start_tag() {
        boolean b = true;
        mark();
        try {
            listtag();
        } catch (Exception e) {
            b = false;
        }
        release();
        return b;
    }

    boolean spec_1_assign_tag() {
        boolean b = true;
        mark();
        try {
            listtagassign();
        } catch (Exception e) {
            b = false;
        }
        release();
        return b;

    }

    void startTAG_speculative() throws Exception {
        if (spec_1_start_tag()) {
            listtag();
        } else if (spec_1_assign_tag()) {
            listtagassign();
        }

    }

    void assigns() throws Exception {
        while (LA(1) == TokenizerTokens.iName && LA(2) == TokenizerTokens.iEQUALS && LA(3) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iEQUALS);
            match(TokenizerTokens.iName);
        }

    }

    void tagp() throws Exception {
        listtagassign();
        assigns();
        tagEnd();
    }

    void parse() throws Exception {
        startTAG_speculative();
    }

    void varRule() throws Exception {
        if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
        }
    }

    void elementRule() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
        } else if (LA(1) == TokenizerTokens.LParenthesis) {
            ExprBrackRule();
        }
    }

    void operatorRule() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
        }
    }

    void Expr() throws Exception {
        elementRule();
        operatorRule();
        elementRule();

    }

    void ExprBrackRule() throws Exception {
        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);

        }
        Expr();
        if (LA(1) == TokenizerTokens.RParenthesis) {
            match(TokenizerTokens.RParenthesis);

        }

    }

    void parseOperationEntryPoint() {
        try {
            ExprBrackRule();
        } catch (Exception e) {
            System.err.println(e.toString());
        }

    }

    void listBracketVar() {

    }

    void elementVar() throws Exception {
        if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);

        } else if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
        } else if (LA(1) == TokenizerTokens.iLBrackt) {
            match(TokenizerTokens.iLBrackt);
            exprEnumVar();
        }

        else
            throw new Exception("");
    }

    void exprEnumVar() throws Exception {
        elementVar();

        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            exprEnumVar();
        }
    }

    void ExprVar() throws Exception {
        elementVar();
        if (LA(1) == TokenizerTokens.iLBrackt) {
            match(TokenizerTokens.iLBrackt);
            exprEnumVar();
        }
        if (LA(1) == TokenizerTokens.iRBrackt) {
            match(TokenizerTokens.iRBrackt);
        }

    }

    void ExprAssign() throws Exception {
        if (LA(1) == TokenizerTokens.iEQUALS) {
            match(TokenizerTokens.iEQUALS);
        } else
            throw new Exception("equals musyt be here");

    }

    void ExprAssignVar() throws Exception {
        ExprVar();
        ExprAssign();
        ExprVar();
    }

    void parseMainVarsExampleEntryPoint() throws Exception {
        ExprAssignVar();
    }

    /*
     * parse num
     */
    void numRule() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
            numRule();
        } else if (LA(1) == TokenizerTokens.iPoint) {
            match(TokenizerTokens.iPoint);
            numRule();

        } else if (LA(1) == TokenizerTokens.iComma) { // 10.1f
            match(TokenizerTokens.iComma);
        }

    }

    void parseMainNum() throws Exception {
        numRule();
    }

    class NodeAST {
        String name;
        NodeAST parent;

        NodeAST() {
            children = new ArrayList<>();
        }

        NodeAST(String name) {
            this.name = name;

            children = new ArrayList<>();
        }

        List<NodeAST> children;

    }

    NodeAST root;
    NodeAST current;

    void elementVarExpr() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
            current.children.add(new NodeAST("NUM"));
        } else if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            NodeAST nodeASTparent = new NodeAST("()");
            current.children.add(nodeASTparent);
            current = nodeASTparent;
            parenthesisExpr();

        }
        // else if(LA(1)==TokenizerTokens.iPLUS && LA(2)==TokenizerTokens.LParenthesis){
        // match(TokenizerTokens.iPLUS);
        // match(TokenizerTokens.LParenthesis);
        // NodeAST nodeAST0 = new NodeAST("PLUS");
        // NodeAST nodeAST1 = new NodeAST("()");
        // nodeAST0.children.add(nodeAST1);
        // current.children.add(nodeAST0);
        // current = nodeAST1;
        // parenthesisExpr();

        // }
        else if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
            NodeAST nodeAST = new NodeAST("PLUS");
            NodeAST tempASTNum;
            tempASTNum = current.children.remove(0);
            nodeAST.children.add(tempASTNum);
            current.children.add(nodeAST);
            current = nodeAST;

        } else if (LA(1) == TokenizerTokens.iLBrackt) {

            listExpr();
        }

    }

    void parenthesisExpr() throws Exception {
        // NodeAST newListRule = new NodeAST("()");
        // current.children.add(newListRule);
        // NodeAST _save = current;
        // current = newListRule;

        primmaryExpresion();
        if (LA(1) == TokenizerTokens.RParenthesis) {
            match(TokenizerTokens.RParenthesis);
        }
        // current = _save;
    }

    void listExprEnum() throws Exception {
        elementVarExpr();
        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            elementVarExpr();
        }
    }

    void listExpr() throws Exception {
        if (LA(1) == TokenizerTokens.LBrackt) {
            match(TokenizerTokens.LBrackt);

        }
        // NodeAST newListRule = new NodeAST("LIST");
        // current.children.add(newListRule);
        // NodeAST _save = current;
        // current = newListRule;

        listExprEnum();
        if (LA(1) == TokenizerTokens.iRBrackt) {
            match(TokenizerTokens.iRBrackt);
        }

        // current = _save;

    }

    void operatorExpr() throws Exception {
        // NodeAST newOpRule = new NodeAST("+");
        // NodeAST tokenNode = current.children.get(0);
        // newOpRule.children.add(tokenNode);

        elementVarExpr();

    }

    void primmaryExpresion() throws Exception {
        NodeAST _save = current;
        elementVarExpr();
        operatorExpr();
        ;
        elementVarExpr();
        current = _save;
    }

    void ExprMult() throws Exception {
        NodeAST newRule = new NodeAST("root");
        if (root == null) {
            root = newRule;
            current = newRule;
        } else {
            root.children.add(newRule);
            current = newRule;
        }
        primmaryExpresion();
    }

    void expresMainTest8() throws Exception {
        ExprMult();

    }

    class Scope {
        Scope scopeParent;
        List<Scope> childrenParent;
        String name;
        int level = 0;
        NodeASTTe nodeRootAST;

        Scope(String name) {
            this.name = name;
            this.childrenParent = new ArrayList<>();
            this.scopeParent = null;
            this.level = 0;
            // this.scopeParent.childrenParent.add(this);

        }

        Scope(Scope scopeParent, String name) {
            this.name = name;
            this.childrenParent = new ArrayList<>();
            this.scopeParent = scopeParent;
            this.scopeParent.childrenParent.add(this);
            this.level = scopeParent.level + 1;

        }

        /**
         * @return the scopeParent
         */
        public Scope getScopeParent() {
            return scopeParent;
        }
    }

    class MethodScope extends Scope {
        List<Object> paramsMethods;
        String methodName;

        MethodScope(String name) {

            super(name);
            paramsMethods = new LinkedList<>();
        }

        MethodScope(Scope scopeParent, String name) {
            super(scopeParent, name);
            paramsMethods = new LinkedList<>();
        }

        void addParamMethodSymbol(Object param) {
            paramsMethods.add(param);

        }

    }

    Scope currentScope;

    void VarExpresion9() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
        } else if (LA(1) == TokenizerTokens.LParenthesis) {
            parenthesisExpr9();

        }
    }

    void SumExpr9() throws Exception {
        VarExpresion9();
        if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
        }
        VarExpresion9();

    }

    void parenthesisExpr9() throws Exception {
        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            // currentScope = new Scope(currentScope, "root");
            // parenthesisExpr9();
        }
        SumExpr9();

        if (LA(1) == TokenizerTokens.RParenthesis) {
            match(TokenizerTokens.RParenthesis);
            // currentScope = currentScope.getScopeParent();
        }

    }
    // ()+() hay que expecular...no es posible de otro modo

    // void spec_parenthesis(){
    // if(parenthesisExpr9()){}

    // }
    // void expresMainTest9() throws Exception {
    // currentScope = new Scope("global");
    // parenthesisExpr9();
    // }

    // +(
    void parenthesisExpr9_block() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS && LA(2) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.iPLUS);
            match(TokenizerTokens.LParenthesis);

            // currentScope = new Scope(currentScope, "root");
            parenthesisExpr9();

        }

    }
    // +a

    void parenthesisExpr9_block_2() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS && LA(2) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iPLUS);
            match(TokenizerTokens.iNumber);

            // currentScope = new Scope(currentScope, "root");
            parenthesisExpr9();

        }
    }

    void exprVarSpec() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
        }
    }

    // exprsum -> id + id
    void exprsum() throws Exception {
        exprVarSpec();
        if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
        }

        exprVarSpec();

    }

    // ( exprsum )
    void exprParenthesisSpec() throws Exception {

        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            // exprParenthesisSpec();
        }
        currentScopespec = new Scope(currentScopespec, "localParente");
        exprsum();
        if (LA(1) == TokenizerTokens.RParenthesis) {
            match(TokenizerTokens.RParenthesis);
        }
        currentScopespec = currentScopespec.getScopeParent();
    }

    // +(
    void expr_plus_par() throws Exception {

        if (LA(1) == TokenizerTokens.iPLUS && LA(2) == TokenizerTokens.LParenthesis) {

            if (!isSpec()) {
                match(TokenizerTokens.iPLUS);
                exprParenthesisSpec();

            }

        } else {
            throw new Exception();
        }
    }

    // +num
    boolean spec_1_start_tag_operator() {
        boolean b = true;
        mark();
        try {
            expr_plus_par();
        } catch (Exception e) {
            b = false;
        }
        release();
        return b;
    }

    void expr_plus_num() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS && LA(2) == TokenizerTokens.iNumber) {
            // match(TokenizerTokens.iPLUS);
            // match(TokenizerTokens.iNumber);
            if (!isSpec()) {
                startTAG_speculative_sum();
            }

        } else {
            throw new Exception();
        }
    }

    boolean spec_1_start_tag_operator_num() {
        boolean b = true;
        mark();
        try {
            expr_plus_num();
        } catch (Exception e) {
            b = false;
        }
        release();
        return b;
    }

    Scope currentScopespec;

    // ^->((

    void startTAG_speculative_sum() throws Exception {
        currentScopespec = new Scope("root");
        exprVarSpec();

        // ((
        if (LA(1) == TokenizerTokens.LParenthesis) {
            exprParenthesisSpec();

            // +num
        } else if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);

        }

        if (spec_1_start_tag_operator()) {
            expr_plus_par();
        }

        exprVarSpec();
    }

    void VarN() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);

        } else if (LA(1) == TokenizerTokens.LParenthesis) {

            match(TokenizerTokens.LParenthesis);
            currentScopespec = new Scope(currentScopespec, "VarN");
            S();
            currentScopespec = currentScopespec.getScopeParent();
            match(TokenizerTokens.RParenthesis);
        }

    }

    void B() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
            VarN();
        }

    }

    void Sp() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
            B();
        }

    }

    void S() throws Exception {
        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            currentScopespec = new Scope(currentScopespec, "S");
            S();

            match(TokenizerTokens.RParenthesis);
            currentScopespec = currentScopespec.getScopeParent();
        }
        Sp();

    }

    void StartS() throws Exception {
        currentScopespec = new Scope("StartS");
        S();
    }

    void Num() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
        }
    }

    void C() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
        }
        Ep();

    }

    void Ep() throws Exception {
        Num();
        if (LA(1) == TokenizerTokens.iPLUS) {
            C();
        } else if (LA(1) == TokenizerTokens.iSeparator) {
            // match(TokenizerTokens.iSeparator);
            return;

        }

    }

    void E() throws Exception {
        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            // currentScopespec = new Scope(currentScopespec, "S");
            E();
            match(TokenizerTokens.RParenthesis);
            // currentScopespec = currentScopespec.getScopeParent();
        }
        Ep();
    }

    void Bp() throws Exception {
        if (LA(1) == TokenizerTokens.iEQUALS) {
            match(TokenizerTokens.iEQUALS);
            E();
        }
    }

    void iD() throws Exception {
        if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
        }

    }

    void A() throws Exception {
        iD();
        Bp();

    }

    void R() throws Exception {
        // currentScopespec = new Scope( "R");
        A();
        while (LA(1) == TokenizerTokens.iSeparator) {
            match(TokenizerTokens.iSeparator);
            A();
            // return;
        }

    }

    void StatementStart() throws Exception {
        R();

    }

    void F_B_3s() throws Exception {

    }

    // F_B2
    void F_B_2s() throws Exception {
        if (LA(1) == TokenizerTokens.iLOpeningBrace) {
            match(TokenizerTokens.iLOpeningBrace);
            F_B_2s();
            match(TokenizerTokens.iRClosingBrace);

        }
        ;
        R();
    }

    // )F_B2

    void F_B_1s() throws Exception {
        if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
        }
    }

    void P() throws Exception {
        F_B_1s();
        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            F_B_1s();
        }

        F_B_2s();
    }
    // (B

    void F_B() throws Exception {
        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            P();
            match(TokenizerTokens.RParenthesis);
        }
        F_B_2s();
    }

    void FName() throws Exception {
        if (LA(1) == TokenizerTokens.iName) {
            match(TokenizerTokens.iName);
            F_B();
        }
    }

    void F() throws Exception {
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function")) {
            match(TokenizerTokens.iName);
            FName();
        }

    }

    void funStart() throws Exception {
        currentScopespec = new Scope("global");
        currentScopespec = new Scope(currentScopespec, "funcscope");
        F();
        currentScopespec = currentScopespec.getScopeParent();

        while (LA(1) == TokenizerTokens.iSeparator) {
            match(TokenizerTokens.iSeparator);
            currentScopespec = new Scope(currentScopespec, "funcscope");

            F();
            currentScopespec = currentScopespec.getScopeParent();
            // return;

        }

    }

    interface NodeASTTeI {

        public static final String GLOBAL_ROOT = "GLOBAL_ROOT";
        public static final String ROOT = "ROOT";
        public static final String PROGRAM_ROOT = "PROGRAM_ROOT";
        public static final String STATEMENT_ROOT = "STATEMENT_ROOT";
        public static final String STATEMENTS = "STATEMENTS";
        public static final String STATEMENT = "STATEMENT";
        public static final String VARIALE_DECLARATION = "VARIABLE_DECLARATION";

        public static final String BLOCK = "BLOCK";
        public static final String ASSIGN = "ASSIGN";
        public static final String ELES = "ELES";
        public static final String ELEMENT = "ELEMENT";
        public static final String SUM = "SUM";
        public static final String TERM = "TERM";
        public static final String BINARY_OPERATION = "BINARY_OPERATION";
        public static final String BINARY_ARITMETIC_OPERATION = "BINARY_ARITMETIC_OPERATION";

        // public static final int INT_TYPE = 1;
        // public static final int FLOAT_TYPE = 2;
        // public static final int STRING_TYPE = 3;
        // public static final int VOID_TYPE = 4;
        void visit(ASTNodeV visit);
    }

static    class NodeASTTe implements NodeASTTeI {
        Token token;
        List<NodeASTTe> children;
        int type;
        String typeCheckS;
        String name;
        NodeASTTe parent;
        Object content;
        int startPositionIdx;
        int endPositionIdx;
        int typeCheck;
        TypeSystems.Scope scope;

        int registerNum;
        NodeASTTe(){
            this.children = new ArrayList<>();

        }
        NodeASTTe(String name, int type) {
            
            this.children = new ArrayList<>();
            this.name = name;
            this.type = type;
        }

        NodeASTTe(String name, int type, Object content) {
            this.children = new ArrayList<>();
            this.name = name;
            this.type = type;
            this.content = content;
        }

        NodeASTTe(NodeASTTe current, String name, int type) {
            this.children = new ArrayList<>();
            this.name = name;
            this.type = type;
            this.parent = current;
        }

        public NodeASTTe getParent() {
            return parent;
        }

        @Override
        public void visit(ASTNodeV visit) {
            visit.dispatchVisit(this);
        }

    }

    NodeASTTe currentASTte;
    Scope currentScopeTree;

    void TT() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
            currentASTte.children.add(new NodeASTTe("INT", 0));
        }

    }

    void EE() throws Exception {

        if (LA(1) == TokenizerTokens.iNumber && LA(2) == TokenizerTokens.iPLUS) {

            TT();

            match(TokenizerTokens.iPLUS);
            currentASTte.children.add(new NodeASTTe("+", 0));

            TT();
            System.out.println("rebalenco");
            NodeASTTe nc = currentASTte.children.get(0);
            NodeASTTe np = currentASTte.children.get(1);
            NodeASTTe nnext = currentASTte.children.get(2);
            np.children.add(nc);
            np.children.add(nnext);

            currentASTte = np;

        }
        TT();

    }

    void StartEE() throws Exception {
        currentASTte = new NodeASTTe("root", 0);
        currentASTte = new NodeASTTe(NodeASTTeI.ROOT, 0);
        EE();

    }

    // String expreTestAST= "1+(1+1)";

    void aa() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);

            currentASTte.children.add(new NodeASTTe("INT", LT(1).c));
        } else if (LA(1) == TokenizerTokens.iName) {
            currentASTte.children.add(new NodeASTTe("NAME", LT(1).c));
            match(TokenizerTokens.iName);

        }

    }

    void CCC() throws Exception {
        aa();
    }

    void BBB() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
            NodeASTTe newRoot;
            NodeASTTe saveRoot;
            saveRoot = currentASTte;

            NodeASTTe nodeNum = currentASTte.children.remove(currentASTte.children.size() - 1);
            newRoot = new NodeASTTe("+", 0);
            newRoot.children.add(nodeNum);
            saveRoot.children.add(newRoot);
            currentASTte = newRoot;
            SSS();
            // currentASTte.children.add(saveRoot);
            currentASTte = saveRoot;
        } else if (LA(1) == TokenizerTokens.iEQUALS) {
            match(TokenizerTokens.iEQUALS);
            NodeASTTe newRoot;
            NodeASTTe saveRoot;
            saveRoot = currentASTte;
            NodeASTTe nodeNum = currentASTte.children.remove(currentASTte.children.size() - 1);
            newRoot = new NodeASTTe("=", 0);
            newRoot.children.add(nodeNum);
            saveRoot.children.add(newRoot);
            currentASTte = newRoot;
            SSS();
            // currentASTte.children.add(saveRoot);
            currentASTte = saveRoot;
        }

    }

    void SSS() throws Exception {
        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            SSS();
            match(TokenizerTokens.RParenthesis);
        }
        aa();
        BBB();

    }

    void StartSSS() throws Exception {
        currentASTte = new NodeASTTe("root", 0);
        SSS();

    }

    // (1+1)+(1+1)
    void aaaa() throws Exception {
        if (LA(1) == TokenizerTokens.iNumber) {
            match(TokenizerTokens.iNumber);
        }
        // AAAA();

    }

    void BBBB() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS) {
            match(TokenizerTokens.iPLUS);
        }
        aaaa();

    }

    void AAAAp() throws Exception {

        aaaa();
        BBBB();
    }

    void AAAA() throws Exception {

    }

    void SSSSp() throws Exception {
        if (LA(1) == TokenizerTokens.iPLUS && LA(2) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.iPLUS);

            SSSS();

        }
        AAAAp();

    }

    void SSSS() throws Exception {
        if (LA(1) == TokenizerTokens.LParenthesis) {
            match(TokenizerTokens.LParenthesis);
            SSSS();
            match(TokenizerTokens.RParenthesis);
        }
        SSSSp();
    }

    void StartSSSS() throws Exception {
        SSSS();
    }












    void Ele() throws Exception {

        if (LA(1) == TokenizerTokens.iNumber) {
            NodeASTTe savenodeNumber = createAndAddChildren(NodeASTTeI.ELEMENT);

            // getSymTable().getType("number")
            savenodeNumber.typeCheckS = "number";
            // ACTION->{}
            Token tok = LT(1);
            tok.print();
            // add a new form for revolve this type.
            // must be chosen this type as float, int blabal
            Symbol symbol = scopeCurrent.resolve("INT");
            savenodeNumber.scope = scopeCurrent;
            savenodeNumber.type = symbol.type.getTypeName();
            System.out.println("REF:" + symbol.symbolName);
            match(TokenizerTokens.iNumber);
            recoverAddChildren(savenodeNumber);

        } else if (LA(1) == TokenizerTokens.iName) {

            NodeASTTe savenodeName = createAndAddChildren(NodeASTTeI.ELEMENT);
            TokenName tok = (TokenName) LT(1);
            tok.print();
            String name = tok.buffer.toString();
            savenodeName.typeCheckS = "variable";
            // ACTION->{}
            Symbol symbol = scopeCurrent.resolve(name);
            if (symbol == null) {
                System.err.println("REFERENCE VARIABLE ERROR");
            }

            // System.out.println("REF:" + symbol.symbolName);

            match(TokenizerTokens.iName);
            recoverAddChildren(savenodeName);

        }else if (LA(1) == TokenizerTokens.LParenthesis) {

            L();
        }
    }

    void Eles() throws Exception {

        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.ELES);
        Ele();
        // we need to add a swhitch that chose the right operation
        if (LA(1) == TokenizerTokens.iPLUS) {
            savenode.name = "sum";
            match(TokenizerTokens.iPLUS);
            Ele();
        }
        recoverNode(savenode);

    }

    void L() throws Exception {
        match(TokenizerTokens.LParenthesis);
        Eles();
        match(TokenizerTokens.RParenthesis);

    }

    void AssignElems() throws Exception {
        L();

        match(TokenizerTokens.iEQUALS);
        L();

    }

    // func(a, b)
    // parse the parameters in the parameter space of funcion.
    // recover the method scope and uodate params fields of current method scope
    void elementParameter() throws Exception {

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int")) {
            TokenName tkn = (TokenName) LT(1);
            tkn.buffer.trimToSize();
            System.out.println(tkn.buffer.toString());
            match(TokenizerTokens.iName);
            TokenName tkn2 = (TokenName) LT(1);
            tkn2.buffer.trimToSize();
            System.out.println(tkn2.buffer.toString());
            String nameVar = tkn2.buffer.toString();
            TypeSystems.VariableSymbol varSysm = new TypeSystems.VariableSymbol(nameVar);
            scopeCurrent.define(varSysm);

            match(TokenizerTokens.iName);

        }

    }

    void elementParameterEnumeration() throws Exception {
        elementParameter();

        while (LA(1) == TokenizerTokens.iComma) {
            match(TokenizerTokens.iComma);
            if (LA(1) == TokenizerTokens.RParenthesis) {
                return;
            }
            elementParameter();
        }
    }

    // parse args from function
    // ( int i , int b, int c)
    void LParams() throws Exception {
        match(TokenizerTokens.LParenthesis);
        elementParameterEnumeration();
        match(TokenizerTokens.RParenthesis);
    }

    // i = 1; || i = 1 + 2;
    void Assign() throws Exception {

        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.ASSIGN);
        Eles();
        match(TokenizerTokens.iEQUALS);
        AssignOrDeclaration();
        // Eles();
        recoverNode(savenode);

    }
    // parse thigns like 1&1 ,(1+1)&(1+1), 1~1, 2mod4
    void BinaryOperation() throws Exception {

        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.BINARY_OPERATION);
        Ele();
        if( LA(1) == TokenizerTokens.iEQUALS && LA(2) == TokenizerTokens.iEQUALS){
            match(TokenizerTokens.iEQUALS);
            match(TokenizerTokens.iEQUALS);
        
        }else if(LA(1) == TokenizerTokens.iExclamation && LA(2) == TokenizerTokens.iEQUALS){
            match(TokenizerTokens.iExclamation);
            match(TokenizerTokens.iEQUALS);
            
        }else if(LA(1) == TokenizerTokens.iAmpersand && LA(2) == TokenizerTokens.iAmpersand){
            match(TokenizerTokens.iAmpersand);
            match(TokenizerTokens.iAmpersand);
            
        }else if(LA(1) == TokenizerTokens.iName && isKeyWord_LL1("MOD")){
            match(TokenizerTokens.iName);
        }else if(LA(1) == TokenizerTokens.iAmpersand){
            match(TokenizerTokens.iAmpersand);
        }else if(LA(1) == TokenizerTokens.iPercentil){
            match(TokenizerTokens.iPercentil);
        }else{
            throw new Exception("Binary operation doesnt identify");
        }
        
        Ele();
        
        recoverNode(savenode);


    }
    void BinaryAritmeticOperation() throws Exception{
        // NodeASTTe savenode = createAnSaveNode(NodeASTTeI.BINARY_ARITMETIC_OPERATION);
        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.BINARY_ARITMETIC_OPERATION);
        Ele();
        if( LA(1) == TokenizerTokens.iPLUS){
            match(TokenizerTokens.iPLUS);
        }else if(LA(1) == TokenizerTokens.iMINUS){
            match(TokenizerTokens.iMINUS);

        }else if(LA(1) == TokenizerTokens.iMULT){
            match(TokenizerTokens.iMULT);

        }
        Ele();
        
         recoverNode(savenode);
        
    }

    // type i; ex int a;float b; in general : INAME INAME;
    void variableDeclaration() throws Exception {

        NodeASTTe newNode = createAndAddChildren(NodeASTTeI.VARIALE_DECLARATION);

        // dont use the bottom up aproximation.
        // we reolve the var type in process.
        if ((LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int"))) {
            TokenName tknName = (TokenName) LT(1);
            tknName.buffer.trimToSize();
            System.out.println(tknName.buffer.toString());
            match(TokenizerTokens.iName);
            TokenName tknName1 = (TokenName) LT(1);
            tknName1.buffer.trimToSize();
            System.out.println(tknName1.buffer.toString());
            String nameVar = tknName1.buffer.toString();

            TypeSystems.VariableSymbol varSysm = new TypeSystems.VariableSymbol(nameVar);
            newNode.scope = scopeCurrent;
            newNode.typeCheck = TypeSystems.SymbolTable.INT_TYPE;
            newNode.typeCheckS = "INT_DEBUG";
            scopeCurrent.define(varSysm);
            System.out.println("DEF VAR:" + varSysm.symbolName);
            match(TokenizerTokens.iName);

        } else if ((LA(1) == TokenizerTokens.iName && isKeyWord_LL1("float"))) {

            TokenName tknName = (TokenName) LT(1);
            tknName.buffer.trimToSize();
            System.out.println(tknName.buffer.toString());
            match(TokenizerTokens.iName);
            TokenName tknName1 = (TokenName) LT(1);
            tknName1.buffer.trimToSize();
            System.out.println(tknName1.buffer.toString());
            String nameVar = tknName1.buffer.toString();

            // add to scope new variable symbol. with type build int .

            TypeSystems.VariableSymbol varSysm = new TypeSystems.VariableSymbol(nameVar);
            varSysm.type = symbolTable.getTypeBuild(TypeSystems.SymbolTable.FLOAT_TYPE);
            ;

            // get the current node and add info about the semantic context...that is type
            // and scope.
            // after this information help us for resolve the type cast and other things..
            newNode.scope = scopeCurrent;
            newNode.typeCheck = TypeSystems.SymbolTable.FLOAT_TYPE;
            newNode.typeCheckS = "FLOAT_DEBUG";
            scopeCurrent.define(varSysm);

            System.out.println("DEF VAR:" + varSysm.symbolName + " " + varSysm.type);
            match(TokenizerTokens.iName);

        } else {
            throw new Exception();
        }

        recoverAddChildren(newNode);

    }

    void AssignOrDeclaration() throws Exception {
        // createAnSaveNode("AssignOrDeclaration");
        if ((LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int"))
                || (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("float"))) {
            variableDeclaration();
        }
        else if(
            (LA(2) == TokenizerTokens.iName && isKeyWord_LLk("MOD",2))
            || (LA(2) == TokenizerTokens.iExclamation && LA(3) == TokenizerTokens.iEQUALS ) 
            || LA(2) == TokenizerTokens.iAmpersand 
            || LA(2) == TokenizerTokens.iPercentil  
            ||  (LA(2) == TokenizerTokens.iEQUALS && LA(3) == TokenizerTokens.iEQUALS
            || ( LA(2) == TokenizerTokens.iAmpersand && LA(3) == TokenizerTokens.iAmpersand )
            )){
            BinaryOperation();
        } 
        else if(LA(2) == TokenizerTokens.iPLUS ||
        LA(2) == TokenizerTokens.iMINUS  || 
        LA(2) == TokenizerTokens.iMULT   
        ){
            BinaryAritmeticOperation();
        }
        else if (LA(1) == TokenizerTokens.iName && LA(2) == TokenizerTokens.iEQUALS) {
            Assign();
        }
        else if(LA(1) == TokenizerTokens.iName || LA(1) == TokenizerTokens.iNumber ){
            Ele();
        }
        
        // recoverNode();

    }

    NodeASTTe createAnSaveNode(String name) {
        NodeASTTe newnode = new NodeASTTe(name, 0);
        newnode.startPositionIdx = this.lexer.getCurrentPosition();
        newnode.parent = currentASTte;

        NodeASTTe  nodeTemp = currentASTte;
        currentASTte = newnode;
        return nodeTemp;
    }

    void recoverNode(NodeASTTe saveNode) {
        saveNode.children.add(currentASTte);
        currentASTte = saveNode;
        currentASTte.endPositionIdx = this.lexer.getCurrentPosition();
    }

    NodeASTTe createAndAddChildren(String name) {
        NodeASTTe newnode = new NodeASTTe(name, 0);
        newnode.startPositionIdx = this.lexer.getCurrentPosition();
        currentASTte.children.add(newnode);
        
        return currentASTte;
    }

    void recoverAddChildren(NodeASTTe newnode) {
        newnode.endPositionIdx = this.lexer.getCurrentPosition();

    }

    void statements() throws Exception {
        // Assign();
        
        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.STATEMENTS);
        AssignOrDeclaration();
        recoverNode(savenode);
        // currentASTte = currentASTte.parent;
        // recover the root...and reset the action. it needs for a new statements which will be a children of root
        
        while (LA(1) == TokenizerTokens.iSeparator && LA(2) != TokenizerTokens.EOF) {
            match(TokenizerTokens.iSeparator);
            if (LA(1) == TokenizerTokens.iRClosingBrace || (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("struct"))
                    || (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function"))) {
                return;
            }
            

            NodeASTTe savenode0 = createAnSaveNode(NodeASTTeI.STATEMENTS);
            AssignOrDeclaration();
            recoverNode(savenode0);
             
            
        }
    }

    void Block() throws Exception {

        match(TokenizerTokens.iLOpeningBrace);

        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.BLOCK);

        scopeCurrent = new TypeSystems.LocalScope(scopeCurrent);

        statementRoot();
        scopeCurrent = scopeCurrent.getEnclosingScope();

        recoverNode(savenode);

        match(TokenizerTokens.iRClosingBrace);

    }

    void FunctionDecl() throws Exception {

        // currentScopeTree = new MethodScope(currentScopeTree, "function");
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function")) {
            match(TokenizerTokens.iName);

            // extract the funcion name.only could be a name.
            TokenName tknName = (TokenName) LT(1);
            tknName.buffer.trimToSize();
            String nameMethod = tknName.buffer.toString();
            tknName.print();

            MethodSymbol methodSymbol = new MethodSymbol(nameMethod, null, scopeCurrent);
            scopeCurrent.define(methodSymbol);
            scopeCurrent = methodSymbol;

            // ((MethodScope) currentScopeTree).methodName = tknName.buffer.toString();
            match(TokenizerTokens.iName);

            LParams();
        }

        Block();

    }

    void FunctionDeclEnum() throws Exception {

        FunctionDecl();
        while (LA(1) != TokenizerTokens.EOF) {
            FunctionDecl();
        }

    }

    void IF_Statement() throws Exception {

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("if")) {
            match(TokenizerTokens.iName);
            match(TokenizerTokens.LParenthesis);
            statements();
            // elementParameterEnumeration();
            match(TokenizerTokens.RParenthesis);

        }

    }

    void WHILE_Statement() throws Exception {

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("while")) {
            match(TokenizerTokens.iName);
            match(TokenizerTokens.LParenthesis);
            // conditionsScope 
            statements();
            // elementParameterEnumeration();
            match(TokenizerTokens.RParenthesis);

        }

    }
    void ListOperations() throws Exception{
        match(TokenizerTokens.LParenthesis);
        statements();
        match(TokenizerTokens.RParenthesis);
    }


    void statementRoot() throws Exception {

        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.STATEMENT_ROOT);

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("struct")) {


            match(TokenizerTokens.iName);

            TokenName tknName = (TokenName) LT(1);

            match(TokenizerTokens.iName);
            // enter Struct

            tknName.buffer.trimToSize();
            String nameStruct = tknName.buffer.toString();

            TypeSystems.StructSymbol structSymbol = new TypeSystems.StructSymbol(nameStruct, null, scopeCurrent);
            scopeCurrent.define(structSymbol);
            scopeCurrent = structSymbol;

            Block();
            scopeCurrent = structSymbol.getEnclosingScope();
            // exit Struct
        } else if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function")) {
            FunctionDecl();
        } else if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("if")) {
            IF_Statement();
        } else if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("while")) {
            WHILE_Statement();
        } else if (LA(1) == TokenizerTokens.iLOpeningBrace) {
            Block();
        // } else if (LA(1) == TokenizerTokens.LParenthesis) {
        //     ListOperations();
        } else {
            statements();
        }
        recoverNode(savenode);

    }

    NodeASTTe savenodeTemp;

    void programRoot() throws Exception {

        NodeASTTe savenode = createAnSaveNode(NodeASTTeI.PROGRAM_ROOT);
        statementRoot();
        recoverNode(savenode);

        while (LA(2) != TokenizerTokens.EOF) {

            statementRoot();
        }

    }

    NodeASTTe createnNewBranch(NodeASTTe statements) {
        NodeASTTe statement = new NodeASTTe("statement", 0);
        statements.children.add(statement);

        NodeASTTe sumNode = new NodeASTTe("sum", 0);
        statement.children.add(sumNode);
        NodeASTTe term0Node = new NodeASTTe("term", 0);
        sumNode.children.add(term0Node);
        NodeASTTe term1Node = new NodeASTTe("term", 0);
        sumNode.children.add(term1Node);
        return sumNode;

    }

    NodeASTTe testTreeBuild() {

        NodeASTTe newnode = new NodeASTTe("global_root", 0);
        NodeASTTe statements = new NodeASTTe("statements", 0);
        newnode.children.add(statements);
        createnNewBranch(statements);
        createnNewBranch(statements);
        return newnode;
    }

    void traverse(NodeASTTe node) {

        if (node.name == NodeASTTeI.GLOBAL_ROOT) {
            stacknode.push(node);
            traverse(node.children.get(0));
            stacknode.pop();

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

    }

    void traverseDisptach(NodeASTTe node) {

        if (node.name == NodeASTTeI.GLOBAL_ROOT) {
            stacknode.push(node);
            traverseDisptach(node.children.get(0));
            stacknode.pop();

        } else if (node.name == NodeASTTeI.STATEMENTS) {
            stacknode.push(node);
            traverseDisptach(node.children.get(0));

            NodeASTTe c0 = stacknode.pop();
            node.typeCheck = c0.typeCheck;
        } else if (node.name == NodeASTTeI.STATEMENT) {
            stacknode.push(node);
            traverseDisptach(node.children.get(0));
            NodeASTTe c0 = stacknode.pop();
            node.typeCheck = c0.typeCheck;

        } else if (node.name == NodeASTTeI.SUM) {
            stacknode.push(node);
            traverseDisptach(node.children.get(0));
            traverseDisptach(node.children.get(1));
            NodeASTTe c0 = stacknode.pop();
            NodeASTTe c1 = stacknode.pop();
            // caompute the type;
            if (c0.typeCheck == 1 && c1.typeCheck == 1) {
                node.typeCheck = 1;
            }

        } else if (node.name == NodeASTTeI.TERM) {
            stacknode.push(node);
            node.typeCheck = 1;
            node.typeCheck = 1;
        }
    }

    Deque<NodeASTTe> stacknode;

    void travereseInit(NodeASTTe node) {
        stacknode = new ArrayDeque<NodeASTTe>();
        traverse(node);

    }

    void testTree(NodeASTTe currentASTte, SymbolTable st) {
        NodeASTTe node0 = testTreeBuild();
        travereseInit(currentASTte);

    }

    cmf.pdf.TypeSystems.Scope scopeCurrent;
    cmf.pdf.TypeSystems.SymbolTable symbolTable;

    void StartSLLL(SymbolTable st) throws Exception {

        symbolTable = st;
        scopeCurrent = st.global;

        NodeASTTe newnode = new NodeASTTe(NodeASTTeI.GLOBAL_ROOT, 0);
        currentASTte = newnode;
        programRoot();
        System.out.println("--");
       

        TypeSystems.TypeSystemsCheck ckecTypeSys = new TypeSystems.TypeSystemsCheck(st);
        ckecTypeSys.testTree(currentASTte);
        
        return;
        

    }

    abstract class ASTNodeV {
        abstract void dispatchVisit(NodeASTTeI node);
    }

}

public class TinyParser {
    TinyParser() {
    }
    static  void  TEST_CALC() throws Exception {
        List<String> listKeywords = new ArrayList<String>();
        
        listKeywords.add("==");
        String StartSSSSTestAST20= "{{1,1,1},{1,1,1},{1,1,1}}"; //matrix
        String StartSSSSTestAST= "((1+a)+x)"; //ook
        String StartSSSSTestAST18= "(x+1)+x"; //ok
        String StartSSSSTestAST17= "log([1,1])"; //ook
        String StartSSSSTestAST15= "fft([1,1])"; //ook
        String StartSSSSTestAST14= "[1,1,1]+[1,1,1]"; //  ok,
        String StartSSSSTestAST13= "cos((1,1))"; // nook
        String StartSSSSTestAST12= "cos([1,1])"; //ook
        String StartSSSSTestAST11= "1+(1+1)"; //  ok
        String StartSSSSTestAST10= "(cos(1+cos(1)))"; // nook
        String StartSSSSTestAST9= "(cos(1+1))"; // ok
        String StartSSSSTestAST8= "(cos(cos(1+1)+1))"; // nook
        String StartSSSSTestAST7= "(1+(1+2))"; // ok
        String StartSSSSTestAST6= "((1+1)+(1+2))"; // ok
        String StartSSSSTestAST5= "(1.23+2.345)"; // ok
        String StartSSSSTestAST4= "(1^(1+1))"; // ok
        String StartSSSSTestAST3= "((1+1)+(1+1))"; // no ok
        String StartSSSSTestAST2= "(2+(1+(1+1)))"; // ok
        String StartSSSSTestAST1= "((1+1)+1)"; // nok
        


        TokenizeLexer tokenizerlexer = new TokenizeLexer(StartSSSSTestAST, listKeywords);
        CalculatorParser   calculatorParser  = new CalculatorParser(tokenizerlexer, StartSSSSTestAST.length(), listKeywords);
         calculatorParser.doParser();

    }
    static  void  getTokenizeLexer4() throws Exception {
        String StartSSSSTestAST= "<circle attr=[1,2 2,3 4,4 2,2]></circle> "; // ok62
        String StartSSSSTestAST5= "<circle attr=[val, valuedos, valuetres] attr=[value]><color ></color></circle> "; // ok62
        String StartSSSSTestAST4= "<circle attr=[val, valuedos, valuetres] attr=[value] ></circle> "; // ok62
        String StartSSSSTestAST3= "<circle></circle> <color ></color>"; // ok62
        String StartSSSSTestAST2= "<circle arr=[1,2,3] arr=[1,2,3]> <color uno=sadd dos=tres></color></circle>"; // ok62
        String StartSSSSTestAST1= "<circle><color uno=[sadd] dos=[tres]></color> </circle>"; // ok62
        List<String> listKeywords = new ArrayList<String>();
        listKeywords.add("==");
        TokenizeLexer tokenizerlexer = new TokenizeLexer(StartSSSSTestAST, listKeywords);
        SvgParser parsesvg  = new SvgParser(tokenizerlexer, StartSSSSTestAST.length());
        parsesvg.doParser();
    }
    static  TokenizerParserSpeculative getTokenizeLexer3() throws Exception {
        // String expreTestAST= "1+2+3";
        // String StartSSSSTestAST= "a=((1+1)+(1+1));a=((1+1)+(1+1));"; ok
        // String StartSSSSTestAST= "a=1+1;b=2;";
        // String StartSSSSTestAST= "a=1+1a=1+1;a=1+1;";
        // String StartSSSSTestAST=
        // "function unoecl(){int a; int b; c=1;}"+
        // "function ddosecl(){int a; int b;}"

        // ;

        // TypeCheck.TyepCheckMain();
        // TypeSystems.TEST();

        // mañana tengo que hacer el arbol y calcular la operaciones del AST resolver el typo


        String StartSSSSTestAST= "int a; a=1;"; // ok
        String StartSSSSTestAST24= "int a;a=1+1;"; // ok
        String StartSSSSTestAST23= "a=1+1;"; // ok
        String StartSSSSTestAST22= "1-1;1+1;1&&1; int a;"; // ok
        String StartSSSSTestAST21= "1&&1;"; // ok
        String StartSSSSTestAST20 = "1!=1;"; // ok
        String StartSSSSTestAST19 = "  1MOD2; int a;"; // ok
        String StartSSSSTestAST18 = "1%1;"; // ok
        String StartSSSSTestAST17 = "1==1;"; //ok
        String StartSSSSTestAST15 = "do{}while(1);"; // todo


        String StartSSSSTestAST14 = "while(1){ function iii(){}};"; //no ok
        String StartSSSSTestAST13 =   "while(1){int i; };"; // ok
        String StartSSSSTestAST12 = "if(1){int i;};"; // ok
        String StartSSSSTestAST11 = "struct User{int nombreUser;}; struct UserO{int nombreUseru;}; int a; function FM(){};"; // ok
        String StartSSSSTestAST10 = "struct User{};"; // ok
        String StartSSSSTestAST9 = "function mifn(int a){int h;};"; // ok
        String StartSSSSTestAST8 = "{ float b; b=1; int c; c=1; int d; d = c + b;};";
        String StartSSSSTestAST7 = "{ struct User{int a;}};";
        String StartSSSSTestAST6 = "{ function mifn(int a){int i;}};";
        String StartSSSSTestAST5 = "{ int b; b=1};";
        String StartSSSSTestAST4 = "{ int b;  b=1+1; };";
        String StartSSSSTestAST3 = "{ b=1+2; };";
        String StartSSSSTestAST2 = "{ int a; b = 1+2; };";
        String StartSSSSTestAST1 = "int a; {int b;}; function mifn(){};struct User{  int name; int pwd;};";
        // "int a;int b;struct User{ int name; int pwd;};";
        // "int a;int b;struct User{ struct UserInner{int name;} int name; int pwd;};";
        // "function unoecl(){c=1; int b;}";
        // "struct User{};" + "function unoecl(int a, int b){int nmm; int babab; c=1;}";
        // "struct User{};" + "function unoecl(int a, int b){int nmm; int babab; c=1;}";

        /// "function nombreFn(a, b){a=1+2;a=3+4;}"+
        /// "function nombreFnOrafuntcoin(a, b){a=1+2;a=3+4;}";
        System.out.println(StartSSSSTestAST);
        /*
        String expreTestAST = "i=3+2";
        String expreTest12 = "function f(){i = 1+2;};";
        String expreTest11 = " i=1;i=1;";
        String expreTest10 = "i=((3+4));";
        String expreTest9 = "(1+1)+(1+2)"; // ((1+2)), (1+(1+2)), ((1+2)+(1+2))
        String TEST1 = "<tag uno=dos uno=dos></tag>";
        String TEST2 = "<tag><tag><tag>element</tag></tag></tag>";
        String TEST3 = "es    to es una frase";
        String TEST4 = "(1+6) + (1-2) + (10* 2)  + (20 /10)";*/
        // String TEST5 = "(1+(3+4))";
        // String TEST5 = "(1+(2+4))";
        /*
        String TEST5 = "((3+5)+(2+4))";
        String VAR_TEST6 = "var [a,b] = [c, d]";
        String fpoint_TEST7 = "10.0f";
        String expreTest8 = "((1+((1+2))))"; // ((1+2)), (1+(1+2)), ((1+2)+(1+2))
        List<String> listKeywords = new ArrayList<String>();
        listKeywords.add("==");*/
        // listKeywords.add("!=");
        
        // listKeywords.add("mod");
        // listKeywords.add("&&");
        // listKeywords.add("int");
        // listKeywords.add("float");
        List<String> listKeywords = new ArrayList<String>();
        listKeywords.add("==");
        TokenizeLexer tokenizerlexer = new TokenizeLexer(StartSSSSTestAST, listKeywords);
        TokenizerParserSpeculative tokenizerParserSpeculative = new TokenizerParserSpeculative(tokenizerlexer, 0);
        SymbolTable st = new SymbolTable();
        tokenizerParserSpeculative.StartSLLL(st);
        // TokenizerParserSpeculative.Scope root =
        // tokenizerParserSpeculative.currentScopespec;

        return tokenizerParserSpeculative;
        /*
         * no fuunciona. el problema es que hago mal la operarion + la cosa es
         * intentarlo con el algun codigo limpio
         * 
         * 
         * /* Token k0 = tokenizerlexer.nextToken(); Token k1 =
         * tokenizerlexer.nextToken(); Token k2 = tokenizerlexer.nextToken(); Token k4 =
         * tokenizerlexer.nextToken(); Token k5 = tokenizerlexer.nextToken(); Token k6 =
         * tokenizerlexer.nextToken(); Token k7 = tokenizerlexer.nextToken(); Token k8 =
         * tokenizerlexer.nextToken(); Token k9 = tokenizerlexer.nextToken(); Token k10
         * = tokenizerlexer.nextToken();
         */

        /*
         * ya he hecho algunas tipos...por ejemplo : [elem , eleme]
         * <tag><tag><tag>element</tag></tag></tag> <tag uno=dos uno=dos></tag> queda
         * hacer cosas semanticamente mas complejas me jode que no los sistematizo-....
         * tengo que probar mas patrones ... no olvido que tiene que haber elementos
         * atomicos y expresiones...que consusmimospromiero la izq :sic
         * 
         */

    }

    static void getTokenizeLexer2() throws Exception {
        

        return;

    }

    static TokenizeLexer getTokenizeLexer() {
        

        

        return null;
    }
};
