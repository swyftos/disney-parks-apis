package com.disney.dtss.unid;

import android.os.Debug;
import q6.f;

/* JADX INFO: compiled from: UnauthenticatedId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final f f16165o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f16170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f16173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f16174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f16175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.disney.dtss.unid.a f16176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f16177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f16178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f16179n;

    /* JADX INFO: compiled from: UnauthenticatedId.java */
    public enum a {
        NO_EXPLICIT(0),
        YES_EXPLICIT(1),
        UNKNOWN(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16184a;

        a(int i5) {
            this.f16184a = i5;
        }

        public static a a(int i5) {
            if (i5 != 0) {
                return i5 != 1 ? UNKNOWN : YES_EXPLICIT;
            }
            return NO_EXPLICIT;
        }

        public int b() {
            return this.f16184a;
        }
    }

    static {
        f fVar = new f();
        f16165o = fVar;
        fVar.d(c.class, new UnauthenticatedIdGsonSerializer());
        fVar.h();
        fVar.i(1.9d);
    }

    c() {
        this.f16174i = a.UNKNOWN;
    }

    public String a() {
        return this.f16173h;
    }

    public String b() {
        return this.f16172g;
    }

    public String c() {
        return this.f16168c;
    }

    public String d() {
        return this.f16169d;
    }

    public String e() {
        return this.f16177l;
    }

    public boolean equals(Object obj) {
        b bVar;
        if (!(obj instanceof c)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        c cVar = (c) obj;
        return d.a(this.f16170e, cVar.f16170e) && d.a(this.f16171f, cVar.f16171f) && d.a(this.f16172g, cVar.f16172g) && d.a(this.f16173h, cVar.f16173h) && d.a(this.f16169d, cVar.f16169d) && d.a(this.f16168c, cVar.f16168c) && this.f16174i.b() == cVar.n().b() && this.f16176k.equals(cVar.f16176k) && this.f16177l.equals(cVar.f16177l) && this.f16178m.equals(cVar.f16178m) && d.a(this.f16179n, cVar.f16179n) && ((bVar = this.f16175j) != null ? bVar.equals(cVar.f16175j) : cVar.f16175j == null);
    }

    public com.disney.dtss.unid.a f() {
        return this.f16176k;
    }

    public boolean g() {
        return this.f16167b;
    }

    boolean h() {
        return this.f16166a;
    }

    public int hashCode() {
        String str = this.f16170e;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f16171f;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.f16172g;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.f16173h;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.f16168c;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.f16169d;
        int iHashCode6 = str6 == null ? 0 : str6.hashCode();
        boolean z4 = this.f16166a;
        int iB = this.f16174i.b();
        b bVar = this.f16175j;
        int iHashCode7 = bVar == null ? 0 : bVar.hashCode();
        String str7 = this.f16177l;
        int iHashCode8 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.f16178m;
        int iHashCode9 = str8 == null ? 0 : str8.hashCode();
        String str9 = this.f16179n;
        return 217 + iHashCode + iHashCode2 + iHashCode3 + iHashCode4 + iHashCode5 + iHashCode6 + (z4 ? 1 : 0) + iB + iHashCode7 + iHashCode8 + iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public String i() {
        return this.f16179n;
    }

    b j() {
        return this.f16175j;
    }

    public String k() {
        return this.f16171f;
    }

    public String l() {
        return this.f16170e;
    }

    public String m() {
        return this.f16178m;
    }

    public a n() {
        return this.f16174i;
    }

    void o(String str) {
        this.f16172g = str;
    }

    void p(com.disney.dtss.unid.a aVar) {
        this.f16176k = aVar;
    }

    void q(boolean z4) {
        this.f16166a = z4;
    }

    void r(b bVar) {
        this.f16175j = bVar;
    }

    public String toString() {
        return "UNID: " + l() + "\nSWID: " + k() + "\nAnonSWID: " + b() + "\nAndroidId: " + a() + "\nClientId: " + d() + "\nAppName: " + c() + "\nVConsent: " + this.f16174i.name() + "\nExpiredTTL: " + (h() ? 1 : 0) + "\nDevice: " + f() + "\nPrevUnknownId: " + j() + "connectionType: " + e() + "unidInstallId: " + m() + "oneIdSdkVersion: " + i();
    }

    c(String str, String str2, String str3, String str4, a aVar, String str5, String str6, String str7, String str8) {
        if (str != null) {
            this.f16167b = Debug.isDebuggerConnected();
            this.f16172g = null;
            this.f16175j = null;
            this.f16166a = false;
            this.f16169d = str;
            this.f16170e = str2;
            this.f16171f = str3;
            this.f16173h = str4;
            this.f16174i = aVar;
            this.f16176k = new com.disney.dtss.unid.a();
            this.f16168c = str5;
            this.f16178m = str6;
            this.f16177l = str7;
            this.f16179n = str8;
            return;
        }
        throw new NullPointerException("ClientID cannot be null");
    }
}
