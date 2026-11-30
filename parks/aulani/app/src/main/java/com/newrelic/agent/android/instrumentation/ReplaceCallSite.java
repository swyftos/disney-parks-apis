package com.newrelic.agent.android.instrumentation;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public @interface ReplaceCallSite {
    boolean isStatic() default false;

    String scope() default "";
}
