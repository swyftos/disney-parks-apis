package org.antlr.v4.runtime;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface TokenSource {
    int getCharPositionInLine();

    CharStream getInputStream();

    int getLine();

    String getSourceName();

    TokenFactory<?> getTokenFactory();

    Token nextToken();

    void setTokenFactory(TokenFactory<?> tokenFactory);
}
