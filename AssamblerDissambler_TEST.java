
package cmf.pdf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

import cmf.pdf.FunctionSymbol;
public class AssamblerDissambler_TEST{
    AssamblerDissambler_TEST(){

    }
    static Assambler MainAssamblerDisassambler() {
        Assambler sAssambler = new Assambler(ByteCodeInterpreter.instruction);
        Dissamber dissamber = new Dissamber(sAssambler);
        // generateTestLABEL_CALL_LABEL( sAssambler);
        generateTest_DIV_MULT_LABEL_CALL_LABEL(sAssambler);
        InterpreterRegisterBase interpreterRegisterBase = new InterpreterRegisterBase(sAssambler, dissamber);

        interpreterRegisterBase.exec();
        return sAssambler;

    }

    static void MainAssamblerDisassambler1() {
        Assambler sAssambler = new Assambler(ByteCodeInterpreter.instruction);
        // TokenInstr iadd = new TokenInstr("iadd",0);
        // TokenInstr t0 = new TokenInstr("",ParserTypes.PARSER_INT, "1");
        // TokenInstr t1 = new TokenInstr("",ParserTypes.PARSER_INT, "2");
        // sAssambler.gen(iadd, t0, t1);

        // TokenInstr constcToken= new TokenInstr("cconst",1);
        // TokenInstr constcTokenContent= new TokenInstr("",ParserTypes.PARSER_CHAR,
        // "a");
        // sAssambler.gen(constcToken, constcTokenContent);

        // // TokenInstr loadstring = new TokenInstr("loadstring",0);
        // TokenInstr sLoad = new TokenInstr("load",ParserTypes.PARSER_STRING, "esto es
        // la string1");
        // sAssambler.gen(loadstring, sLoad);

        // TokenInstr loadstring1 = new TokenInstr("loadstring",0);
        // TokenInstr sContextString = new TokenInstr("",ParserTypes.PARSER_STRING,
        // "esto es la string2");
        // sAssambler.gen(loadstring1, sContextString);

        /*         */

        // declara un token funcion
        // el metodo def funcion define n methodo: lo mete en el pool funciones
        // añadiendo locales y globales.
        // añadir en el pool significa asisnarle una posicion y por tanto un numero

        // TokenInstr functionDECL = new TokenInstr("hellofn", 0);
        // sAssambler.defFUNCTION(functionDECL, 0, 0);
        if(true){
            Dissamber dissamber = new Dissamber(sAssambler);
            //generateTest_DIV_MULT_LABEL_CALL_LABEL_WITH_ITokenInstr(sAssambler);
            generateTest_DIV_MULT_LABEL_CALL_IFEQ_OR_NIFQ(sAssambler);
            InterpreterRegisterBase interpreterRegisterBase = new InterpreterRegisterBase(sAssambler, dissamber);
            interpreterRegisterBase.exec();
        }


        

        ;
        return;
    }

    
    static void generateTest_PRINT(Assambler sAssambler) {
        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 6;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);

        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "10"));
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));
        

        TokenInstr callHalt = new TokenInstr("halt", 0);
        sAssambler.gen(callHalt);

    }


    /*
  
    queda hacer iinc?
    encapsular compares y 
        branck_true ya esta
        jumps_
        ifle
        ifgt  */


    static void generateTest_DIV_MULT_LABEL_CALL_IFEQ_OR_NIFQ(Assambler sAssambler) {
        
        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 6;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);


        // init load regs : register 5 load with 2
        TokenInstr_iconst_reg iconst_reg0 = new TokenInstr_iconst_reg(5, 2);
        iconst_reg0.gen(sAssambler);
        // init load regs : register 4 load with 2
        TokenInstr_iconst_reg iconst_regtemp = new TokenInstr_iconst_reg(4, 3);
        iconst_regtemp.gen(sAssambler);


        TokenInstr function_LABEL = new TokenInstr("label_start",0);
        sAssambler.def__LABEL(function_LABEL,  sAssambler.ip);
        // sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));

        
        
        
        // if(false){
        //  //        TokenInstr_ifeq_reg ifeq_reg = new TokenInstr_ifeq_reg(5, 4, "label_start");
        //   //       ifeq_reg.gen(sAssambler);
        // }
        // if(true){
             
        // }
        TokenInstr_nifeq_reg ifneq_reg = new TokenInstr_nifeq_reg(5, 4, "label_start");
        ifneq_reg.gen(sAssambler);

        
        
        sAssambler.gen(new TokenInstr("halt", 0));

    }
    static void generateTest_DIV_MULT_LABEL_CALL_IINC(Assambler sAssambler) {
        
        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 6;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);


        // init load regs : register 5 load with 2
        TokenInstr_iconst_reg iconst_reg0 = new TokenInstr_iconst_reg(5, 2);
        iconst_reg0.gen(sAssambler);
        // init load regs : register 4 load with 0
        TokenInstr_iconst_reg iconst_regtemp = new TokenInstr_iconst_reg(4, 0);
        iconst_regtemp.gen(sAssambler);
        TokenInstr function_LABEL = new TokenInstr("label_start",0);
        sAssambler.def__LABEL(function_LABEL,  sAssambler.ip);
        // sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));

        
        

        
        
        // reg0: store the result;
        // reg1: load value that will  decrement;
        TokenInstr_iinc_reg  idec_reg = new TokenInstr_iinc_reg(4,4);
        idec_reg.gen(sAssambler);
        
        // compare r4 against r5 and return and store the result in a r1
        TokenInstr_icmp_reg  icmp_reg = new TokenInstr_icmp_reg(1, 4, 5);
        icmp_reg.gen(sAssambler);
        //if constent of register 1 is load with 1 then code return to initial address of branch
        TokenInstr_branch_true branch_true = new TokenInstr_branch_true(1, "label_start");
        branch_true.gen(sAssambler);
        sAssambler.gen(new TokenInstr("halt", 0));

    }
    static void generateTest_DIV_MULT_LABEL_CALL_LABEL_WITH_ITokenInstr_1(Assambler sAssambler) {
        
        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 6;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);


        TokenInstr_iconst_reg iconst_reg0 = new TokenInstr_iconst_reg(5, 0);
        iconst_reg0.gen(sAssambler);
        TokenInstr_iconst_reg iconst_regtemp = new TokenInstr_iconst_reg(4, 2);
        iconst_regtemp.gen(sAssambler);
        TokenInstr function_LABEL = new TokenInstr("label_start",0);
        sAssambler.def__LABEL(function_LABEL,  sAssambler.ip);
        // sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));

        
        

        

        
        // reg0: store the result;
        // reg1: load value that will  decrement;
        TokenInstr_idec_reg idec_reg = new TokenInstr_idec_reg(4,4);
        idec_reg.gen(sAssambler);
        
        // compare r4 against r5 and return and store the result in a r1
        TokenInstr_icmp_reg  icmp_reg = new TokenInstr_icmp_reg(1, 4, 5);
        icmp_reg.gen(sAssambler);

        TokenInstr_branch_false branch_false = new TokenInstr_branch_false(1, "label_start");
        branch_false.gen(sAssambler);
        sAssambler.gen(new TokenInstr("halt", 0));

    }
    static void generateTest_DIV_MULT_LABEL_CALL_LABEL_WITH_ITokenInstr(Assambler sAssambler) {
        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 6;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);


        //load integer 12 in register  1
        TokenInstr_iconst_reg iconst_reg0 = new TokenInstr_iconst_reg(1, 8);
        iconst_reg0.gen(sAssambler);
        TokenInstr_iconst_reg iconst_reg1 = new TokenInstr_iconst_reg(2, 1);
        iconst_reg1.gen(sAssambler);
        // shift right 12 times the content of register 1 and store the result in register 2
        /// TokenInstr_shr_reg ishr_reg  = new TokenInstr_shr_reg(2, 1, 1); // ok
        // ishr_reg.gen(sAssambler);

        TokenInstr_lhr32_reg instr_lhr32_reg  = new TokenInstr_lhr32_reg(2, 1, 1);
        instr_lhr32_reg.gen(sAssambler);

        
        
        
         TokenInstr_or32_reg instr_or32_reg  = new TokenInstr_or32_reg(2, 1, 1);
         instr_or32_reg.gen(sAssambler);

        
        TokenInstr_xor32_reg instr_xor32_reg  = new TokenInstr_xor32_reg(2, 1, 1);
        instr_xor32_reg.gen(sAssambler);

        

/*


        TokenInstr_and32_reg instr_and32_reg  = new TokenInstr_and32_reg(2, 1, 1);
        instr_and32_reg.gen(sAssambler);

*/
        





/*



        TokenInstr_iconst_reg iconst_reg0 = new TokenInstr_iconst_reg(1, 12);
        iconst_reg0.gen(sAssambler);
        TokenInstr_iconst_reg iconst_reg1 = new TokenInstr_iconst_reg(2, 20);
        iconst_reg1.gen(sAssambler);
        TokenInstr_iconst_reg iconst_reg2 = new TokenInstr_iconst_reg(3, 30);
        iconst_reg2.gen(sAssambler);
        TokenInstr_icmp_reg iconst_cmp_1 = new TokenInstr_icmp_reg(3, 1,2);
        iconst_cmp_1.gen(sAssambler);



        TokenInstr_iadd_reg iadd_reg = new TokenInstr_iadd_reg(3, 1,2);
        iadd_reg.gen(sAssambler);

        TokenInstr_isub_reg isub_reg = new TokenInstr_isub_reg(3, 1,2);
        isub_reg.gen(sAssambler);


        TokenInstr_idiv_reg idiv_reg = new TokenInstr_idiv_reg(3, 1,2);
        idiv_reg.gen(sAssambler);

        TokenInstr_imult_reg imult_reg = new TokenInstr_imult_reg(3, 1,2);
        imult_reg.gen(sAssambler);



*/






        TokenInstr_halt iconst_halt = new TokenInstr_halt();
        iconst_halt.gen(sAssambler);


        

        
        
        // sAssambler.gen(new TokenInstr("icmp_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "3"),new TokenInstr("", ParserTypes.PARSER_INT, "1"), new TokenInstr("", ParserTypes.PARSER_INT, "2"));
        // instruction_isub_reg

        // TokenInstr callHalt = new TokenInstr("halt", 0);
        // sAssambler.gen(callHalt);

    }

    static void generateTest_DIV_MULT_LABEL_CALL_LABEL(Assambler sAssambler) {
        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 6;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);
        

        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "10"));
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "2"),
                new TokenInstr("", ParserTypes.PARSER_INT, "10"));
        // init register load operation result
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "3"),
                new TokenInstr("", ParserTypes.PARSER_INT, "0"));
        // sAssambler.gen(new TokenInstr("isub_reg", 0), new TokenInstr("",
        // ParserTypes.PARSER_INT, "3"),new TokenInstr("", ParserTypes.PARSER_INT,
        // "1"),new TokenInstr("", ParserTypes.PARSER_INT, "2"));
        // sAssambler.gen(new TokenInstr("imult_reg", 0), new TokenInstr("",
        // ParserTypes.PARSER_INT, "3"),new TokenInstr("", ParserTypes.PARSER_INT,
        // "1"),new TokenInstr("", ParserTypes.PARSER_INT, "2"));
        // sAssambler.gen(new TokenInstr("idiv_reg", 0), new TokenInstr("",
        // ParserTypes.PARSER_INT, "3"),new TokenInstr("", ParserTypes.PARSER_INT,
        // "1"),new TokenInstr("", ParserTypes.PARSER_INT, "2"));
        sAssambler.gen(new TokenInstr("icmp_reg", 0),
                 new TokenInstr("", ParserTypes.PARSER_INT, "3"),
                new TokenInstr("", ParserTypes.PARSER_INT, "1"), 
                new TokenInstr("", ParserTypes.PARSER_INT, "2"));
        // instruction_isub_reg

        TokenInstr callHalt = new TokenInstr("halt", 0);
        sAssambler.gen(callHalt);

    }

    static void generateTest_FOR_LABEL_CALL_LABEL(Assambler sAssambler) {

        TokenInstr function_LABEL = new TokenInstr("label_start", 0);
        sAssambler.def__LABEL(function_LABEL);
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));

        sAssambler.gen(new TokenInstr("iadd_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "3"),
                new TokenInstr("", ParserTypes.PARSER_INT, "2"), new TokenInstr("", ParserTypes.PARSER_INT, "3"));

        // sAssambler.gen(new TokenInstr("branch_reg", 0), new TokenInstr("",
        // ParserTypes.PARSER_STRING_CALL_LABEL, "label_start"));

        sAssambler.gen(new TokenInstr("ilt_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "4"),
                new TokenInstr("", ParserTypes.PARSER_INT, "3"), new TokenInstr("", ParserTypes.PARSER_INT, "1"));

        sAssambler.gen(new TokenInstr("branch_false", 0), new TokenInstr("", ParserTypes.PARSER_INT, "4"),
                new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, "label_start"));

        sAssambler.gen(new TokenInstr("halt", 0));

        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 6;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);

        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "10"));
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "2"),
                new TokenInstr("", ParserTypes.PARSER_INT, "1"));
        // init register
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "3"),
                new TokenInstr("", ParserTypes.PARSER_INT, "0"));
        // init bool register
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "4"),
                new TokenInstr("", ParserTypes.PARSER_INT, "0"));

        TokenInstr branchtoken = new TokenInstr("branch_reg", 0);

        TokenInstr branchtokenlabel = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, "label_start");
        sAssambler.gen(branchtoken, branchtokenlabel);
        TokenInstr callHalt = new TokenInstr("halt", 0);
        sAssambler.gen(callHalt);

    }

    static void generateTestLABEL_CALL_LABEL(Assambler sAssambler) {

        TokenInstr function_LABEL = new TokenInstr("label_start", 0);
        sAssambler.def__LABEL(function_LABEL);
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));
        // iconst r3 31415
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "2"),
                new TokenInstr("", ParserTypes.PARSER_INT, "31415"));
        // iconst r3 111131415
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "3"),
                new TokenInstr("", ParserTypes.PARSER_INT, "11"));
        // register[r1] = (register[r2]>=register[r3])
        sAssambler.gen(new TokenInstr("ilt_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "2"), new TokenInstr("", ParserTypes.PARSER_INT, "3"));
        // sAssambler.gen(new TokenInstr("branch_reg", 0), new TokenInstr("",
        // ParserTypes.PARSER_STRING_CALL_LABEL, "label_start"));
        sAssambler.gen(new TokenInstr("branch_false", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, "label_start"));

        sAssambler.gen(new TokenInstr("halt", 0));

        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 3;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);
        TokenInstr branchtoken = new TokenInstr("branch_reg", 0);

        TokenInstr branchtokenlabel = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, "label_start");
        sAssambler.gen(branchtoken, branchtokenlabel);
        TokenInstr callHalt = new TokenInstr("halt", 0);
        sAssambler.gen(callHalt);

    }

    static void addFuncion(String name, Assambler sAssambler) {
        TokenInstr functionHelloArgs = new TokenInstr(name, 0);
        int args = 2;
        int locals = 2;
        sAssambler.defFUNCTION(functionHelloArgs, args, locals);
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "3"),
                new TokenInstr("", ParserTypes.PARSER_INT, "31415"));
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "4"),
                new TokenInstr("", ParserTypes.PARSER_INT, "111131415"));
        sAssambler.gen(new TokenInstr("iadd_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "3"), new TokenInstr("", ParserTypes.PARSER_INT, "4"));
        sAssambler.gen(new TokenInstr("return", 0));

    }

    /*
     * iconst r1 31212 iconst r1 4112 f(r1, r2)
     */
    static void addFuncionSumFunctionArgs(String name, Assambler sAssambler) {
        TokenInstr functionHelloArgs = new TokenInstr(name, 0);
        int args = 2;
        int locals = 2;
        sAssambler.defFUNCTION(functionHelloArgs, args, locals);
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "666"));
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "2"),
                new TokenInstr("", ParserTypes.PARSER_INT, "666666"));

        sAssambler.gen(new TokenInstr("iadd_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "0"),
                new TokenInstr("", ParserTypes.PARSER_INT, "1"), new TokenInstr("", ParserTypes.PARSER_INT, "2"));
        sAssambler.gen(new TokenInstr("return", 0));

    }

    static void generateTestCoderegister(Assambler sAssambler) {
        /*
         * f(inyt a, int b){ print a};
         */
        // addFuncionSumFunctionArgs("hellofn_args", sAssambler);
        // addFuncion("hellofn_args_1", sAssambler);

        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        int args = 0;
        int locals = 2;
        sAssambler.defFUNCTION(functionDECLMain, args, locals);
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"),
                new TokenInstr("", ParserTypes.PARSER_INT, "31415"));
        sAssambler.gen(new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT, "2"),
                new TokenInstr("", ParserTypes.PARSER_INT, "111131415"));
        sAssambler.gen(new TokenInstr("call", 0), new TokenInstr("", ParserTypes.PARSER_CALL, "hellofn_args"));
        // sAssambler.gen(new TokenInstr("call", 0), new TokenInstr("",
        // ParserTypes.PARSER_CALL, "hellofn_args_1"));
        TokenInstr callHalt = new TokenInstr("halt", 0);
        sAssambler.gen(callHalt);

    }

    static void generateTestCode1(Assambler sAssambler) {

        TokenInstr functionHelloArgs = new TokenInstr("hellofn_args", 0);
        int args = 2;
        int locals = 2;
        /*
         * f(inyt a, int b){ print a};
         */
        sAssambler.defFUNCTION(functionHelloArgs, args, locals);
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));
        sAssambler.gen(new TokenInstr("iconst", 0), new TokenInstr("", ParserTypes.PARSER_INT, "314"));
        sAssambler.gen(new TokenInstr("return", 0));

        // sAssambler.gen(new TokenInstr("load", 0), new TokenInstr("",
        // ParserTypes.PARSER_INT, "1"));

        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        sAssambler.defFUNCTION(functionDECLMain, 0, 0);

        sAssambler.gen(new TokenInstr("call", 0), new TokenInstr("", ParserTypes.PARSER_CALL, "hellofn_args"));
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));
        TokenInstr callHalt = new TokenInstr("halt", 0);
        sAssambler.gen(callHalt);
    }

    static void generateTestCode(Assambler sAssambler) {

        TokenInstr functionHelloArgs = new TokenInstr("hellofn_args", 0);
        int args = 2;
        int locals = 2;
        /*
         * f(inyt a, int b){ print a};
         */
        sAssambler.defFUNCTION(functionHelloArgs, args, locals);
        sAssambler.gen(new TokenInstr("load", 0), new TokenInstr("", ParserTypes.PARSER_INT, "0"));
        sAssambler.gen(new TokenInstr("load", 0), new TokenInstr("", ParserTypes.PARSER_INT, "1"));
        sAssambler.gen(new TokenInstr("print", 0), new TokenInstr("", ParserTypes.PARSER_STRING, "mistring"));
        sAssambler.gen(new TokenInstr("return", 0));
        /*
         * main(){ int i = 12; int b = 1222; hellofn_args(i,b); }
         */
        TokenInstr functionDECLMain = new TokenInstr("main", 0);
        sAssambler.defFUNCTION(functionDECLMain, 0, 0);
        sAssambler.gen(new TokenInstr("iload", 0), new TokenInstr("iload", ParserTypes.PARSER_INT, "12"));
        sAssambler.gen(new TokenInstr("iload", 0), new TokenInstr("iload", ParserTypes.PARSER_INT, "1222"));

        // una llamada a metodo implica :
        // buscar en el pool el metodo , encontrar su posicion y grabarlo en los
        // bytes[]code
        TokenInstr loadscall = new TokenInstr("call", 0);
        TokenInstr callloads = new TokenInstr("", ParserTypes.PARSER_CALL, "hellofn_args");
        sAssambler.gen(loadscall, callloads);

        // TokenInstr loadscall2 = new TokenInstr("call", 0);
        // TokenInstr callloads2 = new TokenInstr("", ParserTypes.PARSER_CALL,
        // "hellofn_1");
        // sAssambler.gen(loadscall2, callloads2);

        TokenInstr callHalt = new TokenInstr("halt", 0);
        sAssambler.gen(callHalt);

    }

}