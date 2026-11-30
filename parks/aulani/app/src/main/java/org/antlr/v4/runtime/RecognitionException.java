package org.antlr.v4.runtime;

import org.antlr.v4.runtime.misc.IntervalSet;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class RecognitionException extends RuntimeException {
    private final RuleContext ctx;
    private final IntStream input;
    private int offendingState;
    private Token offendingToken;
    private final Recognizer<?, ?> recognizer;

    public RecognitionException(Recognizer<?, ?> recognizer, IntStream intStream, ParserRuleContext parserRuleContext) {
        this.offendingState = -1;
        this.recognizer = recognizer;
        this.input = intStream;
        this.ctx = parserRuleContext;
        if (recognizer != null) {
            this.offendingState = recognizer.getState();
        }
    }

    public RecognitionException(String str, Recognizer<?, ?> recognizer, IntStream intStream, ParserRuleContext parserRuleContext) {
        super(str);
        this.offendingState = -1;
        this.recognizer = recognizer;
        this.input = intStream;
        this.ctx = parserRuleContext;
        if (recognizer != null) {
            this.offendingState = recognizer.getState();
        }
    }

    public int getOffendingState() {
        return this.offendingState;
    }

    protected final void setOffendingState(int i) {
        this.offendingState = i;
    }

    public IntervalSet getExpectedTokens() {
        Recognizer<?, ?> recognizer = this.recognizer;
        if (recognizer != null) {
            return recognizer.getATN().getExpectedTokens(this.offendingState, this.ctx);
        }
        return null;
    }

    public RuleContext getCtx() {
        return this.ctx;
    }

    public IntStream getInputStream() {
        return this.input;
    }

    public Token getOffendingToken() {
        return this.offendingToken;
    }

    protected final void setOffendingToken(Token token) {
        this.offendingToken = token;
    }

    public Recognizer<?, ?> getRecognizer() {
        return this.recognizer;
    }
}
