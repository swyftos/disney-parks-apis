package dagger.internal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Target({ElementType.TYPE})
public @interface ComponentDefinitionType {
    Class<?> value();
}
