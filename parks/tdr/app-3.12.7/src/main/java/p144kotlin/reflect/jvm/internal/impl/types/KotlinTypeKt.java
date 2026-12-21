package p144kotlin.reflect.jvm.internal.impl.types;

import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.types.error.ErrorType;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class KotlinTypeKt {
    public static final boolean isError(KotlinType kotlinType) {
        C4448t.f(kotlinType, "<this>");
        UnwrappedType unwrappedTypeUnwrap = kotlinType.unwrap();
        if (unwrappedTypeUnwrap instanceof ErrorType) {
            return true;
        }
        return (unwrappedTypeUnwrap instanceof FlexibleType) && (((FlexibleType) unwrappedTypeUnwrap).getDelegate() instanceof ErrorType);
    }

    public static final boolean isNullable(KotlinType kotlinType) {
        C4448t.f(kotlinType, "<this>");
        return TypeUtils.isNullableType(kotlinType);
    }
}
