package com.newrelic.agent.android.instrumentation;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public @interface ReplaceCallSite {
    boolean isStatic() default false;

    String scope() default "";
}
