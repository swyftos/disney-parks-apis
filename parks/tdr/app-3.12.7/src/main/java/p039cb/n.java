package p039cb;

import Xa.P;
import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.F;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¨\u00060"}, d2 = {"Lcb/n;", "", "<init>", "()V", "Lcb/v;", "u", "()Lcb/v;", "Lkotlinx/coroutines/internal/Node;", "current", "j", "(Lcb/n;)Lcb/n;", "next", "Lza/G;", "k", "(Lcb/n;)V", "i", "()Lcb/n;", "node", "", "f", "(Lcb/n;)Z", "", "permissionsBitmask", "d", "(Lcb/n;I)Z", "forbiddenElementsBit", "h", "(I)V", "e", "(Lcb/n;Lcb/n;)Z", "s", "()Z", "t", "", "toString", "()Ljava/lang/String;", "r", "isRemoved", "l", "()Ljava/lang/Object;", "m", "nextNode", "n", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23294a = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23295b = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23296c = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final n i() {
        n nVar;
        Object obj;
        while (true) {
            n nVar2 = (n) f23295b.get(this);
            nVar = nVar2;
            while (true) {
                n nVar3 = null;
                while (true) {
                    obj = f23294a.get(nVar);
                    if (obj == this) {
                        if (nVar2 != nVar && !b.a(f23295b, this, nVar2, nVar)) {
                            break;
                        }
                        break;
                    }
                    if (r()) {
                        return null;
                    }
                    if (!(obj instanceof v)) {
                        C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        nVar3 = nVar;
                        nVar = (n) obj;
                    } else {
                        if (nVar3 != null) {
                            break;
                        }
                        nVar = (n) f23295b.get(nVar);
                    }
                }
                if (!b.a(f23294a, nVar3, nVar, ((v) obj).ref)) {
                    break;
                }
                nVar = nVar3;
            }
        }
        return nVar;
    }

    private final n j(n current) {
        while (current.r()) {
            current = (n) f23295b.get(current);
        }
        return current;
    }

    private final void k(n next) {
        n nVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23295b;
        do {
            nVar = (n) atomicReferenceFieldUpdater.get(next);
            if (l() != next) {
                return;
            }
        } while (!b.a(f23295b, next, nVar, this));
        if (r()) {
            next.i();
        }
    }

    private final v u() {
        v vVar = (v) f23296c.get(this);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this);
        f23296c.set(this, vVar2);
        return vVar2;
    }

    public final boolean d(n node, int permissionsBitmask) {
        n nVarN;
        do {
            nVarN = n();
            if (nVarN instanceof C2489l) {
                return (((C2489l) nVarN).forbiddenElementsBitmask & permissionsBitmask) == 0 && nVarN.d(node, permissionsBitmask);
            }
        } while (!nVarN.e(node, this));
        return true;
    }

    public final boolean e(n node, n next) {
        f23295b.set(node, this);
        f23294a.set(node, next);
        if (!b.a(f23294a, this, next, node)) {
            return false;
        }
        node.k(next);
        return true;
    }

    public final boolean f(n node) {
        f23295b.set(node, this);
        f23294a.set(node, this);
        while (l() == this) {
            if (b.a(f23294a, this, this, node)) {
                node.k(this);
                return true;
            }
        }
        return false;
    }

    public final void h(int forbiddenElementsBit) {
        d(new C2489l(forbiddenElementsBit), forbiddenElementsBit);
    }

    public final Object l() {
        return f23294a.get(this);
    }

    public final n m() {
        n nVar;
        Object objL = l();
        v vVar = objL instanceof v ? (v) objL : null;
        if (vVar != null && (nVar = vVar.ref) != null) {
            return nVar;
        }
        C4448t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (n) objL;
    }

    public final n n() {
        n nVarI = i();
        return nVarI == null ? j((n) f23295b.get(this)) : nVarI;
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
            C4448t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            nVar = (n) objL;
        } while (!b.a(f23294a, this, objL, nVar.u()));
        nVar.i();
        return null;
    }

    public String toString() {
        return new F(this) { // from class: cb.n.a
            @Override // Qa.n
            public Object get() {
                return P.a(this.receiver);
            }
        } + '@' + P.b(this);
    }
}
