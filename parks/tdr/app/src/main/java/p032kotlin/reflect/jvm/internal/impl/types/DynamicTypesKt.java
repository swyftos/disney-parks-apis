package p032kotlin.reflect.jvm.internal.impl.types;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: dynamicTypes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class DynamicTypesKt {
    public static final boolean isDynamic(KotlinType kotlinType) {
        C1346t.f(kotlinType, "<this>");
        return kotlinType.unwrap() instanceof DynamicType;
    }
}
