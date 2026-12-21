package Xa;

import p039cb.C2484g;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "LXa/n;", "LXa/m;", "handler", "Lza/G;", "c", "(LXa/n;LXa/m;)V", "LCa/e;", "delegate", "LXa/p;", "b", "(LCa/e;)LXa/p;", "LXa/e0;", "handle", "a", "(LXa/n;LXa/e0;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class r {
    public static final void a(InterfaceC2063n<?> interfaceC2063n, InterfaceC2046e0 interfaceC2046e0) {
        c(interfaceC2063n, new C2048f0(interfaceC2046e0));
    }

    public static final <T> C2067p<T> b(Ca.e<? super T> eVar) {
        if (!(eVar instanceof C2484g)) {
            return new C2067p<>(eVar, 1);
        }
        C2067p<T> c2067pN = ((C2484g) eVar).n();
        if (c2067pN != null) {
            if (!c2067pN.P()) {
                c2067pN = null;
            }
            if (c2067pN != null) {
                return c2067pN;
            }
        }
        return new C2067p<>(eVar, 2);
    }

    public static final <T> void c(InterfaceC2063n<? super T> interfaceC2063n, InterfaceC2061m interfaceC2061m) {
        if (!(interfaceC2063n instanceof C2067p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C2067p) interfaceC2063n).J(interfaceC2061m);
    }
}
