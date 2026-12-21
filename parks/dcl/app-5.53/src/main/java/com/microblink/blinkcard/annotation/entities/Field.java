package com.microblink.blinkcard.annotation.entities;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
public @interface Field {

    /* JADX INFO: compiled from: line */
    public enum Nullability {
        NonNull("@NonNull"),
        Nullable("@Nullable");

        public final String annotationName;

        Nullability(String str) {
            this.annotationName = str;
        }
    }

    String getterPrefix() default "";

    String nativeName() default "";

    Nullability nullability() default Nullability.NonNull;

    String[] requires() default {""};
}
