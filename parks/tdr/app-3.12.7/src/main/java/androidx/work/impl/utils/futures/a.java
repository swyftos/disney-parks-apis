package androidx.work.impl.utils.futures;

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

/* JADX INFO: compiled from: AbstractFuture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f22404d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f22405e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f22406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f22407g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f22408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f22409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile i f22410c;

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f22411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f22412d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f22413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f22414b;

        static {
            if (a.f22404d) {
                f22412d = null;
                f22411c = null;
            } else {
                f22412d = new c(false, null);
                f22411c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f22413a = z10;
            this.f22414b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f22415b = new d(new C0254a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f22416a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractFuture.java */
        class C0254a extends Throwable {
            C0254a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f22416a = (Throwable) a.d(th);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f22417d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f22418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f22419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f22420c;

        e(Runnable runnable, Executor executor) {
            this.f22418a = runnable;
            this.f22419b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f22421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f22422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f22423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f22424d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f22425e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f22421a = atomicReferenceFieldUpdater;
            this.f22422b = atomicReferenceFieldUpdater2;
            this.f22423c = atomicReferenceFieldUpdater3;
            this.f22424d = atomicReferenceFieldUpdater4;
            this.f22425e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f22424d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f22425e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f22423c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f22422b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f22421a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f22426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.util.concurrent.f<? extends V> f22427b;

        g(a<V> aVar, com.google.common.util.concurrent.f<? extends V> fVar) {
            this.f22426a = aVar;
            this.f22427b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f22426a.f22408a != this) {
                return;
            }
            if (a.f22406f.b(this.f22426a, this, a.j(this.f22427b))) {
                a.f(this.f22426a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f22409b != eVar) {
                        return false;
                    }
                    aVar.f22409b = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f22408a != obj) {
                        return false;
                    }
                    aVar.f22408a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f22410c != iVar) {
                        return false;
                    }
                    aVar.f22410c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f22430b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f22429a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f22428c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f22429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f22430b;

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f22406f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f22429a;
            if (thread != null) {
                this.f22429a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f22406f.e(this, Thread.currentThread());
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
        f22406f = hVar;
        if (th != null) {
            f22405e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f22407g = new Object();
    }

    protected a() {
    }

    private void a(StringBuilder sb2) {
        try {
            Object objK = k(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(t(objK));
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

    private static CancellationException c(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T d(T t10) {
        t10.getClass();
        return t10;
    }

    private e e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f22409b;
        } while (!f22406f.a(this, eVar2, e.f22417d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f22420c;
            eVar.f22420c = eVar3;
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
    static void f(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.o();
            aVar.b();
            e eVarE = aVar.e(eVar);
            while (eVarE != null) {
                eVar = eVarE.f22420c;
                Runnable runnable = eVarE.f22418a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f22426a;
                    if (aVar.f22408a == gVar) {
                        if (f22406f.b(aVar, gVar, j(gVar.f22427b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    g(runnable, eVarE.f22419b);
                }
                eVarE = eVar;
            }
            return;
        }
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f22405e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V h(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw c("Task was cancelled.", ((c) obj).f22414b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f22416a);
        }
        if (obj == f22407g) {
            return null;
        }
        return obj;
    }

    static Object j(com.google.common.util.concurrent.f<?> fVar) {
        if (fVar instanceof a) {
            Object obj = ((a) fVar).f22408a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f22413a) {
                return cVar.f22414b != null ? new c(false, cVar.f22414b) : c.f22412d;
            }
            return obj;
        }
        boolean zIsCancelled = fVar.isCancelled();
        if ((!f22404d) && zIsCancelled) {
            return c.f22412d;
        }
        try {
            Object objK = k(fVar);
            return objK == null ? f22407g : objK;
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

    private static <V> V k(Future<V> future) throws ExecutionException {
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

    private void o() {
        i iVar;
        do {
            iVar = this.f22410c;
        } while (!f22406f.c(this, iVar, i.f22428c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f22430b;
        }
    }

    private void p(i iVar) {
        iVar.f22429a = null;
        while (true) {
            i iVar2 = this.f22410c;
            if (iVar2 == i.f22428c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f22430b;
                if (iVar2.f22429a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f22430b = iVar4;
                    if (iVar3.f22429a == null) {
                    }
                } else if (!f22406f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String t(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f22408a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f22404d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f22411c : c.f22412d;
        }
        boolean z11 = false;
        while (true) {
            if (f22406f.b(this, obj, cVar)) {
                if (z10) {
                    this.m();
                }
                f(this);
                if (obj instanceof g) {
                    com.google.common.util.concurrent.f<? extends V> fVar = ((g) obj).f22427b;
                    if (fVar instanceof a) {
                        this = (a) fVar;
                        obj = this.f22408a;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        fVar.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f22408a;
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
        Object obj = this.f22408a;
        if ((obj != null) && (!(obj instanceof g))) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f22410c;
            if (iVar != i.f22428c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f22406f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                p(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f22408a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        p(iVar2);
                        break;
                    }
                    iVar = this.f22410c;
                    if (iVar == i.f22428c) {
                    }
                }
            }
            return h(this.f22408a);
        }
        while (nanos > 0) {
            Object obj3 = this.f22408a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return h(obj3);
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
        d(runnable);
        d(executor);
        e eVar = this.f22409b;
        if (eVar != e.f22417d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f22420c = eVar;
                if (f22406f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f22409b;
                }
            } while (eVar != e.f22417d);
        }
        g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f22408a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f22408a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String n() {
        Object obj = this.f22408a;
        if (obj instanceof g) {
            return "setFuture=[" + t(((g) obj).f22427b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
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
    protected boolean q(V v10) {
        if (v10 == null) {
            v10 = (V) f22407g;
        }
        if (!f22406f.b(this, null, v10)) {
            return false;
        }
        f(this);
        return true;
    }

    protected boolean r(Throwable th) {
        if (!f22406f.b(this, null, new d((Throwable) d(th)))) {
            return false;
        }
        f(this);
        return true;
    }

    protected boolean s(com.google.common.util.concurrent.f<? extends V> fVar) {
        d dVar;
        d(fVar);
        Object obj = this.f22408a;
        if (obj == null) {
            if (fVar.isDone()) {
                if (!f22406f.b(this, null, j(fVar))) {
                    return false;
                }
                f(this);
                return true;
            }
            g gVar = new g(this, fVar);
            if (f22406f.b(this, null, gVar)) {
                try {
                    fVar.i(gVar, androidx.work.impl.utils.futures.b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f22415b;
                    }
                    f22406f.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f22408a;
        }
        if (obj instanceof c) {
            fVar.cancel(((c) obj).f22413a);
        }
        return false;
    }

    public String toString() {
        String strN;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                strN = n();
            } catch (RuntimeException e10) {
                strN = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strN != null && !strN.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strN);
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

    protected void b() {
    }

    protected void m() {
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f22408a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return h(obj2);
            }
            i iVar = this.f22410c;
            if (iVar != i.f22428c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f22406f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f22408a;
                            } else {
                                p(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return h(obj);
                    }
                    iVar = this.f22410c;
                } while (iVar != i.f22428c);
            }
            return h(this.f22408a);
        }
        throw new InterruptedException();
    }
}
