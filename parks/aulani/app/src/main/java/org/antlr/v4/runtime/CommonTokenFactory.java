package org.antlr.v4.runtime;

import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.misc.Pair;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class CommonTokenFactory implements TokenFactory<CommonToken> {
    public static final TokenFactory<CommonToken> DEFAULT = new CommonTokenFactory();
    protected final boolean copyText;

    @Override // org.antlr.v4.runtime.TokenFactory
    public /* bridge */ /* synthetic */ Token create(Pair pair, int i, String str, int i2, int i3, int i4, int i5, int i6) {
        return create((Pair<TokenSource, CharStream>) pair, i, str, i2, i3, i4, i5, i6);
    }

    public CommonTokenFactory(boolean z) {
        this.copyText = z;
    }

    public CommonTokenFactory() {
        this(false);
    }

    @Override // org.antlr.v4.runtime.TokenFactory
    public CommonToken create(Pair<TokenSource, CharStream> pair, int i, String str, int i2, int i3, int i4, int i5, int i6) {
        CommonToken commonToken = new CommonToken(pair, i, i2, i3, i4);
        commonToken.setLine(i5);
        commonToken.setCharPositionInLine(i6);
        if (str != null) {
            commonToken.setText(str);
            return commonToken;
        }
        if (this.copyText && pair.b != null) {
            commonToken.setText(pair.b.getText(Interval.of(i3, i4)));
        }
        return commonToken;
    }

    @Override // org.antlr.v4.runtime.TokenFactory
    public CommonToken create(int i, String str) {
        return new CommonToken(i, str);
    }
}
