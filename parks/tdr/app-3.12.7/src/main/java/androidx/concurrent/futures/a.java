package androidx.concurrent.futures;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AbstractResolvableFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f17187d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f17188e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f17189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f17190g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f17191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f17192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile i f17193c;

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f17194c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f17195d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f17196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f17197b;

        static {
            if (a.f17187d) {
                f17195d = null;
                f17194c = null;
            } else {
                f17195d = new c(false, null);
                f17194c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f17196a = z10;
            this.f17197b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f17198b = new d(new C0198a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f17199a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractResolvableFuture.java */
        class C0198a extends Throwable {
            C0198a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f17199a = (Throwable) a.j(th);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f17200d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f17201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f17202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f17203c;

        e(Runnable runnable, Executor executor) {
            this.f17201a = runnable;
            this.f17202b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f17204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f17205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f17206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f17207d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f17208e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f17204a = atomicReferenceFieldUpdater;
            this.f17205b = atomicReferenceFieldUpdater2;
            this.f17206c = atomicReferenceFieldUpdater3;
            this.f17207d = atomicReferenceFieldUpdater4;
            this.f17208e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f17207d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f17208e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f17206c, aVar, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            this.f17205b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            this.f17204a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f17209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.util.concurrent.f<? extends V> f17210b;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f17209a.f17191a != this) {
                return;
            }
            if (a.f17189f.b(this.f17209a, this, a.p(this.f17210b))) {
                a.m(this.f17209a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f17192b != eVar) {
                        return false;
                    }
                    aVar.f17192b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f17191a != obj) {
                        return false;
                    }
                    aVar.f17191a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f17193c != iVar) {
                        return false;
                    }
                    aVar.f17193c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f17213b = iVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f17212a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f17211c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f17212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f17213b;

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f17189f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f17212a;
            if (thread != null) {
                this.f17212a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f17189f.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new h();
        }
        f17189f = hVar;
        if (th != null) {
            f17188e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f17190g = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objQ = q(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(x(objQ));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException g(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T j(T t10) {
        t10.getClass();
        return t10;
    }

    private e k(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f17192b;
        } while (!f17189f.a(this, eVar2, e.f17200d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f17203c;
            eVar.f17203c = eVar3;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static void m(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.t();
            aVar.b();
            e eVarK = aVar.k(eVar);
            while (eVarK != null) {
                eVar = eVarK.f17203c;
                Runnable runnable = eVarK.f17201a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f17209a;
                    if (aVar.f17191a == gVar) {
                        if (f17189f.b(aVar, gVar, p(gVar.f17210b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    n(runnable, eVarK.f17202b);
                }
                eVarK = eVar;
            }
            return;
        }
    }

    private static void n(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f17188e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V o(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw g("Task was cancelled.", ((c) obj).f17197b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f17199a);
        }
        if (obj == f17190g) {
            return null;
        }
        return obj;
    }

    static Object p(com.google.common.util.concurrent.f<?> fVar) {
        if (fVar instanceof a) {
            Object obj = ((a) fVar).f17191a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f17196a) {
                return cVar.f17197b != null ? new c(false, cVar.f17197b) : c.f17195d;
            }
            return obj;
        }
        boolean zIsCancelled = fVar.isCancelled();
        if ((!f17187d) && zIsCancelled) {
            return c.f17195d;
        }
        try {
            Object objQ = q(fVar);
            return objQ == null ? f17190g : objQ;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + fVar, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    static <V> V q(Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    private void t() {
        i iVar;
        do {
            iVar = this.f17193c;
        } while (!f17189f.c(this, iVar, i.f17211c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f17213b;
        }
    }

    private void u(i iVar) {
        iVar.f17212a = null;
        while (true) {
            i iVar2 = this.f17193c;
            if (iVar2 == i.f17211c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f17213b;
                if (iVar2.f17212a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f17213b = iVar4;
                    if (iVar3.f17212a == null) {
                    }
                } else if (!f17189f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String x(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f17191a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f17187d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f17194c : c.f17195d;
        }
        boolean z11 = false;
        while (true) {
            if (f17189f.b(this, obj, cVar)) {
                if (z10) {
                    this.r();
                }
                m(this);
                if (obj instanceof g) {
                    com.google.common.util.concurrent.f<? extends V> fVar = ((g) obj).f17210b;
                    if (fVar instanceof a) {
                        this = (a) fVar;
                        obj = this.f17191a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        fVar.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f17191a;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f17191a;
        if ((obj != null) && (!(obj instanceof g))) {
            return o(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f17193c;
            if (iVar != i.f17211c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f17189f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                u(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f17191a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return o(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        u(iVar2);
                        break;
                    }
                    iVar = this.f17193c;
                    if (iVar == i.f17211c) {
                    }
                }
            }
            return o(this.f17191a);
        }
        while (nanos > 0) {
            Object obj3 = this.f17191a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return o(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // com.google.common.util.concurrent.f
    public final void i(Runnable runnable, Executor executor) {
        j(runnable);
        j(executor);
        e eVar = this.f17192b;
        if (eVar != e.f17200d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f17203c = eVar;
                if (f17189f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f17192b;
                }
            } while (eVar != e.f17200d);
        }
        n(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f17191a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f17191a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String s() {
        Object obj = this.f17191a;
        if (obj instanceof g) {
            return "setFuture=[" + x(((g) obj).f17210b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public String toString() {
        String strS;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strS = s();
            } catch (RuntimeException e10) {
                strS = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strS != null && !strS.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strS);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected boolean v(V v10) {
        if (v10 == null) {
            v10 = (V) f17190g;
        }
        if (!f17189f.b(this, null, v10)) {
            return false;
        }
        m(this);
        return true;
    }

    protected boolean w(Throwable th) {
        if (!f17189f.b(this, null, new d((Throwable) j(th)))) {
            return false;
        }
        m(this);
        return true;
    }

    protected final boolean y() {
        Object obj = this.f17191a;
        return (obj instanceof c) && ((c) obj).f17196a;
    }

    protected void b() {
    }

    protected void r() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f17191a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return o(obj2);
            }
            i iVar = this.f17193c;
            if (iVar != i.f17211c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f17189f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f17191a;
                            } else {
                                u(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return o(obj);
                    }
                    iVar = this.f17193c;
                } while (iVar != i.f17211c);
            }
            return o(this.f17191a);
        }
        throw new InterruptedException();
    }
}
