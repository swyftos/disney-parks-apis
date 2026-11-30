package bn0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¨\u00060"}, d2 = {"Lbn0/p;", "", "<init>", "()V", "Lbn0/y;", "s", "()Lbn0/y;", "Lkotlinx/coroutines/internal/Node;", "current", "h", "(Lbn0/p;)Lbn0/p;", "next", "", "i", "(Lbn0/p;)V", "g", "()Lbn0/p;", "node", "", "e", "(Lbn0/p;)Z", "", "permissionsBitmask", "b", "(Lbn0/p;I)Z", "forbiddenElementsBit", "f", "(I)V", "d", "(Lbn0/p;Lbn0/p;)Z", "q", "()Z", "r", "", "toString", "()Ljava/lang/String;", "p", "isRemoved", "j", "()Ljava/lang/Object;", "k", "nextNode", "l", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,288:1\n1#2:289\n*E\n"})
public class p {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_next$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_prev$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final p g() {
        p pVar;
        Object obj;
        while (true) {
            p pVar2 = (p) b.get(this);
            pVar = pVar2;
            while (true) {
                p pVar3 = null;
                while (true) {
                    obj = a.get(pVar);
                    if (obj == this) {
                        if (pVar2 != pVar && !androidx.concurrent.futures.b.a(b, this, pVar2, pVar)) {
                            break;
                        }
                        break;
                    }
                    if (p()) {
                        return null;
                    }
                    if (!(obj instanceof y)) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        pVar3 = pVar;
                        pVar = (p) obj;
                    } else {
                        if (pVar3 != null) {
                            break;
                        }
                        pVar = (p) b.get(pVar);
                    }
                }
                if (!androidx.concurrent.futures.b.a(a, pVar3, pVar, ((y) obj).ref)) {
                    break;
                }
                pVar = pVar3;
            }
        }
        return pVar;
    }

    private final p h(p current) {
        while (current.p()) {
            current = (p) b.get(current);
        }
        return current;
    }

    private final void i(p next) {
        p pVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        do {
            pVar = (p) atomicReferenceFieldUpdater.get(next);
            if (j() != next) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(b, next, pVar, this));
        if (p()) {
            next.g();
        }
    }

    private final y s() {
        y yVar = (y) c.get(this);
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(this);
        c.set(this, yVar2);
        return yVar2;
    }

    public final boolean b(@NotNull p node, int permissionsBitmask) {
        p pVarL;
        do {
            pVarL = l();
            if (pVarL instanceof n) {
                return (((n) pVarL).forbiddenElementsBitmask & permissionsBitmask) == 0 && pVarL.b(node, permissionsBitmask);
            }
        } while (!pVarL.d(node, this));
        return true;
    }

    @PublishedApi
    public final boolean d(@NotNull p node, @NotNull p next) {
        b.set(node, this);
        a.set(node, next);
        if (!androidx.concurrent.futures.b.a(a, this, next, node)) {
            return false;
        }
        node.i(next);
        return true;
    }

    public final boolean e(@NotNull p node) {
        b.set(node, this);
        a.set(node, this);
        while (j() == this) {
            if (androidx.concurrent.futures.b.a(a, this, this, node)) {
                node.i(this);
                return true;
            }
        }
        return false;
    }

    public final void f(int forbiddenElementsBit) {
        b(new n(forbiddenElementsBit), forbiddenElementsBit);
    }

    @NotNull
    public final Object j() {
        return a.get(this);
    }

    @NotNull
    public final p k() {
        p pVar;
        Object objJ = j();
        y yVar = objJ instanceof y ? (y) objJ : null;
        if (yVar != null && (pVar = yVar.ref) != null) {
            return pVar;
        }
        Intrinsics.checkNotNull(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (p) objJ;
    }

    @NotNull
    public final p l() {
        p pVarG = g();
        return pVarG == null ? h((p) b.get(this)) : pVarG;
    }

    public boolean p() {
        return j() instanceof y;
    }

    public boolean q() {
        return r() == null;
    }

    @PublishedApi
    @Nullable
    public final p r() {
        Object objJ;
        p pVar;
        do {
            objJ = j();
            if (objJ instanceof y) {
                return ((y) objJ).ref;
            }
            if (objJ == this) {
                return (p) objJ;
            }
            Intrinsics.checkNotNull(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            pVar = (p) objJ;
        } while (!androidx.concurrent.futures.b.a(a, this, objJ, pVar.s()));
        pVar.g();
        return null;
    }

    @NotNull
    public String toString() {
        return new PropertyReference0Impl(this) { // from class: bn0.p.a
            public Object get() {
                return Continuation.a(((CallableReference) this).receiver);
            }
        } + '@' + Continuation.b(this);
    }
}
