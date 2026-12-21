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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class S {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<WeakReference<S>> f34583f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Collection<S> f34584g = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private U f34587c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<p113i7.a<d, OsSharedRealm.a>, e> f34585a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f34588d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<String> f34589e = new HashSet();

    /* JADX INFO: compiled from: RealmCache.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f34590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ U f34591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f34592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f34593d;

        a(File file, U u10, boolean z10, String str) {
            this.f34590a = file;
            this.f34591b = u10;
            this.f34592c = z10;
            this.f34593d = str;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            if (this.f34590a != null) {
                S.c(this.f34591b.c(), this.f34590a);
            }
            if (this.f34592c) {
                S.c(io.realm.internal.i.c(this.f34591b.u()).f(this.f34591b), new File(this.f34593d));
            }
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    interface b {
        void a(int i10);
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private static class c extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AbstractC3452a f34594c;

        private c() {
            super(null);
        }

        @Override // io.realm.S.e
        public void a() {
            String path = this.f34594c.getPath();
            this.f34598a.set(null);
            this.f34594c = null;
            if (this.f34599b.decrementAndGet() >= 0) {
                return;
            }
            throw new IllegalStateException("Global reference counter of Realm" + path + " not be negative.");
        }

        @Override // io.realm.S.e
        AbstractC3452a c() {
            return this.f34594c;
        }

        @Override // io.realm.S.e
        int d() {
            return this.f34599b.get();
        }

        @Override // io.realm.S.e
        boolean e() {
            return this.f34594c != null;
        }

        @Override // io.realm.S.e
        void g(AbstractC3452a abstractC3452a) {
            this.f34594c = abstractC3452a;
            this.f34598a.set(0);
            this.f34599b.incrementAndGet();
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private enum d {
        TYPED_REALM,
        DYNAMIC_REALM;

        static d a(Class<? extends AbstractC3452a> cls) {
            if (cls == M.class) {
                return TYPED_REALM;
            }
            if (cls == C3549n.class) {
                return DYNAMIC_REALM;
            }
            throw new IllegalArgumentException("The type of Realm class must be Realm or DynamicRealm.");
        }
    }

    private S(String str) {
        this.f34586b = str;
    }

    private static void b(U u10) {
        File file = u10.p() ? new File(u10.l(), u10.m()) : null;
        String strG = io.realm.internal.i.c(u10.u()).g(u10);
        boolean zF = Util.f(strG);
        boolean z10 = !zF;
        if (file == null && zF) {
            return;
        }
        OsObjectStore.a(u10, new a(file, u10, z10, strG));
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
            InputStream inputStreamOpen = AbstractC3452a.f34653h.getAssets().open(str);
            try {
                if (inputStreamOpen == null) {
                    throw new RealmFileException(RealmFileException.Kind.ACCESS_ERROR, "Invalid input stream to the asset file: " + str);
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i10 = inputStreamOpen.read(bArr);
                        if (i10 > -1) {
                            fileOutputStream.write(bArr, 0, i10);
                        } else {
                            try {
                                break;
                            } catch (IOException e10) {
                                e = e10;
                            }
                        }
                    }
                    inputStreamOpen.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e11) {
                        if (e == null) {
                            e = e11;
                        }
                    }
                    if (e != null) {
                        throw new RealmFileException(RealmFileException.Kind.ACCESS_ERROR, e);
                    }
                } catch (IOException e12) {
                    e = e12;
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
            } catch (IOException e13) {
                e = e13;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e14) {
            e = e14;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    private <E extends AbstractC3452a> void d(Class<E> cls, e eVar, OsSharedRealm.a aVar) {
        AbstractC3452a abstractC3452aY0;
        if (cls == M.class) {
            abstractC3452aY0 = M.e1(this, aVar);
            abstractC3452aY0.W().f();
        } else {
            if (cls != C3549n.class) {
                throw new IllegalArgumentException("The type of Realm class must be Realm or DynamicRealm.");
            }
            abstractC3452aY0 = C3549n.y0(this, aVar);
        }
        eVar.g(abstractC3452aY0);
    }

    static <E extends AbstractC3452a> E e(U u10, Class<E> cls) {
        return (E) h(u10.k(), true).f(u10, cls, OsSharedRealm.a.f34792c);
    }

    private synchronized <E extends AbstractC3452a> E f(U u10, Class<E> cls, OsSharedRealm.a aVar) {
        E e10;
        try {
            e eVarJ = j(cls, aVar);
            boolean z10 = k() == 0;
            if (z10) {
                b(u10);
                boolean zV = u10.v();
                if (u10.u() && (!zV || this.f34589e.contains(u10.k()))) {
                    io.realm.internal.i.e().j(new OsRealmConfig.b(u10).b());
                    io.realm.internal.i.e().b(u10);
                    this.f34589e.remove(u10.k());
                }
                this.f34587c = u10;
            } else {
                p(u10);
            }
            if (!eVarJ.e()) {
                d(cls, eVarJ, aVar);
            }
            eVarJ.f(1);
            e10 = (E) eVarJ.c();
            if (z10) {
                io.realm.internal.i.e().a(M.f1(e10.f34661e), u10);
                if (!u10.s()) {
                    e10.t0();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return e10;
    }

    private synchronized void g(b bVar) {
        bVar.a(k());
    }

    private static S h(String str, boolean z10) {
        S s10;
        List<WeakReference<S>> list = f34583f;
        synchronized (list) {
            try {
                Iterator<WeakReference<S>> it = list.iterator();
                s10 = null;
                while (it.hasNext()) {
                    S s11 = it.next().get();
                    if (s11 == null) {
                        it.remove();
                    } else if (s11.f34586b.equals(str)) {
                        s10 = s11;
                    }
                }
                if (s10 == null && z10) {
                    s10 = new S(str);
                    f34583f.add(new WeakReference<>(s10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return s10;
    }

    private <E extends AbstractC3452a> e j(Class<E> cls, OsSharedRealm.a aVar) {
        p113i7.a<d, OsSharedRealm.a> aVar2 = new p113i7.a<>(d.a(cls), aVar);
        e fVar = this.f34585a.get(aVar2);
        if (fVar == null) {
            boolean zEquals = aVar.equals(OsSharedRealm.a.f34792c);
            a aVar3 = null;
            fVar = zEquals ? new f(aVar3) : new c(aVar3);
            this.f34585a.put(aVar2, fVar);
        }
        return fVar;
    }

    private int k() {
        Iterator<e> it = this.f34585a.values().iterator();
        int iB = 0;
        while (it.hasNext()) {
            iB += it.next().b();
        }
        return iB;
    }

    private int l() {
        int iB = 0;
        for (e eVar : this.f34585a.values()) {
            if (eVar instanceof f) {
                iB += eVar.b();
            }
        }
        return iB;
    }

    static void m(U u10, b bVar) {
        synchronized (f34583f) {
            try {
                S sH = h(u10.k(), false);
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

    private void p(U u10) {
        if (this.f34587c.equals(u10)) {
            return;
        }
        if (!Arrays.equals(this.f34587c.f(), u10.f())) {
            throw new IllegalArgumentException("Wrong key used to decrypt Realm.");
        }
        Y yI = u10.i();
        Y yI2 = this.f34587c.i();
        if (yI2 != null && yI != null && yI2.getClass().equals(yI.getClass()) && !yI.equals(yI2)) {
            throw new IllegalArgumentException("Configurations cannot be different if used to open the same file. The most likely cause is that equals() and hashCode() are not overridden in the migration class: " + u10.i().getClass().getCanonicalName());
        }
        throw new IllegalArgumentException("Configurations cannot be different if used to open the same file. \nCached configuration: \n" + this.f34587c + "\n\nNew configuration: \n" + u10);
    }

    public U i() {
        return this.f34587c;
    }

    void n() {
        if (this.f34588d.getAndSet(true)) {
            return;
        }
        f34584g.add(this);
    }

    synchronized void o(AbstractC3452a abstractC3452a) {
        AbstractC3452a abstractC3452aC;
        try {
            String path = abstractC3452a.getPath();
            e eVarJ = j(abstractC3452a.getClass(), abstractC3452a.c0() ? abstractC3452a.f34661e.getVersionID() : OsSharedRealm.a.f34792c);
            int iD = eVarJ.d();
            if (iD <= 0) {
                RealmLog.g("%s has been closed already. refCount is %s", path, Integer.valueOf(iD));
                return;
            }
            int i10 = iD - 1;
            if (i10 == 0) {
                eVarJ.a();
                abstractC3452a.K();
                if (l() == 0) {
                    this.f34587c = null;
                    for (e eVar : this.f34585a.values()) {
                        if ((eVar instanceof c) && (abstractC3452aC = eVar.c()) != null) {
                            while (!abstractC3452aC.b0()) {
                                abstractC3452aC.close();
                            }
                        }
                    }
                    io.realm.internal.i.c(abstractC3452a.U().u()).i(abstractC3452a.U());
                }
            } else {
                eVarJ.h(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private static class f extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ThreadLocal<AbstractC3452a> f34600c;

        private f() {
            super(null);
            this.f34600c = new ThreadLocal<>();
        }

        @Override // io.realm.S.e
        public void a() {
            String path = this.f34600c.get().getPath();
            this.f34598a.set(null);
            this.f34600c.set(null);
            if (this.f34599b.decrementAndGet() >= 0) {
                return;
            }
            throw new IllegalStateException("Global reference counter of Realm" + path + " can not be negative.");
        }

        @Override // io.realm.S.e
        public AbstractC3452a c() {
            return this.f34600c.get();
        }

        @Override // io.realm.S.e
        public int d() {
            Integer num = this.f34598a.get();
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // io.realm.S.e
        public boolean e() {
            return this.f34600c.get() != null;
        }

        @Override // io.realm.S.e
        public void g(AbstractC3452a abstractC3452a) {
            this.f34600c.set(abstractC3452a);
            this.f34598a.set(0);
            this.f34599b.incrementAndGet();
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: RealmCache.java */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final ThreadLocal<Integer> f34598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected AtomicInteger f34599b;

        private e() {
            this.f34598a = new ThreadLocal<>();
            this.f34599b = new AtomicInteger(0);
        }

        abstract void a();

        public int b() {
            return this.f34599b.get();
        }

        abstract AbstractC3452a c();

        abstract int d();

        abstract boolean e();

        public void f(int i10) {
            Integer num = this.f34598a.get();
            ThreadLocal<Integer> threadLocal = this.f34598a;
            if (num != null) {
                i10 += num.intValue();
            }
            threadLocal.set(Integer.valueOf(i10));
        }

        abstract void g(AbstractC3452a abstractC3452a);

        public void h(int i10) {
            this.f34598a.set(Integer.valueOf(i10));
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }
}
