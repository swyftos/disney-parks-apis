package io.realm;

import android.content.Context;
import io.realm.exceptions.RealmException;
import io.realm.internal.OsRealmConfig;
import io.realm.internal.Util;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: RealmConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class U {
    private static final Object t;
    protected static final io.realm.internal.p u;
    private final File a;
    private final String b;
    private final String c;
    private final String d;
    private final byte[] e;
    private final long f;
    private final Y g;
    private final boolean h;
    private final OsRealmConfig.c i;
    private final io.realm.internal.p j;
    private final p039n7.b k;
    private final p021h7.a l;
    private final M.a m;
    private final boolean n;
    private final CompactOnLaunchCallback o;
    private final long p;
    private final boolean q;
    private final boolean r;
    private final boolean s;

    /* JADX INFO: compiled from: RealmConfiguration.java */
    public static class a {
        private File a;
        private String b;
        private String c;
        private byte[] d;
        private long e;
        private Y f;
        private boolean g;
        private OsRealmConfig.c h;
        private HashSet<Object> i;
        private HashSet<Class<? extends Z>> j;
        private boolean k;
        private p039n7.b l;
        private p021h7.a m;
        private M.a n;
        private boolean o;
        private CompactOnLaunchCallback p;
        private long q;
        private boolean r;
        private boolean s;

        public a() {
            this(AbstractC1477a.h);
        }

        private void d(Context context) {
            this.a = context.getFilesDir();
            this.b = "default.realm";
            this.d = null;
            this.e = 0L;
            this.f = null;
            this.g = false;
            this.h = OsRealmConfig.c.FULL;
            this.o = false;
            this.p = null;
            if (U.t != null) {
                this.i.add(U.t);
            }
            this.r = false;
            this.s = true;
        }

        public a a(boolean z) {
            this.r = z;
            return this;
        }

        public U b() {
            if (this.o) {
                if (this.n != null) {
                    throw new IllegalStateException("This Realm is marked as read-only. Read-only Realms cannot use initialData(Realm.Transaction).");
                }
                if (this.c == null) {
                    throw new IllegalStateException("Only Realms provided using 'assetFile(path)' can be marked read-only. No such Realm was provided.");
                }
                if (this.g) {
                    throw new IllegalStateException("'deleteRealmIfMigrationNeeded()' and read-only Realms cannot be combined");
                }
                if (this.p != null) {
                    throw new IllegalStateException("'compactOnLaunch()' and read-only Realms cannot be combined");
                }
            }
            if (this.l == null && Util.g()) {
                this.l = new p039n7.a(true);
            }
            if (this.m == null && Util.e()) {
                this.m = new p021h7.b(Boolean.TRUE);
            }
            return new U(new File(this.a, this.b), this.c, this.d, this.e, this.f, this.g, this.h, U.b(this.i, this.j, this.k), this.l, this.m, this.n, this.o, this.p, false, this.q, this.r, this.s);
        }

        public a c(byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("A non-null key must be provided");
            }
            if (bArr.length != 64) {
                throw new IllegalArgumentException(String.format(Locale.US, "The provided key must be %s bytes. Yours was: %s", 64, Integer.valueOf(bArr.length)));
            }
            this.d = Arrays.copyOf(bArr, bArr.length);
            return this;
        }

        public a e(Y y) {
            if (y == null) {
                throw new IllegalArgumentException("A non-null migration must be provided");
            }
            this.f = y;
            return this;
        }

        public a f(long j) {
            if (j >= 0) {
                this.e = j;
                return this;
            }
            throw new IllegalArgumentException("Realm schema version numbers must be 0 (zero) or higher. Yours was: " + j);
        }

        a(Context context) {
            this.i = new HashSet<>();
            this.j = new HashSet<>();
            this.k = false;
            this.q = Long.MAX_VALUE;
            if (context == null) {
                throw new IllegalStateException("Call `Realm.init(Context)` before creating a RealmConfiguration");
            }
            io.realm.internal.n.a(context);
            d(context);
        }
    }

    static {
        Object objL1 = M.l1();
        t = objL1;
        if (objL1 == null) {
            u = null;
            return;
        }
        io.realm.internal.p pVarJ = j(objL1.getClass().getCanonicalName());
        if (!pVarJ.w()) {
            throw new ExceptionInInitializerError("RealmTransformer doesn't seem to be applied. Please update the project configuration to use the Realm Gradle plugin. See https://docs.mongodb.com/realm/sdk/android/install/#customize-dependecies-defined-by-the-realm-gradle-plugin");
        }
        u = pVarJ;
    }

    protected U(File file, String str, byte[] bArr, long j, Y y, boolean z, OsRealmConfig.c cVar, io.realm.internal.p pVar, p039n7.b bVar, p021h7.a aVar, M.a aVar2, boolean z2, CompactOnLaunchCallback compactOnLaunchCallback, boolean z3, long j2, boolean z8, boolean z9) {
        this.a = file.getParentFile();
        this.b = file.getName();
        this.c = file.getAbsolutePath();
        this.d = str;
        this.e = bArr;
        this.f = j;
        this.g = y;
        this.h = z;
        this.i = cVar;
        this.j = pVar;
        this.k = bVar;
        this.l = aVar;
        this.m = aVar2;
        this.n = z2;
        this.o = compactOnLaunchCallback;
        this.s = z3;
        this.p = j2;
        this.q = z8;
        this.r = z9;
    }

    protected static io.realm.internal.p b(Set<Object> set, Set<Class<? extends Z>> set2, boolean z) {
        if (set2.size() > 0) {
            return new p033l7.b(u, set2, z);
        }
        if (set.size() == 1) {
            return j(set.iterator().next().getClass().getCanonicalName());
        }
        io.realm.internal.p[] pVarArr = new io.realm.internal.p[set.size()];
        Iterator<Object> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            pVarArr[i] = j(it.next().getClass().getCanonicalName());
            i++;
        }
        return new p033l7.a(pVarArr);
    }

    private static io.realm.internal.p j(String str) {
        String[] strArrSplit = str.split("\\.");
        String str2 = String.format(Locale.US, "io.realm.%s%s", strArrSplit[strArrSplit.length - 1], "Mediator");
        try {
            Constructor<?> constructor = Class.forName(str2).getDeclaredConstructors()[0];
            constructor.setAccessible(true);
            return (io.realm.internal.p) constructor.newInstance(new Object[0]);
        } catch (ClassNotFoundException e) {
            throw new RealmException("Could not find " + str2, e);
        } catch (IllegalAccessException e2) {
            throw new RealmException("Could not create an instance of " + str2, e2);
        } catch (InstantiationException e3) {
            throw new RealmException("Could not create an instance of " + str2, e3);
        } catch (InvocationTargetException e4) {
            throw new RealmException("Could not create an instance of " + str2, e4);
        }
    }

    public String c() {
        return this.d;
    }

    public CompactOnLaunchCallback d() {
        return this.o;
    }

    public OsRealmConfig.c e() {
        return this.i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            U u2 = (U) obj;
            if (this.f != u2.f || this.h != u2.h || this.n != u2.n || this.s != u2.s) {
                return false;
            }
            File file = this.a;
            if (file == null ? u2.a != null : !file.equals(u2.a)) {
                return false;
            }
            String str = this.b;
            if (str == null ? u2.b != null : !str.equals(u2.b)) {
                return false;
            }
            if (!this.c.equals(u2.c)) {
                return false;
            }
            String str2 = this.d;
            if (str2 == null ? u2.d != null : !str2.equals(u2.d)) {
                return false;
            }
            if (!Arrays.equals(this.e, u2.e)) {
                return false;
            }
            Y y = this.g;
            if (y == null ? u2.g != null : !y.equals(u2.g)) {
                return false;
            }
            if (this.i != u2.i || !this.j.equals(u2.j)) {
                return false;
            }
            p039n7.b bVar = this.k;
            if (bVar == null ? u2.k != null : !bVar.equals(u2.k)) {
                return false;
            }
            M.a aVar = this.m;
            if (aVar == null ? u2.m != null : !aVar.equals(u2.m)) {
                return false;
            }
            CompactOnLaunchCallback compactOnLaunchCallback = this.o;
            if (compactOnLaunchCallback == null ? u2.o != null : !compactOnLaunchCallback.equals(u2.o)) {
                return false;
            }
            if (this.p == u2.p) {
                return true;
            }
        }
        return false;
    }

    public byte[] f() {
        byte[] bArr = this.e;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    protected M.a g() {
        return this.m;
    }

    public long h() {
        return this.p;
    }

    public int hashCode() {
        File file = this.a;
        int iHashCode = (file != null ? file.hashCode() : 0) * 31;
        String str = this.b;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c.hashCode()) * 31;
        String str2 = this.d;
        int iHashCode3 = (((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.e)) * 31;
        long j = this.f;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        Y y = this.g;
        int iHashCode4 = (((((((i + (y != null ? y.hashCode() : 0)) * 31) + (this.h ? 1 : 0)) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31;
        p039n7.b bVar = this.k;
        int iHashCode5 = (iHashCode4 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        M.a aVar = this.m;
        int iHashCode6 = (((iHashCode5 + (aVar != null ? aVar.hashCode() : 0)) * 31) + (this.n ? 1 : 0)) * 31;
        CompactOnLaunchCallback compactOnLaunchCallback = this.o;
        int iHashCode7 = (((iHashCode6 + (compactOnLaunchCallback != null ? compactOnLaunchCallback.hashCode() : 0)) * 31) + (this.s ? 1 : 0)) * 31;
        long j2 = this.p;
        return iHashCode7 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public Y i() {
        return this.g;
    }

    public String k() {
        return this.c;
    }

    public File l() {
        return this.a;
    }

    public String m() {
        return this.b;
    }

    protected io.realm.internal.p n() {
        return this.j;
    }

    public long o() {
        return this.f;
    }

    public boolean p() {
        return !Util.f(this.d);
    }

    public boolean q() {
        return this.r;
    }

    public boolean r() {
        return this.q;
    }

    public boolean s() {
        return this.n;
    }

    public boolean t() {
        return this.s;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("realmDirectory: ");
        File file = this.a;
        sb.append(file != null ? file.toString() : "");
        sb.append("\n");
        sb.append("realmFileName : ");
        sb.append(this.b);
        sb.append("\n");
        sb.append("canonicalPath: ");
        sb.append(this.c);
        sb.append("\n");
        sb.append("key: ");
        sb.append("[length: ");
        sb.append(this.e == null ? 0 : 64);
        sb.append("]");
        sb.append("\n");
        sb.append("schemaVersion: ");
        sb.append(Long.toString(this.f));
        sb.append("\n");
        sb.append("migration: ");
        sb.append(this.g);
        sb.append("\n");
        sb.append("deleteRealmIfMigrationNeeded: ");
        sb.append(this.h);
        sb.append("\n");
        sb.append("durability: ");
        sb.append(this.i);
        sb.append("\n");
        sb.append("schemaMediator: ");
        sb.append(this.j);
        sb.append("\n");
        sb.append("readOnly: ");
        sb.append(this.n);
        sb.append("\n");
        sb.append("compactOnLaunch: ");
        sb.append(this.o);
        sb.append("\n");
        sb.append("maxNumberOfActiveVersions: ");
        sb.append(this.p);
        return sb.toString();
    }

    protected boolean u() {
        return false;
    }

    protected boolean v() {
        return new File(this.c).exists();
    }

    public boolean w() {
        return this.h;
    }
}
