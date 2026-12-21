package com.google.firebase;

import A4.n;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2607l;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.C2611p;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f31931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f31934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f31935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f31936g;

    private j(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        C2608m.q(!n.a(str), "ApplicationId must be set.");
        this.f31931b = str;
        this.f31930a = str2;
        this.f31932c = str3;
        this.f31933d = str4;
        this.f31934e = str5;
        this.f31935f = str6;
        this.f31936g = str7;
    }

    public static j a(Context context) {
        C2611p c2611p = new C2611p(context);
        String strA = c2611p.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new j(strA, c2611p.a("google_api_key"), c2611p.a("firebase_database_url"), c2611p.a("ga_trackingId"), c2611p.a("gcm_defaultSenderId"), c2611p.a("google_storage_bucket"), c2611p.a("project_id"));
    }

    public String b() {
        return this.f31930a;
    }

    public String c() {
        return this.f31931b;
    }

    public String d() {
        return this.f31934e;
    }

    public String e() {
        return this.f31936g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return C2607l.a(this.f31931b, jVar.f31931b) && C2607l.a(this.f31930a, jVar.f31930a) && C2607l.a(this.f31932c, jVar.f31932c) && C2607l.a(this.f31933d, jVar.f31933d) && C2607l.a(this.f31934e, jVar.f31934e) && C2607l.a(this.f31935f, jVar.f31935f) && C2607l.a(this.f31936g, jVar.f31936g);
    }

    public int hashCode() {
        return C2607l.b(this.f31931b, this.f31930a, this.f31932c, this.f31933d, this.f31934e, this.f31935f, this.f31936g);
    }

    public String toString() {
        return C2607l.c(this).a("applicationId", this.f31931b).a("apiKey", this.f31930a).a("databaseUrl", this.f31932c).a("gcmSenderId", this.f31934e).a("storageBucket", this.f31935f).a("projectId", this.f31936g).toString();
    }
}
