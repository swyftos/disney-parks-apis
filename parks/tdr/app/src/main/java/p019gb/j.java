package p019gb;

import Ca.e;
import Ca.i;
import Ka.p;
import Ka.q;
import Xa.C0550n;
import Xa.C0554p;
import Xa.InterfaceC0546l;
import Xa.Y0;
import Za.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0649a;
import p007cb.y;
import p007cb.z;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.h;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0018\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0011\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004R\u0011\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010+\u001a\u00020(8\u0002X\u0082\u0004R\u000b\u0010-\u001a\u00020,8\u0002X\u0082\u0004¨\u0006."}, d2 = {"Lgb/j;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "Lza/G;", "l", "(LCa/e;)Ljava/lang/Object;", "o", "()I", "n", "()V", "LXa/Y0;", "waiter", "", "m", "(LXa/Y0;)Z", "w", "()Z", "v", "(Ljava/lang/Object;)Z", "c", "h", "LXa/l;", "k", "(LXa/l;)V", "a", "I", "Lkotlin/Function3;", "", "LCa/i;", "b", "LKa/q;", "onCancellationRelease", "availablePermits", "Lkotlinx/atomicfu/AtomicRef;", "Lgb/m;", "head", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class j {
    private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "head$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(j.class, "deqIdx$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "tail$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(j.class, "enqIdx$volatile");
    private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int permits;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final q<Throwable, G, i, G> onCancellationRelease;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    /* synthetic */ class a extends C1344q implements p<Long, m, m> {
        public static final a a = new a();

        a() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m a(long j, m mVar) {
            return l.j(j, mVar);
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ m invoke(Long l, m mVar) {
            return a(l.longValue(), mVar);
        }
    }

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    /* synthetic */ class b extends C1344q implements p<Long, m, m> {
        public static final b a = new b();

        b() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m a(long j, m mVar) {
            return l.j(j, mVar);
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ m invoke(Long l, m mVar) {
            return a(l.longValue(), mVar);
        }
    }

    public j(int i, int i2) {
        this.permits = i;
        if (i <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i).toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i).toString());
        }
        m mVar = new m(0L, null, 2);
        this.head$volatile = mVar;
        this.tail$volatile = mVar;
        this._availablePermits$volatile = i - i2;
        this.onCancellationRelease = new q() { // from class: gb.i
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j.u(this.a, (Throwable) obj, (G) obj2, (Ca.i) obj3);
            }
        };
    }

    private final Object l(e<? super G> eVar) {
        C0550n c0550nB = C0554p.b(Da.b.c(eVar));
        try {
            if (!m(c0550nB)) {
                k(c0550nB);
            }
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
    public final boolean m(Y0 waiter) {
        Object objC;
        m mVar = (m) e.get(this);
        long andIncrement = f.getAndIncrement(this);
        a aVar = a.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        long j = andIncrement / ((long) l.f);
        loop0: while (true) {
            objC = C0649a.c(mVar, j, aVar);
            if (!z.c(objC)) {
                y yVarB = z.b(objC);
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.id >= yVarB.id) {
                        break loop0;
                    }
                    if (!yVarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, yVarB)) {
                        if (!yVar.p()) {
                            break loop0;
                        }
                        yVar.n();
                        break loop0;
                    }
                    if (yVarB.p()) {
                        yVarB.n();
                    }
                }
            } else {
                break;
            }
        }
        m mVar2 = (m) z.b(objC);
        int i = (int) (andIncrement % ((long) l.f));
        if (l.a(mVar2.getE(), i, null, waiter)) {
            waiter.a(mVar2, i);
            return true;
        }
        if (!l.a(mVar2.getE(), i, l.b, l.c)) {
            return false;
        }
        if (waiter instanceof InterfaceC0546l) {
            C1346t.d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC0546l) waiter).m(G.a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof p016fb.b)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((p016fb.b) waiter).c(G.a);
        }
        return true;
    }

    private final void n() {
        int i;
        do {
            i = g.get(this);
            if (i <= this.permits) {
                return;
            }
        } while (!g.compareAndSet(this, i, this.permits));
    }

    private final int o() {
        int andDecrement;
        do {
            andDecrement = g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(j jVar, Throwable th, G g2, i iVar) {
        jVar.a();
        return G.a;
    }

    private final boolean v(Object obj) {
        if (!(obj instanceof InterfaceC0546l)) {
            if (obj instanceof p016fb.b) {
                return ((p016fb.b) obj).d(this, G.a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC0546l interfaceC0546l = (InterfaceC0546l) obj;
        Object objE = interfaceC0546l.e(G.a, null, this.onCancellationRelease);
        if (objE == null) {
            return false;
        }
        interfaceC0546l.o(objE);
        return true;
    }

    private final boolean w() {
        Object objC;
        m mVar = (m) c.get(this);
        long andIncrement = d.getAndIncrement(this);
        long j = andIncrement / ((long) l.f);
        b bVar = b.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        loop0: while (true) {
            objC = C0649a.c(mVar, j, bVar);
            if (z.c(objC)) {
                break;
            }
            y yVarB = z.b(objC);
            while (true) {
                y yVar = (y) atomicReferenceFieldUpdater.get(this);
                if (yVar.id >= yVarB.id) {
                    break loop0;
                }
                if (!yVarB.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, yVarB)) {
                    if (!yVar.p()) {
                        break loop0;
                    }
                    yVar.n();
                    break loop0;
                }
                if (yVarB.p()) {
                    yVarB.n();
                }
            }
        }
        m mVar2 = (m) z.b(objC);
        mVar2.c();
        if (mVar2.id > j) {
            return false;
        }
        int i = (int) (andIncrement % ((long) l.f));
        Object andSet = mVar2.getE().getAndSet(i, l.b);
        if (andSet != null) {
            if (andSet == l.e) {
                return false;
            }
            return v(andSet);
        }
        int i2 = l.a;
        for (int i3 = 0; i3 < i2; i3++) {
            if (mVar2.getE().get(i) == l.c) {
                return true;
            }
        }
        return !l.a(mVar2.getE(), i, l.b, l.d);
    }

    public final void a() {
        do {
            int andIncrement = g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                n();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!w());
    }

    public final int b() {
        return Math.max(g.get(this), 0);
    }

    public final boolean c() {
        while (true) {
            int i = g.get(this);
            if (i > this.permits) {
                n();
            } else {
                if (i <= 0) {
                    return false;
                }
                if (g.compareAndSet(this, i, i - 1)) {
                    return true;
                }
            }
        }
    }

    public final Object h(e<? super G> eVar) {
        if (o() > 0) {
            return G.a;
        }
        Object objL = l(eVar);
        return objL == Da.b.f() ? objL : G.a;
    }

    protected final void k(InterfaceC0546l<? super G> waiter) {
        while (o() <= 0) {
            C1346t.d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m((Y0) waiter)) {
                return;
            }
        }
        waiter.m(G.a, this.onCancellationRelease);
    }
}
