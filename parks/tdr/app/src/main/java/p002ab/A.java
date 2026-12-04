package p002ab;

import Ca.e;
import Da.b;
import O.d;
import Xa.C0550n;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.c;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0651c;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.r;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lab/A;", "Lbb/c;", "Lab/y;", "<init>", "()V", "flow", "", "d", "(Lab/y;)Z", "", "LCa/e;", "Lza/G;", "f", "(Lab/y;)[LCa/e;", "g", "h", "()Z", "e", "(LCa/e;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lkotlinx/coroutines/internal/WorkaroundAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "_state", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class A extends c<y<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AtomicReference<Object> _state = new AtomicReference<>(null);

    @Override // kotlin.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(y<?> flow) {
        if (C0651c.a(this._state) != null) {
            return false;
        }
        C0651c.b(this._state, z.a);
        return true;
    }

    public final Object e(e<? super G> eVar) {
        C0550n c0550n = new C0550n(b.c(eVar), 1);
        c0550n.E();
        if (!d.a(this._state, z.a, c0550n)) {
            r.Companion companion = r.INSTANCE;
            c0550n.resumeWith(r.b(G.a));
        }
        Object objY = c0550n.y();
        if (objY == b.f()) {
            h.c(eVar);
        }
        return objY == b.f() ? objY : G.a;
    }

    @Override // kotlin.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e<G>[] b(y<?> flow) {
        C0651c.b(this._state, null);
        return kotlin.b.a;
    }

    public final void g() {
        AtomicReference<Object> atomicReference = this._state;
        while (true) {
            Object objA = C0651c.a(atomicReference);
            if (objA == null || objA == z.b) {
                return;
            }
            if (objA == z.a) {
                if (d.a(this._state, objA, z.b)) {
                    return;
                }
            } else if (d.a(this._state, objA, z.a)) {
                r.Companion companion = r.INSTANCE;
                ((C0550n) objA).resumeWith(r.b(G.a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this._state.getAndSet(z.a);
        C1346t.c(andSet);
        return andSet == z.b;
    }
}
