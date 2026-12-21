package p144kotlin.reflect.jvm.internal.impl.types;

import Qa.d;
import p144kotlin.reflect.jvm.internal.impl.types.TypeAttribute;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class TypeAttribute<T extends TypeAttribute<? extends T>> {
    public abstract T add(T t10);

    public abstract d<? extends T> getKey();

    public abstract T intersect(T t10);
}
