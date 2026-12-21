package Xa;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0003\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"T", "Lza/r;", "", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "LXa/n;", "caller", "c", "(Ljava/lang/Object;LXa/n;)Ljava/lang/Object;", "state", "LCa/e;", "uCont", "a", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class D {
    public static final <T> Object a(Object obj, Ca.e<? super T> eVar) {
        if (!(obj instanceof C)) {
            return p337za.r.b(obj);
        }
        p337za.r.Companion companion = p337za.r.INSTANCE;
        return p337za.r.b(p337za.s.a(((C) obj).cause));
    }

    public static final <T> Object b(Object obj) {
        Throwable thE = p337za.r.e(obj);
        return thE == null ? obj : new C(thE, false, 2, null);
    }

    public static final <T> Object c(Object obj, InterfaceC2063n<?> interfaceC2063n) {
        Throwable thE = p337za.r.e(obj);
        return thE == null ? obj : new C(thE, false, 2, null);
    }
}
