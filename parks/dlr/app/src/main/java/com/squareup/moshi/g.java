package com.squareup.moshi;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface g {
    boolean ignore() default false;

    String name() default "\u0000";
}
