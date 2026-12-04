package com.disney.dtss.unid;

import android.text.TextUtils;
import android.util.Log;
import q6.f;

/* JADX INFO: compiled from: PreviousUnauthenticatedId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f16160e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c.a f16161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16164d;

    static {
        f fVar = new f();
        f16160e = fVar;
        fVar.d(b.class, new PreviousUnauthenticatedIdGsonSerializer());
        fVar.h();
        fVar.i(1.4d);
    }

    b() {
        this.f16162b = null;
        this.f16163c = null;
        this.f16164d = null;
        this.f16161a = c.a.UNKNOWN;
    }

    static b a(String str) {
        if (TextUtils.isEmpty(str) || d.c(str).equals("{}")) {
            return null;
        }
        try {
            return (b) f16160e.b().h(str, b.class);
        } catch (Exception e5) {
            Log.e("PrevUnauthenticatedId", "Failed to deserialize PreviousUnauthenticatedId JSON[ " + str + "] via GSON error", e5);
            return null;
        }
    }

    public String b() {
        return this.f16164d;
    }

    public String c() {
        return this.f16163c;
    }

    public String d() {
        return this.f16162b;
    }

    public c.a e() {
        return this.f16161a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        b bVar = (b) obj;
        return d.a(this.f16162b, bVar.f16162b) && d.a(this.f16163c, bVar.f16163c) && d.a(this.f16164d, bVar.f16164d) && this.f16161a.b() == bVar.f16161a.b();
    }

    public int hashCode() {
        String str = this.f16162b;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f16163c;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.f16164d;
        return 217 + iHashCode + iHashCode2 + (str3 != null ? str3.hashCode() : 0) + this.f16161a.b();
    }

    public String toString() {
        return "UNID: " + this.f16162b + "\nSWID: " + this.f16163c + "\nAndroidId: " + this.f16164d + "\nVConsent: " + this.f16161a.name() + "\n";
    }

    b(String str, String str2, String str3, c.a aVar) {
        this.f16162b = str;
        this.f16163c = str2;
        this.f16164d = str3;
        this.f16161a = aVar;
    }
}
