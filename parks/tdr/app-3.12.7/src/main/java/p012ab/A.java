package p012ab;

import Ca.e;
import Da.b;
import O.d;
import Xa.C2067p;
import java.util.concurrent.atomic.AtomicReference;
import p026bb.c;
import p039cb.C2480c;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.h;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.r;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lab/A;", "Lbb/c;", "Lab/y;", "<init>", "()V", "flow", "", "d", "(Lab/y;)Z", "", "LCa/e;", "Lza/G;", "f", "(Lab/y;)[LCa/e;", "g", "h", "()Z", "e", "(LCa/e;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lkotlinx/coroutines/internal/WorkaroundAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "_state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class A extends c<y<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<Object> _state = new AtomicReference<>(null);

    @Override // p026bb.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(y<?> flow) {
        if (C2480c.a(this._state) != null) {
            return false;
        }
        C2480c.b(this._state, z.f14947a);
        return true;
    }

    public final Object e(e<? super G> eVar) {
        C2067p c2067p = new C2067p(b.c(eVar), 1);
        c2067p.G();
        if (!d.a(this._state, z.f14947a, c2067p)) {
            r.Companion companion = r.INSTANCE;
            c2067p.resumeWith(r.b(G.f62060a));
        }
        Object objA = c2067p.A();
        if (objA == b.f()) {
            h.c(eVar);
        }
        return objA == b.f() ? objA : G.f62060a;
    }

    @Override // p026bb.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e<G>[] b(y<?> flow) {
        C2480c.b(this._state, null);
        return p026bb.b.f22866a;
    }

    public final void g() {
        AtomicReference<Object> atomicReference = this._state;
        while (true) {
            Object objA = C2480c.a(atomicReference);
            if (objA == null || objA == z.f14948b) {
                return;
            }
            if (objA == z.f14947a) {
                if (d.a(this._state, objA, z.f14948b)) {
                    return;
                }
            } else if (d.a(this._state, objA, z.f14947a)) {
                r.Companion companion = r.INSTANCE;
                ((C2067p) objA).resumeWith(r.b(G.f62060a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this._state.getAndSet(z.f14947a);
        C4448t.c(andSet);
        return andSet == z.f14948b;
    }
}
