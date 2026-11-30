package org.antlr.v4.runtime;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class InputMismatchException extends RecognitionException {
    public InputMismatchException(Parser parser) {
        super(parser, parser.getInputStream(), parser._ctx);
        setOffendingToken(parser.getCurrentToken());
    }
}
