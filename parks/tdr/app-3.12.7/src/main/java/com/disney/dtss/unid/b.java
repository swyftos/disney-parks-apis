package com.disney.dtss.unid;

import android.text.TextUtils;
import android.util.Log;
import p165m6.f;

/* JADX INFO: compiled from: PreviousUnauthenticatedId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f25638e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c.a f25639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25642d;

    static {
        f fVar = new f();
        f25638e = fVar;
        fVar.d(b.class, new PreviousUnauthenticatedIdGsonSerializer());
        fVar.h();
        fVar.i(1.4d);
    }

    b() {
        this.f25640b = null;
        this.f25641c = null;
        this.f25642d = null;
        this.f25639a = c.a.UNKNOWN;
    }

    static b a(String str) {
        if (TextUtils.isEmpty(str) || d.c(str).equals("{}")) {
            return null;
        }
        try {
            return (b) f25638e.b().i(str, b.class);
        } catch (Exception e10) {
            Log.e("PrevUnauthenticatedId", "Failed to deserialize PreviousUnauthenticatedId JSON[ " + str + "] via GSON error", e10);
            return null;
        }
    }

    public String b() {
        return this.f25642d;
    }

    public String c() {
        return this.f25641c;
    }

    public String d() {
        return this.f25640b;
    }

    public c.a e() {
        return this.f25639a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        b bVar = (b) obj;
        return d.a(this.f25640b, bVar.f25640b) && d.a(this.f25641c, bVar.f25641c) && d.a(this.f25642d, bVar.f25642d) && this.f25639a.b() == bVar.f25639a.b();
    }

    public int hashCode() {
        String str = this.f25640b;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f25641c;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.f25642d;
        return 217 + iHashCode + iHashCode2 + (str3 != null ? str3.hashCode() : 0) + this.f25639a.b();
    }

    public String toString() {
        return "UNID: " + this.f25640b + "\nSWID: " + this.f25641c + "\nAndroidId: " + this.f25642d + "\nVConsent: " + this.f25639a.name() + "\n";
    }

    b(String str, String str2, String str3, c.a aVar) {
        this.f25640b = str;
        this.f25641c = str2;
        this.f25642d = str3;
        this.f25639a = aVar;
    }
}
