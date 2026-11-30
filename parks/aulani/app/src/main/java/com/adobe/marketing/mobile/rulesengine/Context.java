package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Context {
    public final Evaluating evaluator;
    public final TokenFinder tokenFinder;
    public final Transforming transformer;

    public Context(TokenFinder tokenFinder, Evaluating evaluating, Transforming transforming) {
        this.tokenFinder = tokenFinder;
        this.evaluator = evaluating;
        this.transformer = transforming;
    }
}
