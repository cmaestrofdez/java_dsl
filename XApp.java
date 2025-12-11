package cmf.pdf;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Properties;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;
import org.json.JSONObject;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import cmf.pdf.TokenizerParser;
import cmf.pdf.TinyParser;
import cmf.pdf.*;
import cmf.curve.*;
import cmf.colors.*;
 
/**
 * 
 * 
 * 
 * 
 * // https://node-postgres.com/api/client config = { user: 'postgres',
 * password: 'delosvalores', database: 'mittest', }
 * 
 * 
 */


 class LineTextDraft {
     private List<TextPosition> line; 
     private float posMinX;
     private float posMaxX;
     private float posMinY;
     private float posMaxY;
    LineTextDraft(){
        line = new ArrayList<TextPosition>() ;

        

    }
    /**
     * @return the line
     */
    public List<TextPosition> getLine() {
        return line;
    }
    /**
     * @param line the line to set
     */
    public void setLine(TextPosition pos) {
        line.add( pos);
    }
    public void process(){
            float posMinX = Float.MAX_VALUE;
            float posMaxX = Float.MIN_VALUE;
            float posMinY = Float.MAX_VALUE;
            float posMaxY = Float.MIN_VALUE;
            for ( TextPosition  pos  :  this.line ) {
                posMaxX =  Float.max(posMaxX, pos.getX());
                posMinX =  Float.min(posMinX, pos.getX());
                posMaxY =  Float.max(posMaxY, pos.getY());
                posMinY =  Float.min(posMinY, pos.getY());
            }
            this.posMaxX  = posMaxX;
            this.posMinX  = posMinX;

            this.posMaxY   = posMaxY;
            this.posMinY   = posMinY;


    }
    

 }

class Task implements Callable<String> {

    public Task() {

    }

    @Override
    public String call() throws Exception {
        return "null";
    }

}
class TextPositionPdfStripper extends PDFTextStripper{
    ArrayList<JSONObject> jsonDATATEXT;
    TextPositionPdfStripper()throws IOException{
        super();
        this.jsonDATATEXT = new ArrayList<JSONObject>();
    }
    /**
     * @return the jsonDATATEXT
     */
    public ArrayList<JSONObject> getJsonDATATEXT() {
        return jsonDATATEXT;
    }

    @Override
    protected void writeString(String texts, List<TextPosition> textPositions) throws IOException {
        // System.out.println("-----------writeString-------------" +texts);
        JSONObject o = new JSONObject();
        for (TextPosition text : textPositions) {
            o.put("unicode", text.getUnicode());
            o.put("XDirAdj", text.getXDirAdj());
            o.put("YDirAdj", text.getYDirAdj());
            o.put("width",  text.getWidthDirAdj());
            // System.out.println(text.getUnicode()+ " [(X=" + text.getXDirAdj() + ",Y=" +
            //         text.getYDirAdj() + ") height=" + text.getHeightDir() + " width=" +
            //         text.getWidthDirAdj() + "]");
            this.jsonDATATEXT.add( o);
        } 
        
        super.writeString(texts, textPositions);
    }

// strip the bbrute text in lines whicht this is spreasd
    @Override
    protected void writePage() throws IOException {
        List<List<TextPosition>>  ss = super.getCharactersByArticle()    ;
        Iterator<List<TextPosition>>  iterpos = ss.iterator();
        List<LineTextDraft> listDrafts = new  ArrayList<LineTextDraft>();
        while(iterpos.hasNext()){
            List<TextPosition> pos =  (List<TextPosition>)iterpos.next();
            LineTextDraft curTextDraft = new LineTextDraft();
            
            float oldY=-1;
            for (TextPosition tpos : pos) {
                
                // System.out.print("-"+tpos.getUnicode()+" ");
                // System.out.print(tpos.getCharacterCodes()[0]);
                //System.out.print(tpos.getCharacterCodes()[0]==32?"white":"noWS");
                //System.out.print(tpos.getCharacterCodes()[0]==133?"next line":"noWS");
                // System.out.print(tpos.getX());
                // System.out.print(","+tpos.getY());
                
                curTextDraft.setLine(tpos);
                if(oldY != tpos.getY()){
                    // System.out.println(" hay cambio de linea");
                    oldY= tpos.getY();
                    listDrafts.add(curTextDraft);
                    curTextDraft = new LineTextDraft();

                }
               
                if(oldY<=-1){ oldY=tpos.getY(); }
                System.out.println("");
            }
        }
        for(LineTextDraft t :  listDrafts){
            t.process();   
        }
        System.out.println("");
         LineTextDraft lineTextDraft =   listDrafts.get(listDrafts.size()-2);
          lineTextDraft.getLine().forEach(System.out::print);




        super.writePage();
    }
    
}

 interface IMATCH_BLOK_START {
    // void parserTest(String data);
    void MATCH_BLOK_START_fun(String data);
     

}
 interface IMATCH_BLOK_END {
    // void parserTest(String data);
    void MATCH_BLOK_End_fun(String data);
     

}
 interface IMATCH_METHOD_DEF {
    // void parserTest(String data);
    void MATCH_METHOD_DEF(String data);
}
interface IMATCH_METHOD_DEF_END {
    // void parserTest(String data);
    void MATCH_METHOD_DEF_END(String data);
     

}
 class ParserLamb {
     ParserLamb(){}
     void parser(IMATCH_BLOK_START fnStart, IMATCH_BLOK_END fnENd, IMATCH_METHOD_DEF fnMethodStart, IMATCH_METHOD_DEF_END fnMethodENd ){
         String data = "esto es el datao";
         fnStart.MATCH_BLOK_START_fun(data);
         fnMethodStart.MATCH_METHOD_DEF(data);
         fnMethodENd.MATCH_METHOD_DEF_END(data);
         fnENd.MATCH_BLOK_End_fun(data);
     }
   

}
interface IScope{
    
    IScope getEnclosedScope();
}
interface IType{
    String getTypeName();
}
class  Type implements IType{
    String typeName;
    Type(String typename){
        this.typeName =  typename;

    }
    public String getTypeName(){
        return  this.typeName;
    }
}
 class GScope implements IScope{
    IScope enclosedScope;
    String scopeName;
    GScope(){}
    GScope(String scopeName){
        this.scopeName = scopeName;
    }
    GScope(IScope scope){
        this.enclosedScope = scope;
    }
    public IScope getEnclosedScope(){
        return this.enclosedScope;
    }   
}
 class LScope implements IScope{
    IScope enclosedScope;
    String scopeName;
    LScope(){}
    LScope(String scopeName){
        this.scopeName = scopeName;
    }
    LScope(IScope scope){
        this.enclosedScope = scope;
    }
    public IScope getEnclosedScope(){
        return this.enclosedScope;
    }   
}
class MethodScope implements IScope{
    IScope enclosedScope;
    String scopeName;
    MethodScope(){}
    MethodScope(String scopeName){
        this.scopeName = scopeName;
    }
    MethodScope(IScope scope){
        this.enclosedScope = scope;
    }
    MethodScope(IScope scope, String scopeName){
        this.enclosedScope = scope;
        this.scopeName = scopeName;
    }
    public IScope getEnclosedScope(){
        return this.enclosedScope;
    }   
}
class VarScope implements IScope{
    IScope enclosedScope;
    String scopeName;
    String varName;
    String value;
    Type type;

    VarScope(){}
    VarScope(String scopeName){
        this.scopeName = scopeName;
    }
    VarScope(IScope scope){
        this.enclosedScope = scope;
    }
    VarScope(IScope scope, String scopeName){
        this.enclosedScope = scope;
        this.scopeName = scopeName;
    }
    public IScope getEnclosedScope(){
        return this.enclosedScope;
    }   
}

 
public final class App {

    private App() {
    }

    static JSONObject getMetadata(final PDDocument document) {
        PDDocumentInformation info = document.getDocumentInformation();
        
        
        Map<String, String> o = new HashMap<String, String>();
        o.put("PageCount", String.valueOf( document.getNumberOfPages()));
        o.put("Title", info.getTitle());
        o.put("Author", info.getAuthor());
        o.put("Subject", info.getSubject());
        o.put("Keywords", info.getKeywords());
        o.put("Producer", info.getCreator());
        
        // System.out.println("Page Count=" + document.getNumberOfPages());
        // System.out.println("Title=" + info.getTitle());
        // System.out.println("Author=" + info.getAuthor());
        // System.out.println("Subject=" + info.getSubject());
        // System.out.println("Keywords=" + info.getKeywords());
        // System.out.println("Creator=" + info.getCreator());
        // System.out.println("Producer=" + info.getProducer());
        // System.out.println("Creation Date=" + info.getCreationDate());
        // System.out.println("Modification Date=" + info.getModificationDate());
        // System.out.println("Trapped=" + info.getTrapped());
        return  new JSONObject(o);
    }

    static String getText(File pdfFile) throws IOException {
        PDDocument doc = PDDocument.load(pdfFile);
     
        return new PDFTextStripper().getText(doc);
    }

    static String getTextfromto(File pdfFile, int from, int to) throws IOException {
        PDDocument doc = PDDocument.load(pdfFile);
        System.out.println(getMetadata(doc));
        // PDFTextStripper stripper = new PDFTextStripper();
        PDFTextStripper stripper = new TextPositionPdfStripper();
        stripper.setStartPage(from);
        stripper.setEndPage(to);
         stripper.setSortByPosition(true);
        String r = stripper.getText(doc);
        System.out.println("---SZIE--"+((TextPositionPdfStripper)stripper).getJsonDATATEXT().size());
        
        ((TextPositionPdfStripper)stripper).getJsonDATATEXT().subList(0, 20).forEach(System.out::println);
        doc.close();
        return r;
    }

    static Connection DBConGet() throws Exception {
        String url = "jdbc:postgresql://localhost/mittest";
        Properties props = new Properties();
        props.setProperty("user", "postgres");
        props.setProperty("password", "delosvalores");
        // props.setProperty("ssl", "true");
        Connection conn = DriverManager.getConnection(url, props);
        return conn;

    }

    static void ExecutorsThreadTasks() {
        ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(16);
        ArrayList<Future<String>> flist = new ArrayList<Future<String>>(15);
        for (int i = 0; i < 12; i++) {

            Future<String> ft = executor.submit(new Task());
            flist.add(ft);
        }

        if (executor.isTerminated()) {
            System.out.println("executor.isTerminated");
        }

        executor.shutdown();

    }

    static List<File> getPathsFromdir() throws IOException {
        List<File> files ;
         try(Stream<Path> path = Files.walk(Paths.get("./"))){
            files = path.filter(Files::isRegularFile)
                             .filter((p)->{return p.toFile().getAbsolutePath().endsWith(".pdf");})
                             .map(Path::toFile)
                             .collect(Collectors.toList());

          //   Stream<Path>  filterPaths = path.filter(Files::isDirectory);
        
            files.forEach(System.out::println);
            
         }

        return files;
    }
    static ArrayList<String> awaitWork(List<File> listFiles) {
        ExecutorService WORKER_THREAD_POOL = Executors.newFixedThreadPool(10);
        CountDownLatch latch = new CountDownLatch(2);
        ArrayList<String> flist = new ArrayList<String>(10);
        for (int i = 0; i < listFiles.size(); i++) {
            final int ii =  i;
            WORKER_THREAD_POOL.submit(() -> {
                try {
                   //  System.out.println("executor");

                    String s = getTextfromto(listFiles.get(ii), 0, 2);
                    flist.add(s);
                    latch.countDown();
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // wait for the latch to be decremented by the two remaining threads
        try {
            latch.await();
        } catch (InterruptedException e) {

            e.printStackTrace();
        }
        return flist;
    }
  
   

    /**
     * Says hello to the world.
     * 
     * @param args The arguments of the program.
     */
    public static void main(String[] args) throws IOException, Exception {
         // TinyParser.getTokenizeLexer4();
         // TinyParser.TEST_CALC();
          //TokenizerParserSpeculative parser = TinyParser.getTokenizeLexer3();
        fft.fftMain();
          Matrix.MatrixMain();
          

          
          Bitmap.IMAGE_TEST();;
           
            Colors.ColorTEST_MAIN();;
            
            if(false)return;
          Bezier.MainBezier();
         AssamblerDisassambler assamblerDisassambler = new  AssamblerDisassambler();
         AssamblerDissambler_TEST TEST_ASM = new  AssamblerDissambler_TEST();
         TEST_ASM.MainAssamblerDisassambler1();;
         // Assambler sAssambler  =  assamblerDisassambler.MainAssamblerDisassambler();
         //  assamblerDisassambler.MainAssamblerDisassambler1();
         
        //AssamblerGenerator assamblerGen = new AssamblerGenerator(sAssambler, parser.currentASTte, parser.symbolTable);
        //assamblerGen.genMain();
        


        

        ParserLamb parserLamb = new  ParserLamb();
        ASTVisitorTree astVisitorTree = new ASTVisitorTree();

        astVisitorTree.Main();;
        
       IScope [] gsope =  {new GScope("global")}; 
        
        IMATCH_BLOK_START  MATCH_BLOK_START=(String data)->{
            IScope g =gsope[0];
            GScope gnew = new GScope(g);
            gnew.scopeName =" MATCH_BLOK_START";
            gsope[0] = gnew;
        };
        IMATCH_BLOK_END  MATCH_BLOK_END=(String data)->{
            IScope g =gsope[0];
            gsope[0]=  g.getEnclosedScope();

        };
        IMATCH_METHOD_DEF  MATCH_METHOD_DEF=(String data)->{
            IScope g =gsope[0];
            MethodScope methodScope = new MethodScope(g, "method scope");
            gsope[0] =methodScope;

            

        };
        IMATCH_METHOD_DEF_END  mATCH_METHOD_DEF_End=(String data)->{
            IScope g =gsope[0];
            gsope[0]=  g.getEnclosedScope();

        };
        parserLamb.parser(MATCH_BLOK_START, MATCH_BLOK_END, MATCH_METHOD_DEF, mATCH_METHOD_DEF_End);
        

       

         TinyParser.getTokenizeLexer();

        ASTVisitorTree.Main();
        

        List<File> listFiles =  getPathsFromdir(); 
        listFiles.clear();
        listFiles.add(new File("TROTSKY_1pag.pdf"));
        
        ArrayList<String> alist = awaitWork( listFiles);
        // alist.forEach(System.out::println);

        // // Saving the document
        // s = s.substring(0, (int) (s.length() * .3f));
        // System.out.println("Hello World!");

        // System.out.println(s);
        String s = "";
        //System.out.println("Connection");
        if(true)return;
        Connection connection = DBConGet();

        try {
            PreparedStatement pst = connection.prepareStatement("INSERT INTO   book_metadata(text_content) VALUES(?)");
            for (String a : alist) {
                pst.setString(1, a);
                int ii = pst.executeUpdate();
                System.out.println(ii);
                System.out.println("executeUpdate");
                System.out.println(s);
            }

            pst.close();

        } catch (SQLException ex) {
            connection.close();
            System.out.println(ex.getMessage());
        }
        connection.close();
        System.out.println("END");
    }
}
