package org.antlr.v4.runtime;

import java.io.Serializable;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.misc.Pair;
import org.apache.tika.metadata.TikaCoreProperties;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class CommonToken implements WritableToken, Serializable {
    protected static final Pair<TokenSource, CharStream> EMPTY_SOURCE = new Pair<>(null, null);
    protected int channel;
    protected int charPositionInLine;
    protected int index;
    protected int line;
    protected Pair<TokenSource, CharStream> source;
    protected int start;
    protected int stop;
    protected String text;
    protected int type;

    public CommonToken(int i) {
        this.charPositionInLine = -1;
        this.channel = 0;
        this.index = -1;
        this.type = i;
        this.source = EMPTY_SOURCE;
    }

    public CommonToken(Pair<TokenSource, CharStream> pair, int i, int i2, int i3, int i4) {
        this.charPositionInLine = -1;
        this.index = -1;
        this.source = pair;
        this.type = i;
        this.channel = i2;
        this.start = i3;
        this.stop = i4;
        if (pair.a != null) {
            this.line = pair.a.getLine();
            this.charPositionInLine = pair.a.getCharPositionInLine();
        }
    }

    public CommonToken(int i, String str) {
        this.charPositionInLine = -1;
        this.index = -1;
        this.type = i;
        this.channel = 0;
        this.text = str;
        this.source = EMPTY_SOURCE;
    }

    public CommonToken(Token token) {
        this.charPositionInLine = -1;
        this.channel = 0;
        this.index = -1;
        this.type = token.getType();
        this.line = token.getLine();
        this.index = token.getTokenIndex();
        this.charPositionInLine = token.getCharPositionInLine();
        this.channel = token.getChannel();
        this.start = token.getStartIndex();
        this.stop = token.getStopIndex();
        if (token instanceof CommonToken) {
            CommonToken commonToken = (CommonToken) token;
            this.text = commonToken.text;
            this.source = commonToken.source;
        } else {
            this.text = token.getText();
            this.source = new Pair<>(token.getTokenSource(), token.getInputStream());
        }
    }

    @Override // org.antlr.v4.runtime.Token
    public int getType() {
        return this.type;
    }

    @Override // org.antlr.v4.runtime.WritableToken
    public void setLine(int i) {
        this.line = i;
    }

    @Override // org.antlr.v4.runtime.Token
    public String getText() {
        int i;
        String str = this.text;
        if (str != null) {
            return str;
        }
        CharStream inputStream = getInputStream();
        if (inputStream == null) {
            return null;
        }
        int size = inputStream.size();
        int i2 = this.start;
        if (i2 < size && (i = this.stop) < size) {
            return inputStream.getText(Interval.of(i2, i));
        }
        return "<EOF>";
    }

    @Override // org.antlr.v4.runtime.WritableToken
    public void setText(String str) {
        this.text = str;
    }

    @Override // org.antlr.v4.runtime.Token
    public int getLine() {
        return this.line;
    }

    @Override // org.antlr.v4.runtime.Token
    public int getCharPositionInLine() {
        return this.charPositionInLine;
    }

    @Override // org.antlr.v4.runtime.WritableToken
    public void setCharPositionInLine(int i) {
        this.charPositionInLine = i;
    }

    @Override // org.antlr.v4.runtime.Token
    public int getChannel() {
        return this.channel;
    }

    @Override // org.antlr.v4.runtime.WritableToken
    public void setChannel(int i) {
        this.channel = i;
    }

    @Override // org.antlr.v4.runtime.WritableToken
    public void setType(int i) {
        this.type = i;
    }

    @Override // org.antlr.v4.runtime.Token
    public int getStartIndex() {
        return this.start;
    }

    public void setStartIndex(int i) {
        this.start = i;
    }

    @Override // org.antlr.v4.runtime.Token
    public int getStopIndex() {
        return this.stop;
    }

    public void setStopIndex(int i) {
        this.stop = i;
    }

    @Override // org.antlr.v4.runtime.Token
    public int getTokenIndex() {
        return this.index;
    }

    @Override // org.antlr.v4.runtime.WritableToken
    public void setTokenIndex(int i) {
        this.index = i;
    }

    @Override // org.antlr.v4.runtime.Token
    public TokenSource getTokenSource() {
        return this.source.a;
    }

    @Override // org.antlr.v4.runtime.Token
    public CharStream getInputStream() {
        return this.source.b;
    }

    public String toString() {
        String str;
        String strReplace;
        if (this.channel <= 0) {
            str = "";
        } else {
            str = ",channel=" + this.channel;
        }
        String text = getText();
        if (text != null) {
            strReplace = text.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
        } else {
            strReplace = "<no text>";
        }
        return "[@" + getTokenIndex() + "," + this.start + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + this.stop + "='" + strReplace + "',<" + this.type + ">" + str + "," + this.line + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + getCharPositionInLine() + "]";
    }
}
