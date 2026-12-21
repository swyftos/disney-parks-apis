package cucumber.api;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Deprecated
public @interface CucumberOptions {
    boolean dryRun() default false;

    String[] extraGlue() default {};

    String[] features() default {};

    String[] glue() default {};

    String[] junit() default {};

    boolean monochrome() default false;

    String[] name() default {};

    String[] plugin() default {};

    SnippetType snippets() default SnippetType.UNDERSCORE;

    boolean strict() default false;

    String[] tags() default {};
}
