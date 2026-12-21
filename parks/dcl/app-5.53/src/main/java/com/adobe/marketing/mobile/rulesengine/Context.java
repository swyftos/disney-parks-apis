package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
