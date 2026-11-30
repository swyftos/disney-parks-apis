package com.github.jknack.handlebars.internal;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Parser;
import com.github.jknack.handlebars.ParserFactory;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.TemplateSource;
import java.io.IOException;
import org.antlr.v4.runtime.ANTLRErrorListener;
import org.antlr.v4.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.CommonToken;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.LexerNoViableAltException;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.atn.PredictionMode;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HbsParserFactory implements ParserFactory {
    private final Logger logger = LoggerFactory.getLogger(getClass());

    @Override // com.github.jknack.handlebars.ParserFactory
    public Parser create(final Handlebars handlebars, final String str, final String str2) {
        return new Parser() { // from class: com.github.jknack.handlebars.internal.HbsParserFactory.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.antlr.v4.runtime.RecognitionException */
            @Override // com.github.jknack.handlebars.Parser
            public Template parse(TemplateSource templateSource) throws RecognitionException, IOException {
                HbsParserFactory.this.logger.debug("About to parse: {}", templateSource);
                final HbsErrorReporter hbsErrorReporter = new HbsErrorReporter(templateSource.filename());
                HbsParserFactory hbsParserFactory = HbsParserFactory.this;
                HbsLexer hbsLexerNewLexer = hbsParserFactory.newLexer(hbsParserFactory.newStream(templateSource.filename(), templateSource.content()), str, str2);
                HbsParserFactory.this.configure((Recognizer<?, ?>) hbsLexerNewLexer, hbsErrorReporter);
                final HbsParser hbsParserNewParser = HbsParserFactory.this.newParser(hbsLexerNewLexer);
                HbsParserFactory.this.configure(hbsParserNewParser, hbsErrorReporter);
                HbsParserFactory.this.logger.debug("Building AST");
                ParseTree parseTreeTemplate = hbsParserNewParser.template();
                if (handlebars.prettyPrint()) {
                    HbsParserFactory.this.logger.debug("Applying Mustache spec");
                    new ParseTreeWalker().walk(new MustacheSpec(), parseTreeTemplate);
                }
                if (hbsLexerNewLexer.whiteSpaceControl) {
                    HbsParserFactory.this.logger.debug("Applying white spaces control");
                    new ParseTreeWalker().walk(new WhiteSpaceControl(), parseTreeTemplate);
                }
                TemplateBuilder templateBuilder = new TemplateBuilder(handlebars, templateSource) { // from class: com.github.jknack.handlebars.internal.HbsParserFactory.1.1
                    @Override // com.github.jknack.handlebars.internal.TemplateBuilder
                    protected void reportError(CommonToken commonToken, int i, int i2, String str3) {
                        hbsErrorReporter.syntaxError(hbsParserNewParser, commonToken, i, i2, str3, (RecognitionException) null);
                    }
                };
                HbsParserFactory.this.logger.debug("Creating templates");
                return templateBuilder.m184visit(parseTreeTemplate);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ANTLRInputStream newStream(String str, String str2) throws IOException {
        ANTLRInputStream aNTLRInputStream = new ANTLRInputStream(str2);
        aNTLRInputStream.name = str;
        return aNTLRInputStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HbsLexer newLexer(ANTLRInputStream aNTLRInputStream, String str, String str2) {
        return new HbsLexer(aNTLRInputStream, str, str2) { // from class: com.github.jknack.handlebars.internal.HbsParserFactory.2
            public void notifyListeners(LexerNoViableAltException lexerNoViableAltException) {
                getErrorListenerDispatch().syntaxError(this, (Object) null, this._tokenStartLine, this._tokenStartCharPositionInLine, "found: '" + getErrorDisplay(this._input.getText(Interval.of(this._tokenStartCharIndex, this._input.index()))) + "'", lexerNoViableAltException);
            }

            public void recover(LexerNoViableAltException lexerNoViableAltException) {
                throw new IllegalArgumentException((Throwable) lexerNoViableAltException);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HbsParser newParser(final HbsLexer hbsLexer) {
        return new HbsParser(new CommonTokenStream(hbsLexer)) { // from class: com.github.jknack.handlebars.internal.HbsParserFactory.3
            @Override // com.github.jknack.handlebars.internal.HbsParser
            void setStart(String str) {
                hbsLexer.start = str;
            }

            @Override // com.github.jknack.handlebars.internal.HbsParser
            void setEnd(String str) {
                hbsLexer.end = str;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configure(HbsParser hbsParser, ANTLRErrorListener aNTLRErrorListener) {
        configure((Recognizer<?, ?>) hbsParser, aNTLRErrorListener);
        hbsParser.setErrorHandler(new HbsErrorStrategy());
        hbsParser.getInterpreter().setPredictionMode(PredictionMode.SLL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void configure(Recognizer<?, ?> recognizer, ANTLRErrorListener aNTLRErrorListener) {
        recognizer.removeErrorListeners();
        recognizer.addErrorListener(aNTLRErrorListener);
    }
}
