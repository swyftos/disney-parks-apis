package p032kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class AnnotationsKt {
    public static final Annotations composeAnnotations(Annotations first, Annotations second) {
        C1346t.f(first, "first");
        C1346t.f(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new CompositeAnnotations(first, second);
    }
}
