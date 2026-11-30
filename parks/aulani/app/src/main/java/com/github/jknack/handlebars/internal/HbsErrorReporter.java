package com.github.jknack.handlebars.internal;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.github.jknack.handlebars.HandlebarsError;
import com.github.jknack.handlebars.HandlebarsException;
import java.util.BitSet;
import org.antlr.v4.runtime.ANTLRErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonToken;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.atn.ATNConfigSet;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.Interval;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HbsErrorReporter implements ANTLRErrorListener {
    private String filename;

    public void reportAmbiguity(Parser parser, DFA dfa, int i, int i2, boolean z, BitSet bitSet, ATNConfigSet aTNConfigSet) {
    }

    public void reportAttemptingFullContext(Parser parser, DFA dfa, int i, int i2, BitSet bitSet, ATNConfigSet aTNConfigSet) {
    }

    public void reportContextSensitivity(Parser parser, DFA dfa, int i, int i2, int i3, ATNConfigSet aTNConfigSet) {
    }

    public HbsErrorReporter(String str) {
        this.filename = (String) Validate.notNull(str, "A filename is required.", new Object[0]);
    }

    public void syntaxError(Recognizer<?, ?> recognizer, Object obj, int i, int i2, String str, RecognitionException recognitionException) {
        String str2;
        int iMax = Math.max(1, i2);
        CommonToken commonToken = (CommonToken) obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.filename).append(":").append(i).append(":").append(iMax).append(": ");
        int length = sb.length();
        if (commonToken == null) {
            String[] strArrSplit = StringUtils.split(str, "\n");
            sb.append(strArrSplit[0]);
            str2 = "\n" + StringUtils.join(strArrSplit, "\n", 1, strArrSplit.length);
        } else {
            sb.append("found: '").append(commonToken.getText()).append("', ");
            sb.append("expected: '").append(str).append("'");
            str2 = "";
        }
        String strSubstring = sb.substring(length);
        sb.append("\n");
        int length2 = sb.length();
        String[] strArrLines = lines(recognizer);
        underline(sb, strArrLines, i, iMax);
        String str3 = lineAt(strArrLines, i > strArrLines.length ? strArrLines.length : i - 2) + "\n" + sb.substring(length2) + "\n" + lineAt(strArrLines, i);
        sb.append(str2);
        throw new HandlebarsException(new HandlebarsError(this.filename, i, iMax, strSubstring.replace("<EOF>", "EOF"), str3, sb.toString()));
    }

    private String lineAt(String[] strArr, int i) {
        if (i >= 0 && i < strArr.length) {
            return strArr[i];
        }
        return "";
    }

    private void underline(StringBuilder sb, String[] strArr, int i, int i2) {
        sb.append(strArr[Math.min(i - 1, strArr.length - 1)]).append("\n");
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        sb.append("^");
    }

    private String[] lines(Recognizer<?, ?> recognizer) {
        String string;
        CharStream inputStream = recognizer.getInputStream();
        if (inputStream instanceof CommonTokenStream) {
            inputStream = ((CommonTokenStream) inputStream).getTokenSource().getInputStream();
        }
        if (inputStream instanceof CharStream) {
            string = inputStream.getText(new Interval(0, inputStream.size()));
        } else {
            string = inputStream.toString();
        }
        return string.split("\n");
    }
}
