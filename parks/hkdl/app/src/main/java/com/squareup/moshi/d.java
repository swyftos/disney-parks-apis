package com.squareup.moshi;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface d {
    boolean ignore() default false;

    String name() default "\u0000";
}
