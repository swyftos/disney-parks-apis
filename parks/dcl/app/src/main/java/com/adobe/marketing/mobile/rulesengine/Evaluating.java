package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: classes2.dex */
public interface Evaluating {
    <A, B> RulesResult evaluate(A a, String str, B b);

    <A> RulesResult evaluate(String str, A a);
}
