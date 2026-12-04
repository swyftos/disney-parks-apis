package p007cb;

import Xa.N;
import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.F;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¨\u00060"}, d2 = {"Lcb/n;", "", "<init>", "()V", "Lcb/v;", "u", "()Lcb/v;", "Lkotlinx/coroutines/internal/Node;", "current", "j", "(Lcb/n;)Lcb/n;", "next", "Lza/G;", "k", "(Lcb/n;)V", "i", "()Lcb/n;", "node", "", "f", "(Lcb/n;)Z", "", "permissionsBitmask", "d", "(Lcb/n;I)Z", "forbiddenElementsBit", "h", "(I)V", "e", "(Lcb/n;Lcb/n;)Z", "s", "()Z", "t", "", "toString", "()Ljava/lang/String;", "r", "isRemoved", "l", "()Ljava/lang/Object;", "m", "nextNode", "n", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class n {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_prev$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final n i() {
        n nVar;
        Object obj;
        while (true) {
            n nVar2 = (n) b.get(this);
            nVar = nVar2;
            while (true) {
                n nVar3 = null;
                while (true) {
                    obj = a.get(nVar);
                    if (obj == this) {
                        if (nVar2 != nVar && !b.a(b, this, nVar2, nVar)) {
                            break;
                        }
                        break;
                    }
                    if (r()) {
                        return null;
                    }
                    if (!(obj instanceof v)) {
                        C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        nVar3 = nVar;
                        nVar = (n) obj;
                    } else {
                        if (nVar3 != null) {
                            break;
                        }
                        nVar = (n) b.get(nVar);
                    }
                }
                if (!b.a(a, nVar3, nVar, ((v) obj).ref)) {
                    break;
                }
                nVar = nVar3;
            }
        }
        return nVar;
    }

    private final n j(n current) {
        while (current.r()) {
            current = (n) b.get(current);
        }
        return current;
    }

    private final void k(n next) {
        n nVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        do {
            nVar = (n) atomicReferenceFieldUpdater.get(next);
            if (l() != next) {
                return;
            }
        } while (!b.a(b, next, nVar, this));
        if (r()) {
            next.i();
        }
    }

    private final v u() {
        v vVar = (v) c.get(this);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this);
        c.set(this, vVar2);
        return vVar2;
    }

    public final boolean d(n node, int permissionsBitmask) {
        n nVarN;
        do {
            nVarN = n();
            if (nVarN instanceof C0660l) {
                return (((C0660l) nVarN).forbiddenElementsBitmask & permissionsBitmask) == 0 && nVarN.d(node, permissionsBitmask);
            }
        } while (!nVarN.e(node, this));
        return true;
    }

    public final boolean e(n node, n next) {
        b.set(node, this);
        a.set(node, next);
        if (!b.a(a, this, next, node)) {
            return false;
        }
        node.k(next);
        return true;
    }

    public final boolean f(n node) {
        b.set(node, this);
        a.set(node, this);
        while (l() == this) {
            if (b.a(a, this, this, node)) {
                node.k(this);
                return true;
            }
        }
        return false;
    }

    public final void h(int forbiddenElementsBit) {
        d(new C0660l(forbiddenElementsBit), forbiddenElementsBit);
    }

    public final Object l() {
        return a.get(this);
    }

    public final n m() {
        n nVar;
        Object objL = l();
        v vVar = objL instanceof v ? (v) objL : null;
        if (vVar != null && (nVar = vVar.ref) != null) {
            return nVar;
        }
        C1346t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (n) objL;
    }

    public final n n() {
        n nVarI = i();
        return nVarI == null ? j((n) b.get(this)) : nVarI;
    }

    public boolean r() {
        return l() instanceof v;
    }

    public boolean s() {
        return t() == null;
    }

    public final n t() {
        Object objL;
        n nVar;
        do {
            objL = l();
            if (objL instanceof v) {
                return ((v) objL).ref;
            }
            if (objL == this) {
                return (n) objL;
            }
            C1346t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            nVar = (n) objL;
        } while (!b.a(a, this, objL, nVar.u()));
        nVar.i();
        return null;
    }

    public String toString() {
        return new F(this) { // from class: cb.n.a
            @Override // Qa.n
            public Object get() {
                return N.a(this.receiver);
            }
        } + '@' + N.b(this);
    }
}
