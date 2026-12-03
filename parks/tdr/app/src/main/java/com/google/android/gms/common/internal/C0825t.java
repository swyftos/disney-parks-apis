package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0825t implements com.google.android.gms.common.api.a.d {
    public static final C0825t c = c().a();
    private final String b;

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.t$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {
        private String a;

        /* synthetic */ a(C0828w c0828w) {
        }

        public C0825t a() {
            return new C0825t(this.a, null);
        }

        public a b(String str) {
            this.a = str;
            return this;
        }
    }

    /* synthetic */ C0825t(String str, C0829x c0829x) {
        this.b = str;
    }

    public static a c() {
        return new a(null);
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        String str = this.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0825t) {
            return C0818l.a(this.b, ((C0825t) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return C0818l.b(this.b);
    }
}
