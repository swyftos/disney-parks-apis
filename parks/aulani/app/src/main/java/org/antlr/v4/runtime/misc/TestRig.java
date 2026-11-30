package org.antlr.v4.runtime.misc;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.print.PrintException;
import org.antlr.v4.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.DiagnosticErrorListener;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionMode;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class TestRig {
    public static final String LEXER_START_RULE_NAME = "tokens";
    protected boolean SLL;
    protected boolean diagnostics;
    protected String encoding;
    protected String grammarName;
    protected boolean gui;
    protected final List<String> inputFiles = new ArrayList();
    protected boolean printTree;
    protected String psFile;
    protected boolean showTokens;
    protected String startRuleName;
    protected boolean trace;

    public TestRig(String[] strArr) throws Exception {
        this.printTree = false;
        this.gui = false;
        this.psFile = null;
        this.showTokens = false;
        this.trace = false;
        this.diagnostics = false;
        this.encoding = null;
        this.SLL = false;
        int i = 2;
        if (strArr.length < 2) {
            System.err.println("java org.antlr.v4.runtime.misc.TestRig GrammarName startRuleName\n  [-tokens] [-tree] [-gui] [-ps file.ps] [-encoding encodingname]\n  [-trace] [-diagnostics] [-SLL]\n  [input-filename(s)]");
            System.err.println("Use startRuleName='tokens' if GrammarName is a lexer grammar.");
            System.err.println("Omitting input-filename makes rig read from stdin.");
            return;
        }
        this.grammarName = strArr[0];
        this.startRuleName = strArr[1];
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            if (str.charAt(0) != '-') {
                this.inputFiles.add(str);
            } else {
                if (str.equals("-tree")) {
                    this.printTree = true;
                }
                if (str.equals("-gui")) {
                    this.gui = true;
                }
                if (str.equals("-tokens")) {
                    this.showTokens = true;
                } else if (str.equals("-trace")) {
                    this.trace = true;
                } else if (str.equals("-SLL")) {
                    this.SLL = true;
                } else if (str.equals("-diagnostics")) {
                    this.diagnostics = true;
                } else {
                    if (str.equals("-encoding")) {
                        if (i2 >= strArr.length) {
                            System.err.println("missing encoding on -encoding");
                            return;
                        }
                        this.encoding = strArr[i2];
                    } else if (str.equals("-ps")) {
                        if (i2 >= strArr.length) {
                            System.err.println("missing filename on -ps");
                            return;
                        }
                        this.psFile = strArr[i2];
                    }
                    i += 2;
                }
            }
            i = i2;
        }
    }

    public static void main(String[] strArr) throws Exception {
        TestRig testRig = new TestRig(strArr);
        if (strArr.length >= 2) {
            testRig.process();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.print.PrintException */
    public void process() throws Exception {
        Class clsAsSubclass;
        Class<? extends Parser> cls;
        Parser parserNewInstance;
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        String str = this.grammarName + "Lexer";
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        try {
            clsAsSubclass = contextClassLoader.loadClass(str).asSubclass(Lexer.class);
        } catch (ClassNotFoundException unused) {
            String str2 = this.grammarName;
            try {
                clsAsSubclass = contextClassLoader.loadClass(str2).asSubclass(Lexer.class);
            } catch (ClassNotFoundException unused2) {
                System.err.println("Can't load " + str2 + " as lexer or parser");
                return;
            }
        }
        Lexer lexer = (Lexer) clsAsSubclass.getConstructor(CharStream.class).newInstance(null);
        if (this.startRuleName.equals(LEXER_START_RULE_NAME)) {
            cls = null;
            parserNewInstance = null;
        } else {
            String str3 = this.grammarName + "Parser";
            Class<? extends Parser> clsAsSubclass2 = contextClassLoader.loadClass(str3).asSubclass(Parser.class);
            if (clsAsSubclass2 == null) {
                System.err.println("Can't load " + str3);
            }
            cls = clsAsSubclass2;
            parserNewInstance = clsAsSubclass2.getConstructor(TokenStream.class).newInstance(null);
        }
        if (this.inputFiles.size() == 0) {
            InputStream inputStream = System.in;
            if (this.encoding != null) {
                inputStreamReader2 = new InputStreamReader(inputStream, this.encoding);
            } else {
                inputStreamReader2 = new InputStreamReader(inputStream);
            }
            process(lexer, cls, parserNewInstance, inputStream, inputStreamReader2);
            return;
        }
        for (String str4 : this.inputFiles) {
            InputStream fileInputStream = System.in;
            if (str4 != null) {
                fileInputStream = new FileInputStream(str4);
            }
            InputStream inputStream2 = fileInputStream;
            if (this.encoding != null) {
                inputStreamReader = new InputStreamReader(inputStream2, this.encoding);
            } else {
                inputStreamReader = new InputStreamReader(inputStream2);
            }
            InputStreamReader inputStreamReader3 = inputStreamReader;
            if (this.inputFiles.size() > 1) {
                System.err.println(str4);
            }
            process(lexer, cls, parserNewInstance, inputStream2, inputStreamReader3);
        }
    }

    protected void process(Lexer lexer, Class<? extends Parser> cls, Parser parser, InputStream inputStream, Reader reader) throws IllegalAccessException, IOException, PrintException, InvocationTargetException {
        try {
            lexer.setInputStream(new ANTLRInputStream(reader));
            CommonTokenStream commonTokenStream = new CommonTokenStream(lexer);
            commonTokenStream.fill();
            if (this.showTokens) {
                Iterator<Token> it = commonTokenStream.getTokens().iterator();
                while (it.hasNext()) {
                    System.out.println(it.next());
                }
            }
            if (this.startRuleName.equals(LEXER_START_RULE_NAME)) {
                if (reader != null) {
                    reader.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                    return;
                }
                return;
            }
            if (this.diagnostics) {
                parser.addErrorListener(new DiagnosticErrorListener());
                ((ParserATNSimulator) parser.getInterpreter()).setPredictionMode(PredictionMode.LL_EXACT_AMBIG_DETECTION);
            }
            if (this.printTree || this.gui || this.psFile != null) {
                parser.setBuildParseTree(true);
            }
            if (this.SLL) {
                ((ParserATNSimulator) parser.getInterpreter()).setPredictionMode(PredictionMode.SLL);
            }
            parser.setTokenStream(commonTokenStream);
            parser.setTrace(this.trace);
            try {
                ParserRuleContext parserRuleContext = (ParserRuleContext) cls.getMethod(this.startRuleName, new Class[0]).invoke(parser, null);
                if (this.printTree) {
                    System.out.println(parserRuleContext.toStringTree(parser));
                }
                if (this.gui) {
                    parserRuleContext.inspect(parser);
                }
                String str = this.psFile;
                if (str != null) {
                    parserRuleContext.save(parser, str);
                }
            } catch (NoSuchMethodException unused) {
                System.err.println("No method for rule " + this.startRuleName + " or it has arguments");
            }
            if (reader != null) {
                reader.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            if (reader != null) {
                reader.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }
}
