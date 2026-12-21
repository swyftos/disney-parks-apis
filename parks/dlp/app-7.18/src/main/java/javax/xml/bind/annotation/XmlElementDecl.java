package javax.xml.bind.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface XmlElementDecl {

    public static final class GLOBAL {
    }

    String defaultValue() default "\u0000";

    String name();

    String namespace() default "##default";

    Class scope() default GLOBAL.class;

    String substitutionHeadName() default "";

    String substitutionHeadNamespace() default "##default";
}
