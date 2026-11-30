package com.newrelic.agent.android.instrumentation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Target({ElementType.METHOD})
public @interface WrapReturn {
    String className();

    String methodDesc();

    String methodName();
}
