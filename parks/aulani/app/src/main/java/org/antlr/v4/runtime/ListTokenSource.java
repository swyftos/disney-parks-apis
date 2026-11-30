package org.antlr.v4.runtime;

import java.util.List;
import org.antlr.v4.runtime.misc.Pair;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class ListTokenSource implements TokenSource {
    private TokenFactory<?> _factory;
    protected Token eofToken;
    protected int i;
    private final String sourceName;
    protected final List<? extends Token> tokens;

    public ListTokenSource(List<? extends Token> list) {
        this(list, null);
    }

    public ListTokenSource(List<? extends Token> list, String str) {
        this._factory = CommonTokenFactory.DEFAULT;
        if (list == null) {
            throw new NullPointerException("tokens cannot be null");
        }
        this.tokens = list;
        this.sourceName = str;
    }

    @Override // org.antlr.v4.runtime.TokenSource
    public int getCharPositionInLine() {
        int iLastIndexOf;
        if (this.i < this.tokens.size()) {
            return this.tokens.get(this.i).getCharPositionInLine();
        }
        Token token = this.eofToken;
        if (token != null) {
            return token.getCharPositionInLine();
        }
        if (this.tokens.size() <= 0) {
            return 0;
        }
        List<? extends Token> list = this.tokens;
        Token token2 = list.get(list.size() - 1);
        String text = token2.getText();
        if (text != null && (iLastIndexOf = text.lastIndexOf(10)) >= 0) {
            return (text.length() - iLastIndexOf) - 1;
        }
        return ((token2.getCharPositionInLine() + token2.getStopIndex()) - token2.getStartIndex()) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    @Override // org.antlr.v4.runtime.TokenSource
    public Token nextToken() {
        int i;
        if (this.i >= this.tokens.size()) {
            if (this.eofToken == null) {
                if (this.tokens.size() > 0) {
                    List<? extends Token> list = this.tokens;
                    int stopIndex = list.get(list.size() - 1).getStopIndex();
                    if (stopIndex != -1) {
                        i = stopIndex + 1;
                    } else {
                        i = -1;
                    }
                } else {
                    i = -1;
                }
                this.eofToken = this._factory.create(new Pair<>(this, getInputStream()), -1, "EOF", 0, i, Math.max(-1, i - 1), getLine(), getCharPositionInLine());
            }
            return this.eofToken;
        }
        Token token = this.tokens.get(this.i);
        if (this.i == this.tokens.size() - 1 && token.getType() == -1) {
            this.eofToken = token;
        }
        this.i++;
        return token;
    }

    @Override // org.antlr.v4.runtime.TokenSource
    public int getLine() {
        if (this.i < this.tokens.size()) {
            return this.tokens.get(this.i).getLine();
        }
        Token token = this.eofToken;
        if (token != null) {
            return token.getLine();
        }
        if (this.tokens.size() <= 0) {
            return 1;
        }
        List<? extends Token> list = this.tokens;
        Token token2 = list.get(list.size() - 1);
        int line = token2.getLine();
        String text = token2.getText();
        if (text != null) {
            for (int i = 0; i < text.length(); i++) {
                if (text.charAt(i) == '\n') {
                    line++;
                }
            }
        }
        return line;
    }

    @Override // org.antlr.v4.runtime.TokenSource
    public CharStream getInputStream() {
        if (this.i < this.tokens.size()) {
            return this.tokens.get(this.i).getInputStream();
        }
        Token token = this.eofToken;
        if (token != null) {
            return token.getInputStream();
        }
        if (this.tokens.size() <= 0) {
            return null;
        }
        List<? extends Token> list = this.tokens;
        return list.get(list.size() - 1).getInputStream();
    }

    @Override // org.antlr.v4.runtime.TokenSource
    public String getSourceName() {
        String str = this.sourceName;
        if (str != null) {
            return str;
        }
        CharStream inputStream = getInputStream();
        if (inputStream != null) {
            return inputStream.getSourceName();
        }
        return "List";
    }

    @Override // org.antlr.v4.runtime.TokenSource
    public void setTokenFactory(TokenFactory<?> tokenFactory) {
        this._factory = tokenFactory;
    }

    @Override // org.antlr.v4.runtime.TokenSource
    public TokenFactory<?> getTokenFactory() {
        return this._factory;
    }
}
