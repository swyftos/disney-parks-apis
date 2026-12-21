package kotlinx.p000serialization.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.p000serialization.KSerializer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
final class ConcurrentHashMapCache implements SerializerCache {
    private final ConcurrentHashMap cache;
    private final Function1 compute;

    public ConcurrentHashMapCache(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "compute");
        this.compute = function1;
        this.cache = new ConcurrentHashMap();
    }

    @Override // kotlinx.p000serialization.internal.SerializerCache
    public KSerializer get(KClass kClass) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(kClass, "key");
        ConcurrentHashMap concurrentHashMap = this.cache;
        Class javaClass = JvmClassMappingKt.getJavaClass(kClass);
        Object cacheEntry = concurrentHashMap.get(javaClass);
        if (cacheEntry == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (cacheEntry = new CacheEntry((KSerializer) this.compute.invoke(kClass))))) != null) {
            cacheEntry = objPutIfAbsent;
        }
        return ((CacheEntry) cacheEntry).serializer;
    }
}
