package androidx.concurrent.futures;

import com.google.common.util.concurrent.p;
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

/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements p<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f6372d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f6373e = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final b f6374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f6375g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Object f6376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile e f6377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile i f6378c;

    private static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f6379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f6380d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f6381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f6382b;

        static {
            if (a.f6372d) {
                f6380d = null;
                f6379c = null;
            } else {
                f6380d = new c(false, null);
                f6379c = new c(true, null);
            }
        }

        c(boolean z5, Throwable th) {
            this.f6381a = z5;
            this.f6382b = th;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f6383b = new d(new C0081a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f6384a;

        /* JADX INFO: renamed from: androidx.concurrent.futures.a$d$a, reason: collision with other inner class name */
        class C0081a extends Throwable {
            C0081a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f6384a = (Throwable) a.e(th);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f6385d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f6386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f6387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f6388c;

        e(Runnable runnable, Executor executor) {
            this.f6386a = runnable;
            this.f6387b = executor;
        }
    }

    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f6389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f6390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f6391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f6392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f6393e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f6389a = atomicReferenceFieldUpdater;
            this.f6390b = atomicReferenceFieldUpdater2;
            this.f6391c = atomicReferenceFieldUpdater3;
            this.f6392d = atomicReferenceFieldUpdater4;
            this.f6393e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f6392d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f6393e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f6391c, aVar, iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            this.f6390b.lazySet(iVar, iVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            this.f6389a.lazySet(iVar, thread);
        }
    }

    private static final class g<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f6394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p<? extends V> f6395b;
    }

    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f6377b != eVar) {
                        return false;
                    }
                    aVar.f6377b = eVar2;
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
                    if (aVar.f6376a != obj) {
                        return false;
                    }
                    aVar.f6376a = obj2;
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
                    if (aVar.f6378c != iVar) {
                        return false;
                    }
                    aVar.f6378c = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f6398b = iVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f6397a = thread;
        }
    }

    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f6396c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f6397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f6398b;

        i(boolean z5) {
        }

        void a(i iVar) {
            a.f6374f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f6397a;
            if (thread != null) {
                this.f6397a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f6374f.e(this, Thread.currentThread());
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
        f6374f = hVar;
        if (th != null) {
            f6373e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f6375g = new Object();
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
        } catch (RuntimeException e6) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e6.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e7) {
            sb.append("FAILURE, cause=[");
            sb.append(e7.getCause());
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
            eVar2 = this.f6377b;
        } while (!f6374f.a(this, eVar2, e.f6385d));
        while (true) {
            e eVar3 = eVar;
            eVar = eVar2;
            if (eVar == null) {
                return eVar3;
            }
            eVar2 = eVar.f6388c;
            eVar.f6388c = eVar3;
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
            aVar.p();
            aVar.c();
            e eVarF = aVar.f(eVar);
            while (eVarF != null) {
                eVar = eVarF.f6388c;
                Runnable runnable = eVarF.f6386a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f6394a;
                    if (aVar.f6376a == gVar) {
                        if (f6374f.b(aVar, gVar, j(gVar.f6395b))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, eVarF.f6387b);
                }
                eVarF = eVar;
            }
            return;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e6) {
            f6373e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw d("Task was cancelled.", ((c) obj).f6382b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f6384a);
        }
        if (obj == f6375g) {
            return null;
        }
        return obj;
    }

    static Object j(p<?> pVar) {
        if (pVar instanceof a) {
            Object obj = ((a) pVar).f6376a;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f6381a) {
                return cVar.f6382b != null ? new c(false, cVar.f6382b) : c.f6380d;
            }
            return obj;
        }
        boolean zIsCancelled = pVar.isCancelled();
        if ((!f6372d) && zIsCancelled) {
            return c.f6380d;
        }
        try {
            Object objK = k(pVar);
            return objK == null ? f6375g : objK;
        } catch (CancellationException e6) {
            if (zIsCancelled) {
                return new c(false, e6);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + pVar, e6));
        } catch (ExecutionException e7) {
            return new d(e7.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    static <V> V k(Future<V> future) throws ExecutionException {
        V v5;
        boolean z5 = false;
        while (true) {
            try {
                v5 = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return v5;
    }

    private void p() {
        i iVar;
        do {
            iVar = this.f6378c;
        } while (!f6374f.c(this, iVar, i.f6396c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f6398b;
        }
    }

    private void q(i iVar) {
        iVar.f6397a = null;
        while (true) {
            i iVar2 = this.f6378c;
            if (iVar2 == i.f6396c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f6398b;
                if (iVar2.f6397a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f6398b = iVar4;
                    if (iVar3.f6397a == null) {
                    }
                } else if (!f6374f.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String t(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    public final void addListener(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f6377b;
        if (eVar != e.f6385d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f6388c = eVar;
                if (f6374f.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f6377b;
                }
            } while (eVar != e.f6385d);
        }
        h(runnable, executor);
    }

    protected void c() {
    }

    public final boolean cancel(boolean z5) {
        c cVar;
        Object obj = this.f6376a;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f6372d) {
            cVar = new c(z5, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z5 ? c.f6379c : c.f6380d;
        }
        boolean z6 = false;
        while (true) {
            if (f6374f.b(this, obj, cVar)) {
                if (z5) {
                    this.n();
                }
                g(this);
                if (obj instanceof g) {
                    p<? extends V> pVar = ((g) obj).f6395b;
                    if (pVar instanceof a) {
                        this = (a) pVar;
                        obj = this.f6376a;
                        if ((obj == null) | (obj instanceof g)) {
                            z6 = true;
                        }
                    } else {
                        pVar.cancel(z5);
                    }
                }
                return true;
            }
            obj = this.f6376a;
            if (!(obj instanceof g)) {
                return z6;
            }
        }
    }

    public final V get(long j6, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j6);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f6376a;
        if ((obj != null) && (!(obj instanceof g))) {
            return i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f6378c;
            if (iVar != i.f6396c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f6374f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                q(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f6376a;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        q(iVar2);
                        break;
                    }
                    iVar = this.f6378c;
                    if (iVar == i.f6396c) {
                    }
                }
            }
            return i(this.f6376a);
        }
        while (nanos > 0) {
            Object obj3 = this.f6376a;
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
        String str = "Waited " + j6 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j7 = -nanos;
            long jConvert = timeUnit.convert(j7, TimeUnit.NANOSECONDS);
            long nanos2 = j7 - timeUnit.toNanos(jConvert);
            boolean z5 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z5) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z5) {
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
        return this.f6376a instanceof c;
    }

    public final boolean isDone() {
        Object obj = this.f6376a;
        return (!(obj instanceof g)) & (obj != null);
    }

    protected void n() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String o() {
        Object obj = this.f6376a;
        if (obj instanceof g) {
            return "setFuture=[" + t(((g) obj).f6395b) + "]";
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
    protected boolean r(V v5) {
        if (v5 == null) {
            v5 = (V) f6375g;
        }
        if (!f6374f.b(this, null, v5)) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean s(Throwable th) {
        if (!f6374f.b(this, null, new d((Throwable) e(th)))) {
            return false;
        }
        g(this);
        return true;
    }

    public String toString() {
        String strO;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strO = o();
            } catch (RuntimeException e6) {
                strO = "Exception thrown from implementation: " + e6.getClass();
            }
            if (strO != null && !strO.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strO);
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

    protected final boolean u() {
        Object obj = this.f6376a;
        return (obj instanceof c) && ((c) obj).f6381a;
    }

    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f6376a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return i(obj2);
            }
            i iVar = this.f6378c;
            if (iVar != i.f6396c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f6374f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f6376a;
                            } else {
                                q(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return i(obj);
                    }
                    iVar = this.f6378c;
                } while (iVar != i.f6396c);
            }
            return i(this.f6376a);
        }
        throw new InterruptedException();
    }
}
