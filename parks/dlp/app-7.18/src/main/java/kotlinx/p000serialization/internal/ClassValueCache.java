package kotlinx.p000serialization.internal;

import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.p000serialization.KSerializer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
final class ClassValueCache implements SerializerCache {
    private final ClassValueReferences classValue;
    private final Function1 compute;

    public ClassValueCache(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "compute");
        this.compute = function1;
        this.classValue = new ClassValueReferences();
    }

    public final Function1 getCompute() {
        return this.compute;
    }

    @Override // kotlinx.p000serialization.internal.SerializerCache
    public KSerializer get(final KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "key");
        Object obj = this.classValue.get(JvmClassMappingKt.getJavaClass(kClass));
        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
        MutableSoftReference mutableSoftReference = (MutableSoftReference) obj;
        Object orSetWithLock = mutableSoftReference.reference.get();
        if (orSetWithLock == null) {
            orSetWithLock = mutableSoftReference.getOrSetWithLock(new Function0<Object>() { // from class: kotlinx.serialization.internal.ClassValueCache$get$$inlined$getOrSet$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public final Object invoke() {
                    return new CacheEntry((KSerializer) this.this$0.getCompute().invoke(kClass));
                }
            });
        }
        return ((CacheEntry) orSetWithLock).serializer;
    }
}
