package p032kotlin.reflect.jvm.internal.impl.storage;

import Qa.m;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: storage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class StorageKt {
    public static final <T> T getValue(NotNullLazyValue<? extends T> notNullLazyValue, Object obj, m<?> p) {
        C1346t.f(notNullLazyValue, "<this>");
        C1346t.f(p, "p");
        return (T) notNullLazyValue.invoke();
    }

    public static final <T> T getValue(NullableLazyValue<? extends T> nullableLazyValue, Object obj, m<?> p) {
        C1346t.f(nullableLazyValue, "<this>");
        C1346t.f(p, "p");
        return (T) nullableLazyValue.invoke();
    }
}
