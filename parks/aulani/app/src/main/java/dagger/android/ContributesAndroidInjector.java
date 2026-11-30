package dagger.android;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Target({ElementType.METHOD})
public @interface ContributesAndroidInjector {
    Class<?>[] modules() default {};
}
