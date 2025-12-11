package cmf.pdf;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

import cmf.pdf.TinyParser;

/**
 * TyepCheck
 */
public class TypeCheck {

    
class TokensTypeBottomUp {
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

    final static int S = (int) 'S';

}


    static class MiStack<T> {
        ArrayList<T> stack;
        int idx;

        MiStack() {
            stack = new ArrayList<T>();

        }

        T pop() {

            return remove(0);

        }

        T get(int idx) {
             if(stack.size() == idx )return null;
            T t = stack.get(idx);
            return t;
        }

        void push(T t) {
            int newsize = 0;
            ArrayList<T> newstack = new ArrayList<T>(newsize);
            if (stack.size() == 0) {
                newsize = 0;
                newstack.add(0, t);
                stack = newstack;
                idx = 0;
                return;
            } else {
                newsize = stack.size() + 1;
            }

            for (int i = 0; i < newsize; i++) {
                newstack.add(null);
            }
            for (int i = 0; i < newsize - 1; i++) {
                newstack.set(i + 1, stack.get(i));

            }
            newstack.set(0, t);
            stack = newstack;

        }

        T remove(int id) {
            int isize = stack.size();
            ArrayList<T> newstack = new ArrayList<T>(isize - 1);
            for (int i = 0; i < isize - 1; i++) {
                newstack.add(null);
            }

            for (int i = 0; i < id; i++) {
                T t = stack.get(i);
                newstack.set(i, t);
            }
            for (int i = id + 1; i < isize; i++) {
                T t = stack.get(i);
                newstack.set(i - 1, t);
            }

            T t = stack.get(id);
            stack = newstack;
            return t;

        }

        List<T> remove(int... args) {
            List<T> list = new ArrayList<T>();
            Arrays.asList(args).size();

            for (int id : args) {
                T t = remove(0);
                list.add(t);
            }
            return list;

        }

    }

    static class TokenizerParser {
        TokenizeLexer lexer;
        List<Integer> markers;
        List<Token> lookAhead;
        int sizeBuffer;
        int pointerBuffer;
        List<Token> tokenAccepts;

        TokenizerParser(TokenizeLexer lexer, int sizeBuffer) {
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

    }

    static abstract class ParserBootmUpBase {
        TokenizeLexer tokenizerlexer;
        TokenizerParser tokenizerParser;
        Deque<Token> stack;
        MiStack<Token> mstack;
        boolean accept;
        boolean EOF;
        // ArrayDeque<>();
        ParserBootmUpBase(TokenizeLexer tokenizerlexer, TokenizerParser tokenizerParser) {
            this.tokenizerlexer = tokenizerlexer;
            this.tokenizerParser = tokenizerParser;
            stack = new ArrayDeque<>();
            mstack = new MiStack<Token>();

        }
        /**
         * @return the accept
         */
        public boolean isAccept() {
            return accept;
        }
        boolean isEOF(){
            return EOF;
        }
        void Shift(int i) {
             EOF = tokenizerParser.LA(i) == TokenizerTokens.EOF;
            if (EOF) {
                return;
            }
            if (tokenizerParser.LA(i) != TokenizerTokens.EOF) {
                Token tkn = tokenizerParser.LT(i);
                mstack.push(tkn);
                tokenizerParser.consume();

            } else
                System.out.println("EOF");
        }
        

        void Shift() {
            Shift(1);
        }

        abstract void doParser();
        abstract void doReduce();

    }

    static class ParserBootmUp extends ParserBootmUpBase {
        ParserBootmUp(TokenizeLexer tokenizerlexer, TokenizerParser tokenizerParser) {
            super(tokenizerlexer, tokenizerParser);
        }
        void doReduceS(){
            Token currentToken = mstack.get(0);
            Token spec = mstack.get(1);
            
            if(spec == null){
                this.accept = true;
                return;
            }else  if(spec.type == TokensTypeBottomUp.iPLUS){ // S-> S0 + S1
                
                Token S =  mstack.get(0);
                Token plus =  mstack.get(1);
                Token S1 =  mstack.get(2);
                List<Token> subtreeADD = mstack.remove(0,1,2);
                mstack.push(new Token('S', TokensTypeBottomUp.S));





            }
        }
        void doReduceNumber(){
            Token currentToken = mstack.get(0);
            
            if(true){
                // apply S=>id | num
                mstack.remove(0);
                mstack.push(new Token('S', TokensTypeBottomUp.S));

            }else{
                // apply S->S+S
                

            }

        }
        
        
        @Override
        void doParser() {
            Shift(); // iniital push in the stack, trigger  the process
            boolean stop =  isAccept();
            boolean stop0 =  isEOF();
            boolean r = !stop  || stop0;
            while(r){
                 stop =  isAccept();
                 if(stop)return;// paramos hemos acceptado!

                Token currentToken = mstack.get(0);
                switch(currentToken.type){
                    case  TokensTypeBottomUp.iNumber:
                        {
                            doReduceNumber();
                        break;
                        }
                    case  TokensTypeBottomUp.iPLUS:
                         
                         break;

                    case  TokensTypeBottomUp.S:{
                        doReduceS();
                         break;
                    }
                        

                    



                    

                }
                Shift();
                

            }
            
            

            boolean hit0 = mstack.get(0).type == TokensTypeBottomUp.iNumber;
            boolean hit1 = mstack.get(1).type == TokensTypeBottomUp.iPLUS;
            boolean hit2 = mstack.get(2).type == TokensTypeBottomUp.iNumber;

            if (true) {
                System.out.println("sjsh");
            }

        }
        @Override
        void doReduce() {
            
            
        }
    }
     


    

    static void TyepCheckMain() {
        TokenizeLexer tokenizerlexer = new TokenizeLexer("1+1", new ArrayList<>());
        TokenizerParser tokenizerParser = new TokenizerParser(tokenizerlexer, 0);
        ParserBootmUp parserBottom = new ParserBootmUp(tokenizerlexer, tokenizerParser);
        MiStack<Token> mstack = new MiStack<Token>();
        mstack.push(new Token(0));
        mstack.push(new Token(1));
        mstack.push(new Token(2));
        mstack.push(new Token(3));
        mstack.push(new Token(4));
        mstack.push(new Token(5));
        boolean hitTest0 = mstack.remove(0).type == 5;
        boolean hitTest1 = mstack.remove(0).type == 4;
        boolean hitTest2 = mstack.remove(0).type == 3;
        boolean hitTest3 = mstack.remove(0).type == 2;
        boolean hitTest4 = mstack.remove(0).type == 1;
        boolean hitTest5 = mstack.remove(0).type == 0;

        parserBottom.doParser();;

    }
}
