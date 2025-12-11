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

class ParserTypes {
    public static final int PARSER_INT = 1;
    public static final int PARSER_CHAR = 2;
    public static final int PARSER_STRING = 3;
    public static final int PARSER_CALL = 4;
    public static final int PARSER_FUNCTION = 5;
    public static final int PARSER_RETURN = 6;

    public static final int PARSER_REG = 6;
    public static final int PARSER_STRING_CALL_LABEL = 7;
}

class TokenInstr {

    String name;
    int type;
    String text;

    TokenInstr(String name, int type) {
        this.name = name;
        this.type = type;
    }

    TokenInstr(String name, int type, String text) {
        this.name = name;
        this.type = type;
        this.text = text;
    }

    TokenInstr() {
    }
}

/**
 * ITokenInstr
 * 
 * 
 * 
 */
interface ITokenInstr {
    static final String iCONST_REG_ITOKEN_INSTRUCTION = "iconst_reg";
    static final String iCMP_REG_ITOKEN_INSTRUCTION = "icmp_reg";
    static final String iADD_REG_ITOKEN_INSTRUCTION = "iadd_reg";
    static final String iSUB_REG_ITOKEN_INSTRUCTION = "isub_reg";
    static final String iDIV_REG_ITOKEN_INSTRUCTION = "idiv_reg";
    static final String iMULT_REG_ITOKEN_INSTRUCTION = "imult_reg";
    static final String iHALT_ITOKEN_INSTRUCTION = "halt";
    static final String SHR_REG_ITOKEN_INSTRUCTION = "shr_reg";

    static final String lhr32_REG_ITOKEN_INSTRUCTION = "lhr32_reg";
    static final String shr64_REG_ITOKEN_INSTRUCTION = "shr64_reg";
    static final String lhr64_REG_ITOKEN_INSTRUCTION = "lhr64_reg";
    static final String or32_REG_ITOKEN_INSTRUCTION = "or32_reg";
    static final String or64_REG_ITOKEN_INSTRUCTION = "or64_reg";
    static final String xor32_REG_ITOKEN_INSTRUCTION = "xor32_reg";
    static final String xor64_REG_ITOKEN_INSTRUCTION = "xor64_reg";
    static final String and32_REG_ITOKEN_INSTRUCTION = "and32_reg";
    static final String and64_REG_ITOKEN_INSTRUCTION = "and64_reg";

    static final String IINC_REG_ITOKEN_INSTRUCTION = "iinc_reg";
    static final String IDEC_REG_ITOKEN_INSTRUCTION = "idec_reg";

    static final String BRANCH_true_ITOKEN_INSTRUCTION = "branch_true";

    static final String BRANCH_false_ITOKEN_INSTRUCTION = "branch_false";
    static final String ifeq_reg_ITOKEN_INSTRUCTION = "ifeq_reg";
    static final String nifeq_reg_ITOKEN_INSTRUCTION = "nifeq_reg";
    static final String le_reg_ITOKEN_INSTRUCTION = "le_reg";
    static final String lt_reg_ITOKEN_INSTRUCTION = "lt_reg";
    static final String ge_reg_ITOKEN_INSTRUCTION = "ge_reg";
    static final String gt_reg_ITOKEN_INSTRUCTION = "gt_reg";

    

    /*
     * new Instruction("shr_reg", instruction_shr32_reg, REG, INT), new
     * Instruction("lhr32_reg", instruction_shr32_reg, REG, INT), new
     * Instruction("shr64_reg", instruction_shr32_reg, REG, INT), new
     * Instruction("lhr64_reg", instruction_shr32_reg, REG, INT),
     */

    /*
     * new Instruction("or32_reg", instruction_shr32_reg, REG, REG, REG), new
     * Instruction("or64_reg", instruction_shr32_reg, REG, REG, REG), new
     * Instruction("xor32_reg", instruction_shr32_reg, REG, REG, REG), new
     * Instruction("xor64_reg", instruction_shr32_reg, REG, REG, REG),
     */

    void gen(Assambler asambler);

}

// new TokenInstr("iconst_reg", 0), new TokenInstr("", ParserTypes.PARSER_INT,
// "1"),new TokenInstr("", ParserTypes.PARSER_INT, "10")
class TokenInstr_iconst_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_iconst_reg(int reg, int value) {
        tokenInstr = new TokenInstr[3];

        tokenInstr[0] = new TokenInstr(ITokenInstr.iCONST_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(value));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2]);

    }
}

class TokenInstr_icmp_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_icmp_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.iCMP_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_halt implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_halt() {
        tokenInstr = new TokenInstr[1];
        tokenInstr[0] = new TokenInstr(ITokenInstr.iHALT_ITOKEN_INSTRUCTION, 0);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0]);

    }
}

class TokenInstr_iadd_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_iadd_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.iADD_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_isub_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_isub_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.iSUB_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_idiv_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_idiv_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.iDIV_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_imult_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_imult_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.iMULT_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

// instruction_ishr_reg

class TokenInstr_shr_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_shr_reg(int regret, int reg0, int numOffsets) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.SHR_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(numOffsets));
    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

/*
 * new Instruction("shr_reg", instruction_shr32_reg, REG, INT), new
 * Instruction("lhr32_reg", instruction_shr32_reg, REG, INT), new
 * Instruction("shr64_reg", instruction_shr32_reg, REG, INT), new
 * Instruction("lhr64_reg", instruction_shr32_reg, REG, INT),
 */

class TokenInstr_lhr32_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_lhr32_reg(int regret, int reg0, int numOffsets) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.lhr32_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(numOffsets));
    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_shr64_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_shr64_reg(int regret, int reg0, int numOffsets) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.shr64_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(numOffsets));
    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_lhr64_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_lhr64_reg(int regret, int reg0, int numOffsets) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.lhr64_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(numOffsets));
    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

/*
 * new Instruction("or32_reg", instruction_shr32_reg, REG, REG, REG), new
 * Instruction("or64_reg", instruction_shr32_reg, REG, REG, REG), new
 * Instruction("xor32_reg", instruction_shr32_reg, REG, REG, REG), new
 * Instruction("xor64_reg", instruction_shr32_reg, REG, REG, REG),
 * 
 * static final String and32_REG_ITOKEN_INSTRUCTION ="and32_reg"; static final
 * String and64_REG_ITOKEN_INSTRUCTION ="and64_reg";
 */

class TokenInstr_or32_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_or32_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.or32_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_or64_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_or64_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.or64_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_xor32_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_xor32_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.xor32_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_xor64_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_xor64_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.xor64_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_and32_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_and32_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.and32_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_and64_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, reg1 : opereands register
     */
    TokenInstr_and64_reg(int regret, int reg0, int reg1) {
        tokenInstr = new TokenInstr[4];

        tokenInstr[0] = new TokenInstr(ITokenInstr.and64_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg1));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}

class TokenInstr_iinc_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, : opereands register add 1 to reg0 and save the
     * newvalue in reg
     */
    TokenInstr_iinc_reg(int regret, int reg0) {
        tokenInstr = new TokenInstr[3];
        tokenInstr[0] = new TokenInstr(ITokenInstr.IINC_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2]);

    }
}

class TokenInstr_idec_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, : opereands register add 1 to reg0 and save the
     * newvalue in reg
     */
    TokenInstr_idec_reg(int regret, int reg0) {
        tokenInstr = new TokenInstr[3];
        tokenInstr[0] = new TokenInstr(ITokenInstr.IDEC_REG_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(reg0));

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2]);

    }
}

class TokenInstr_branch_true implements ITokenInstr {
    TokenInstr[] tokenInstr;

    /*
     * reg : return register reg0, : opereands register add 1 to reg0 and save the
     * newvalue in reg
     */
    TokenInstr_branch_true(int regret, String labelName) {
        tokenInstr = new TokenInstr[3];
        tokenInstr[0] = new TokenInstr(ITokenInstr.BRANCH_true_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2]);

    }
}

class TokenInstr_branch_false implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_branch_false(int regret, String labelName) {
        tokenInstr = new TokenInstr[3];
        tokenInstr[0] = new TokenInstr(ITokenInstr.BRANCH_false_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(regret));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2]);

    }
}













// compare two registers, if equal go to the initail address of branch
// the signature ifeq(r0, r1, labelanme)
class TokenInstr_ifeq_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_ifeq_reg(int r0, int r1, String labelName) {
        tokenInstr = new TokenInstr[4];
        tokenInstr[0] = new TokenInstr(ITokenInstr.ifeq_reg_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r0));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r1));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}
class TokenInstr_nifeq_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_nifeq_reg(int r0, int r1, String labelName) {
        tokenInstr = new TokenInstr[4];
        tokenInstr[0] = new TokenInstr(ITokenInstr.nifeq_reg_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r0));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r1));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}


// static final String le_reg_ITOKEN_INSTRUCTION = "le_reg";
// static final String lt_reg_ITOKEN_INSTRUCTION = "lt_reg";
// static final String ge_reg_ITOKEN_INSTRUCTION = "ge_reg";
// static final String gt_reg_ITOKEN_INSTRUCTION = "gt_reg";



class TokenInstr_le_reg_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_le_reg_reg(int r0, int r1, String labelName) {
        tokenInstr = new TokenInstr[4];
        tokenInstr[0] = new TokenInstr(ITokenInstr.le_reg_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r0));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r1));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}





class TokenInstr_lt_reg_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_lt_reg_reg(int r0, int r1, String labelName) {
        tokenInstr = new TokenInstr[4];
        tokenInstr[0] = new TokenInstr(ITokenInstr.lt_reg_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r0));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r1));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}



class TokenInstr_ge_reg_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_ge_reg_reg(int r0, int r1, String labelName) {
        tokenInstr = new TokenInstr[4];
        tokenInstr[0] = new TokenInstr(ITokenInstr.ge_reg_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r0));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r1));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}





class TokenInstr_gt_reg_reg implements ITokenInstr {
    TokenInstr[] tokenInstr;

    TokenInstr_gt_reg_reg(int r0, int r1, String labelName) {
        tokenInstr = new TokenInstr[4];
        tokenInstr[0] = new TokenInstr(ITokenInstr.gt_reg_ITOKEN_INSTRUCTION, 0);
        tokenInstr[1] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r0));
        tokenInstr[2] = new TokenInstr("", ParserTypes.PARSER_INT, Integer.toString(r1));
        tokenInstr[3] = new TokenInstr("", ParserTypes.PARSER_STRING_CALL_LABEL, labelName);

    }

    @Override
    public void gen(Assambler asambler) {
        asambler.gen(tokenInstr[0], tokenInstr[1], tokenInstr[2], tokenInstr[3]);

    }
}










class ByteCodeInterpreter {
    public static final int INT = 5;
    public static final int STRINGT = 6;
    public static final int CHAR = 7;
    public static final int REG = 8;

    public static class Instruction {
        String name;
        int[] type = new int[4];
        int nOperands;

        Instruction() {
        }

        Instruction(String name, int a) {
            this.name = name;
            type[0] = a;
            this.nOperands = 0;
        }

        Instruction(String name, int a, int b) {
            this.name = name;
            type[0] = a;
            type[1] = b;
            this.nOperands = 1;

        }

        Instruction(String name, int a, int b, int c) {
            this.name = name;
            type[0] = a; // opcode
            type[1] = b; // arg0
            type[2] = c; // arg1
            this.nOperands = 2;
        }

        Instruction(String name, int a, int b, int c, int d) {
            this.name = name;
            type[0] = a; // opcode
            type[1] = b; // arg0
            type[2] = c; // arg1
            type[3] = d; // arg1

            this.nOperands = 3;
        }
    }

    public static final int instruction_iadd = 0;
    public static int instruction_loadstring = 1;
    public static int instruction_cconst = 2;
    public static final int instruction_call = 3;
    public static final int instruction_halt = 4;
    public static final int instruction_return = 5;
    public static final int instruction_print = 6;

    public static final int instruction_iconst = 7;
    public static final int instruction_fconst = 22;
    public static final int instruction_dconst = 23;
    public static final int instruction_lconst = 24;

    public static final int instruction_isub = 8;
    public static final int instruction_iload = 9;
    public static final int instruction_load = 10; // load to stack from the funcion locals[] ie : load 0 ; load 1;
    public static final int instruction_label = 11;
    public static final int instruction_branch = 11;
    public static final int instruction_branch_false = 12;

    public static final int instruction_branch_true = 38;

    public static final int instruction_ilt = 13;
    public static final int instruction_ielt = 14;

    public static final int instruction_idiv_reg = 15;
    public static final int instruction_imult_reg = 16;
    public static final int instruction_isub_reg = 17;

    public static final int instruction_dcmp_reg = 18;
    public static final int instruction_fcmp_reg = 19;
    public static final int instruction_lcmp_reg = 20;
    public static final int instruction_icmp_reg = 21;

    public static final int instruction_shr32_reg = 25;
    public static final int instruction_lhr32_reg = 26;
    public static final int instruction_shr64_reg = 27;
    public static final int instruction_lhr64_reg = 29;

    public static final int instruction_or32_reg = 30;
    public static final int instruction_or64_reg = 31;
    public static final int instruction_xor32_reg = 32;
    public static final int instruction_xor64_reg = 33;
    public static final int instruction_and32_reg = 34;
    public static final int instruction_and64_reg = 35;

    public static final int instruction_iinc_reg = 36;
    public static final int instruction_idec_reg = 37;
    public static final int instruction_ifeq_reg = 39;
    public static final int instruction_nifeq_reg = 40;
    public static final int instruction_lt_reg = 41;
    public static final int instruction_le_reg = 42;
    public static final int instruction_gt_reg = 43;
    public static final int instruction_ge_reg = 44;

    public static Instruction[] instruction = new Instruction[] { new Instruction("iadd", instruction_iadd, INT, INT),
            new Instruction("loadstring", instruction_loadstring, STRINGT),
            new Instruction("cconst", instruction_cconst, CHAR), new Instruction("iconst", instruction_iconst, INT),
            new Instruction("iadd", instruction_iadd), new Instruction("call", instruction_call, INT),
            new Instruction("return", instruction_return), new Instruction("halt", instruction_halt),
            new Instruction("print", instruction_print, INT), new Instruction("isub", instruction_isub, INT, INT),
            new Instruction("iload", instruction_iload, INT), new Instruction("load", instruction_load, INT),

            new Instruction("iadd_reg", instruction_iadd, REG, REG, REG),

            new Instruction("iconst_reg", instruction_iconst, REG, INT),
            new Instruction("fconst_reg", instruction_iconst, REG, INT),
            new Instruction("dconst_reg", instruction_iconst, REG, INT),
            new Instruction("lconst_reg", instruction_iconst, REG, INT),

            new Instruction("loadstring_reg", instruction_loadstring, STRINGT),
            new Instruction("cconst_reg", instruction_cconst, CHAR),

            new Instruction("call_reg", instruction_call, INT), new Instruction("return_reg", instruction_return),
            new Instruction("halt_reg", instruction_halt), new Instruction("print_reg", instruction_print, INT),
            new Instruction("isub_reg", instruction_isub, INT, INT, INT),
            new Instruction("iload_reg", instruction_iload, INT), new Instruction("load_reg", instruction_load, INT),

            new Instruction("label_reg", instruction_label, STRINGT),
            new Instruction("branch_reg", instruction_branch, STRINGT),
            new Instruction("branch_false", instruction_branch_false, REG, STRINGT),
            new Instruction("branch_true", instruction_branch_true, REG, STRINGT),

            new Instruction("ilt_reg", instruction_ilt, REG, REG, REG),

            new Instruction("idiv_reg", instruction_idiv_reg, REG, REG, REG),
            new Instruction("imult_reg", instruction_imult_reg, REG, REG, REG),
            new Instruction("isub_reg", instruction_isub_reg, REG, REG, REG),

            new Instruction("dcmp_reg", instruction_dcmp_reg, REG, REG, REG),
            new Instruction("fcmp_reg", instruction_fcmp_reg, REG, REG, REG),
            new Instruction("lcmp_reg", instruction_lcmp_reg, REG, REG, REG),
            new Instruction("icmp_reg", instruction_icmp_reg, REG, REG, REG),

            // bit operations

            new Instruction("shr_reg", instruction_shr32_reg, REG, INT),
            new Instruction("lhr32_reg", instruction_lhr32_reg, REG, INT),
            new Instruction("shr64_reg", instruction_shr64_reg, REG, INT),
            new Instruction("lhr64_reg", instruction_lhr64_reg, REG, INT),

            new Instruction("or32_reg", instruction_or32_reg, REG, REG, REG),
            new Instruction("or64_reg", instruction_or64_reg, REG, REG, REG),
            new Instruction("xor32_reg", instruction_xor32_reg, REG, REG, REG),
            new Instruction("xor64_reg", instruction_xor64_reg, REG, REG, REG),

            new Instruction("and32_reg", instruction_and32_reg, REG, REG, REG),
            new Instruction("and64_reg", instruction_and64_reg, REG, REG, REG),

            new Instruction("iinc_reg", instruction_iinc_reg, REG),
            new Instruction("idec_reg", instruction_idec_reg, REG),

            new Instruction("ifeq_reg", instruction_ifeq_reg, REG, REG, STRINGT),
            new Instruction("nifeq_reg", instruction_nifeq_reg, REG, REG, STRINGT),

            new Instruction("lt_reg", instruction_lt_reg, REG, REG, STRINGT),
            new Instruction("le_reg", instruction_le_reg, REG, REG, STRINGT),
            new Instruction("gt_reg", instruction_gt_reg, REG, REG, STRINGT),
            new Instruction("ge_reg", instruction_ge_reg, REG, REG, STRINGT),
    };
}

class LabelSymbol {
    int address;
    String name;
    int ip;

    public LabelSymbol(String name, int address, int ip) {
        this.address = address;
        this.name = name;
        this.ip = ip;
    }

    public LabelSymbol(String name) {

        this.name = name;

    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LabelSymbol && name.equals(((LabelSymbol) o).name);
    }
}

class FunctionSymbol {
    int id;
    int address;
    String name;
    int nlocals;
    int nargs;
    Object[] locals;

    FunctionSymbol(String name) {
        this.name = name;
    }

    public FunctionSymbol(String name, int id, int address, int nargs, int nlocals) {
        this.address = address;
        this.id = id;
        this.nlocals = nlocals;
        this.nargs = nargs;
        this.name = name;
        this.address = address;
        this.locals = new Object[nlocals];
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FunctionSymbol && name.equals(((FunctionSymbol) o).name);
    }
}

class Assambler {
    FunctionSymbol mainEntryPoint;
    Map<String, Object> constantPoolMap = new HashMap<String, Object>();
    List<FunctionSymbol> functionPoolList = new ArrayList<FunctionSymbol>();
    List<LabelSymbol> labelPoolList = new ArrayList<LabelSymbol>();
    List<Object> poolObjects = new ArrayList<Object>();
    Map<String, Integer> instructionNames = new HashMap<String, Integer>();
    byte[] code = new byte[1024];
    int ip;

    Assambler(ByteCodeInterpreter.Instruction[] instructions) {
        for (int i = 0; i < instructions.length; i++) {
            instructionNames.put(instructions[i].name, instructions[i].type[0]);
        }

        ip = 0;
    }

    public void gen(TokenInstr tokenInstr) {
        Integer opcodeInt = instructionNames.get(tokenInstr.name);
        int iraw = opcodeInt.intValue();
        byte op = (byte) (iraw & 0xff);
        code[ip] = op;
        ip++;
    }

    public void defFUNCTION(TokenInstr tokenInstr, int args, int nlocals) {
        String name = tokenInstr.name;

        FunctionSymbol fs = new FunctionSymbol(name, 0, ip, args, nlocals);

        if (name == "main") {
            this.mainEntryPoint = fs;
        }

        // String name, int id, int address, int nlocals
        if (functionPoolList.contains(fs)) {
            functionPoolList.indexOf(fs);
        } else {
            functionPoolList.add(fs);
        }

    }

    public void def__LABEL(TokenInstr tokenInstr) {
        String name = tokenInstr.name;
        LabelSymbol label = new LabelSymbol(name, 0, ip);
        if (labelPoolList.contains(label)) {
            labelPoolList.indexOf(label);
        } else {
            labelPoolList.add(label);
        }

    }

    public void def__LABEL(TokenInstr tokenInstr, int address) {
        String name = tokenInstr.name;
        LabelSymbol label = new LabelSymbol(name, address, ip);

        if (labelPoolList.contains(label)) {
            labelPoolList.indexOf(label);
        } else {
            labelPoolList.add(label);
        }

    }

    public void genOperand(TokenInstr tokenInstr) {
        String textContent = tokenInstr.text;
        int v = 0;
        switch (tokenInstr.type) {
        // case TokenInstr.Parser.PARSER_INT:
        case ParserTypes.PARSER_INT:
            v = Integer.parseInt(textContent);
            break;
        case ParserTypes.PARSER_CHAR:
            v = (int) textContent.charAt(0);
            break;
        case ParserTypes.PARSER_STRING:
            v = getPoolIndex(textContent);
            break;
        case ParserTypes.PARSER_STRING_CALL_LABEL:
            v = getLabelIndex(textContent);
            break;
        case ParserTypes.PARSER_CALL:
            v = getPoolFuncionIndex(textContent);
            break;
        default:
            break;
        }

        writeInt(code, ip, v);
        ip += 4;

    }

    // call_label
    int getLabelIndex(String text) {
        boolean hit = labelPoolList.contains(new LabelSymbol(text));
        int idx = -1;
        if (hit) {
            idx = labelPoolList.indexOf(new LabelSymbol(text));
        } else {
            labelPoolList.add(new LabelSymbol(text));
            idx = labelPoolList.size() - 1;
        }
        return idx;

    }

    int getPoolFuncionIndex(String text) {
        boolean hit = functionPoolList.contains(new FunctionSymbol(text));
        int idx = -1;
        if (hit) {
            idx = functionPoolList.indexOf(new FunctionSymbol(text));
        } else {
            poolObjects.add(text);
            idx = functionPoolList.size() - 1;
        }
        return idx;

    }

    int getPoolIndex(String text) {
        boolean hit = poolObjects.contains(text);
        int idx = -1;
        if (hit) {
            idx = poolObjects.indexOf(text);
        } else {
            poolObjects.add(text);
            idx = poolObjects.size() - 1;
        }
        return idx;

    }

    public int getFunctionIndex(String name) {
        return functionPoolList.indexOf(new FunctionSymbol(name));
    }

    public static void writeInt(byte[] bytes, int index, int value) {
        bytes[index + 0] = (byte) ((value >> (8 * 3)) & 0xFF); // get highest byte
        bytes[index + 1] = (byte) ((value >> (8 * 2)) & 0xFF);
        bytes[index + 2] = (byte) ((value >> (8 * 1)) & 0xFF);
        bytes[index + 3] = (byte) (value & 0xFF);
    }

    public static int getInt(byte[] memory, int index) {
        int b1 = memory[index++] & 0xFF; // mask off sign-extended bits
        int b2 = memory[index++] & 0xFF;
        int b3 = memory[index++] & 0xFF;
        int b4 = memory[index++] & 0xFF;
        int word = b1 << (8 * 3) | b2 << (8 * 2) | b3 << (8 * 1) | b4;
        return word;
    }

    public void gen(TokenInstr tokenInstr, TokenInstr tokenInstrB) {
        gen(tokenInstr);
        genOperand(tokenInstrB);
    }

    public void gen(TokenInstr tokenInstr, TokenInstr tokenInstrB, TokenInstr tokenInstrC) {

        gen(tokenInstr, tokenInstrB);
        genOperand(tokenInstrC);
    }

    public void gen(TokenInstr tokenInstr, TokenInstr tokenInstrB, TokenInstr tokenInstrC, TokenInstr tokenInstrD) {
        gen(tokenInstr, tokenInstrB, tokenInstrC);
        genOperand(tokenInstrD);
    }

}

class Dissamber {
    Assambler assambler;
    int currentIP;

    Dissamber(Assambler assambler) {
        this.assambler = assambler;

    }

    void disassemble() {
        byte[] bytecode = assambler.code;
        int sizetotal = assambler.ip;
        this.currentIP = 0;
        while (currentIP < sizetotal) {

            this.currentIP = disassembleInstruction(this.currentIP);
            System.out.println(" ");

        }
    }

    int disassembleInstruction(int ip) {
        byte opcode = this.assambler.code[ip];
        // las instrucciones son ç lo comun entre Assambler y Disampler
        ByteCodeInterpreter.Instruction instruction = ByteCodeInterpreter.instruction[opcode];

        int n = instruction.nOperands;
        if (n == 0) {

            return ip++;
        }
        ip++;
        System.out.print(" OP:" + instruction.name);
        List<Object> instOperandsList = new ArrayList<Object>();
        for (int i = 1; i <= n; i++) {
            // saco el int
            int operand = Assambler.getInt(this.assambler.code, ip);

            switch (instruction.type[i]) {
            case ByteCodeInterpreter.STRINGT:
                String operandContent = (String) this.assambler.poolObjects.get(operand);
                System.out.print(" " + operandContent);
                ip += 4;
                break;

            case ByteCodeInterpreter.CHAR:
                char c = (char) operand;
                System.out.print(" " + c);

                ip += 4;
                break;
            case ByteCodeInterpreter.INT:
                int ci = (Integer) operand;
                System.out.print(" " + ci);

                ip += 4;
                break;
            // emitCode()
            default:
                break;

            }
        }
        return ip;

    }
}

class InterpreterStackBase {
    Assambler assambler;
    Dissamber dissamber;
    StackFrame[] stackFrame;
    int fp;

    class StackFrame {
        int addrReturn;

        FunctionSymbol sym;

        StackFrame() {
        }
    }

    int ip;
    byte[] code;

    InterpreterStackBase(Assambler assambler, Dissamber dissamber) {
        this.assambler = assambler;
        this.dissamber = dissamber;
        this.ip = 0;
        code = assambler.code;

    }

    public void exec() {
        stackFrame = new StackFrame[1024];
        fp = 0;
        FunctionSymbol fs = this.assambler.mainEntryPoint;
        StackFrame sFrame = new StackFrame();
        sFrame.addrReturn = fs.address;
        sFrame.sym = fs;
        stackFrame[fp] = sFrame;
        fp++;
        ip = fs.address;
        cpu();

    }

    void call(Object[] operands, int sp, int idfunc) {
        FunctionSymbol fs = assambler.functionPoolList.get(idfunc);
        fs.locals[0] = operands[sp - 1];
        fs.locals[1] = operands[sp - 2];
        StackFrame newFrame = new StackFrame();
        newFrame.addrReturn = ip;
        newFrame.sym = fs;

        stackFrame[fp++] = newFrame;
        ip = fs.address;
    }

    void cpu() {
        short opcode = code[ip];
        Object[] operands = new Object[1024];
        int sp = 0;
        while (opcode != ByteCodeInterpreter.instruction_halt) {
            ip++;
            switch (opcode) {
            case ByteCodeInterpreter.instruction_call:
                int idxfn = getIntFromByteCode(code, ip);
                ip += 4;
                call(operands, sp, idxfn);
                break;
            case ByteCodeInterpreter.instruction_return:
                fp--;
                StackFrame frame = stackFrame[fp];

                ip = frame.addrReturn;
                break;
            case ByteCodeInterpreter.instruction_iload:
                System.out.println(".instruction_iload");
                int iloadnum = getIntFromByteCode(code, ip);
                operands[sp] = iloadnum;
                sp += 1;
                ip += 4;
                break;
            case ByteCodeInterpreter.instruction_load:
                System.out.println(".instruction_load");
                int loadnum = getIntFromByteCode(code, ip);
                operands[sp] = stackFrame[fp - 1].sym.locals[loadnum];
                sp += 1;
                ip += 4;
                break;
            case ByteCodeInterpreter.instruction_print:
                System.out.println(operands[sp - 1]);
                sp -= 1;

                // System.out.println("INST_PRIM");
                ip += 4;
                break;
            case ByteCodeInterpreter.instruction_iconst:
                // System.out.println(operands[sp--]);

                int iconstad = getIntFromByteCode(code, ip);
                System.out.println("INST_iconst " + iconstad);
                operands[sp] = iconstad;
                sp += 1;
                ip += 4;
                break;
            case ByteCodeInterpreter.instruction_iadd:
                System.out.println("iadd");
                iadd(operands, sp);
                sp += 1;

                break;
            case ByteCodeInterpreter.instruction_isub:
                System.out.println("iadd");
                iadd(operands, sp);
                sp += 1;

                break;

            default:
                break;
            }
            opcode = code[ip];
        }

    }

    void iadd(Object[] operands, int sp) {
        System.out.print("iadd ");
        System.out.print(operands[sp - 2] + " + ");
        System.out.print(operands[sp - 1] + " = ");
        int iasub = (Integer) operands[sp - 2];
        int ibsub = (Integer) operands[sp - 1];
        operands[sp] = iasub + ibsub;
        System.out.print(operands[sp] + " ");
        System.out.println("");

    }

    void isub(Object[] operands, int sp) {
        System.out.print("isub ");
        System.out.print(operands[sp - 2] + " - ");
        System.out.print(operands[sp - 1] + " = ");
        int iasub = (Integer) operands[sp - 2];
        int ibsub = (Integer) operands[sp - 1];
        operands[sp] = iasub - ibsub;
        System.out.print(operands[sp] + " ");
        System.out.println("");
    }

    int getIntFromByteCode(byte[] code, int ip) {
        int b1 = code[ip++] & 0xFF; // mask off sign-extended bits
        int b2 = code[ip++] & 0xFF;
        int b3 = code[ip++] & 0xFF;
        int b4 = code[ip++] & 0xFF;
        int word = b1 << (8 * 3) | b2 << (8 * 2) | b3 << (8 * 1) | b4;
        return word;
    }

}

class StackFrameRegister {
    FunctionSymbol fs;
    Object[] registers;
    int returnAddr;

    StackFrameRegister(FunctionSymbol fs) {
        this.fs = fs;
        int nregs = this.fs.nlocals + this.fs.nargs;
        this.registers = new Object[nregs];

    }
}

class InterpreterRegisterBase {
    StackFrameRegister[] stackregister;
    int fp;
    int ip;
    Assambler assambler;
    Dissamber dissamber;
    byte[] code;

    InterpreterRegisterBase(Assambler assambler, Dissamber dissamber) {
        this.stackregister = new StackFrameRegister[1024];
        this.assambler = assambler;
        this.dissamber = dissamber;
        this.fp = 0;
        this.code = this.assambler.code;

    }

    void exec() {
        FunctionSymbol fsmain = this.assambler.mainEntryPoint;
        StackFrameRegister mainFrame = new StackFrameRegister(fsmain);
        mainFrame.returnAddr = fsmain.address;
        int nregs = mainFrame.fs.nargs + mainFrame.fs.nlocals + 1;
        mainFrame.registers = new Object[nregs];
        stackregister[fp] = mainFrame;
        fp++;
        ip = mainFrame.fs.address;
        cpu();

    }

    void cpu() {

        short opcode = code[ip];
        while (opcode != ByteCodeInterpreter.instruction_halt) {
            ip++;
            Object[] registers = stackregister[fp - 1].registers;
            switch (opcode) {
            case ByteCodeInterpreter.instruction_call:
                int idxfun = getIntFromByteCode(code, ip);
                ip += 4;
                callfunctionRegister(idxfun);
                break;
            case ByteCodeInterpreter.instruction_return:
                fp--;
                StackFrameRegister oldFrame = stackregister[fp];
                // oldFrame.registers[0] = registers[0];
                ip = oldFrame.returnAddr;

                break;
            case ByteCodeInterpreter.instruction_halt:

                break;
            case ByteCodeInterpreter.instruction_print:
                System.out.println("instruction_print");
                ip += 4;
                break;
            case ByteCodeInterpreter.instruction_iconst:

                int ireg = getIntFromByteCode(code, ip);
                ip += 4;
                int iconstnum = getIntFromByteCode(code, ip);
                ip += 4;
                System.out.println("instruction_iconst" + ireg + " " + iconstnum);
                registers[ireg] = iconstnum;

                break;
            case ByteCodeInterpreter.instruction_fconst:

                int freg = getIntFromByteCode(code, ip);
                ip += 4;
                int fconstnum = getIntFromByteCode(code, ip);
                ip += 4;
                System.out.println("instruction_iconst" + freg + " " + fconstnum);
                registers[freg] = fconstnum;

                break;
            case ByteCodeInterpreter.instruction_dconst:

                int dreg = getIntFromByteCode(code, ip);
                ip += 4;
                int dconstnum = getIntFromByteCode(code, ip);
                ip += 4;
                System.out.println("instruction_iconst" + dreg + " " + dconstnum);
                registers[dreg] = dconstnum;

                break;
            case ByteCodeInterpreter.instruction_lconst:

                int lreg = getIntFromByteCode(code, ip);
                ip += 4;
                int lconstnum = getIntFromByteCode(code, ip);
                ip += 4;
                System.out.println("instruction_iconst" + lreg + " " + lconstnum);
                registers[lreg] = lconstnum;

                break;
            case ByteCodeInterpreter.instruction_iadd:

                int airet = getIntFromByteCode(code, ip);
                ip += 4;
                int r1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r2 = getIntFromByteCode(code, ip);
                ip += 4;

                int inumA = (Integer) registers[r1];
                int inumB = (Integer) registers[r2];

                registers[airet] = inumA + inumB;
                System.out.println("instruction_iadd " + registers[airet] + " = " + inumA + " " + inumB);
                break;
            case ByteCodeInterpreter.instruction_branch:
                System.out.println("instruction_branch");
                int idxlabel = getIntFromByteCode(code, ip);

                ip += 4;
                callLabel(idxlabel);

                break;

            case ByteCodeInterpreter.instruction_ilt:
                int rrtlt = getIntFromByteCode(code, ip);
                ip += 4;
                int rilt1 = getIntFromByteCode(code, ip);
                ip += 4;
                int rilt2 = getIntFromByteCode(code, ip);
                ip += 4;

                int iltnumA = (Integer) registers[rilt1];
                int iltnumB = (Integer) registers[rilt2];
                // System.out.println("instruction_iadd" + (Integer)rrtlt + " " + rilt1 + " " +
                // rilt2);
                registers[rrtlt] = (iltnumA > iltnumB) ? 1 : 0;

                break;
            case ByteCodeInterpreter.instruction_ielt:
                int rrtelt = getIntFromByteCode(code, ip);
                ip += 4;
                int rielt1 = getIntFromByteCode(code, ip);
                ip += 4;
                int rielt2 = getIntFromByteCode(code, ip);
                ip += 4;

                int ieltnumA = (Integer) registers[rielt1];
                int ieltnumB = (Integer) registers[rielt2];
                // System.out.println("instruction_iadd" + (Integer)rrtlt + " " + rilt1 + " " +
                // rilt2);
                registers[rrtelt] = (ieltnumA >= ieltnumB) ? 1 : 0;

                break;
            case ByteCodeInterpreter.instruction_branch_false:
                int rrbltf = getIntFromByteCode(code, ip);
                ip += 4;

                int idxlabel_brf = getIntFromByteCode(code, ip);
                ip += 4;
                int idec = (Integer) registers[rrbltf];
                if (idec == 0) {
                    callLabel(idxlabel_brf);
                }

                break;
            case ByteCodeInterpreter.instruction_branch_true:
                int rrbltt = getIntFromByteCode(code, ip);
                ip += 4;

                int idxlabel_brt = getIntFromByteCode(code, ip);
                ip += 4;
                int i_rrbltt = (Integer) registers[rrbltt];
                if (i_rrbltt == 0) {
                    callLabel(idxlabel_brt);
                }

                break;
            case ByteCodeInterpreter.instruction_isub_reg:
                int aisubret = getIntFromByteCode(code, ip);
                ip += 4;
                int risub1 = getIntFromByteCode(code, ip);
                ip += 4;
                int risub2 = getIntFromByteCode(code, ip);
                ip += 4;

                int isubnumA = (Integer) registers[risub1];
                int isubnumB = (Integer) registers[risub2];

                registers[aisubret] = isubnumA - isubnumB;
                System.out.println("instruction_isub " + registers[aisubret] + " = " + isubnumA + " - " + isubnumB);
                break;
            case ByteCodeInterpreter.instruction_imult_reg:
                int ai_imult_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_imult_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_imult_2 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_imult_numA = (Integer) registers[r_imult_1];
                int i_imult_numB = (Integer) registers[r_imult_2];
                System.out.println(
                        "instruction_imult " + i_imult_numA + "*" + i_imult_numB + " " + i_imult_numA * i_imult_numB);
                registers[ai_imult_et] = i_imult_numA * i_imult_numB;

                break;
            case ByteCodeInterpreter.instruction_idiv_reg:
                int ai_idiv_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_idiv_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_idiv_2 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_idiv_numA = (Integer) registers[r_idiv_1];
                int i_idiv_numB = (Integer) registers[r_idiv_2];
                System.out.println("instruction_idiv " + (Integer) ai_idiv_et + "/" + i_idiv_numA + " = "
                        + i_idiv_numA / i_idiv_numB);
                registers[ai_idiv_et] = i_idiv_numA / i_idiv_numB;

                break;
            case ByteCodeInterpreter.instruction_icmp_reg:
                int ai_icmp_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_icmp_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_icmp_2 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_icmp_A = (Integer) registers[r_icmp_1];
                int i_icmp_B = (Integer) registers[r_icmp_2];
                System.out.println("instruction_icmp_ " + " " + i_icmp_A + " icmp " + i_icmp_B);

                registers[ai_icmp_et] = i_icmp_A == i_icmp_B ? 1 : 0;

                break;
            case ByteCodeInterpreter.instruction_fcmp_reg:
                int ai_fcmp_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_fcmp_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_fcmp_2 = getIntFromByteCode(code, ip);
                ip += 4;

                float i_fcmp_A = (float) registers[r_fcmp_1];
                float i_fcmp_B = (float) registers[r_fcmp_2];
                System.out.println("instruction_icmp_ " + " " + i_fcmp_A + " icmp " + i_fcmp_B);

                registers[ai_fcmp_et] = i_fcmp_A == i_fcmp_B ? 1 : 0;

                break;

            case ByteCodeInterpreter.instruction_shr32_reg:
                System.out.println("instruction_ishr32_reg");
                int ai_shr_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_shr_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_shr_offset = getIntFromByteCode(code, ip);
                ip += 4;

                int unsignedbit = (int) registers[r_shr_1];

                System.out.println("instruction_ishr32_reg " + IntToBinaryString(unsignedbit, 2));

                unsignedbit = unsignedbit >> r_shr_offset;
                System.out.println("instruction_ishr32_reg " + IntToBinaryString(unsignedbit, 2));

                registers[ai_shr_et] = unsignedbit;

                break;
            case ByteCodeInterpreter.instruction_lhr32_reg:
                System.out.println("instruction_lshr32_reg");
                int ai_lhr_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_lhr_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_lhr_offset = getIntFromByteCode(code, ip);
                ip += 4;

                int lunsignedbit = (int) registers[r_lhr_1];

                System.out.println("instruction_ishr32_reg " + IntToBinaryString(lunsignedbit, 2));

                lunsignedbit = lunsignedbit << r_lhr_offset;
                System.out.println("instruction_ishr32_reg " + IntToBinaryString(lunsignedbit, 2));

                registers[ai_lhr_et] = lunsignedbit;

                break;
            case ByteCodeInterpreter.instruction_or32_reg:
                int ai_or32_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_or32_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_or32_2 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_or32_A = (Integer) registers[r_or32_1];
                int i_or32_B = (Integer) registers[r_or32_2];

                System.out.println("instruction_or32_reg " + IntToBinaryString(i_or32_A, 2));
                System.out.println("instruction_or32_reg " + IntToBinaryString(i_or32_B, 2));
                System.out.println("instruction_or32_reg " + " " + IntToBinaryString(i_or32_A | i_or32_B, 2));
                registers[ai_or32_et] = i_or32_A | i_or32_B;// ? 1 : 0;

                break;
            case ByteCodeInterpreter.instruction_xor32_reg:
                int ai_xor32_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_xor32_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_xor32_2 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_xor32_A = (Integer) registers[r_xor32_1];
                int i_xor32_B = (Integer) registers[r_xor32_2];

                System.out.println("instruction_xor32_reg " + IntToBinaryString(i_xor32_A, 2));
                System.out.println("instruction_xor32_reg " + IntToBinaryString(i_xor32_B, 2));
                System.out.println("instruction_xor32_reg " + " " + IntToBinaryString(i_xor32_A ^ i_xor32_B, 2));
                registers[ai_xor32_et] = i_xor32_A ^ i_xor32_B;// ? 1 : 0;

                break;

            case ByteCodeInterpreter.instruction_and32_reg:
                int ai_and32_et = getIntFromByteCode(code, ip);
                ip += 4;
                int r_and32_1 = getIntFromByteCode(code, ip);
                ip += 4;
                int r_and32_2 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_and32_A = (Integer) registers[r_and32_1];
                int i_and32_B = (Integer) registers[r_and32_2];

                System.out.println("instruction_xor32_reg " + IntToBinaryString(i_and32_A, 2));
                System.out.println("instruction_xor32_reg " + IntToBinaryString(i_and32_B, 2));
                System.out.println("instruction_xor32_reg " + " " + IntToBinaryString(i_and32_A & i_and32_B, 2));
                registers[ai_and32_et] = i_and32_A & i_and32_B;// ? 1 : 0;

                break;
            case ByteCodeInterpreter.instruction_iinc_reg:

                int r_iincregret_reg = getIntFromByteCode(code, ip);
                ip += 4;
                int r_iincreg0_1 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_iinc32_A = (Integer) registers[r_iincreg0_1];
                i_iinc32_A++;

                registers[r_iincregret_reg] = i_iinc32_A;// ? 1 : 0;

                break;
            case ByteCodeInterpreter.instruction_idec_reg:

                int r_idecregret_reg = getIntFromByteCode(code, ip);
                ip += 4;
                int r_idecreg0_1 = getIntFromByteCode(code, ip);
                ip += 4;

                int i_idec32_A = (Integer) registers[r_idecreg0_1];
                i_idec32_A--;

                registers[r_idecregret_reg] = i_idec32_A;// ? 1 : 0;

                break;
            case ByteCodeInterpreter.instruction_ifeq_reg:
                int r0rifeq = getIntFromByteCode(code, ip);
                ip += 4;
                int r1rifeq = getIntFromByteCode(code, ip);
                ip += 4;
                int idxlabel_ifeq = getIntFromByteCode(code, ip);
                ip += 4;

                int r0valfeq = (Integer) registers[r0rifeq];
                int r1valfeq = (Integer) registers[r1rifeq];
                if (r0valfeq == r1valfeq) {
                    callLabel(idxlabel_ifeq);
                }

                
                break;
            case ByteCodeInterpreter.instruction_nifeq_reg:
                int r0rnifeq = getIntFromByteCode(code, ip);
                ip += 4;
                int r1rnifeq = getIntFromByteCode(code, ip);
                ip += 4;
                int idxlabel_nifeq = getIntFromByteCode(code, ip);
                ip += 4;

                int r0valnfeq = (Integer) registers[r0rnifeq];
                int r1valnfeq = (Integer) registers[r1rnifeq];
                if (r0valnfeq != r1valnfeq) {
                    callLabel(idxlabel_nifeq);
                }

                
                break;
            default:
                break;
            }
            opcode = code[ip];
        }

    }

    // https://stackoverflow.com/questions/5263187/print-an-integer-in-binary-format-in-java
    // groupsize = 2 binary format
    String IntToBinaryString(int number, int groupSize) {
        StringBuilder result = new StringBuilder();

        for (int i = 31; i >= 0; i--) {
            int mask = 1 << i;
            result.append((number & mask) != 0 ? "1" : "0");

            if (i % groupSize == 0)
                result.append("");
        }
        result.replace(result.length() - 1, result.length(), "");

        return result.toString();
    }

    void return_op() {
        fp--;
        StackFrameRegister oldFrame = stackregister[fp];

        // FunctionSymbol fsOld = oldFrame.fs ;
        stackregister[fp].registers[0] = oldFrame.registers[0];
        ip = oldFrame.returnAddr;

    }

    FunctionSymbol getPoolFuncionObjects(int idxfn) {
        return assambler.functionPoolList.get(idxfn);
    }

    void callLabel(int idxpoolfunction) {
        LabelSymbol lableSym = assambler.labelPoolList.get(idxpoolfunction);
        ip = lableSym.address;

    }

    void callfunctionRegister(int idxpoolfunction) {
        FunctionSymbol fsCall = getPoolFuncionObjects(idxpoolfunction);
        StackFrameRegister newFrame = new StackFrameRegister(fsCall);
        newFrame.returnAddr = ip;
        StackFrameRegister oldFrame = stackregister[fp - 1];
        stackregister[fp++] = newFrame;
        // el 1 es para el r0
        newFrame.registers = new Object[1 + fsCall.nlocals + fsCall.nargs];

        for (int i = 0; i < fsCall.nargs; i++) {
            newFrame.registers[i + 1] = oldFrame.registers[i + 1];
        }

        for (int i = 0; i < fsCall.nlocals; i++) {
            // newFrame.registers[i + fsCall.nargs] = fsCall.locals[i];
        }
        ip = fsCall.address;

    }

    int getIntFromByteCode(byte[] code, int ip) {
        int b1 = code[ip++] & 0xFF; // mask off sign-extended bits
        int b2 = code[ip++] & 0xFF;
        int b3 = code[ip++] & 0xFF;
        int b4 = code[ip++] & 0xFF;
        int word = b1 << (8 * 3) | b2 << (8 * 2) | b3 << (8 * 1) | b4;
        return word;
    }
}

public class AssamblerDisassambler {
    AssamblerDisassambler() {
    }

    /*
     * static Assambler MainAssamblerDisassambler() { Assambler sAssambler = new
     * Assambler(ByteCodeInterpreter.instruction); Dissamber dissamber = new
     * Dissamber(sAssambler); // generateTestLABEL_CALL_LABEL( sAssambler);
     * 
     * InterpreterRegisterBase interpreterRegisterBase = new
     * InterpreterRegisterBase(sAssambler, dissamber);
     * 
     * interpreterRegisterBase.exec(); return sAssambler;
     * 
     * }
     * 
     */

}