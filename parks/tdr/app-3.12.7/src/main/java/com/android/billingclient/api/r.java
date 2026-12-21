package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23674a;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23675a;

        /* synthetic */ a(p0 p0Var) {
        }

        public r a() {
            if (this.f23675a != null) {
                return new r(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f23675a = str;
            return this;
        }
    }

    /* synthetic */ r(a aVar, p0 p0Var) {
        this.f23674a = aVar.f23675a;
    }

    public static a a() {
        return new a(null);
    }

    public final String b() {
        return this.f23674a;
    }
}
