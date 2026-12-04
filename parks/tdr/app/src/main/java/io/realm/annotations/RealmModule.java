package io.realm.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p018g7.a;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Inherited
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RealmModule {
    boolean allClasses() default false;

    a classNamingPolicy() default a.NO_POLICY;

    Class<?>[] classes() default {};

    a fieldNamingPolicy() default a.NO_POLICY;

    boolean library() default false;
}
