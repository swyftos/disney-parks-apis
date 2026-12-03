package p032kotlin.reflect.jvm.internal.impl.types.extensions;

import java.util.List;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;

/* JADX INFO: compiled from: TypeAttributeTranslators.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class TypeAttributeTranslators {
    private final List<TypeAttributeTranslator> translators;

    /* JADX WARN: Multi-variable type inference failed */
    public TypeAttributeTranslators(List<? extends TypeAttributeTranslator> translators) {
        C1346t.f(translators, "translators");
        this.translators = translators;
    }

    public final List<TypeAttributeTranslator> getTranslators() {
        return this.translators;
    }
}
