package cmf.pdf;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class Token {
    char c;
    int type;

    Token() {

    }

    Token(char c) {
        this.c = c;
    }

    Token(char c, int type) {
        this.c = c;
        this.type = type;
    }

    Token(int type) {

        this.type = type;
    }

    void print() {
        System.out.println(this.c);
    }

}

class TokenName extends Token {
    StringBuffer buffer;

    TokenName(StringBuffer buffer) {
        this.buffer = buffer;
    }

    TokenName(StringBuffer buffer, int type) {
        super(type);
        this.buffer = buffer;

    }

    void print() {
        System.out.println(this.buffer.toString());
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
    // final static int ifpoint = (int) 'f';

}

class TokenizeLexer {

    char c;
    List<Token> lookBuffer;
    int currentPosition;
    String input;

    TokenizeLexer(String input) {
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

        do {

            buffer.append(this.c);

            consume();

        } while (isLetter());
        Token token = new TokenName(buffer, TokenizerTokens.Name);
        return token;
    }

    public Token nextToken() {
        Token token;
        char cty = this.c;

        System.out.println(this.c);
        if (this.c == TokenizerTokens.EOF) {
            return new Token(this.c, TokenizerTokens.EOF);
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
            return token;
        case TokenizerTokens.iRClosingBrace:
            token = new Token(this.c, TokenizerTokens.iRClosingBrace);
            consume();
            return token;
        // case TokenizerTokens.ifpoint:
        // token = new Token(this.c, TokenizerTokens.ifpoint);
        // consume();
        // return token;
        case TokenizerTokens.iSeparator: // ;
            token = new Token(this.c, TokenizerTokens.iSeparator);
            consume();
            return token;
        default:

            if (isNumber()) {
                token = new Token(this.c, TokenizerTokens.iNumber);
                consume();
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

class TokenizerParserSpeculative {

    TokenizeLexer lexer;
    List<Integer> markers;
    List<Token> lookAhead;
    int sizeBuffer;
    int pointerBuffer;

    TokenizerParserSpeculative(TokenizeLexer lexer, int sizeBuffer) {
        this.sizeBuffer = sizeBuffer;
        this.lexer = lexer;
        this.lookAhead = new ArrayList<>();
        this.markers = new ArrayList<Integer>();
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
        pointerBuffer++;
        if (pointerBuffer == lookAhead.size() && !isSpec()) {
            pointerBuffer = 0;
            lookAhead.clear();

        }
        fill(1);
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

        void visit(ASTNodeV visit);
    }

    class NodeASTTe implements NodeASTTeI {
        List<NodeASTTe> children;
        int type;
        String name;
        NodeASTTe parent;
        Object content;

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
            Token tok = LT(1);
            match(TokenizerTokens.iNumber);

            currentASTte.children.add(new NodeASTTe("element:number", TokenizerTokens.iNumber, (Object) tok.c));
        } else if (LA(1) == TokenizerTokens.iName) {
            TokenName tok = (TokenName) LT(1);

            match(TokenizerTokens.iName);
            currentASTte.children.add(new NodeASTTe("element:iname", TokenizerTokens.iName, (Object) tok.c));
        } else if (LA(1) == TokenizerTokens.LParenthesis) {
            L();
        }
    }

    void Eles() throws Exception {
        NodeASTTe _save = currentASTte;
        currentASTte = new NodeASTTe("statement:ELES", 0);
        _save.children.add(currentASTte);
        Ele();
        if (LA(1) == TokenizerTokens.iPLUS) {
            NodeASTTe _save2 = currentASTte;
            NodeASTTe elemeNode = _save2.children.remove(_save2.children.size() - 1);

            currentASTte = new NodeASTTe("statement:PLUS", TokenizerTokens.iPLUS);
            currentASTte.children.add(elemeNode);

            _save2.children.add(currentASTte);
            match(TokenizerTokens.iPLUS);
            Ele();
            currentASTte = _save2;

        }
        currentASTte = _save;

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
        MethodScope methodCurrentScope = (MethodScope) currentScopeTree;

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int")) {
            TokenName tkn = (TokenName) LT(1);
            tkn.buffer.trimToSize();
            System.out.println(tkn.buffer.toString());
            match(TokenizerTokens.iName);
            TokenName tkn2 = (TokenName) LT(1);
            tkn2.buffer.trimToSize();
            System.out.println(tkn2.buffer.toString());

            methodCurrentScope.addParamMethodSymbol((Object) tkn2.buffer);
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

    void LParams() throws Exception {
        match(TokenizerTokens.LParenthesis);
        elementParameterEnumeration();
        match(TokenizerTokens.RParenthesis);
    }

    void Assign() throws Exception {
        NodeASTTe _save = currentASTte;
        currentASTte = new NodeASTTe("statement:ASSIGN", TokenizerTokens.iEQUALS);
        _save.children.add(currentASTte);
        Eles();
        match(TokenizerTokens.iEQUALS);
        Eles();
        currentASTte = _save;

    }

    // type i; ex int a;float b; in general : INAME INAME;
    void variableDeclaration() throws Exception {

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int")) {
            TokenName tknName = (TokenName) LT(1);
            tknName.buffer.trimToSize();
            System.out.println(tknName.buffer.toString());
            match(TokenizerTokens.iName);
            TokenName tknName1 = (TokenName) LT(1);
            tknName1.buffer.trimToSize();
            System.out.println(tknName1.buffer.toString());
            match(TokenizerTokens.iName);

        } else {
            throw new Exception();
        }
    }

    void AssignOrDeclaration() throws Exception {
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int")) {
            variableDeclaration();
        } else if (LA(1) == TokenizerTokens.iName) {
            Assign();
        }

    }

    void statements() throws Exception {
        // Assign();
        AssignOrDeclaration();
        
        while (LA(1) == TokenizerTokens.iSeparator) {
            match(TokenizerTokens.iSeparator);
            if (LA(1) == TokenizerTokens.iRClosingBrace ||(LA(1) == TokenizerTokens.iName && isKeyWord_LL1("struct"))|| (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function"))) {
                return;
            }
            AssignOrDeclaration();
            // Assign();
        }
    }

    void Block() throws Exception {
        currentScopeTree = new Scope(currentScopeTree, "localscope");
        match(TokenizerTokens.iLOpeningBrace);
        statementRoot();
        match(TokenizerTokens.iRClosingBrace);
        currentScopeTree = currentScopeTree.getScopeParent();
    }

    void FunctionDecl() throws Exception {

        currentScopeTree = new MethodScope(currentScopeTree, "function");
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function")) {
            match(TokenizerTokens.iName);

            // extract the funcion name.only could be a name.
            TokenName tknName = (TokenName) LT(1);
            tknName.buffer.trimToSize();
            ((MethodScope) currentScopeTree).methodName = tknName.buffer.toString();
            match(TokenizerTokens.iName);

            LParams();
        }
        currentScopeTree.nodeRootAST = new NodeASTTe("root", 0);
        currentASTte = currentScopeTree.nodeRootAST;
        Block();
        currentScopeTree = currentScopeTree.getScopeParent();

    }

    void FunctionDeclEnum() throws Exception {

        FunctionDecl();
        while (LA(1) != TokenizerTokens.EOF) {
            FunctionDecl();
        }

    }

    void statementRoot() throws Exception {
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("struct")) {
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iName);
            Block();
        }else if(LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function")){
            FunctionDecl();
        }else if (LA(1) ==TokenizerTokens.iLOpeningBrace){
            Block();
        }else{
            statements();
        }



    }

    void programRoot() throws Exception {
        statementRoot();
        while (LA(2) != TokenizerTokens.EOF) {

            statementRoot();
        }

    }

    void StartSLLL() throws Exception {

        currentScopeTree = new Scope("Global");

        // FunctionDeclEnum();
        programRoot();

        IPOVisitor visitorPrint = new IPOVisitor();
        for (Scope scopeMethod : currentScopeTree.childrenParent) {
            if (scopeMethod instanceof MethodScope) {
                System.out.println(((MethodScope) scopeMethod).methodName);
            }
            ;
            NodeASTTeI rootNodeAST = scopeMethod.nodeRootAST;
            visitorPrint.dispatchVisit(rootNodeAST);
        }

    }

    abstract class ASTNodeV {
        abstract void dispatchVisit(NodeASTTeI node);
    }

    class IPOVisitor extends ASTNodeV {
        @Override
        void dispatchVisit(NodeASTTeI node) {

            String name = ((NodeASTTe) node).name;
            NodeASTTe nodeAst = ((NodeASTTe) node);
            if (name == "root") {
                distachRoot(node);
            } else if (name == "statement:ASSIGN") {

                distachASSIGN(node);
            } else if (name == "statement:ELES") {

            } else if (name == "element:iname") {
                distachNAME(node);

            } else if (name == "element:number") {
                distachNAME(node);
            } else if (name == "statement:PLUS") {
                distachPLUS(node);
            }

        }

        void distachRoot(NodeASTTeI node) {
            System.out.println(((NodeASTTe) node).name);
            NodeASTTe nodeAst = ((NodeASTTe) node);

            for (NodeASTTeI nodeAST : nodeAst.children) {
                dispatchVisit(nodeAST);

            }
        }

        void distachASSIGN(NodeASTTeI node) {
            // System.out.println(((NodeASTTe)node).name);

            NodeASTTe nodeAst = ((NodeASTTe) node);

            distachELES(nodeAst.children.get(0));
            System.out.println("=");
            distachELES(nodeAst.children.get(1));

        }

        void distachELES(NodeASTTeI node) {
            // System.out.println(((NodeASTTe)node).name);
            NodeASTTe nodeAst = ((NodeASTTe) node);
            dispatchVisit(nodeAst.children.get(0));
        }

        void distachNAME(NodeASTTeI node) {
            NodeASTTe n = ((NodeASTTe) node);
            System.out.println(((NodeASTTe) node).content);
        }

        void distachNUMBER(NodeASTTeI node) {
            System.out.println(((NodeASTTe) node).name);
        }

        void distachPLUS(NodeASTTeI node) {

            NodeASTTe nodeAst = ((NodeASTTe) node);
            dispatchVisit(nodeAst.children.get(0));
            System.out.println("+");
            dispatchVisit(nodeAst.children.get(1));
        }
    }

}

public class TinyParser {
    TinyParser() {
    }

    static void getTokenizeLexer3() throws Exception {
        // String expreTestAST= "1+2+3";
        // String StartSSSSTestAST= "a=((1+1)+(1+1));a=((1+1)+(1+1));"; ok
        // String StartSSSSTestAST= "a=1+1;b=2;";
        // String StartSSSSTestAST= "a=1+1a=1+1;a=1+1;";
        // String StartSSSSTestAST=
        // "function unoecl(){int a; int b; c=1;}"+
        // "function ddosecl(){int a; int b;}"
        // ;
        String StartSSSSTestAST =
            "int a; {int b;}; function mifn(){};struct User{  int name; int pwd;};";
            // "int a;int b;struct User{  int name; int pwd;};";
            // "int a;int b;struct User{ struct UserInner{int name;} int name; int pwd;};";
                // "function unoecl(){c=1; int b;}";
                // "struct User{};" + "function unoecl(int a, int b){int nmm; int babab; c=1;}";
                // "struct User{};" + "function unoecl(int a, int b){int nmm; int babab; c=1;}";

        /// "function nombreFn(a, b){a=1+2;a=3+4;}"+
        /// "function nombreFnOrafuntcoin(a, b){a=1+2;a=3+4;}";
        System.out.println(StartSSSSTestAST);
        String expreTestAST = "i=3+2";
        String expreTest12 = "function f(){i = 1+2;};";
        String expreTest11 = " i=1;i=1;";
        String expreTest10 = "i=((3+4));";
        String expreTest9 = "(1+1)+(1+2)"; // ((1+2)), (1+(1+2)), ((1+2)+(1+2))
        String TEST1 = "<tag uno=dos uno=dos></tag>";
        String TEST2 = "<tag><tag><tag>element</tag></tag></tag>";
        String TEST3 = "es    to es una frase";
        String TEST4 = "(1+6) + (1-2) + (10* 2)  + (20 /10)";
        // String TEST5 = "(1+(3+4))";
        // String TEST5 = "(1+(2+4))";
        String TEST5 = "((3+5)+(2+4))";
        String VAR_TEST6 = "var [a,b] = [c, d]";
        String fpoint_TEST7 = "10.0f";
        String expreTest8 = "((1+((1+2))))"; // ((1+2)), (1+(1+2)), ((1+2)+(1+2))

        TokenizeLexer tokenizerlexer = new TokenizeLexer(StartSSSSTestAST);
        TokenizerParserSpeculative tokenizerParserSpeculative = new TokenizerParserSpeculative(tokenizerlexer, 0);

        // tokenizerParserSpeculative.StatementStart();
        tokenizerParserSpeculative.StartSLLL();
        // TokenizerParserSpeculative.Scope root =
        // tokenizerParserSpeculative.currentScopespec;

        return;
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
        // TokenizeLexer tokenizerlexer = new
        // TokenizeLexer("[fToken,izerParser,khsjkhsjkhs,ysysusyu,sjhgsjgs]");
        TokenizeLexer tokenizerlexer = new TokenizeLexer("[fToken + izerParser]");
        /*
         * Token k0 = tokenizerlexer.nextToken(); Token k1 = tokenizerlexer.nextToken();
         * Token k2 = tokenizerlexer.nextToken(); Token k3 = tokenizerlexer.nextToken();
         * Token k4 = tokenizerlexer.nextToken();
         */
        TokenizerParserSpeculative tokenizerParserSpeculative = new TokenizerParserSpeculative(tokenizerlexer, 0);
        tokenizerParserSpeculative.parse();

        /*
         * TokenizeLexer tokenizerlexer = new
         * TokenizeLexer("[fToken,izerParser,khsjkhsjkhs,ysysusyu,sjhgsjgs]"); boolean i
         * = tokenizerParserSpeculative.match(TokenizerTokens.iLBrackt);
         * tokenizerParserSpeculative.mark(); boolean i1 =
         * tokenizerParserSpeculative.match(TokenizerTokens.iName); boolean i2
         * =tokenizerParserSpeculative.match(TokenizerTokens.iComma);
         * tokenizerParserSpeculative.release(); boolean i3 =
         * tokenizerParserSpeculative.match(TokenizerTokens.iName); boolean i46
         * =tokenizerParserSpeculative.match(TokenizerTokens.iComma);
         */

        return;

    }

    static TokenizeLexer getTokenizeLexer() {
        TokenizeLexer tokenizerlexer = new TokenizeLexer("[fToken,izerParser,khsjkhsjkhs,ysysusyu,sjhgsjgs]");
        TokenizerParser parser = new TokenizerParser(tokenizerlexer, 10);

        parser.match(TokenizerTokens.LBrackt);
        int ii = parser.LA(0);
        if (parser.LA(1) == TokenizerTokens.iName && parser.LA(2) == TokenizerTokens.iComma) {
            parser.match(TokenizerTokens.iName);
            parser.match(TokenizerTokens.iComma);
        }

        // if(parser.LA(0) == (int)TokenizerTokens.Name && parser.LA(1) ==
        // (int)TokenizerTokens.Comma){
        // parser.match(TokenizerTokens.Name);
        // parser.match(TokenizerTokens.Comma);
        // }
        parser.match(TokenizerTokens.LBrackt);
        // List<Token> tokens =new ArrayList<>();
        // tokens.add(tokenizer.nextToken());
        // tokens.add(tokenizer.nextToken());
        // tokens.add(tokenizer.nextToken());
        // tokens.add(tokenizer.nextToken());

        return tokenizerlexer;
    }
}













































package cmf.pdf;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;



























class Token {
    char c;
    int type;
    int startIndex;
    int endIndex;
    void initIndexPosition(){
         this.startIndex = 0;
         this.endIndex= 0;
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
        System.out.println(this.c  + " "+  this.startIndex + " "+this.endIndex);
        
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
        System.out.println(this.buffer.toString());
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
    // final static int ifpoint = (int) 'f';

}

class TokenizeLexer {

    char c;
    List<Token> lookBuffer;
    int currentPosition;
    String input;

    TokenizeLexer(String input) {
        this.input = input;
        this.currentPosition = 0;
        this.c = input.charAt(this.currentPosition);
        // System.out.println("advance::pointerBuffer " + this.currentPosition + " "+ this.c);
    }

    public void advance() {
        this.currentPosition++;
        
        if (this.currentPosition >= input.length()) {
            this.c = TokenizerTokens.EOF;
        } else {
            this.c = input.charAt(this.currentPosition);
            // System.out.println("advance::pointerBuffer " + this.currentPosition + " "+ this.c);
        }

    }
    int getCurrentPosition(){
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

        do {

            buffer.append(this.c);

            consume();

        } while (isLetter());
        Token token = new TokenName(buffer, TokenizerTokens.Name);
        return token;
    }

    public Token nextToken() {
        Token token;
        char cty = this.c;

        System.out.println(this.c);
        if (this.c == TokenizerTokens.EOF) {
            return new Token(this.c, TokenizerTokens.EOF);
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
            return token;
        case TokenizerTokens.iRClosingBrace:
            token = new Token(this.c, TokenizerTokens.iRClosingBrace);
            consume();
            return token;
        // case TokenizerTokens.ifpoint:
        // token = new Token(this.c, TokenizerTokens.ifpoint);
        // consume();
        // return token;
        case TokenizerTokens.iSeparator: // ;
            token = new Token(this.c, TokenizerTokens.iSeparator);
            consume();
            return token;
        default:

            if (isNumber()) {
                token = new Token(this.c, TokenizerTokens.iNumber);
                consume();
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

class TokenizerParserSpeculative {

    TokenizeLexer lexer;
    List<Integer> markers;
    List<Token> lookAhead;
    int sizeBuffer;
    int pointerBuffer;
    

    TokenizerParserSpeculative(TokenizeLexer lexer, int sizeBuffer) {
        this.sizeBuffer = sizeBuffer;
        this.lexer = lexer;
        this.lookAhead = new ArrayList<>();
        this.markers = new ArrayList<Integer>();
        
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
        pointerBuffer++;
        System.out.println("lexer.getCurrentPosition() "+lexer.getCurrentPosition());
        System.out.println("lexer.getCurrentPosition() "+lexer.input.charAt(lexer.getCurrentPosition()-1));
        
        if (pointerBuffer == lookAhead.size() && !isSpec()) {
            pointerBuffer = 0;
            lookAhead.clear();

        }
        fill(1);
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

        void visit(ASTNodeV visit);
    }

    class NodeASTTe implements NodeASTTeI {
        List<NodeASTTe> children;
        int type;
        String name;
        NodeASTTe parent;
        Object content;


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
            Token tok = LT(1);
            match(TokenizerTokens.iNumber);

            currentASTte.children.add(new NodeASTTe("element:number", TokenizerTokens.iNumber, (Object) tok.c));
        } else if (LA(1) == TokenizerTokens.iName) {
            TokenName tok = (TokenName) LT(1);

            match(TokenizerTokens.iName);
            currentASTte.children.add(new NodeASTTe("element:iname", TokenizerTokens.iName, (Object) tok.c));
        } else if (LA(1) == TokenizerTokens.LParenthesis) {
            L();
        }
    }

    void Eles() throws Exception {
        NodeASTTe _save = currentASTte;
        currentASTte = new NodeASTTe("statement:ELES", 0);
        _save.children.add(currentASTte);
        Ele();
        if (LA(1) == TokenizerTokens.iPLUS) {
            NodeASTTe _save2 = currentASTte;
            NodeASTTe elemeNode = _save2.children.remove(_save2.children.size() - 1);

            currentASTte = new NodeASTTe("statement:PLUS", TokenizerTokens.iPLUS);
            currentASTte.children.add(elemeNode);

            _save2.children.add(currentASTte);
            match(TokenizerTokens.iPLUS);
            Ele();
            currentASTte = _save2;

        }
        currentASTte = _save;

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
        MethodScope methodCurrentScope = (MethodScope) currentScopeTree;

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int")) {
            TokenName tkn = (TokenName) LT(1);
            tkn.buffer.trimToSize();
            System.out.println(tkn.buffer.toString());
            match(TokenizerTokens.iName);
            TokenName tkn2 = (TokenName) LT(1);
            tkn2.buffer.trimToSize();
            System.out.println(tkn2.buffer.toString());

            methodCurrentScope.addParamMethodSymbol((Object) tkn2.buffer);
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

    void LParams() throws Exception {
        match(TokenizerTokens.LParenthesis);
        elementParameterEnumeration();
        match(TokenizerTokens.RParenthesis);
    }

    void Assign() throws Exception {
        NodeASTTe _save = currentASTte;
        currentASTte = new NodeASTTe("statement:ASSIGN", TokenizerTokens.iEQUALS);
        _save.children.add(currentASTte);
        Eles();
        match(TokenizerTokens.iEQUALS);
        Eles();
        currentASTte = _save;

    }

    // type i; ex int a;float b; in general : INAME INAME;
    void variableDeclaration() throws Exception {

        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int")) {
            TokenName tknName = (TokenName) LT(1);
            tknName.buffer.trimToSize();
            System.out.println(tknName.buffer.toString());
            match(TokenizerTokens.iName);
            TokenName tknName1 = (TokenName) LT(1);
            tknName1.buffer.trimToSize();
            System.out.println(tknName1.buffer.toString());
            match(TokenizerTokens.iName);

        } else {
            throw new Exception();
        }
    }

    void AssignOrDeclaration() throws Exception {
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("int")) {
            variableDeclaration();
        } else if (LA(1) == TokenizerTokens.iName) {
            Assign();
        }

    }

    void statements() throws Exception {
        // Assign();
        AssignOrDeclaration();
        
        while (LA(1) == TokenizerTokens.iSeparator) {
            match(TokenizerTokens.iSeparator);
            if (LA(1) == TokenizerTokens.iRClosingBrace ||(LA(1) == TokenizerTokens.iName && isKeyWord_LL1("struct"))|| (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function"))) {
                return;
            }
            AssignOrDeclaration();
            // Assign();
        }
    }

    void Block() throws Exception {
        currentScopeTree = new Scope(currentScopeTree, "localscope");
        match(TokenizerTokens.iLOpeningBrace);
        statementRoot();
        match(TokenizerTokens.iRClosingBrace);
        currentScopeTree = currentScopeTree.getScopeParent();
    }

    void FunctionDecl() throws Exception {

        currentScopeTree = new MethodScope(currentScopeTree, "function");
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function")) {
            match(TokenizerTokens.iName);

            // extract the funcion name.only could be a name.
            TokenName tknName = (TokenName) LT(1);
            tknName.buffer.trimToSize();
            ((MethodScope) currentScopeTree).methodName = tknName.buffer.toString();
            match(TokenizerTokens.iName);

            LParams();
        }
        currentScopeTree.nodeRootAST = new NodeASTTe("root", 0);
        currentASTte = currentScopeTree.nodeRootAST;
        Block();
        currentScopeTree = currentScopeTree.getScopeParent();

    }

    void FunctionDeclEnum() throws Exception {

        FunctionDecl();
        while (LA(1) != TokenizerTokens.EOF) {
            FunctionDecl();
        }

    }

    void statementRoot() throws Exception {
        if (LA(1) == TokenizerTokens.iName && isKeyWord_LL1("struct")) {
            match(TokenizerTokens.iName);
            match(TokenizerTokens.iName);
            Block();
        }else if(LA(1) == TokenizerTokens.iName && isKeyWord_LL1("function")){
            FunctionDecl();
        }else if (LA(1) ==TokenizerTokens.iLOpeningBrace){
            Block();
        }else{
            statements();
        }



    }

    void programRoot() throws Exception {
        statementRoot();
        while (LA(2) != TokenizerTokens.EOF) {

            statementRoot();
        }

    }

    void StartSLLL() throws Exception {

        currentScopeTree = new Scope("Global");

        // FunctionDeclEnum();
        programRoot();

        IPOVisitor visitorPrint = new IPOVisitor();
        for (Scope scopeMethod : currentScopeTree.childrenParent) {
            if (scopeMethod instanceof MethodScope) {
                System.out.println(((MethodScope) scopeMethod).methodName);
            }
            ;
            NodeASTTeI rootNodeAST = scopeMethod.nodeRootAST;
            visitorPrint.dispatchVisit(rootNodeAST);
        }

    }

    abstract class ASTNodeV {
        abstract void dispatchVisit(NodeASTTeI node);
    }

    class IPOVisitor extends ASTNodeV {
        @Override
        void dispatchVisit(NodeASTTeI node) {

            String name = ((NodeASTTe) node).name;
            NodeASTTe nodeAst = ((NodeASTTe) node);
            if (name == "root") {
                distachRoot(node);
            } else if (name == "statement:ASSIGN") {

                distachASSIGN(node);
            } else if (name == "statement:ELES") {

            } else if (name == "element:iname") {
                distachNAME(node);

            } else if (name == "element:number") {
                distachNAME(node);
            } else if (name == "statement:PLUS") {
                distachPLUS(node);
            }

        }

        void distachRoot(NodeASTTeI node) {
            System.out.println(((NodeASTTe) node).name);
            NodeASTTe nodeAst = ((NodeASTTe) node);

            for (NodeASTTeI nodeAST : nodeAst.children) {
                dispatchVisit(nodeAST);

            }
        }

        void distachASSIGN(NodeASTTeI node) {
            // System.out.println(((NodeASTTe)node).name);

            NodeASTTe nodeAst = ((NodeASTTe) node);

            distachELES(nodeAst.children.get(0));
            System.out.println("=");
            distachELES(nodeAst.children.get(1));

        }

        void distachELES(NodeASTTeI node) {
            // System.out.println(((NodeASTTe)node).name);
            NodeASTTe nodeAst = ((NodeASTTe) node);
            dispatchVisit(nodeAst.children.get(0));
        }

        void distachNAME(NodeASTTeI node) {
            NodeASTTe n = ((NodeASTTe) node);
            System.out.println(((NodeASTTe) node).content);
        }

        void distachNUMBER(NodeASTTeI node) {
            System.out.println(((NodeASTTe) node).name);
        }

        void distachPLUS(NodeASTTeI node) {

            NodeASTTe nodeAst = ((NodeASTTe) node);
            dispatchVisit(nodeAst.children.get(0));
            System.out.println("+");
            dispatchVisit(nodeAst.children.get(1));
        }
    }

}

public class TinyParser {
    TinyParser() {
    }

    static void getTokenizeLexer3() throws Exception {
        // String expreTestAST= "1+2+3";
        // String StartSSSSTestAST= "a=((1+1)+(1+1));a=((1+1)+(1+1));"; ok
        // String StartSSSSTestAST= "a=1+1;b=2;";
        // String StartSSSSTestAST= "a=1+1a=1+1;a=1+1;";
        // String StartSSSSTestAST=
        // "function unoecl(){int a; int b; c=1;}"+
        // "function ddosecl(){int a; int b;}"

        // ;
        
        // TypeSystems.TEST();
        String StartSSSSTestAST ="int a;int a;";
        String StartSSSSTestAST1 =
            "int a; {int b;}; function mifn(){};struct User{  int name; int pwd;};";
            // "int a;int b;struct User{  int name; int pwd;};";
            // "int a;int b;struct User{ struct UserInner{int name;} int name; int pwd;};";
                // "function unoecl(){c=1; int b;}";
                // "struct User{};" + "function unoecl(int a, int b){int nmm; int babab; c=1;}";
                // "struct User{};" + "function unoecl(int a, int b){int nmm; int babab; c=1;}";

        /// "function nombreFn(a, b){a=1+2;a=3+4;}"+
        /// "function nombreFnOrafuntcoin(a, b){a=1+2;a=3+4;}";
        System.out.println(StartSSSSTestAST);
        String expreTestAST = "i=3+2";
        String expreTest12 = "function f(){i = 1+2;};";
        String expreTest11 = " i=1;i=1;";
        String expreTest10 = "i=((3+4));";
        String expreTest9 = "(1+1)+(1+2)"; // ((1+2)), (1+(1+2)), ((1+2)+(1+2))
        String TEST1 = "<tag uno=dos uno=dos></tag>";
        String TEST2 = "<tag><tag><tag>element</tag></tag></tag>";
        String TEST3 = "es    to es una frase";
        String TEST4 = "(1+6) + (1-2) + (10* 2)  + (20 /10)";
        // String TEST5 = "(1+(3+4))";
        // String TEST5 = "(1+(2+4))";
        String TEST5 = "((3+5)+(2+4))";
        String VAR_TEST6 = "var [a,b] = [c, d]";
        String fpoint_TEST7 = "10.0f";
        String expreTest8 = "((1+((1+2))))"; // ((1+2)), (1+(1+2)), ((1+2)+(1+2))

        TokenizeLexer tokenizerlexer = new TokenizeLexer(StartSSSSTestAST);
        TokenizerParserSpeculative tokenizerParserSpeculative = new TokenizerParserSpeculative(tokenizerlexer, 0);

        // tokenizerParserSpeculative.StatementStart();
        tokenizerParserSpeculative.StartSLLL();
        // TokenizerParserSpeculative.Scope root =
        // tokenizerParserSpeculative.currentScopespec;

        return;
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
        // TokenizeLexer tokenizerlexer = new
        // TokenizeLexer("[fToken,izerParser,khsjkhsjkhs,ysysusyu,sjhgsjgs]");
        TokenizeLexer tokenizerlexer = new TokenizeLexer("[fToken + izerParser]");
        /*
         * Token k0 = tokenizerlexer.nextToken(); Token k1 = tokenizerlexer.nextToken();
         * Token k2 = tokenizerlexer.nextToken(); Token k3 = tokenizerlexer.nextToken();
         * Token k4 = tokenizerlexer.nextToken();
         */
        TokenizerParserSpeculative tokenizerParserSpeculative = new TokenizerParserSpeculative(tokenizerlexer, 0);
        tokenizerParserSpeculative.parse();

        /*
         * TokenizeLexer tokenizerlexer = new
         * TokenizeLexer("[fToken,izerParser,khsjkhsjkhs,ysysusyu,sjhgsjgs]"); boolean i
         * = tokenizerParserSpeculative.match(TokenizerTokens.iLBrackt);
         * tokenizerParserSpeculative.mark(); boolean i1 =
         * tokenizerParserSpeculative.match(TokenizerTokens.iName); boolean i2
         * =tokenizerParserSpeculative.match(TokenizerTokens.iComma);
         * tokenizerParserSpeculative.release(); boolean i3 =
         * tokenizerParserSpeculative.match(TokenizerTokens.iName); boolean i46
         * =tokenizerParserSpeculative.match(TokenizerTokens.iComma);
         */

        return;

    }

    static TokenizeLexer getTokenizeLexer() {
        TokenizeLexer tokenizerlexer = new TokenizeLexer("[fToken,izerParser,khsjkhsjkhs,ysysusyu,sjhgsjgs]");
        TokenizerParser parser = new TokenizerParser(tokenizerlexer, 10);

        parser.match(TokenizerTokens.LBrackt);
        int ii = parser.LA(0);
        if (parser.LA(1) == TokenizerTokens.iName && parser.LA(2) == TokenizerTokens.iComma) {
            parser.match(TokenizerTokens.iName);
            parser.match(TokenizerTokens.iComma);
        }

        // if(parser.LA(0) == (int)TokenizerTokens.Name && parser.LA(1) ==
        // (int)TokenizerTokens.Comma){
        // parser.match(TokenizerTokens.Name);
        // parser.match(TokenizerTokens.Comma);
        // }
        parser.match(TokenizerTokens.LBrackt);
        // List<Token> tokens =new ArrayList<>();
        // tokens.add(tokenizer.nextToken());
        // tokens.add(tokenizer.nextToken());
        // tokens.add(tokenizer.nextToken());
        // tokens.add(tokenizer.nextToken());

        return tokenizerlexer;
    }
}
