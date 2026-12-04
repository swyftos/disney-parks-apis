package com.android.billingclient.api;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14196a;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14197a;

        /* synthetic */ a(p0 p0Var) {
        }

        public r a() {
            if (this.f14197a != null) {
                return new r(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f14197a = str;
            return this;
        }
    }

    /* synthetic */ r(a aVar, p0 p0Var) {
        this.f14196a = aVar.f14197a;
    }

    public static a a() {
        return new a(null);
    }

    public final String b() {
        return this.f14196a;
    }
}
