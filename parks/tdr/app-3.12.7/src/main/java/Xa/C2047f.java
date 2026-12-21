package Xa;

import java.util.Collection;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;

/* JADX INFO: renamed from: Xa.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Await.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a,\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "", "LXa/T;", "", "a", "(Ljava/util/Collection;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2047f {
    public static final <T> Object a(Collection<? extends T<? extends T>> collection, Ca.e<? super List<? extends T>> eVar) {
        return collection.isEmpty() ? C4423q.k() : new C2045e((T[]) collection.toArray(new T[0])).c(eVar);
    }
}
