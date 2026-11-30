package com.newrelic.agent.android.instrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public @interface ShadowMethod {
    boolean isStatic() default false;

    String scope() default "";
}
