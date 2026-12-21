package p012ab;

import Ca.i;
import Za.a;
import p026bb.l;
import p039cb.B;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "value", "Lab/p;", "a", "(Ljava/lang/Object;)Lab/p;", "Lab/x;", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "Lab/d;", "d", "(Lab/x;LCa/i;ILZa/a;)Lab/d;", "Lcb/B;", "Lcb/B;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final B f14947a = new B("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final B f14948b = new B("PENDING");

    public static final <T> p<T> a(T t10) {
        if (t10 == null) {
            t10 = (T) l.f22885a;
        }
        return new y(t10);
    }

    public static final <T> d<T> d(x<? extends T> xVar, i iVar, int i10, a aVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || aVar != a.DROP_OLDEST) ? v.e(xVar, iVar, i10, aVar) : xVar;
    }
}
