package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2497g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23594c;

    /* JADX INFO: renamed from: com.android.billingclient.api.g$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23596b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f23597c = "";

        /* synthetic */ a(b0 b0Var) {
        }

        public C2497g a() {
            C2497g c2497g = new C2497g();
            c2497g.f23592a = this.f23595a;
            c2497g.f23593b = this.f23596b;
            c2497g.f23594c = this.f23597c;
            return c2497g;
        }

        public a b(String str) {
            this.f23597c = str;
            return this;
        }

        public a c(int i10) {
            this.f23596b = i10;
            return this;
        }

        public a d(int i10) {
            this.f23595a = i10;
            return this;
        }
    }

    public static a d() {
        return new a(null);
    }

    public String a() {
        return this.f23594c;
    }

    public int b() {
        return this.f23593b;
    }

    public int c() {
        return this.f23592a;
    }

    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.G.i(this.f23592a) + ", Debug Message: " + this.f23594c;
    }
}
