package com.newrelic.agent.android.instrumentation;

/* JADX INFO: loaded from: classes4.dex */
public @interface ReplaceCallSite {
    boolean isStatic() default false;

    String scope() default "";
}
