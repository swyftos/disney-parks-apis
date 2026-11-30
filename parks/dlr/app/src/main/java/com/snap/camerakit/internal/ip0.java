package com.snap.camerakit.internal;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface ip0 {
    String[] alternate() default {};

    String value();
}
