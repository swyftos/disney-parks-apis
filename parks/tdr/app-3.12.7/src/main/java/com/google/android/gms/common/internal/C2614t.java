package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2614t implements com.google.android.gms.common.api.a.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2614t f26771c = c().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26772b;

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.t$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f26773a;

        /* synthetic */ a(C2617w c2617w) {
        }

        public C2614t a() {
            return new C2614t(this.f26773a, null);
        }

        public a b(String str) {
            this.f26773a = str;
            return this;
        }
    }

    /* synthetic */ C2614t(String str, C2618x c2618x) {
        this.f26772b = str;
    }

    public static a c() {
        return new a(null);
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        String str = this.f26772b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2614t) {
            return C2607l.a(this.f26772b, ((C2614t) obj).f26772b);
        }
        return false;
    }

    public final int hashCode() {
        return C2607l.b(this.f26772b);
    }
}
