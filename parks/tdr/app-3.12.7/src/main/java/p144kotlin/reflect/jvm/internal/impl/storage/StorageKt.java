package p144kotlin.reflect.jvm.internal.impl.storage;

import Qa.m;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: storage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class StorageKt {
    public static final <T> T getValue(NotNullLazyValue<? extends T> notNullLazyValue, Object obj, m<?> p10) {
        C4448t.f(notNullLazyValue, "<this>");
        C4448t.f(p10, "p");
        return (T) notNullLazyValue.invoke();
    }

    public static final <T> T getValue(NullableLazyValue<? extends T> nullableLazyValue, Object obj, m<?> p10) {
        C4448t.f(nullableLazyValue, "<this>");
        C4448t.f(p10, "p");
        return (T) nullableLazyValue.invoke();
    }
}
