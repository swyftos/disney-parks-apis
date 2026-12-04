package io.realm;

import io.realm.exceptions.RealmFileException;
import io.realm.internal.OsObjectStore;
import io.realm.internal.OsRealmConfig;
import io.realm.internal.OsSharedRealm;
import io.realm.internal.Util;
import io.realm.log.RealmLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RealmCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class S {
    private static final List<WeakReference<S>> f = new ArrayList();
    private static final Collection<S> g = new ConcurrentLinkedQueue();
    private final String b;
    private U c;
    private final Map<p036m7.a<d, OsSharedRealm.a>, e> a = new HashMap();
    private final AtomicBoolean d = new AtomicBoolean(false);
    private final Set<String> e = new HashSet();

    /* JADX INFO: compiled from: RealmCache.java */
    class a implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ U b;
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;

        a(File file, U u, boolean z, String str) {
            this.a = file;
            this.b = u;
            this.c = z;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            if (this.a != null) {
                S.c(this.b.c(), this.a);
            }
            if (this.c) {
                S.c(io.realm.internal.i.c(this.b.u()).f(this.b), new File(this.d));
            }
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    interface b {
        void a(int i);
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private static class c extends e {
        private AbstractC1477a c;

        private c() {
            super(null);
        }

        @Override // io.realm.S.e
        public void a() {
            String path = this.c.getPath();
            this.a.set(null);
            this.c = null;
            if (this.b.decrementAndGet() >= 0) {
                return;
            }
            throw new IllegalStateException("Global reference counter of Realm" + path + " not be negative.");
        }

        @Override // io.realm.S.e
        AbstractC1477a c() {
            return this.c;
        }

        @Override // io.realm.S.e
        int d() {
            return this.b.get();
        }

        @Override // io.realm.S.e
        boolean e() {
            return this.c != null;
        }

        @Override // io.realm.S.e
        void g(AbstractC1477a abstractC1477a) {
            this.c = abstractC1477a;
            this.a.set(0);
            this.b.incrementAndGet();
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private enum d {
        TYPED_REALM,
        DYNAMIC_REALM;

        static d a(Class<? extends AbstractC1477a> cls) {
            if (cls == M.class) {
                return TYPED_REALM;
            }
            if (cls == C1574n.class) {
                return DYNAMIC_REALM;
            }
            throw new IllegalArgumentException("The type of Realm class must be Realm or DynamicRealm.");
        }
    }

    private S(String str) {
        this.b = str;
    }

    private static void b(U u) {
        File file = u.p() ? new File(u.l(), u.m()) : null;
        String strG = io.realm.internal.i.c(u.u()).g(u);
        boolean zF = Util.f(strG);
        boolean z = !zF;
        if (file == null && zF) {
            return;
        }
        OsObjectStore.a(u, new a(file, u, z, strG));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[SYNTHETIC] */
    public static void c(String str, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file.exists()) {
            return;
        }
        InputStream inputStream = null;
        e = null;
        inputStream = null;
        try {
            InputStream inputStreamOpen = AbstractC1477a.h.getAssets().open(str);
            try {
                if (inputStreamOpen == null) {
                    throw new RealmFileException(RealmFileException.Kind.ACCESS_ERROR, "Invalid input stream to the asset file: " + str);
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i > -1) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException e2) {
                                e = e2;
                            }
                        }
                    }
                    inputStreamOpen.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e3) {
                        if (e == null) {
                            e = e3;
                        }
                    }
                    if (e != null) {
                        throw new RealmFileException(RealmFileException.Kind.ACCESS_ERROR, e);
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStream = inputStreamOpen;
                    try {
                        throw new RealmFileException(RealmFileException.Kind.ACCESS_ERROR, "Could not resolve the path to the asset file: " + str, e);
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        throw th;
                    }
                    fileOutputStream.close();
                    throw th;
                }
            } catch (IOException e9) {
                e = e9;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e10) {
            e = e10;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    private <E extends AbstractC1477a> void d(Class<E> cls, e eVar, OsSharedRealm.a aVar) {
        AbstractC1477a abstractC1477aE0;
        if (cls == M.class) {
            abstractC1477aE0 = M.e1(this, aVar);
            abstractC1477aE0.Y().f();
        } else {
            if (cls != C1574n.class) {
                throw new IllegalArgumentException("The type of Realm class must be Realm or DynamicRealm.");
            }
            abstractC1477aE0 = C1574n.E0(this, aVar);
        }
        eVar.g(abstractC1477aE0);
    }

    static <E extends AbstractC1477a> E e(U u, Class<E> cls) {
        return (E) h(u.k(), true).f(u, cls, OsSharedRealm.a.c);
    }

    private synchronized <E extends AbstractC1477a> E f(U u, Class<E> cls, OsSharedRealm.a aVar) {
        E e2;
        try {
            e eVarJ = j(cls, aVar);
            boolean z = k() == 0;
            if (z) {
                b(u);
                boolean zV = u.v();
                if (u.u() && (!zV || this.e.contains(u.k()))) {
                    io.realm.internal.i.e().j(new OsRealmConfig.b(u).b());
                    io.realm.internal.i.e().b(u);
                    this.e.remove(u.k());
                }
                this.c = u;
            } else {
                p(u);
            }
            if (!eVarJ.e()) {
                d(cls, eVarJ, aVar);
            }
            eVarJ.f(1);
            e2 = (E) eVarJ.c();
            if (z) {
                io.realm.internal.i.e().a(M.f1(e2.e), u);
                if (!u.s()) {
                    e2.w0();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return e2;
    }

    private synchronized void g(b bVar) {
        bVar.a(k());
    }

    private static S h(String str, boolean z) {
        S s;
        List<WeakReference<S>> list = f;
        synchronized (list) {
            try {
                Iterator<WeakReference<S>> it = list.iterator();
                s = null;
                while (it.hasNext()) {
                    S s2 = it.next().get();
                    if (s2 == null) {
                        it.remove();
                    } else if (s2.b.equals(str)) {
                        s = s2;
                    }
                }
                if (s == null && z) {
                    s = new S(str);
                    f.add(new WeakReference<>(s));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return s;
    }

    private <E extends AbstractC1477a> e j(Class<E> cls, OsSharedRealm.a aVar) {
        p036m7.a<d, OsSharedRealm.a> aVar2 = new p036m7.a<>(d.a(cls), aVar);
        e fVar = this.a.get(aVar2);
        if (fVar == null) {
            boolean zEquals = aVar.equals(OsSharedRealm.a.c);
            a aVar3 = null;
            fVar = zEquals ? new f(aVar3) : new c(aVar3);
            this.a.put(aVar2, fVar);
        }
        return fVar;
    }

    private int k() {
        Iterator<e> it = this.a.values().iterator();
        int iB = 0;
        while (it.hasNext()) {
            iB += it.next().b();
        }
        return iB;
    }

    private int l() {
        int iB = 0;
        for (e eVar : this.a.values()) {
            if (eVar instanceof f) {
                iB += eVar.b();
            }
        }
        return iB;
    }

    static void m(U u, b bVar) {
        synchronized (f) {
            try {
                S sH = h(u.k(), false);
                if (sH == null) {
                    bVar.a(0);
                } else {
                    sH.g(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p(U u) {
        if (this.c.equals(u)) {
            return;
        }
        if (!Arrays.equals(this.c.f(), u.f())) {
            throw new IllegalArgumentException("Wrong key used to decrypt Realm.");
        }
        Y yI = u.i();
        Y yI2 = this.c.i();
        if (yI2 != null && yI != null && yI2.getClass().equals(yI.getClass()) && !yI.equals(yI2)) {
            throw new IllegalArgumentException("Configurations cannot be different if used to open the same file. The most likely cause is that equals() and hashCode() are not overridden in the migration class: " + u.i().getClass().getCanonicalName());
        }
        throw new IllegalArgumentException("Configurations cannot be different if used to open the same file. \nCached configuration: \n" + this.c + "\n\nNew configuration: \n" + u);
    }

    public U i() {
        return this.c;
    }

    void n() {
        if (this.d.getAndSet(true)) {
            return;
        }
        g.add(this);
    }

    synchronized void o(AbstractC1477a abstractC1477a) {
        AbstractC1477a abstractC1477aC;
        try {
            String path = abstractC1477a.getPath();
            e eVarJ = j(abstractC1477a.getClass(), abstractC1477a.j0() ? abstractC1477a.e.getVersionID() : OsSharedRealm.a.c);
            int iD = eVarJ.d();
            if (iD <= 0) {
                RealmLog.g("%s has been closed already. refCount is %s", path, Integer.valueOf(iD));
                return;
            }
            int i = iD - 1;
            if (i == 0) {
                eVarJ.a();
                abstractC1477a.P();
                if (l() == 0) {
                    this.c = null;
                    for (e eVar : this.a.values()) {
                        if ((eVar instanceof c) && (abstractC1477aC = eVar.c()) != null) {
                            while (!abstractC1477aC.b0()) {
                                abstractC1477aC.close();
                            }
                        }
                    }
                    io.realm.internal.i.c(abstractC1477a.U().u()).i(abstractC1477a.U());
                }
            } else {
                eVarJ.h(i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private static class f extends e {
        private final ThreadLocal<AbstractC1477a> c;

        private f() {
            super(null);
            this.c = new ThreadLocal<>();
        }

        @Override // io.realm.S.e
        public void a() {
            String path = this.c.get().getPath();
            this.a.set(null);
            this.c.set(null);
            if (this.b.decrementAndGet() >= 0) {
                return;
            }
            throw new IllegalStateException("Global reference counter of Realm" + path + " can not be negative.");
        }

        @Override // io.realm.S.e
        public AbstractC1477a c() {
            return this.c.get();
        }

        @Override // io.realm.S.e
        public int d() {
            Integer num = this.a.get();
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // io.realm.S.e
        public boolean e() {
            return this.c.get() != null;
        }

        @Override // io.realm.S.e
        public void g(AbstractC1477a abstractC1477a) {
            this.c.set(abstractC1477a);
            this.a.set(0);
            this.b.incrementAndGet();
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private static abstract class e {
        protected final ThreadLocal<Integer> a;
        protected AtomicInteger b;

        private e() {
            this.a = new ThreadLocal<>();
            this.b = new AtomicInteger(0);
        }

        abstract void a();

        public int b() {
            return this.b.get();
        }

        abstract AbstractC1477a c();

        abstract int d();

        abstract boolean e();

        public void f(int i) {
            Integer num = this.a.get();
            ThreadLocal<Integer> threadLocal = this.a;
            if (num != null) {
                i += num.intValue();
            }
            threadLocal.set(Integer.valueOf(i));
        }

        abstract void g(AbstractC1477a abstractC1477a);

        public void h(int i) {
            this.a.set(Integer.valueOf(i));
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }
}
