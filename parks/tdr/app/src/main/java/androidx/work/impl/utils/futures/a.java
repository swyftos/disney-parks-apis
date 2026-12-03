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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a<V> implements com.google.common.util.concurrent.f<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f13052d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f13053e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f13054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f13055g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f13056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f13057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile i f13058c;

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
        static final c f13059c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f13060d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f13061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f13062b;

        static {
            if (a.f13052d) {
                f13060d = null;
                f13059c = null;
            } else {
                f13060d = new c(false, null);
                f13059c = new c(true, null);
            }
        }

        c(boolean z4, Throwable th) {
            this.f13061a = z4;
            this.f13062b = th;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f13063b = new d(new C0138a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f13064a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractFuture.java */
        class C0138a extends Throwable {
            C0138a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f13064a = (Throwable) a.e(th);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f13065d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f13066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f13067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f13068c;

        e(Runnable runnable, Executor executor) {
            this.f13066a = runnable;
            this.f13067b = executor;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f13069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f13070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f13071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f13072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f13073e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f13069a = atomicReferenceFieldUpdater;
            this.f13070b = atomicReferenceFieldUpdater2;
            this.f13071c = atomicReferenceFieldUpdater3;
            this.f13072d = atomicReferenceFieldUpdater4;
            this.f13073e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f13072d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f13073e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f13071c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f13070b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f13069a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f13074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.util.concurrent.f<? extends V> f13075b;

        g(a<V> aVar, com.google.common.util.concurrent.f<? extends V> fVar) {
            this.f13074a = aVar;
            this.f13075b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13074a.f13056a != this) {
                return;
            }
            if (a.f13054f.b(this.f13074a, this, a.j(this.f13075b))) {
                a.g(this.f13074a);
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
                    if (aVar.f13057b != eVar) {
                        return false;
                    }
                    aVar.f13057b = eVar2;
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
                    if (aVar.f13056a != obj) {
                        return false;
                    }
                    aVar.f13056a = obj2;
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
                    if (aVar.f13058c != iVar) {
                        return false;
                    }
                    aVar.f13058c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f13078b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f13077a = thread;
        }
    }

    /* JADX INFO: compiled from: AbstractFuture.java */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f13076c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f13077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f13078b;

        i(boolean z4) {
        }

        void a(i iVar) {
            a.f13054f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f13077a;
            if (thread != null) {
                this.f13077a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f13054f.e(this, Thread.currentThread());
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
        f13054f = hVar;
        if (th != null) {
            f13053e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f13055g = new Object();
    }

    protected a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(StringBuilder sb) {
        try {
            Object objK = k(this);
            sb.append("SUCCESS, result=[");
            sb.append(t(objK));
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

    private static CancellationException d(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T e(T t5) {
        t5.getClass();
        return t5;
    }

    private e f(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f13057b;
        } while (!f13054f.a(this, eVar2, e.f13065d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f13068c;
            eVar.f13068c = eVar3;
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
    static void g(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.o();
            aVar.c();
            e eVarF = aVar.f(eVar);
            while (eVarF != null) {
                eVar = eVarF.f13068c;
                Runnable runnable = eVarF.f13066a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f13074a;
                    if (aVar.f13056a == gVar) {
                        if (f13054f.b(aVar, gVar, j(gVar.f13075b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, eVarF.f13067b);
                }
                eVarF = eVar;
            }
            return;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e5) {
            f13053e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw d("Task was cancelled.", ((c) obj).f13062b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f13064a);
        }
        if (obj == f13055g) {
            return null;
        }
        return obj;
    }

    static Object j(com.google.common.util.concurrent.f<?> fVar) {
        if (fVar instanceof a) {
            Object obj = ((a) fVar).f13056a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f13061a) {
                return cVar.f13062b != null ? new c(false, cVar.f13062b) : c.f13060d;
            }
            return obj;
        }
        boolean zIsCancelled = fVar.isCancelled();
        if ((!f13052d) && zIsCancelled) {
            return c.f13060d;
        }
        try {
            Object objK = k(fVar);
            return objK == null ? f13055g : objK;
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

    private static <V> V k(Future<V> future) throws ExecutionException {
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

    private void o() {
        i iVar;
        do {
            iVar = this.f13058c;
        } while (!f13054f.c(this, iVar, i.f13076c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f13078b;
        }
    }

    private void p(i iVar) {
        iVar.f13077a = null;
        while (true) {
            i iVar2 = this.f13058c;
            if (iVar2 == i.f13076c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f13078b;
                if (iVar2.f13077a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f13078b = iVar4;
                    if (iVar3.f13077a == null) {
                    }
                } else if (!f13054f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String t(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    public final void b(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f13057b;
        if (eVar != e.f13065d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f13068c = eVar;
                if (f13054f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f13057b;
                }
            } while (eVar != e.f13065d);
        }
        h(runnable, executor);
    }

    public final boolean cancel(boolean z4) {
        c cVar;
        Object obj = this.f13056a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f13052d) {
            cVar = new c(z4, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z4 ? c.f13059c : c.f13060d;
        }
        boolean z5 = false;
        while (true) {
            if (f13054f.b(this, obj, cVar)) {
                if (z4) {
                    this.m();
                }
                g(this);
                if (obj instanceof g) {
                    com.google.common.util.concurrent.f<? extends V> fVar = ((g) obj).f13075b;
                    if (fVar instanceof a) {
                        this = (a) fVar;
                        obj = this.f13056a;
                        if ((obj == null) | (obj instanceof g)) {
                            z5 = true;
                        }
                    } else {
                        fVar.cancel(z4);
                    }
                }
                return true;
            }
            obj = this.f13056a;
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
        Object obj = this.f13056a;
        if ((obj != null) && (!(obj instanceof g))) {
            return i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f13058c;
            if (iVar != i.f13076c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f13054f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                p(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f13056a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        p(iVar2);
                        break;
                    }
                    iVar = this.f13058c;
                    if (iVar == i.f13076c) {
                    }
                }
            }
            return i(this.f13056a);
        }
        while (nanos > 0) {
            Object obj3 = this.f13056a;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return i(obj3);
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
        return this.f13056a instanceof c;
    }

    public final boolean isDone() {
        Object obj = this.f13056a;
        return (!(obj instanceof g)) & (obj != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String n() {
        Object obj = this.f13056a;
        if (obj instanceof g) {
            return "setFuture=[" + t(((g) obj).f13075b) + "]";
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
    protected boolean q(V v4) {
        if (v4 == null) {
            v4 = (V) f13055g;
        }
        if (!f13054f.b(this, null, v4)) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean r(Throwable th) {
        if (!f13054f.b(this, null, new d((Throwable) e(th)))) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean s(com.google.common.util.concurrent.f<? extends V> fVar) {
        d dVar;
        e(fVar);
        Object obj = this.f13056a;
        if (obj == null) {
            if (fVar.isDone()) {
                if (!f13054f.b(this, null, j(fVar))) {
                    return false;
                }
                g(this);
                return true;
            }
            g gVar = new g(this, fVar);
            if (f13054f.b(this, null, gVar)) {
                try {
                    fVar.b(gVar, androidx.work.impl.utils.futures.b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f13063b;
                    }
                    f13054f.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f13056a;
        }
        if (obj instanceof c) {
            fVar.cancel(((c) obj).f13061a);
        }
        return false;
    }

    public String toString() {
        String strN;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strN = n();
            } catch (RuntimeException e5) {
                strN = "Exception thrown from implementation: " + e5.getClass();
            }
            if (strN != null && !strN.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strN);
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

    protected void c() {
    }

    protected void m() {
    }

    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f13056a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return i(obj2);
            }
            i iVar = this.f13058c;
            if (iVar != i.f13076c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f13054f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f13056a;
                            } else {
                                p(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return i(obj);
                    }
                    iVar = this.f13058c;
                } while (iVar != i.f13076c);
            }
            return i(this.f13056a);
        }
        throw new InterruptedException();
    }
}
