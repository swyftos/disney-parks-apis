package com.google.firebase;

import B4.o;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0818l;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.C0822p;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class j {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;

    private j(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C0819m.q(!o.a(str), "ApplicationId must be set.");
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static j a(Context context) {
        C0822p c0822p = new C0822p(context);
        String strA = c0822p.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new j(strA, c0822p.a("google_api_key"), c0822p.a("firebase_database_url"), c0822p.a("ga_trackingId"), c0822p.a("gcm_defaultSenderId"), c0822p.a("google_storage_bucket"), c0822p.a("project_id"));
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return C0818l.a(this.b, jVar.b) && C0818l.a(this.a, jVar.a) && C0818l.a(this.c, jVar.c) && C0818l.a(this.d, jVar.d) && C0818l.a(this.e, jVar.e) && C0818l.a(this.f, jVar.f) && C0818l.a(this.g, jVar.g);
    }

    public int hashCode() {
        return C0818l.b(this.b, this.a, this.c, this.d, this.e, this.f, this.g);
    }

    public String toString() {
        return C0818l.c(this).a("applicationId", this.b).a("apiKey", this.a).a("databaseUrl", this.c).a("gcmSenderId", this.e).a("storageBucket", this.f).a("projectId", this.g).toString();
    }
}
