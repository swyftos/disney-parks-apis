package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1081g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14116c;

    /* JADX INFO: renamed from: com.android.billingclient.api.g$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14118b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f14119c = "";

        /* synthetic */ a(b0 b0Var) {
        }

        public C1081g a() {
            C1081g c1081g = new C1081g();
            c1081g.f14114a = this.f14117a;
            c1081g.f14115b = this.f14118b;
            c1081g.f14116c = this.f14119c;
            return c1081g;
        }

        public a b(String str) {
            this.f14119c = str;
            return this;
        }

        public a c(int i5) {
            this.f14118b = i5;
            return this;
        }

        public a d(int i5) {
            this.f14117a = i5;
            return this;
        }
    }

    public static a d() {
        return new a(null);
    }

    public String a() {
        return this.f14116c;
    }

    public int b() {
        return this.f14115b;
    }

    public int c() {
        return this.f14114a;
    }

    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.G.i(this.f14114a) + ", Debug Message: " + this.f14116c;
    }
}
