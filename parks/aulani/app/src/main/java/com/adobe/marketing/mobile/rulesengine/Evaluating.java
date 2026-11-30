package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface Evaluating {
    <A, B> RulesResult evaluate(A a, String str, B b);

    <A> RulesResult evaluate(String str, A a);
}
