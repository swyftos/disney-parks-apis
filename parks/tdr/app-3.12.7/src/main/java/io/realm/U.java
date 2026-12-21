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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class U {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f34601t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected static final io.realm.internal.p f34602u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f34603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f34605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f34607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f34608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Y f34609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f34610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final OsRealmConfig.c f34611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final io.realm.internal.p f34612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p126j7.b f34613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p048d7.a f34614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final M.a f34615m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f34616n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CompactOnLaunchCallback f34617o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f34618p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f34619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f34620r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f34621s;

    /* JADX INFO: compiled from: RealmConfiguration.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private File f34622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f34623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f34624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f34625d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f34626e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Y f34627f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f34628g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private OsRealmConfig.c f34629h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private HashSet<Object> f34630i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private HashSet<Class<? extends Z>> f34631j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f34632k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private p126j7.b f34633l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private p048d7.a f34634m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private M.a f34635n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f34636o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private CompactOnLaunchCallback f34637p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f34638q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f34639r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f34640s;

        public a() {
            this(AbstractC3452a.f34653h);
        }

        private void d(Context context) {
            this.f34622a = context.getFilesDir();
            this.f34623b = "default.realm";
            this.f34625d = null;
            this.f34626e = 0L;
            this.f34627f = null;
            this.f34628g = false;
            this.f34629h = OsRealmConfig.c.FULL;
            this.f34636o = false;
            this.f34637p = null;
            if (U.f34601t != null) {
                this.f34630i.add(U.f34601t);
            }
            this.f34639r = false;
            this.f34640s = true;
        }

        public a a(boolean z10) {
            this.f34639r = z10;
            return this;
        }

        public U b() {
            if (this.f34636o) {
                if (this.f34635n != null) {
                    throw new IllegalStateException("This Realm is marked as read-only. Read-only Realms cannot use initialData(Realm.Transaction).");
                }
                if (this.f34624c == null) {
                    throw new IllegalStateException("Only Realms provided using 'assetFile(path)' can be marked read-only. No such Realm was provided.");
                }
                if (this.f34628g) {
                    throw new IllegalStateException("'deleteRealmIfMigrationNeeded()' and read-only Realms cannot be combined");
                }
                if (this.f34637p != null) {
                    throw new IllegalStateException("'compactOnLaunch()' and read-only Realms cannot be combined");
                }
            }
            if (this.f34633l == null && Util.g()) {
                this.f34633l = new p126j7.a(true);
            }
            if (this.f34634m == null && Util.e()) {
                this.f34634m = new p048d7.b(Boolean.TRUE);
            }
            return new U(new File(this.f34622a, this.f34623b), this.f34624c, this.f34625d, this.f34626e, this.f34627f, this.f34628g, this.f34629h, U.b(this.f34630i, this.f34631j, this.f34632k), this.f34633l, this.f34634m, this.f34635n, this.f34636o, this.f34637p, false, this.f34638q, this.f34639r, this.f34640s);
        }

        public a c(byte[] bArr) {
            if (bArr == null) {
                throw new IllegalArgumentException("A non-null key must be provided");
            }
            if (bArr.length != 64) {
                throw new IllegalArgumentException(String.format(Locale.US, "The provided key must be %s bytes. Yours was: %s", 64, Integer.valueOf(bArr.length)));
            }
            this.f34625d = Arrays.copyOf(bArr, bArr.length);
            return this;
        }

        public a e(Y y10) {
            if (y10 == null) {
                throw new IllegalArgumentException("A non-null migration must be provided");
            }
            this.f34627f = y10;
            return this;
        }

        public a f(long j10) {
            if (j10 >= 0) {
                this.f34626e = j10;
                return this;
            }
            throw new IllegalArgumentException("Realm schema version numbers must be 0 (zero) or higher. Yours was: " + j10);
        }

        a(Context context) {
            this.f34630i = new HashSet<>();
            this.f34631j = new HashSet<>();
            this.f34632k = false;
            this.f34638q = Long.MAX_VALUE;
            if (context == null) {
                throw new IllegalStateException("Call `Realm.init(Context)` before creating a RealmConfiguration");
            }
            io.realm.internal.n.a(context);
            d(context);
        }
    }

    static {
        Object objL1 = M.l1();
        f34601t = objL1;
        if (objL1 == null) {
            f34602u = null;
            return;
        }
        io.realm.internal.p pVarJ = j(objL1.getClass().getCanonicalName());
        if (!pVarJ.w()) {
            throw new ExceptionInInitializerError("RealmTransformer doesn't seem to be applied. Please update the project configuration to use the Realm Gradle plugin. See https://docs.mongodb.com/realm/sdk/android/install/#customize-dependecies-defined-by-the-realm-gradle-plugin");
        }
        f34602u = pVarJ;
    }

    protected U(File file, String str, byte[] bArr, long j10, Y y10, boolean z10, OsRealmConfig.c cVar, io.realm.internal.p pVar, p126j7.b bVar, p048d7.a aVar, M.a aVar2, boolean z11, CompactOnLaunchCallback compactOnLaunchCallback, boolean z12, long j11, boolean z13, boolean z14) {
        this.f34603a = file.getParentFile();
        this.f34604b = file.getName();
        this.f34605c = file.getAbsolutePath();
        this.f34606d = str;
        this.f34607e = bArr;
        this.f34608f = j10;
        this.f34609g = y10;
        this.f34610h = z10;
        this.f34611i = cVar;
        this.f34612j = pVar;
        this.f34613k = bVar;
        this.f34614l = aVar;
        this.f34615m = aVar2;
        this.f34616n = z11;
        this.f34617o = compactOnLaunchCallback;
        this.f34621s = z12;
        this.f34618p = j11;
        this.f34619q = z13;
        this.f34620r = z14;
    }

    protected static io.realm.internal.p b(Set<Object> set, Set<Class<? extends Z>> set2, boolean z10) {
        if (set2.size() > 0) {
            return new p100h7.b(f34602u, set2, z10);
        }
        if (set.size() == 1) {
            return j(set.iterator().next().getClass().getCanonicalName());
        }
        io.realm.internal.p[] pVarArr = new io.realm.internal.p[set.size()];
        Iterator<Object> it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            pVarArr[i10] = j(it.next().getClass().getCanonicalName());
            i10++;
        }
        return new p100h7.a(pVarArr);
    }

    private static io.realm.internal.p j(String str) {
        String[] strArrSplit = str.split("\\.");
        String str2 = String.format(Locale.US, "io.realm.%s%s", strArrSplit[strArrSplit.length - 1], "Mediator");
        try {
            Constructor<?> constructor = Class.forName(str2).getDeclaredConstructors()[0];
            constructor.setAccessible(true);
            return (io.realm.internal.p) constructor.newInstance(new Object[0]);
        } catch (ClassNotFoundException e10) {
            throw new RealmException("Could not find " + str2, e10);
        } catch (IllegalAccessException e11) {
            throw new RealmException("Could not create an instance of " + str2, e11);
        } catch (InstantiationException e12) {
            throw new RealmException("Could not create an instance of " + str2, e12);
        } catch (InvocationTargetException e13) {
            throw new RealmException("Could not create an instance of " + str2, e13);
        }
    }

    public String c() {
        return this.f34606d;
    }

    public CompactOnLaunchCallback d() {
        return this.f34617o;
    }

    public OsRealmConfig.c e() {
        return this.f34611i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            U u10 = (U) obj;
            if (this.f34608f != u10.f34608f || this.f34610h != u10.f34610h || this.f34616n != u10.f34616n || this.f34621s != u10.f34621s) {
                return false;
            }
            File file = this.f34603a;
            if (file == null ? u10.f34603a != null : !file.equals(u10.f34603a)) {
                return false;
            }
            String str = this.f34604b;
            if (str == null ? u10.f34604b != null : !str.equals(u10.f34604b)) {
                return false;
            }
            if (!this.f34605c.equals(u10.f34605c)) {
                return false;
            }
            String str2 = this.f34606d;
            if (str2 == null ? u10.f34606d != null : !str2.equals(u10.f34606d)) {
                return false;
            }
            if (!Arrays.equals(this.f34607e, u10.f34607e)) {
                return false;
            }
            Y y10 = this.f34609g;
            if (y10 == null ? u10.f34609g != null : !y10.equals(u10.f34609g)) {
                return false;
            }
            if (this.f34611i != u10.f34611i || !this.f34612j.equals(u10.f34612j)) {
                return false;
            }
            p126j7.b bVar = this.f34613k;
            if (bVar == null ? u10.f34613k != null : !bVar.equals(u10.f34613k)) {
                return false;
            }
            M.a aVar = this.f34615m;
            if (aVar == null ? u10.f34615m != null : !aVar.equals(u10.f34615m)) {
                return false;
            }
            CompactOnLaunchCallback compactOnLaunchCallback = this.f34617o;
            if (compactOnLaunchCallback == null ? u10.f34617o != null : !compactOnLaunchCallback.equals(u10.f34617o)) {
                return false;
            }
            if (this.f34618p == u10.f34618p) {
                return true;
            }
        }
        return false;
    }

    public byte[] f() {
        byte[] bArr = this.f34607e;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    protected M.a g() {
        return this.f34615m;
    }

    public long h() {
        return this.f34618p;
    }

    public int hashCode() {
        File file = this.f34603a;
        int iHashCode = (file != null ? file.hashCode() : 0) * 31;
        String str = this.f34604b;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f34605c.hashCode()) * 31;
        String str2 = this.f34606d;
        int iHashCode3 = (((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f34607e)) * 31;
        long j10 = this.f34608f;
        int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        Y y10 = this.f34609g;
        int iHashCode4 = (((((((i10 + (y10 != null ? y10.hashCode() : 0)) * 31) + (this.f34610h ? 1 : 0)) * 31) + this.f34611i.hashCode()) * 31) + this.f34612j.hashCode()) * 31;
        p126j7.b bVar = this.f34613k;
        int iHashCode5 = (iHashCode4 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        M.a aVar = this.f34615m;
        int iHashCode6 = (((iHashCode5 + (aVar != null ? aVar.hashCode() : 0)) * 31) + (this.f34616n ? 1 : 0)) * 31;
        CompactOnLaunchCallback compactOnLaunchCallback = this.f34617o;
        int iHashCode7 = (((iHashCode6 + (compactOnLaunchCallback != null ? compactOnLaunchCallback.hashCode() : 0)) * 31) + (this.f34621s ? 1 : 0)) * 31;
        long j11 = this.f34618p;
        return iHashCode7 + ((int) (j11 ^ (j11 >>> 32)));
    }

    public Y i() {
        return this.f34609g;
    }

    public String k() {
        return this.f34605c;
    }

    public File l() {
        return this.f34603a;
    }

    public String m() {
        return this.f34604b;
    }

    protected io.realm.internal.p n() {
        return this.f34612j;
    }

    public long o() {
        return this.f34608f;
    }

    public boolean p() {
        return !Util.f(this.f34606d);
    }

    public boolean q() {
        return this.f34620r;
    }

    public boolean r() {
        return this.f34619q;
    }

    public boolean s() {
        return this.f34616n;
    }

    public boolean t() {
        return this.f34621s;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("realmDirectory: ");
        File file = this.f34603a;
        sb2.append(file != null ? file.toString() : "");
        sb2.append("\n");
        sb2.append("realmFileName : ");
        sb2.append(this.f34604b);
        sb2.append("\n");
        sb2.append("canonicalPath: ");
        sb2.append(this.f34605c);
        sb2.append("\n");
        sb2.append("key: ");
        sb2.append("[length: ");
        sb2.append(this.f34607e == null ? 0 : 64);
        sb2.append("]");
        sb2.append("\n");
        sb2.append("schemaVersion: ");
        sb2.append(Long.toString(this.f34608f));
        sb2.append("\n");
        sb2.append("migration: ");
        sb2.append(this.f34609g);
        sb2.append("\n");
        sb2.append("deleteRealmIfMigrationNeeded: ");
        sb2.append(this.f34610h);
        sb2.append("\n");
        sb2.append("durability: ");
        sb2.append(this.f34611i);
        sb2.append("\n");
        sb2.append("schemaMediator: ");
        sb2.append(this.f34612j);
        sb2.append("\n");
        sb2.append("readOnly: ");
        sb2.append(this.f34616n);
        sb2.append("\n");
        sb2.append("compactOnLaunch: ");
        sb2.append(this.f34617o);
        sb2.append("\n");
        sb2.append("maxNumberOfActiveVersions: ");
        sb2.append(this.f34618p);
        return sb2.toString();
    }

    protected boolean u() {
        return false;
    }

    protected boolean v() {
        return new File(this.f34605c).exists();
    }

    public boolean w() {
        return this.f34610h;
    }
}
