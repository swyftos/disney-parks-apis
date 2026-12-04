package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1085k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f14126b;

    /* JADX INFO: renamed from: com.android.billingclient.api.k$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f14127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14128b;

        private a() {
        }

        public C1085k a() {
            if (!this.f14127a) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new C1085k(true, this.f14128b);
        }

        public a b() {
            this.f14127a = true;
            return this;
        }
    }

    private C1085k(boolean z4, boolean z5) {
        this.f14125a = z4;
        this.f14126b = z5;
    }

    public static a c() {
        return new a();
    }

    boolean a() {
        return this.f14125a;
    }

    boolean b() {
        return this.f14126b;
    }
}
