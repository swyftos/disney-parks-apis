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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f7835d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f7836e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f7837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f7838g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f7839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f7840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile i f7841c;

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
        static final c f7842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f7843d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f7844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f7845b;

        static {
            if (a.f7835d) {
                f7843d = null;
                f7842c = null;
            } else {
                f7843d = new c(false, null);
                f7842c = new c(true, null);
            }
        }

        c(boolean z4, Throwable th) {
            this.f7844a = z4;
            this.f7845b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f7846b = new d(new C0082a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f7847a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractResolvableFuture.java */
        class C0082a extends Throwable {
            C0082a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f7847a = (Throwable) a.j(th);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f7848d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f7849a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f7850b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f7851c;

        e(Runnable runnable, Executor executor) {
            this.f7849a = runnable;
            this.f7850b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f7852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f7853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f7854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f7855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f7856e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f7852a = atomicReferenceFieldUpdater;
            this.f7853b = atomicReferenceFieldUpdater2;
            this.f7854c = atomicReferenceFieldUpdater3;
            this.f7855d = atomicReferenceFieldUpdater4;
            this.f7856e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f7855d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f7856e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f7854c, aVar, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            this.f7853b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            this.f7852a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f7857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.util.concurrent.f<? extends V> f7858b;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7857a.f7839a != this) {
                return;
            }
            if (a.f7837f.b(this.f7857a, this, a.p(this.f7858b))) {
                a.m(this.f7857a);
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
                    if (aVar.f7840b != eVar) {
                        return false;
                    }
                    aVar.f7840b = eVar2;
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
                    if (aVar.f7839a != obj) {
                        return false;
                    }
                    aVar.f7839a = obj2;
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
                    if (aVar.f7841c != iVar) {
                        return false;
                    }
                    aVar.f7841c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f7861b = iVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f7860a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractResolvableFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f7859c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f7860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f7861b;

        i(boolean z4) {
        }

        void a(i iVar) {
            a.f7837f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f7860a;
            if (thread != null) {
                this.f7860a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f7837f.e(this, Thread.currentThread());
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
        f7837f = hVar;
        if (th != null) {
            f7836e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f7838g = new Object();
    }

    protected a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(StringBuilder sb) {
        try {
            Object objQ = q(this);
            sb.append("SUCCESS, result=[");
            sb.append(x(objQ));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e5) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e5.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e6) {
            sb.append("FAILURE, cause=[");
            sb.append(e6.getCause());
            sb.append("]");
        }
    }

    private static CancellationException i(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T j(T t5) {
        t5.getClass();
        return t5;
    }

    private e k(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f7840b;
        } while (!f7837f.a(this, eVar2, e.f7848d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f7851c;
            eVar.f7851c = eVar3;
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
            aVar.g();
            e eVarK = aVar.k(eVar);
            while (eVarK != null) {
                eVar = eVarK.f7851c;
                Runnable runnable = eVarK.f7849a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f7857a;
                    if (aVar.f7839a == gVar) {
                        if (f7837f.b(aVar, gVar, p(gVar.f7858b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    n(runnable, eVarK.f7850b);
                }
                eVarK = eVar;
            }
            return;
        }
    }

    private static void n(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            f7836e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V o(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw i("Task was cancelled.", ((c) obj).f7845b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f7847a);
        }
        if (obj == f7838g) {
            return null;
        }
        return obj;
    }

    static Object p(com.google.common.util.concurrent.f<?> fVar) {
        if (fVar instanceof a) {
            Object obj = ((a) fVar).f7839a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f7844a) {
                return cVar.f7845b != null ? new c(false, cVar.f7845b) : c.f7843d;
            }
            return obj;
        }
        boolean zIsCancelled = fVar.isCancelled();
        if ((!f7835d) && zIsCancelled) {
            return c.f7843d;
        }
        try {
            Object objQ = q(fVar);
            return objQ == null ? f7838g : objQ;
        } catch (CancellationException e5) {
            if (zIsCancelled) {
                return new c(false, e5);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + fVar, e5));
        } catch (ExecutionException e6) {
            return new d(e6.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    static <V> V q(Future<V> future) throws ExecutionException {
        V v4;
        boolean z4 = false;
        while (true) {
            try {
                v4 = future.get();
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        return v4;
    }

    private void t() {
        i iVar;
        do {
            iVar = this.f7841c;
        } while (!f7837f.c(this, iVar, i.f7859c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f7861b;
        }
    }

    private void u(i iVar) {
        iVar.f7860a = null;
        while (true) {
            i iVar2 = this.f7841c;
            if (iVar2 == i.f7859c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f7861b;
                if (iVar2.f7860a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f7861b = iVar4;
                    if (iVar3.f7860a == null) {
                    }
                } else if (!f7837f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String x(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    public final void b(Runnable runnable, Executor executor) {
        j(runnable);
        j(executor);
        e eVar = this.f7840b;
        if (eVar != e.f7848d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f7851c = eVar;
                if (f7837f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f7840b;
                }
            } while (eVar != e.f7848d);
        }
        n(runnable, executor);
    }

    public final boolean cancel(boolean z4) {
        c cVar;
        Object obj = this.f7839a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f7835d) {
            cVar = new c(z4, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z4 ? c.f7842c : c.f7843d;
        }
        boolean z5 = false;
        while (true) {
            if (f7837f.b(this, obj, cVar)) {
                if (z4) {
                    this.r();
                }
                m(this);
                if (obj instanceof g) {
                    com.google.common.util.concurrent.f<? extends V> fVar = ((g) obj).f7858b;
                    if (fVar instanceof a) {
                        this = (a) fVar;
                        obj = this.f7839a;
                        if ((obj == null) | (obj instanceof g)) {
                            z5 = true;
                        }
                    } else {
                        fVar.cancel(z4);
                    }
                }
                return true;
            }
            obj = this.f7839a;
            if (!(obj instanceof g)) {
                return z5;
            }
        }
    }

    public final V get(long j5, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j5);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f7839a;
        if ((obj != null) && (!(obj instanceof g))) {
            return o(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f7841c;
            if (iVar != i.f7859c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f7837f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                u(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f7839a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return o(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        u(iVar2);
                        break;
                    }
                    iVar = this.f7841c;
                    if (iVar == i.f7859c) {
                    }
                }
            }
            return o(this.f7839a);
        }
        while (nanos > 0) {
            Object obj3 = this.f7839a;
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
        String str = "Waited " + j5 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j6 = -nanos;
            long jConvert = timeUnit.convert(j6, TimeUnit.NANOSECONDS);
            long nanos2 = j6 - timeUnit.toNanos(jConvert);
            boolean z4 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z4) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z4) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    public final boolean isCancelled() {
        return this.f7839a instanceof c;
    }

    public final boolean isDone() {
        Object obj = this.f7839a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String s() {
        Object obj = this.f7839a;
        if (obj instanceof g) {
            return "setFuture=[" + x(((g) obj).f7858b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public String toString() {
        String strS;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strS = s();
            } catch (RuntimeException e5) {
                strS = "Exception thrown from implementation: " + e5.getClass();
            }
            if (strS != null && !strS.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strS);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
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
    protected boolean v(V v4) {
        if (v4 == null) {
            v4 = (V) f7838g;
        }
        if (!f7837f.b(this, null, v4)) {
            return false;
        }
        m(this);
        return true;
    }

    protected boolean w(Throwable th) {
        if (!f7837f.b(this, null, new d((Throwable) j(th)))) {
            return false;
        }
        m(this);
        return true;
    }

    protected final boolean y() {
        Object obj = this.f7839a;
        return (obj instanceof c) && ((c) obj).f7844a;
    }

    protected void g() {
    }

    protected void r() {
    }

    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7839a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return o(obj2);
            }
            i iVar = this.f7841c;
            if (iVar != i.f7859c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f7837f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7839a;
                            } else {
                                u(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return o(obj);
                    }
                    iVar = this.f7841c;
                } while (iVar != i.f7859c);
            }
            return o(this.f7839a);
        }
        throw new InterruptedException();
    }
}
