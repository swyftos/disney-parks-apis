package org.antlr.v4.runtime;

import java.util.Locale;
import org.antlr.v4.runtime.atn.ATNConfigSet;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.misc.Utils;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class LexerNoViableAltException extends RecognitionException {
    private final ATNConfigSet deadEndConfigs;
    private final int startIndex;

    public LexerNoViableAltException(Lexer lexer, CharStream charStream, int i, ATNConfigSet aTNConfigSet) {
        super(lexer, charStream, null);
        this.startIndex = i;
        this.deadEndConfigs = aTNConfigSet;
    }

    public int getStartIndex() {
        return this.startIndex;
    }

    public ATNConfigSet getDeadEndConfigs() {
        return this.deadEndConfigs;
    }

    @Override // org.antlr.v4.runtime.RecognitionException
    public CharStream getInputStream() {
        return (CharStream) super.getInputStream();
    }

    @Override // java.lang.Throwable
    public String toString() {
        String strEscapeWhitespace;
        int i = this.startIndex;
        if (i >= 0 && i < getInputStream().size()) {
            CharStream inputStream = getInputStream();
            int i2 = this.startIndex;
            strEscapeWhitespace = Utils.escapeWhitespace(inputStream.getText(Interval.of(i2, i2)), false);
        } else {
            strEscapeWhitespace = "";
        }
        return String.format(Locale.getDefault(), "%s('%s')", "LexerNoViableAltException", strEscapeWhitespace);
    }
}
