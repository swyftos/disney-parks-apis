package p012ab;

import Za.a;
import p026bb.g;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lab/d;", "", "capacity", "LZa/a;", "onBufferOverflow", "a", "(Lab/d;ILZa/a;)Lab/d;", "c", "(Lab/d;)Lab/d;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class j {
    public static final <T> d<T> a(d<? extends T> dVar, int i10, a aVar) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && aVar != a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            aVar = a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        a aVar2 = aVar;
        return dVar instanceof p026bb.j ? bb.j.a.a((p026bb.j) dVar, null, i11, aVar2, 1, null) : new g(dVar, null, i11, aVar2, 2, null);
    }

    public static /* synthetic */ d b(d dVar, int i10, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        return f.c(dVar, i10, aVar);
    }

    public static final <T> d<T> c(d<? extends T> dVar) {
        return b(dVar, -1, null, 2, null);
    }
}
