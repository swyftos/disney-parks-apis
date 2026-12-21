package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2498h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23600a;

    /* JADX INFO: renamed from: com.android.billingclient.api.h$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23601a;

        /* synthetic */ a(d0 d0Var) {
        }

        public C2498h a() {
            String str = this.f23601a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C2498h c2498h = new C2498h(null);
            c2498h.f23600a = str;
            return c2498h;
        }

        public a b(String str) {
            this.f23601a = str;
            return this;
        }
    }

    /* synthetic */ C2498h(d0 d0Var) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f23600a;
    }
}
