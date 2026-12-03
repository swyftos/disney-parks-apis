package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1082h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14122a;

    /* JADX INFO: renamed from: com.android.billingclient.api.h$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14123a;

        /* synthetic */ a(d0 d0Var) {
        }

        public C1082h a() {
            String str = this.f14123a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C1082h c1082h = new C1082h(null);
            c1082h.f14122a = str;
            return c1082h;
        }

        public a b(String str) {
            this.f14123a = str;
            return this;
        }
    }

    /* synthetic */ C1082h(d0 d0Var) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f14122a;
    }
}
