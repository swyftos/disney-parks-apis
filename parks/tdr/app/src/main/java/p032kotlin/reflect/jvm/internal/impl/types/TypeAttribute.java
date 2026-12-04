package p032kotlin.reflect.jvm.internal.impl.types;

import Qa.d;
import p032kotlin.reflect.jvm.internal.impl.types.TypeAttribute;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class TypeAttribute<T extends TypeAttribute<? extends T>> {
    public abstract T add(T t);

    public abstract d<? extends T> getKey();

    public abstract T intersect(T t);
}
