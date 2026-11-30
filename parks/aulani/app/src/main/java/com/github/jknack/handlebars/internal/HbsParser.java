package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.helper.BlockHelper;
import com.github.jknack.handlebars.helper.PartialHelper;
import com.github.jknack.handlebars.helper.UnlessHelper;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTableDecoder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.antlr.v4.runtime.NoViableAltException;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HbsParser extends Parser {
    public static final int BOOLEAN = 25;
    public static final int COMMENT = 3;
    public static final int DELIM = 16;
    public static final int DOUBLE_STRING = 21;
    public static final int ELSE = 26;
    public static final int END = 20;
    public static final int END_BLOCK = 10;
    public static final int END_DELIM = 14;
    public static final int END_T = 19;
    public static final int EQ = 23;
    public static final int ESC_VAR = 1;
    public static final int INT = 24;
    public static final int LP = 28;
    public static final int NL = 13;
    public static final int PATH = 17;
    public static final int QID = 27;
    public static final int RP = 29;
    public static final int RULE_ampvar = 12;
    public static final int RULE_block = 7;
    public static final int RULE_body = 1;
    public static final int RULE_comment = 19;
    public static final int RULE_delimiters = 14;
    public static final int RULE_elseBlock = 9;
    public static final int RULE_escape = 3;
    public static final int RULE_hash = 17;
    public static final int RULE_hashValue = 18;
    public static final int RULE_newline = 6;
    public static final int RULE_param = 16;
    public static final int RULE_partial = 15;
    public static final int RULE_sexpr = 8;
    public static final int RULE_spaces = 5;
    public static final int RULE_statement = 2;
    public static final int RULE_template = 0;
    public static final int RULE_text = 4;
    public static final int RULE_tvar = 11;
    public static final int RULE_unless = 10;
    public static final int RULE_var = 13;
    public static final int SINGLE_STRING = 22;
    public static final int SPACE = 12;
    public static final int START = 11;
    public static final int START_AMP = 4;
    public static final int START_BLOCK = 7;
    public static final int START_DELIM = 8;
    public static final int START_PARTIAL = 9;
    public static final int START_T = 5;
    public static final int TEXT = 2;
    public static final int UNLESS = 6;
    public static final int WS = 30;
    public static final int WS_DELIM = 15;
    public static final int WS_PATH = 18;
    public static final ATN _ATN;
    protected static final DFA[] _decisionToDFA;
    public static final String _serializedATN = "\u0003а훑舆괭䐗껱趀ꫝ\u0003 ½\u0004\u0002\t\u0002\u0004\u0003\t\u0003\u0004\u0004\t\u0004\u0004\u0005\t\u0005\u0004\u0006\t\u0006\u0004\u0007\t\u0007\u0004\b\t\b\u0004\t\t\t\u0004\n\t\n\u0004\u000b\t\u000b\u0004\f\t\f\u0004\r\t\r\u0004\u000e\t\u000e\u0004\u000f\t\u000f\u0004\u0010\t\u0010\u0004\u0011\t\u0011\u0004\u0012\t\u0012\u0004\u0013\t\u0013\u0004\u0014\t\u0014\u0004\u0015\t\u0015\u0003\u0002\u0003\u0002\u0003\u0002\u0003\u0003\u0007\u0003/\n\u0003\f\u0003\u000e\u00032\u000b\u0003\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0003\u0004\u0005\u0004@\n\u0004\u0003\u0005\u0003\u0005\u0003\u0006\u0003\u0006\u0003\u0007\u0003\u0007\u0003\b\u0003\b\u0003\t\u0003\t\u0003\t\u0003\t\u0003\t\u0005\tO\n\t\u0003\t\u0003\t\u0003\t\u0003\t\u0003\n\u0003\n\u0007\nW\n\n\f\n\u000e\nZ\u000b\n\u0003\n\u0007\n]\n\n\f\n\u000e\n`\u000b\n\u0003\u000b\u0003\u000b\u0003\u000b\u0005\u000be\n\u000b\u0003\u000b\u0003\u000b\u0003\u000b\u0003\f\u0003\f\u0003\f\u0003\f\u0003\f\u0003\f\u0003\f\u0003\f\u0003\r\u0003\r\u0003\r\u0003\r\u0003\u000e\u0003\u000e\u0003\u000e\u0003\u000e\u0003\u000f\u0003\u000f\u0003\u000f\u0003\u000f\u0003\u0010\u0003\u0010\u0007\u0010\u0080\n\u0010\f\u0010\u000e\u0010\u0083\u000b\u0010\u0003\u0010\u0006\u0010\u0086\n\u0010\r\u0010\u000e\u0010\u0087\u0003\u0010\u0003\u0010\u0006\u0010\u008c\n\u0010\r\u0010\u000e\u0010\u008d\u0003\u0010\u0006\u0010\u0091\n\u0010\r\u0010\u000e\u0010\u0092\u0003\u0010\u0007\u0010\u0096\n\u0010\f\u0010\u000e\u0010\u0099\u000b\u0010\u0003\u0010\u0003\u0010\u0003\u0010\u0003\u0011\u0003\u0011\u0003\u0011\u0005\u0011¡\n\u0011\u0003\u0011\u0003\u0011\u0003\u0012\u0003\u0012\u0003\u0012\u0003\u0012\u0003\u0012\u0003\u0012\u0003\u0012\u0003\u0012\u0003\u0012\u0005\u0012®\n\u0012\u0003\u0013\u0003\u0013\u0003\u0013\u0003\u0013\u0003\u0014\u0003\u0014\u0003\u0014\u0003\u0014\u0003\u0014\u0005\u0014¹\n\u0014\u0003\u0015\u0003\u0015\u0003\u0015\u0002\u0002\u0016\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(\u0002\u0002Ç\u0002*\u0003\u0002\u0002\u0002\u00040\u0003\u0002\u0002\u0002\u0006?\u0003\u0002\u0002\u0002\bA\u0003\u0002\u0002\u0002\nC\u0003\u0002\u0002\u0002\fE\u0003\u0002\u0002\u0002\u000eG\u0003\u0002\u0002\u0002\u0010I\u0003\u0002\u0002\u0002\u0012T\u0003\u0002\u0002\u0002\u0014d\u0003\u0002\u0002\u0002\u0016i\u0003\u0002\u0002\u0002\u0018q\u0003\u0002\u0002\u0002\u001au\u0003\u0002\u0002\u0002\u001cy\u0003\u0002\u0002\u0002\u001e}\u0003\u0002\u0002\u0002 \u009d\u0003\u0002\u0002\u0002\"\u00ad\u0003\u0002\u0002\u0002$¯\u0003\u0002\u0002\u0002&¸\u0003\u0002\u0002\u0002(º\u0003\u0002\u0002\u0002*+\u0005\u0004\u0003\u0002+,\u0007\u0002\u0002\u0003,\u0003\u0003\u0002\u0002\u0002-/\u0005\u0006\u0004\u0002.-\u0003\u0002\u0002\u0002/2\u0003\u0002\u0002\u00020.\u0003\u0002\u0002\u000201\u0003\u0002\u0002\u00021\u0005\u0003\u0002\u0002\u000220\u0003\u0002\u0002\u00023@\u0005\f\u0007\u00024@\u0005\u000e\b\u00025@\u0005\n\u0006\u00026@\u0005\u0010\t\u00027@\u0005\u001c\u000f\u00028@\u0005\u0018\r\u00029@\u0005\u001a\u000e\u0002:@\u0005\u0016\f\u0002;@\u0005 \u0011\u0002<@\u0005\b\u0005\u0002=@\u0005(\u0015\u0002>@\u0005\u001e\u0010\u0002?3\u0003\u0002\u0002\u0002?4\u0003\u0002\u0002\u0002?5\u0003\u0002\u0002\u0002?6\u0003\u0002\u0002\u0002?7\u0003\u0002\u0002\u0002?8\u0003\u0002\u0002\u0002?9\u0003\u0002\u0002\u0002?:\u0003\u0002\u0002\u0002?;\u0003\u0002\u0002\u0002?<\u0003\u0002\u0002\u0002?=\u0003\u0002\u0002\u0002?>\u0003\u0002\u0002\u0002@\u0007\u0003\u0002\u0002\u0002AB\u0007\u0003\u0002\u0002B\t\u0003\u0002\u0002\u0002CD\u0007\u0004\u0002\u0002D\u000b\u0003\u0002\u0002\u0002EF\u0007\u000e\u0002\u0002F\r\u0003\u0002\u0002\u0002GH\u0007\u000f\u0002\u0002H\u000f\u0003\u0002\u0002\u0002IJ\u0007\t\u0002\u0002JK\u0005\u0012\n\u0002KL\u0007\u0016\u0002\u0002LN\u0005\u0004\u0003\u0002MO\u0005\u0014\u000b\u0002NM\u0003\u0002\u0002\u0002NO\u0003\u0002\u0002\u0002OP\u0003\u0002\u0002\u0002PQ\u0007\f\u0002\u0002QR\u0007\u001d\u0002\u0002RS\u0007\u0016\u0002\u0002S\u0011\u0003\u0002\u0002\u0002TX\u0007\u001d\u0002\u0002UW\u0005\"\u0012\u0002VU\u0003\u0002\u0002\u0002WZ\u0003\u0002\u0002\u0002XV\u0003\u0002\u0002\u0002XY\u0003\u0002\u0002\u0002Y^\u0003\u0002\u0002\u0002ZX\u0003\u0002\u0002\u0002[]\u0005$\u0013\u0002\\[\u0003\u0002\u0002\u0002]`\u0003\u0002\u0002\u0002^\\\u0003\u0002\u0002\u0002^_\u0003\u0002\u0002\u0002_\u0013\u0003\u0002\u0002\u0002`^\u0003\u0002\u0002\u0002ae\u0007\b\u0002\u0002bc\u0007\r\u0002\u0002ce\u0007\u001c\u0002\u0002da\u0003\u0002\u0002\u0002db\u0003\u0002\u0002\u0002ef\u0003\u0002\u0002\u0002fg\u0007\u0016\u0002\u0002gh\u0005\u0004\u0003\u0002h\u0015\u0003\u0002\u0002\u0002ij\u0007\b\u0002\u0002jk\u0007\u001d\u0002\u0002kl\u0007\u0016\u0002\u0002lm\u0005\u0004\u0003\u0002mn\u0007\f\u0002\u0002no\u0007\u001d\u0002\u0002op\u0007\u0016\u0002\u0002p\u0017\u0003\u0002\u0002\u0002qr\u0007\u0007\u0002\u0002rs\u0005\u0012\n\u0002st\u0007\u0015\u0002\u0002t\u0019\u0003\u0002\u0002\u0002uv\u0007\u0006\u0002\u0002vw\u0005\u0012\n\u0002wx\u0007\u0016\u0002\u0002x\u001b\u0003\u0002\u0002\u0002yz\u0007\r\u0002\u0002z{\u0005\u0012\n\u0002{|\u0007\u0016\u0002\u0002|\u001d\u0003\u0002\u0002\u0002}\u0081\u0007\n\u0002\u0002~\u0080\u0007\u0011\u0002\u0002\u007f~\u0003\u0002\u0002\u0002\u0080\u0083\u0003\u0002\u0002\u0002\u0081\u007f\u0003\u0002\u0002\u0002\u0081\u0082\u0003\u0002\u0002\u0002\u0082\u0085\u0003\u0002\u0002\u0002\u0083\u0081\u0003\u0002\u0002\u0002\u0084\u0086\u0007\u0012\u0002\u0002\u0085\u0084\u0003\u0002\u0002\u0002\u0086\u0087\u0003\u0002\u0002\u0002\u0087\u0085\u0003\u0002\u0002\u0002\u0087\u0088\u0003\u0002\u0002\u0002\u0088\u0089\u0003\u0002\u0002\u0002\u0089\u008b\b\u0010\u0001\u0002\u008a\u008c\u0007\u0011\u0002\u0002\u008b\u008a\u0003\u0002\u0002\u0002\u008c\u008d\u0003\u0002\u0002\u0002\u008d\u008b\u0003\u0002\u0002\u0002\u008d\u008e\u0003\u0002\u0002\u0002\u008e\u0090\u0003\u0002\u0002\u0002\u008f\u0091\u0007\u0012\u0002\u0002\u0090\u008f\u0003\u0002\u0002\u0002\u0091\u0092\u0003\u0002\u0002\u0002\u0092\u0090\u0003\u0002\u0002\u0002\u0092\u0093\u0003\u0002\u0002\u0002\u0093\u0097\u0003\u0002\u0002\u0002\u0094\u0096\u0007\u0011\u0002\u0002\u0095\u0094\u0003\u0002\u0002\u0002\u0096\u0099\u0003\u0002\u0002\u0002\u0097\u0095\u0003\u0002\u0002\u0002\u0097\u0098\u0003\u0002\u0002\u0002\u0098\u009a\u0003\u0002\u0002\u0002\u0099\u0097\u0003\u0002\u0002\u0002\u009a\u009b\u0007\u0010\u0002\u0002\u009b\u009c\b\u0010\u0001\u0002\u009c\u001f\u0003\u0002\u0002\u0002\u009d\u009e\u0007\u000b\u0002\u0002\u009e \u0007\u0013\u0002\u0002\u009f¡\u0007\u001d\u0002\u0002 \u009f\u0003\u0002\u0002\u0002 ¡\u0003\u0002\u0002\u0002¡¢\u0003\u0002\u0002\u0002¢£\u0007\u0016\u0002\u0002£!\u0003\u0002\u0002\u0002¤®\u0007\u0017\u0002\u0002¥®\u0007\u0018\u0002\u0002¦®\u0007\u001a\u0002\u0002§®\u0007\u001b\u0002\u0002¨®\u0007\u001d\u0002\u0002©ª\u0007\u001e\u0002\u0002ª«\u0005\u0012\n\u0002«¬\u0007\u001f\u0002\u0002¬®\u0003\u0002\u0002\u0002\u00ad¤\u0003\u0002\u0002\u0002\u00ad¥\u0003\u0002\u0002\u0002\u00ad¦\u0003\u0002\u0002\u0002\u00ad§\u0003\u0002\u0002\u0002\u00ad¨\u0003\u0002\u0002\u0002\u00ad©\u0003\u0002\u0002\u0002®#\u0003\u0002\u0002\u0002¯°\u0007\u001d\u0002\u0002°±\u0007\u0019\u0002\u0002±²\u0005&\u0014\u0002²%\u0003\u0002\u0002\u0002³¹\u0007\u0017\u0002\u0002´¹\u0007\u0018\u0002\u0002µ¹\u0007\u001a\u0002\u0002¶¹\u0007\u001b\u0002\u0002·¹\u0007\u001d\u0002\u0002¸³\u0003\u0002\u0002\u0002¸´\u0003\u0002\u0002\u0002¸µ\u0003\u0002\u0002\u0002¸¶\u0003\u0002\u0002\u0002¸·\u0003\u0002\u0002\u0002¹'\u0003\u0002\u0002\u0002º»\u0007\u0005\u0002\u0002»)\u0003\u0002\u0002\u0002\u00100?NX^d\u0081\u0087\u008d\u0092\u0097 \u00ad¸";
    protected static final PredictionContextCache _sharedContextCache = new PredictionContextCache();
    public static final String[] tokenNames = {"<INVALID>", "ESC_VAR", "TEXT", "COMMENT", "START_AMP", "START_T", "UNLESS", "START_BLOCK", "START_DELIM", "START_PARTIAL", "END_BLOCK", "START", "SPACE", "NL", "END_DELIM", "WS_DELIM", "DELIM", "PATH", "WS_PATH", "END_T", "END", "DOUBLE_STRING", "SINGLE_STRING", "'='", "INT", "BOOLEAN", "ELSE", "QID", "'('", "')'", "WS"};
    public static final String[] ruleNames = {"template", TtmlNode.TAG_BODY, "statement", "escape", "text", "spaces", "newline", BlockHelper.NAME, "sexpr", "elseBlock", UnlessHelper.NAME, "tvar", "ampvar", "var", "delimiters", PartialHelper.NAME, "param", "hash", "hashValue", "comment"};

    void setEnd(String str) {
    }

    void setStart(String str) {
    }

    static {
        ATN atnDeserialize = new ATNDeserializer().deserialize(_serializedATN.toCharArray());
        _ATN = atnDeserialize;
        _decisionToDFA = new DFA[atnDeserialize.getNumberOfDecisions()];
        int i = 0;
        while (true) {
            ATN atn = _ATN;
            if (i >= atn.getNumberOfDecisions()) {
                return;
            }
            _decisionToDFA[i] = new DFA(atn.getDecisionState(i), i);
            i++;
        }
    }

    public String getGrammarFileName() {
        return "HbsParser.g4";
    }

    public String[] getTokenNames() {
        return tokenNames;
    }

    public String[] getRuleNames() {
        return ruleNames;
    }

    public String getSerializedATN() {
        return _serializedATN;
    }

    public ATN getATN() {
        return _ATN;
    }

    private String join(List<Token> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<Token> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next().getText());
        }
        return sb.toString();
    }

    public HbsParser(TokenStream tokenStream) {
        super(tokenStream);
        this._interp = new ParserATNSimulator(this, _ATN, _decisionToDFA, _sharedContextCache);
    }

    public static class TemplateContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 0;
        }

        public TerminalNode EOF() {
            return getToken(-1, 0);
        }

        public BodyContext body() {
            return (BodyContext) getRuleContext(BodyContext.class, 0);
        }

        public TemplateContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterTemplate(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitTemplate(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitTemplate(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final TemplateContext template() throws RecognitionException {
        TemplateContext templateContext = new TemplateContext(this._ctx, getState());
        enterRule(templateContext, 0, 0);
        try {
            enterOuterAlt(templateContext, 1);
            setState(40);
            body();
            setState(41);
            match(-1);
            return templateContext;
        } catch (RecognitionException e) {
            templateContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return templateContext;
        } finally {
            exitRule();
        }
    }

    public static class BodyContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 1;
        }

        public List<StatementContext> statement() {
            return getRuleContexts(StatementContext.class);
        }

        public StatementContext statement(int i) {
            return (StatementContext) getRuleContext(StatementContext.class, i);
        }

        public BodyContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterBody(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitBody(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitBody(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final BodyContext body() throws RecognitionException {
        BodyContext bodyContext = new BodyContext(this._ctx, getState());
        enterRule(bodyContext, 2, 1);
        try {
            enterOuterAlt(bodyContext, 1);
            setState(46);
            this._errHandler.sync(this);
            int iAdaptivePredict = ((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 0, this._ctx);
            while (iAdaptivePredict != 2 && iAdaptivePredict != 0) {
                if (iAdaptivePredict == 1) {
                    setState(43);
                    statement();
                }
                setState(48);
                this._errHandler.sync(this);
                iAdaptivePredict = ((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 0, this._ctx);
            }
            return bodyContext;
        } catch (RecognitionException e) {
            bodyContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return bodyContext;
        } finally {
            exitRule();
        }
    }

    public static class StatementContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 2;
        }

        public EscapeContext escape() {
            return (EscapeContext) getRuleContext(EscapeContext.class, 0);
        }

        public TextContext text() {
            return (TextContext) getRuleContext(TextContext.class, 0);
        }

        public CommentContext comment() {
            return (CommentContext) getRuleContext(CommentContext.class, 0);
        }

        public PartialContext partial() {
            return (PartialContext) getRuleContext(PartialContext.class, 0);
        }

        public SpacesContext spaces() {
            return (SpacesContext) getRuleContext(SpacesContext.class, 0);
        }

        public TvarContext tvar() {
            return (TvarContext) getRuleContext(TvarContext.class, 0);
        }

        public UnlessContext unless() {
            return (UnlessContext) getRuleContext(UnlessContext.class, 0);
        }

        public AmpvarContext ampvar() {
            return (AmpvarContext) getRuleContext(AmpvarContext.class, 0);
        }

        public NewlineContext newline() {
            return (NewlineContext) getRuleContext(NewlineContext.class, 0);
        }

        public VarContext var() {
            return (VarContext) getRuleContext(VarContext.class, 0);
        }

        public BlockContext block() {
            return (BlockContext) getRuleContext(BlockContext.class, 0);
        }

        public DelimitersContext delimiters() {
            return (DelimitersContext) getRuleContext(DelimitersContext.class, 0);
        }

        public StatementContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterStatement(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitStatement(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitStatement(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final StatementContext statement() throws RecognitionException {
        StatementContext statementContext = new StatementContext(this._ctx, getState());
        enterRule(statementContext, 4, 2);
        try {
            try {
                setState(61);
                switch (this._input.LA(1)) {
                    case 1:
                        enterOuterAlt(statementContext, 10);
                        setState(58);
                        escape();
                        break;
                    case 2:
                        enterOuterAlt(statementContext, 3);
                        setState(51);
                        text();
                        break;
                    case 3:
                        enterOuterAlt(statementContext, 11);
                        setState(59);
                        comment();
                        break;
                    case 4:
                        enterOuterAlt(statementContext, 7);
                        setState(55);
                        ampvar();
                        break;
                    case 5:
                        enterOuterAlt(statementContext, 6);
                        setState(54);
                        tvar();
                        break;
                    case 6:
                        enterOuterAlt(statementContext, 8);
                        setState(56);
                        unless();
                        break;
                    case 7:
                        enterOuterAlt(statementContext, 4);
                        setState(52);
                        block();
                        break;
                    case 8:
                        enterOuterAlt(statementContext, 12);
                        setState(60);
                        delimiters();
                        break;
                    case 9:
                        enterOuterAlt(statementContext, 9);
                        setState(57);
                        partial();
                        break;
                    case 10:
                    default:
                        throw new NoViableAltException(this);
                    case 11:
                        enterOuterAlt(statementContext, 5);
                        setState(53);
                        var();
                        break;
                    case 12:
                        enterOuterAlt(statementContext, 1);
                        setState(49);
                        spaces();
                        break;
                    case 13:
                        enterOuterAlt(statementContext, 2);
                        setState(50);
                        newline();
                        break;
                }
                exitRule();
                return statementContext;
            } catch (RecognitionException e) {
                statementContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
                exitRule();
                return statementContext;
            }
        } catch (Throwable th) {
            exitRule();
            throw th;
        }
    }

    public static class EscapeContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 3;
        }

        public TerminalNode ESC_VAR() {
            return getToken(1, 0);
        }

        public EscapeContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterEscape(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitEscape(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitEscape(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final EscapeContext escape() throws RecognitionException {
        EscapeContext escapeContext = new EscapeContext(this._ctx, getState());
        enterRule(escapeContext, 6, 3);
        try {
            enterOuterAlt(escapeContext, 1);
            setState(63);
            match(1);
            return escapeContext;
        } catch (RecognitionException e) {
            escapeContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return escapeContext;
        } finally {
            exitRule();
        }
    }

    public static class TextContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 4;
        }

        public TerminalNode TEXT() {
            return getToken(2, 0);
        }

        public TextContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterText(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitText(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitText(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final TextContext text() throws RecognitionException {
        TextContext textContext = new TextContext(this._ctx, getState());
        enterRule(textContext, 8, 4);
        try {
            enterOuterAlt(textContext, 1);
            setState(65);
            match(2);
            return textContext;
        } catch (RecognitionException e) {
            textContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return textContext;
        } finally {
            exitRule();
        }
    }

    public static class SpacesContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 5;
        }

        public TerminalNode SPACE() {
            return getToken(12, 0);
        }

        public SpacesContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterSpaces(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitSpaces(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitSpaces(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final SpacesContext spaces() throws RecognitionException {
        SpacesContext spacesContext = new SpacesContext(this._ctx, getState());
        enterRule(spacesContext, 10, 5);
        try {
            enterOuterAlt(spacesContext, 1);
            setState(67);
            match(12);
            return spacesContext;
        } catch (RecognitionException e) {
            spacesContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return spacesContext;
        } finally {
            exitRule();
        }
    }

    public static class NewlineContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 6;
        }

        public TerminalNode NL() {
            return getToken(13, 0);
        }

        public NewlineContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterNewline(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitNewline(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitNewline(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final NewlineContext newline() throws RecognitionException {
        NewlineContext newlineContext = new NewlineContext(this._ctx, getState());
        enterRule(newlineContext, 12, 6);
        try {
            enterOuterAlt(newlineContext, 1);
            setState(69);
            match(13);
            return newlineContext;
        } catch (RecognitionException e) {
            newlineContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return newlineContext;
        } finally {
            exitRule();
        }
    }

    public static class BlockContext extends ParserRuleContext {
        public Token nameEnd;
        public BodyContext thenBody;

        public int getRuleIndex() {
            return 7;
        }

        public SexprContext sexpr() {
            return (SexprContext) getRuleContext(SexprContext.class, 0);
        }

        public TerminalNode END_BLOCK() {
            return getToken(10, 0);
        }

        public BodyContext body() {
            return (BodyContext) getRuleContext(BodyContext.class, 0);
        }

        public TerminalNode END(int i) {
            return getToken(20, i);
        }

        public TerminalNode QID() {
            return getToken(27, 0);
        }

        public TerminalNode START_BLOCK() {
            return getToken(7, 0);
        }

        public ElseBlockContext elseBlock() {
            return (ElseBlockContext) getRuleContext(ElseBlockContext.class, 0);
        }

        public List<TerminalNode> END() {
            return getTokens(20);
        }

        public BlockContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterBlock(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitBlock(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitBlock(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final BlockContext block() throws RecognitionException {
        BlockContext blockContext = new BlockContext(this._ctx, getState());
        enterRule(blockContext, 14, 7);
        try {
            enterOuterAlt(blockContext, 1);
            setState(71);
            match(7);
            setState(72);
            sexpr();
            setState(73);
            match(20);
            setState(74);
            blockContext.thenBody = body();
            setState(76);
            int iLA = this._input.LA(1);
            if (iLA == 6 || iLA == 11) {
                setState(75);
                elseBlock();
            }
            setState(78);
            match(10);
            setState(79);
            blockContext.nameEnd = match(27);
            setState(80);
            match(20);
            return blockContext;
        } catch (RecognitionException e) {
            blockContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return blockContext;
        } finally {
            exitRule();
        }
    }

    public static class SexprContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 8;
        }

        public List<HashContext> hash() {
            return getRuleContexts(HashContext.class);
        }

        public HashContext hash(int i) {
            return (HashContext) getRuleContext(HashContext.class, i);
        }

        public List<ParamContext> param() {
            return getRuleContexts(ParamContext.class);
        }

        public TerminalNode QID() {
            return getToken(27, 0);
        }

        public ParamContext param(int i) {
            return (ParamContext) getRuleContext(ParamContext.class, i);
        }

        public SexprContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterSexpr(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitSexpr(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitSexpr(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final SexprContext sexpr() throws RecognitionException {
        SexprContext sexprContext = new SexprContext(this._ctx, getState());
        enterRule(sexprContext, 16, 8);
        try {
            enterOuterAlt(sexprContext, 1);
            setState(82);
            match(27);
            setState(86);
            this._errHandler.sync(this);
            int iAdaptivePredict = ((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 3, this._ctx);
            while (iAdaptivePredict != 2 && iAdaptivePredict != 0) {
                if (iAdaptivePredict == 1) {
                    setState(83);
                    param();
                }
                setState(88);
                this._errHandler.sync(this);
                iAdaptivePredict = ((ParserATNSimulator) getInterpreter()).adaptivePredict(this._input, 3, this._ctx);
            }
            setState(92);
            this._errHandler.sync(this);
            int iLA = this._input.LA(1);
            while (iLA == 27) {
                setState(89);
                hash();
                setState(94);
                this._errHandler.sync(this);
                iLA = this._input.LA(1);
            }
            return sexprContext;
        } catch (RecognitionException e) {
            sexprContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return sexprContext;
        } finally {
            exitRule();
        }
    }

    public static class ElseBlockContext extends ParserRuleContext {
        public Token inverseToken;
        public BodyContext unlessBody;

        public int getRuleIndex() {
            return 9;
        }

        public TerminalNode UNLESS() {
            return getToken(6, 0);
        }

        public TerminalNode START() {
            return getToken(11, 0);
        }

        public TerminalNode ELSE() {
            return getToken(26, 0);
        }

        public BodyContext body() {
            return (BodyContext) getRuleContext(BodyContext.class, 0);
        }

        public TerminalNode END() {
            return getToken(20, 0);
        }

        public ElseBlockContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterElseBlock(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitElseBlock(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitElseBlock(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final ElseBlockContext elseBlock() throws RecognitionException {
        ElseBlockContext elseBlockContext = new ElseBlockContext(this._ctx, getState());
        enterRule(elseBlockContext, 18, 9);
        try {
            try {
                enterOuterAlt(elseBlockContext, 1);
                setState(98);
                int iLA = this._input.LA(1);
                if (iLA == 6) {
                    setState(95);
                    elseBlockContext.inverseToken = match(6);
                } else if (iLA == 11) {
                    setState(96);
                    match(11);
                    setState(97);
                    elseBlockContext.inverseToken = match(26);
                } else {
                    throw new NoViableAltException(this);
                }
                setState(100);
                match(20);
                setState(101);
                elseBlockContext.unlessBody = body();
                exitRule();
                return elseBlockContext;
            } catch (RecognitionException e) {
                elseBlockContext.exception = e;
                this._errHandler.reportError(this, e);
                this._errHandler.recover(this, e);
                exitRule();
                return elseBlockContext;
            }
        } catch (Throwable th) {
            exitRule();
            throw th;
        }
    }

    public static class UnlessContext extends ParserRuleContext {
        public Token nameEnd;
        public Token nameStart;

        public int getRuleIndex() {
            return 10;
        }

        public TerminalNode UNLESS() {
            return getToken(6, 0);
        }

        public TerminalNode END_BLOCK() {
            return getToken(10, 0);
        }

        public BodyContext body() {
            return (BodyContext) getRuleContext(BodyContext.class, 0);
        }

        public TerminalNode QID(int i) {
            return getToken(27, i);
        }

        public TerminalNode END(int i) {
            return getToken(20, i);
        }

        public List<TerminalNode> QID() {
            return getTokens(27);
        }

        public List<TerminalNode> END() {
            return getTokens(20);
        }

        public UnlessContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterUnless(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitUnless(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitUnless(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final UnlessContext unless() throws RecognitionException {
        UnlessContext unlessContext = new UnlessContext(this._ctx, getState());
        enterRule(unlessContext, 20, 10);
        try {
            enterOuterAlt(unlessContext, 1);
            setState(103);
            match(6);
            setState(104);
            unlessContext.nameStart = match(27);
            setState(105);
            match(20);
            setState(106);
            body();
            setState(107);
            match(10);
            setState(108);
            unlessContext.nameEnd = match(27);
            setState(109);
            match(20);
            return unlessContext;
        } catch (RecognitionException e) {
            unlessContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return unlessContext;
        } finally {
            exitRule();
        }
    }

    public static class TvarContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 11;
        }

        public SexprContext sexpr() {
            return (SexprContext) getRuleContext(SexprContext.class, 0);
        }

        public TerminalNode START_T() {
            return getToken(5, 0);
        }

        public TerminalNode END_T() {
            return getToken(19, 0);
        }

        public TvarContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterTvar(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitTvar(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitTvar(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final TvarContext tvar() throws RecognitionException {
        TvarContext tvarContext = new TvarContext(this._ctx, getState());
        enterRule(tvarContext, 22, 11);
        try {
            enterOuterAlt(tvarContext, 1);
            setState(111);
            match(5);
            setState(112);
            sexpr();
            setState(113);
            match(19);
            return tvarContext;
        } catch (RecognitionException e) {
            tvarContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return tvarContext;
        } finally {
            exitRule();
        }
    }

    public static class AmpvarContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 12;
        }

        public SexprContext sexpr() {
            return (SexprContext) getRuleContext(SexprContext.class, 0);
        }

        public TerminalNode START_AMP() {
            return getToken(4, 0);
        }

        public TerminalNode END() {
            return getToken(20, 0);
        }

        public AmpvarContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterAmpvar(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitAmpvar(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitAmpvar(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final AmpvarContext ampvar() throws RecognitionException {
        AmpvarContext ampvarContext = new AmpvarContext(this._ctx, getState());
        enterRule(ampvarContext, 24, 12);
        try {
            enterOuterAlt(ampvarContext, 1);
            setState(115);
            match(4);
            setState(AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID);
            sexpr();
            setState(117);
            match(20);
            return ampvarContext;
        } catch (RecognitionException e) {
            ampvarContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return ampvarContext;
        } finally {
            exitRule();
        }
    }

    public static class VarContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 13;
        }

        public SexprContext sexpr() {
            return (SexprContext) getRuleContext(SexprContext.class, 0);
        }

        public TerminalNode START() {
            return getToken(11, 0);
        }

        public TerminalNode END() {
            return getToken(20, 0);
        }

        public VarContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterVar(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitVar(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitVar(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final VarContext var() throws RecognitionException {
        VarContext varContext = new VarContext(this._ctx, getState());
        enterRule(varContext, 26, 13);
        try {
            enterOuterAlt(varContext, 1);
            setState(119);
            match(11);
            setState(120);
            sexpr();
            setState(121);
            match(20);
            return varContext;
        } catch (RecognitionException e) {
            varContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return varContext;
        } finally {
            exitRule();
        }
    }

    public static class DelimitersContext extends ParserRuleContext {
        public Token DELIM;
        public List<Token> endDelim;
        public List<Token> startDelim;

        public int getRuleIndex() {
            return 14;
        }

        public TerminalNode END_DELIM() {
            return getToken(14, 0);
        }

        public TerminalNode WS_DELIM(int i) {
            return getToken(15, i);
        }

        public TerminalNode START_DELIM() {
            return getToken(8, 0);
        }

        public TerminalNode DELIM(int i) {
            return getToken(16, i);
        }

        public List<TerminalNode> DELIM() {
            return getTokens(16);
        }

        public List<TerminalNode> WS_DELIM() {
            return getTokens(15);
        }

        public DelimitersContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
            this.startDelim = new ArrayList();
            this.endDelim = new ArrayList();
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterDelimiters(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitDelimiters(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitDelimiters(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final DelimitersContext delimiters() throws RecognitionException {
        DelimitersContext delimitersContext = new DelimitersContext(this._ctx, getState());
        enterRule(delimitersContext, 28, 14);
        try {
            enterOuterAlt(delimitersContext, 1);
            setState(123);
            match(8);
            setState(127);
            this._errHandler.sync(this);
            int iLA = this._input.LA(1);
            while (iLA == 15) {
                setState(124);
                match(15);
                setState(TsExtractor.TS_STREAM_TYPE_AC3);
                this._errHandler.sync(this);
                iLA = this._input.LA(1);
            }
            setState(131);
            this._errHandler.sync(this);
            this._input.LA(1);
            do {
                setState(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                delimitersContext.DELIM = match(16);
                delimitersContext.startDelim.add(delimitersContext.DELIM);
                setState(133);
                this._errHandler.sync(this);
            } while (this._input.LA(1) == 16);
            setStart(join(delimitersContext.startDelim));
            setState(137);
            this._errHandler.sync(this);
            this._input.LA(1);
            do {
                setState(136);
                match(15);
                setState(139);
                this._errHandler.sync(this);
            } while (this._input.LA(1) == 15);
            setState(142);
            this._errHandler.sync(this);
            this._input.LA(1);
            do {
                setState(141);
                delimitersContext.DELIM = match(16);
                delimitersContext.endDelim.add(delimitersContext.DELIM);
                setState(144);
                this._errHandler.sync(this);
            } while (this._input.LA(1) == 16);
            setState(149);
            this._errHandler.sync(this);
            int iLA2 = this._input.LA(1);
            while (iLA2 == 15) {
                setState(146);
                match(15);
                setState(151);
                this._errHandler.sync(this);
                iLA2 = this._input.LA(1);
            }
            setState(152);
            match(14);
            setEnd(join(delimitersContext.endDelim));
            return delimitersContext;
        } catch (RecognitionException e) {
            delimitersContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return delimitersContext;
        } finally {
            exitRule();
        }
    }

    public static class PartialContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 15;
        }

        public TerminalNode QID() {
            return getToken(27, 0);
        }

        public TerminalNode PATH() {
            return getToken(17, 0);
        }

        public TerminalNode START_PARTIAL() {
            return getToken(9, 0);
        }

        public TerminalNode END() {
            return getToken(20, 0);
        }

        public PartialContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterPartial(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitPartial(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitPartial(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final PartialContext partial() throws RecognitionException {
        PartialContext partialContext = new PartialContext(this._ctx, getState());
        enterRule(partialContext, 30, 15);
        try {
            enterOuterAlt(partialContext, 1);
            setState(155);
            match(9);
            setState(156);
            match(17);
            setState(158);
            if (this._input.LA(1) == 27) {
                setState(157);
                match(27);
            }
            setState(160);
            match(20);
            return partialContext;
        } catch (RecognitionException e) {
            partialContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return partialContext;
        } finally {
            exitRule();
        }
    }

    public static class ParamContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 16;
        }

        public ParamContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public ParamContext() {
        }

        public void copyFrom(ParamContext paramContext) {
            super.copyFrom(paramContext);
        }
    }

    public static class BoolParamContext extends ParamContext {
        public TerminalNode BOOLEAN() {
            return getToken(25, 0);
        }

        public BoolParamContext(ParamContext paramContext) {
            copyFrom(paramContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterBoolParam(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitBoolParam(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitBoolParam(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class RefPramContext extends ParamContext {
        public TerminalNode QID() {
            return getToken(27, 0);
        }

        public RefPramContext(ParamContext paramContext) {
            copyFrom(paramContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterRefPram(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitRefPram(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitRefPram(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class SubexpressionContext extends ParamContext {
        public SexprContext sexpr() {
            return (SexprContext) getRuleContext(SexprContext.class, 0);
        }

        public TerminalNode LP() {
            return getToken(28, 0);
        }

        public TerminalNode RP() {
            return getToken(29, 0);
        }

        public SubexpressionContext(ParamContext paramContext) {
            copyFrom(paramContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterSubexpression(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitSubexpression(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitSubexpression(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class IntParamContext extends ParamContext {
        public TerminalNode INT() {
            return getToken(24, 0);
        }

        public IntParamContext(ParamContext paramContext) {
            copyFrom(paramContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterIntParam(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitIntParam(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitIntParam(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class StringParamContext extends ParamContext {
        public TerminalNode DOUBLE_STRING() {
            return getToken(21, 0);
        }

        public StringParamContext(ParamContext paramContext) {
            copyFrom(paramContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterStringParam(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitStringParam(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitStringParam(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class CharParamContext extends ParamContext {
        public TerminalNode SINGLE_STRING() {
            return getToken(22, 0);
        }

        public CharParamContext(ParamContext paramContext) {
            copyFrom(paramContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterCharParam(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitCharParam(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitCharParam(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.github.jknack.handlebars.internal.HbsParser$ParamContext] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.github.jknack.handlebars.internal.HbsParser$ParamContext] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.github.jknack.handlebars.internal.HbsParser, org.antlr.v4.runtime.Parser] */
    public final ParamContext param() throws RecognitionException {
        ?? LA;
        RecognitionException e;
        ParamContext paramContext = new ParamContext(((HbsParser) this)._ctx, getState());
        enterRule(paramContext, 32, 16);
        try {
            try {
                setState(171);
                LA = ((HbsParser) this)._input.LA(1);
                try {
                    switch (LA) {
                        case 21:
                            StringParamContext stringParamContext = new StringParamContext(paramContext);
                            enterOuterAlt(stringParamContext, 1);
                            setState(162);
                            match(21);
                            LA = stringParamContext;
                            break;
                        case 22:
                            CharParamContext charParamContext = new CharParamContext(paramContext);
                            enterOuterAlt(charParamContext, 2);
                            setState(163);
                            match(22);
                            LA = charParamContext;
                            break;
                        case 23:
                        case 26:
                        default:
                            throw new NoViableAltException((Parser) this);
                        case 24:
                            IntParamContext intParamContext = new IntParamContext(paramContext);
                            enterOuterAlt(intParamContext, 3);
                            setState(164);
                            match(24);
                            LA = intParamContext;
                            break;
                        case 25:
                            BoolParamContext boolParamContext = new BoolParamContext(paramContext);
                            enterOuterAlt(boolParamContext, 4);
                            setState(165);
                            match(25);
                            LA = boolParamContext;
                            break;
                        case 27:
                            RefPramContext refPramContext = new RefPramContext(paramContext);
                            enterOuterAlt(refPramContext, 5);
                            setState(166);
                            match(27);
                            LA = refPramContext;
                            break;
                        case 28:
                            SubexpressionContext subexpressionContext = new SubexpressionContext(paramContext);
                            enterOuterAlt(subexpressionContext, 6);
                            setState(167);
                            match(28);
                            setState(168);
                            sexpr();
                            setState(169);
                            match(29);
                            LA = subexpressionContext;
                            break;
                    }
                    exitRule();
                    return LA;
                } catch (RecognitionException e2) {
                    e = e2;
                    ((ParamContext) LA).exception = e;
                    ((HbsParser) this)._errHandler.reportError((Parser) this, e);
                    ((HbsParser) this)._errHandler.recover((Parser) this, e);
                    exitRule();
                    return LA;
                }
            } catch (Throwable th) {
                exitRule();
                throw th;
            }
        } catch (RecognitionException e3) {
            LA = paramContext;
            e = e3;
        }
    }

    public static class HashContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 17;
        }

        public HashValueContext hashValue() {
            return (HashValueContext) getRuleContext(HashValueContext.class, 0);
        }

        public TerminalNode QID() {
            return getToken(27, 0);
        }

        public TerminalNode EQ() {
            return getToken(23, 0);
        }

        public HashContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterHash(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitHash(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitHash(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final HashContext hash() throws RecognitionException {
        HashContext hashContext = new HashContext(this._ctx, getState());
        enterRule(hashContext, 34, 17);
        try {
            enterOuterAlt(hashContext, 1);
            setState(173);
            match(27);
            setState(174);
            match(23);
            setState(175);
            hashValue();
            return hashContext;
        } catch (RecognitionException e) {
            hashContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return hashContext;
        } finally {
            exitRule();
        }
    }

    public static class HashValueContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 18;
        }

        public HashValueContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public HashValueContext() {
        }

        public void copyFrom(HashValueContext hashValueContext) {
            super.copyFrom(hashValueContext);
        }
    }

    public static class IntHashContext extends HashValueContext {
        public TerminalNode INT() {
            return getToken(24, 0);
        }

        public IntHashContext(HashValueContext hashValueContext) {
            copyFrom(hashValueContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterIntHash(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitIntHash(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitIntHash(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class BoolHashContext extends HashValueContext {
        public TerminalNode BOOLEAN() {
            return getToken(25, 0);
        }

        public BoolHashContext(HashValueContext hashValueContext) {
            copyFrom(hashValueContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterBoolHash(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitBoolHash(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitBoolHash(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class RefHashContext extends HashValueContext {
        public TerminalNode QID() {
            return getToken(27, 0);
        }

        public RefHashContext(HashValueContext hashValueContext) {
            copyFrom(hashValueContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterRefHash(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitRefHash(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitRefHash(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class CharHashContext extends HashValueContext {
        public TerminalNode SINGLE_STRING() {
            return getToken(22, 0);
        }

        public CharHashContext(HashValueContext hashValueContext) {
            copyFrom(hashValueContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterCharHash(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitCharHash(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitCharHash(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public static class StringHashContext extends HashValueContext {
        public TerminalNode DOUBLE_STRING() {
            return getToken(21, 0);
        }

        public StringHashContext(HashValueContext hashValueContext) {
            copyFrom(hashValueContext);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterStringHash(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitStringHash(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitStringHash(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.github.jknack.handlebars.internal.HbsParser$HashValueContext] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.github.jknack.handlebars.internal.HbsParser$HashValueContext] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.github.jknack.handlebars.internal.HbsParser, org.antlr.v4.runtime.Parser] */
    public final HashValueContext hashValue() throws RecognitionException {
        ?? LA;
        RecognitionException e;
        HashValueContext hashValueContext = new HashValueContext(((HbsParser) this)._ctx, getState());
        enterRule(hashValueContext, 36, 18);
        try {
            try {
                setState(182);
                LA = ((HbsParser) this)._input.LA(1);
                try {
                    switch (LA) {
                        case 21:
                            StringHashContext stringHashContext = new StringHashContext(hashValueContext);
                            enterOuterAlt(stringHashContext, 1);
                            setState(177);
                            match(21);
                            LA = stringHashContext;
                            break;
                        case 22:
                            CharHashContext charHashContext = new CharHashContext(hashValueContext);
                            enterOuterAlt(charHashContext, 2);
                            setState(178);
                            match(22);
                            LA = charHashContext;
                            break;
                        case 23:
                        case 26:
                        default:
                            throw new NoViableAltException((Parser) this);
                        case 24:
                            IntHashContext intHashContext = new IntHashContext(hashValueContext);
                            enterOuterAlt(intHashContext, 3);
                            setState(179);
                            match(24);
                            LA = intHashContext;
                            break;
                        case 25:
                            BoolHashContext boolHashContext = new BoolHashContext(hashValueContext);
                            enterOuterAlt(boolHashContext, 4);
                            setState(180);
                            match(25);
                            LA = boolHashContext;
                            break;
                        case 27:
                            RefHashContext refHashContext = new RefHashContext(hashValueContext);
                            enterOuterAlt(refHashContext, 5);
                            setState(181);
                            match(27);
                            LA = refHashContext;
                            break;
                    }
                    exitRule();
                    return LA;
                } catch (RecognitionException e2) {
                    e = e2;
                    ((HashValueContext) LA).exception = e;
                    ((HbsParser) this)._errHandler.reportError((Parser) this, e);
                    ((HbsParser) this)._errHandler.recover((Parser) this, e);
                    exitRule();
                    return LA;
                }
            } catch (Throwable th) {
                exitRule();
                throw th;
            }
        } catch (RecognitionException e3) {
            LA = hashValueContext;
            e = e3;
        }
    }

    public static class CommentContext extends ParserRuleContext {
        public int getRuleIndex() {
            return 19;
        }

        public TerminalNode COMMENT() {
            return getToken(3, 0);
        }

        public CommentContext(ParserRuleContext parserRuleContext, int i) {
            super(parserRuleContext, i);
        }

        public void enterRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).enterComment(this);
            }
        }

        public void exitRule(ParseTreeListener parseTreeListener) {
            if (parseTreeListener instanceof HbsParserListener) {
                ((HbsParserListener) parseTreeListener).exitComment(this);
            }
        }

        public <T> T accept(ParseTreeVisitor<? extends T> parseTreeVisitor) {
            return parseTreeVisitor instanceof HbsParserVisitor ? (T) ((HbsParserVisitor) parseTreeVisitor).visitComment(this) : (T) parseTreeVisitor.visitChildren(this);
        }
    }

    public final CommentContext comment() throws RecognitionException {
        CommentContext commentContext = new CommentContext(this._ctx, getState());
        enterRule(commentContext, 38, 19);
        try {
            enterOuterAlt(commentContext, 1);
            setState(184);
            match(3);
            return commentContext;
        } catch (RecognitionException e) {
            commentContext.exception = e;
            this._errHandler.reportError(this, e);
            this._errHandler.recover(this, e);
            return commentContext;
        } finally {
            exitRule();
        }
    }
}
