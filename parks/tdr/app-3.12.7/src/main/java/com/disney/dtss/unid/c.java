package com.disney.dtss.unid;

import android.os.Debug;
import p165m6.f;

/* JADX INFO: compiled from: UnauthenticatedId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final f f25643o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f25644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f25650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f25651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f25652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f25653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.disney.dtss.unid.a f25654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f25655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f25656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f25657n;

    /* JADX INFO: compiled from: UnauthenticatedId.java */
    public enum a {
        NO_EXPLICIT(0),
        YES_EXPLICIT(1),
        UNKNOWN(2);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25662a;

        a(int i10) {
            this.f25662a = i10;
        }

        public static a a(int i10) {
            if (i10 != 0) {
                return i10 != 1 ? UNKNOWN : YES_EXPLICIT;
            }
            return NO_EXPLICIT;
        }

        public int b() {
            return this.f25662a;
        }
    }

    static {
        f fVar = new f();
        f25643o = fVar;
        fVar.d(c.class, new UnauthenticatedIdGsonSerializer());
        fVar.h();
        fVar.i(1.9d);
    }

    c() {
        this.f25652i = a.UNKNOWN;
    }

    public String a() {
        return this.f25651h;
    }

    public String b() {
        return this.f25650g;
    }

    public String c() {
        return this.f25646c;
    }

    public String d() {
        return this.f25647d;
    }

    public String e() {
        return this.f25655l;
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
        return d.a(this.f25648e, cVar.f25648e) && d.a(this.f25649f, cVar.f25649f) && d.a(this.f25650g, cVar.f25650g) && d.a(this.f25651h, cVar.f25651h) && d.a(this.f25647d, cVar.f25647d) && d.a(this.f25646c, cVar.f25646c) && this.f25652i.b() == cVar.n().b() && this.f25654k.equals(cVar.f25654k) && this.f25655l.equals(cVar.f25655l) && this.f25656m.equals(cVar.f25656m) && d.a(this.f25657n, cVar.f25657n) && ((bVar = this.f25653j) != null ? bVar.equals(cVar.f25653j) : cVar.f25653j == null);
    }

    public com.disney.dtss.unid.a f() {
        return this.f25654k;
    }

    public boolean g() {
        return this.f25645b;
    }

    boolean h() {
        return this.f25644a;
    }

    public int hashCode() {
        String str = this.f25648e;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f25649f;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.f25650g;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.f25651h;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.f25646c;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.f25647d;
        int iHashCode6 = str6 == null ? 0 : str6.hashCode();
        boolean z10 = this.f25644a;
        int iB = this.f25652i.b();
        b bVar = this.f25653j;
        int iHashCode7 = bVar == null ? 0 : bVar.hashCode();
        String str7 = this.f25655l;
        int iHashCode8 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.f25656m;
        int iHashCode9 = str8 == null ? 0 : str8.hashCode();
        String str9 = this.f25657n;
        return 217 + iHashCode + iHashCode2 + iHashCode3 + iHashCode4 + iHashCode5 + iHashCode6 + (z10 ? 1 : 0) + iB + iHashCode7 + iHashCode8 + iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public String i() {
        return this.f25657n;
    }

    b j() {
        return this.f25653j;
    }

    public String k() {
        return this.f25649f;
    }

    public String l() {
        return this.f25648e;
    }

    public String m() {
        return this.f25656m;
    }

    public a n() {
        return this.f25652i;
    }

    void o(String str) {
        this.f25650g = str;
    }

    void p(com.disney.dtss.unid.a aVar) {
        this.f25654k = aVar;
    }

    void q(boolean z10) {
        this.f25644a = z10;
    }

    void r(b bVar) {
        this.f25653j = bVar;
    }

    public String toString() {
        return "UNID: " + l() + "\nSWID: " + k() + "\nAnonSWID: " + b() + "\nAndroidId: " + a() + "\nClientId: " + d() + "\nAppName: " + c() + "\nVConsent: " + this.f25652i.name() + "\nExpiredTTL: " + (h() ? 1 : 0) + "\nDevice: " + f() + "\nPrevUnknownId: " + j() + "connectionType: " + e() + "unidInstallId: " + m() + "oneIdSdkVersion: " + i();
    }

    c(String str, String str2, String str3, String str4, a aVar, String str5, String str6, String str7, String str8) {
        if (str != null) {
            this.f25645b = Debug.isDebuggerConnected();
            this.f25650g = null;
            this.f25653j = null;
            this.f25644a = false;
            this.f25647d = str;
            this.f25648e = str2;
            this.f25649f = str3;
            this.f25651h = str4;
            this.f25652i = aVar;
            this.f25654k = new com.disney.dtss.unid.a();
            this.f25646c = str5;
            this.f25656m = str6;
            this.f25655l = str7;
            this.f25657n = str8;
            return;
        }
        throw new NullPointerException("ClientID cannot be null");
    }
}
