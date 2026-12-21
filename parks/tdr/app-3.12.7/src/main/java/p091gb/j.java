package p091gb;

import Ca.e;
import Ca.i;
import Ka.p;
import Ka.q;
import Xa.C2067p;
import Xa.InterfaceC2063n;
import Xa.a1;
import Xa.r;
import Za.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p039cb.C2478a;
import p039cb.y;
import p039cb.z;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.h;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0010*\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0018\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR,\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00070\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0011\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004R\u0011\u0010*\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004R\u000b\u0010+\u001a\u00020(8\u0002X\u0082\u0004R\u000b\u0010-\u001a\u00020,8\u0002X\u0082\u0004¨\u0006."}, d2 = {"Lgb/j;", "", "", "permits", "acquiredPermits", "<init>", "(II)V", "Lza/G;", "l", "(LCa/e;)Ljava/lang/Object;", "o", "()I", "n", "()V", "LXa/a1;", "waiter", "", "m", "(LXa/a1;)Z", "w", "()Z", "v", "(Ljava/lang/Object;)Z", "c", "h", "LXa/n;", "k", "(LXa/n;)V", "a", "I", "Lkotlin/Function3;", "", "LCa/i;", "b", "LKa/q;", "onCancellationRelease", "availablePermits", "Lkotlinx/atomicfu/AtomicRef;", "Lgb/m;", "head", "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f33811c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f33812d = AtomicLongFieldUpdater.newUpdater(j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f33813e = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f33814f = AtomicLongFieldUpdater.newUpdater(j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f33815g = AtomicIntegerFieldUpdater.newUpdater(j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int permits;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q<Throwable, G, i, G> onCancellationRelease;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class a extends C4446q implements p<Long, m, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f33818a = new a();

        a() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m a(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ m invoke(Long l10, m mVar) {
            return a(l10.longValue(), mVar);
        }
    }

    /* JADX INFO: compiled from: Semaphore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class b extends C4446q implements p<Long, m, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f33819a = new b();

        b() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m a(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // Ka.p
        public /* bridge */ /* synthetic */ m invoke(Long l10, m mVar) {
            return a(l10.longValue(), mVar);
        }
    }

    public j(int i10, int i11) {
        this.permits = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        m mVar = new m(0L, null, 2);
        this.head$volatile = mVar;
        this.tail$volatile = mVar;
        this._availablePermits$volatile = i10 - i11;
        this.onCancellationRelease = new q() { // from class: gb.i
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return j.u(this.f33810a, (Throwable) obj, (G) obj2, (Ca.i) obj3);
            }
        };
    }

    private final Object l(e<? super G> eVar) {
        C2067p c2067pB = r.b(Da.b.c(eVar));
        try {
            if (!m(c2067pB)) {
                k(c2067pB);
            }
            Object objA = c2067pB.A();
            if (objA == Da.b.f()) {
                h.c(eVar);
            }
            return objA == Da.b.f() ? objA : G.f62060a;
        } catch (Throwable th) {
            c2067pB.O();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean m(a1 waiter) {
        Object objC;
        m mVar = (m) f33813e.get(this);
        long andIncrement = f33814f.getAndIncrement(this);
        a aVar = a.f33818a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33813e;
        long j10 = andIncrement / ((long) l.f33825f);
        loop0: while (true) {
            objC = C2478a.c(mVar, j10, aVar);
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
        int i10 = (int) (andIncrement % ((long) l.f33825f));
        if (l.a(mVar2.getF33826e(), i10, null, waiter)) {
            waiter.a(mVar2, i10);
            return true;
        }
        if (!l.a(mVar2.getF33826e(), i10, l.f33821b, l.f33822c)) {
            return false;
        }
        if (waiter instanceof InterfaceC2063n) {
            C4448t.d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC2063n) waiter).o(G.f62060a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof p078fb.b)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((p078fb.b) waiter).c(G.f62060a);
        }
        return true;
    }

    private final void n() {
        int i10;
        do {
            i10 = f33815g.get(this);
            if (i10 <= this.permits) {
                return;
            }
        } while (!f33815g.compareAndSet(this, i10, this.permits));
    }

    private final int o() {
        int andDecrement;
        do {
            andDecrement = f33815g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u(j jVar, Throwable th, G g10, i iVar) {
        jVar.a();
        return G.f62060a;
    }

    private final boolean v(Object obj) {
        if (!(obj instanceof InterfaceC2063n)) {
            if (obj instanceof p078fb.b) {
                return ((p078fb.b) obj).d(this, G.f62060a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC2063n interfaceC2063n = (InterfaceC2063n) obj;
        Object objL = interfaceC2063n.l(G.f62060a, null, this.onCancellationRelease);
        if (objL == null) {
            return false;
        }
        interfaceC2063n.p(objL);
        return true;
    }

    private final boolean w() {
        Object objC;
        m mVar = (m) f33811c.get(this);
        long andIncrement = f33812d.getAndIncrement(this);
        long j10 = andIncrement / ((long) l.f33825f);
        b bVar = b.f33819a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f33811c;
        loop0: while (true) {
            objC = C2478a.c(mVar, j10, bVar);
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
        if (mVar2.id > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) l.f33825f));
        Object andSet = mVar2.getF33826e().getAndSet(i10, l.f33821b);
        if (andSet != null) {
            if (andSet == l.f33824e) {
                return false;
            }
            return v(andSet);
        }
        int i11 = l.f33820a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (mVar2.getF33826e().get(i10) == l.f33822c) {
                return true;
            }
        }
        return !l.a(mVar2.getF33826e(), i10, l.f33821b, l.f33823d);
    }

    public final void a() {
        do {
            int andIncrement = f33815g.getAndIncrement(this);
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
        return Math.max(f33815g.get(this), 0);
    }

    public final boolean c() {
        while (true) {
            int i10 = f33815g.get(this);
            if (i10 > this.permits) {
                n();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f33815g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }

    public final Object h(e<? super G> eVar) {
        if (o() > 0) {
            return G.f62060a;
        }
        Object objL = l(eVar);
        return objL == Da.b.f() ? objL : G.f62060a;
    }

    protected final void k(InterfaceC2063n<? super G> waiter) {
        while (o() <= 0) {
            C4448t.d(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m((a1) waiter)) {
                return;
            }
        }
        waiter.o(G.f62060a, this.onCancellationRelease);
    }
}
