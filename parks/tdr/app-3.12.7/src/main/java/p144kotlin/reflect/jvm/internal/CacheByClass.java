package p144kotlin.reflect.jvm.internal;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00028\u00002\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lkotlin/reflect/jvm/internal/CacheByClass;", "V", "", "<init>", "()V", "Ljava/lang/Class;", "key", "get", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lza/G;", "clear", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CacheByClass<V> {
    public abstract void clear();

    public abstract V get(Class<?> key);
}
