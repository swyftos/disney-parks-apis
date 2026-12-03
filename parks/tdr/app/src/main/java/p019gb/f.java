package p019gb;

import Ca.e;
import Ca.i;
import Ka.l;
import Ka.q;
import Xa.C0550n;
import Xa.C0554p;
import Xa.I;
import Xa.InterfaceC0546l;
import Xa.N;
import Xa.Y0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.y;
import p016fb.b;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.h;
import p079za.G;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001$B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017RR\u0010\u001f\u001a@\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u00180\u0018j\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070#8\u0002X\u0082\u0004¨\u0006%"}, d2 = {"Lgb/f;", "Lgb/j;", "Lgb/a;", "", "locked", "<init>", "(Z)V", "", "owner", "", "B", "(Ljava/lang/Object;)I", "Lza/G;", "D", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "G", "d", "e", "(Ljava/lang/Object;)Z", "g", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Lkotlin/Function3;", "Lfb/b;", "", "LCa/i;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "h", "LKa/q;", "onSelectCancellationUnlockConstructor", "f", "()Z", "isLocked", "Lkotlinx/atomicfu/AtomicRef;", "a", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class f extends j implements p019gb.a {
    private static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final q<b<?>, Object, Object, q<Throwable, Object, i, G>> onSelectCancellationUnlockConstructor;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJO\u0010\u0011\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00062 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0013\u001a\u00020\u0002\"\b\b\u0000\u0010\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00028\u00002 \u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u001b\u001a\u00020\u00022\u0018\u0010\u001a\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00020\u0018j\u0002`\u0019H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ$\u0010!\u001a\u00020\u00022\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u001c\u0010$\u001a\u00020\u0002*\u00020#2\u0006\u0010\u000b\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b$\u0010%J\u001e\u0010(\u001a\u00020\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020&H\u0096\u0001¢\u0006\u0004\b(\u0010\u0017R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lgb/f$a;", "LXa/l;", "Lza/G;", "LXa/Y0;", "LXa/n;", "cont", "", "owner", "<init>", "(Lgb/f;LXa/n;Ljava/lang/Object;)V", "R", "value", "idempotent", "Lkotlin/Function3;", "", "LCa/i;", "onCancellation", "j", "(Lza/G;Ljava/lang/Object;LKa/q;)Ljava/lang/Object;", "f", "(Lza/G;LKa/q;)V", "token", "o", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "g", "(LKa/l;)V", "Lcb/y;", "segment", "", "index", "a", "(Lcb/y;I)V", "LXa/I;", "i", "(LXa/I;Lza/G;)V", "Lza/r;", "result", "resumeWith", "LXa/n;", "b", "Ljava/lang/Object;", "getContext", "()LCa/i;", "context", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    final class a implements InterfaceC0546l<G>, Y0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final C0550n<G> cont;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Object owner;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C0550n<? super G> c0550n, Object obj) {
            this.cont = c0550n;
            this.owner = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G h(f fVar, a aVar, Throwable th) {
            fVar.g(aVar.owner);
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G k(f fVar, a aVar, Throwable th, G g, i iVar) {
            f.A().set(fVar, aVar.owner);
            fVar.g(aVar.owner);
            return G.a;
        }

        @Override // Xa.Y0
        public void a(y<?> segment, int index) {
            this.cont.a(segment, index);
        }

        @Override // Xa.InterfaceC0546l
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public <R extends G> void m(R value, q<? super Throwable, ? super R, ? super i, G> onCancellation) {
            f.A().set(f.this, this.owner);
            C0550n<G> c0550n = this.cont;
            final f fVar = f.this;
            c0550n.P(value, new l() { // from class: gb.e
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return f.a.h(fVar, this, (Throwable) obj);
                }
            });
        }

        @Override // Xa.InterfaceC0546l
        public void g(l<? super Throwable, G> handler) {
            this.cont.g(handler);
        }

        @Override // Ca.e
        public i getContext() {
            return this.cont.getContext();
        }

        @Override // Xa.InterfaceC0546l
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(I i, G g) {
            this.cont.d(i, g);
        }

        @Override // Xa.InterfaceC0546l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public <R extends G> Object e(R value, Object idempotent, q<? super Throwable, ? super R, ? super i, G> onCancellation) {
            final f fVar = f.this;
            Object objE = this.cont.e(value, idempotent, new q() { // from class: gb.d
                @Override // Ka.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f.a.k(fVar, this, (Throwable) obj, (G) obj2, (i) obj3);
                }
            });
            if (objE != null) {
                f.A().set(f.this, this.owner);
            }
            return objE;
        }

        @Override // Xa.InterfaceC0546l
        public void o(Object token) {
            this.cont.o(token);
        }

        @Override // Ca.e
        public void resumeWith(Object result) {
            this.cont.resumeWith(result);
        }
    }

    public f(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : g.a;
        this.onSelectCancellationUnlockConstructor = new q() { // from class: gb.b
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f.E(this.a, (p016fb.b) obj, obj2, obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater A() {
        return i;
    }

    private final int B(Object owner) {
        while (f()) {
            Object obj = i.get(this);
            if (obj != g.a) {
                return obj == owner ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object C(f fVar, Object obj, e<? super G> eVar) {
        if (fVar.e(obj)) {
            return G.a;
        }
        Object objD = fVar.D(obj, eVar);
        return objD == Da.b.f() ? objD : G.a;
    }

    private final Object D(Object obj, e<? super G> eVar) {
        C0550n c0550nB = C0554p.b(Da.b.c(eVar));
        try {
            k(new a(c0550nB, obj));
            Object objY = c0550nB.y();
            if (objY == Da.b.f()) {
                h.c(eVar);
            }
            return objY == Da.b.f() ? objY : G.a;
        } catch (Throwable th) {
            c0550nB.N();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q E(final f fVar, b bVar, final Object obj, Object obj2) {
        return new q() { // from class: gb.c
            @Override // Ka.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return f.F(this.a, obj, (Throwable) obj3, obj4, (i) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(f fVar, Object obj, Throwable th, Object obj2, i iVar) {
        fVar.g(obj);
        return G.a;
    }

    private final int G(Object owner) {
        while (!c()) {
            if (owner == null) {
                return 1;
            }
            int iB = B(owner);
            if (iB == 1) {
                return 2;
            }
            if (iB == 2) {
                return 1;
            }
        }
        i.set(this, owner);
        return 0;
    }

    @Override // p019gb.a
    public Object d(Object obj, e<? super G> eVar) {
        return C(this, obj, eVar);
    }

    @Override // p019gb.a
    public boolean e(Object owner) {
        int iG = G(owner);
        if (iG == 0) {
            return true;
        }
        if (iG == 1) {
            return false;
        }
        if (iG != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + owner).toString());
    }

    @Override // p019gb.a
    public boolean f() {
        return b() == 0;
    }

    @Override // p019gb.a
    public void g(Object owner) {
        while (f()) {
            Object obj = i.get(this);
            if (obj != g.a) {
                if (obj != owner && owner != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj + ", but " + owner + " is expected").toString());
                }
                if (androidx.concurrent.futures.b.a(i, this, obj, g.a)) {
                    a();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + N.b(this) + "[isLocked=" + f() + ",owner=" + i.get(this) + ']';
    }
}
