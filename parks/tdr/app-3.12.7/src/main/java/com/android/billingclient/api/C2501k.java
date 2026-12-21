package com.android.billingclient.api;

/* JADX INFO: renamed from: com.android.billingclient.api.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2501k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23604b;

    /* JADX INFO: renamed from: com.android.billingclient.api.k$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f23605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23606b;

        private a() {
        }

        public C2501k a() {
            if (!this.f23605a) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new C2501k(true, this.f23606b);
        }

        public a b() {
            this.f23605a = true;
            return this;
        }
    }

    private C2501k(boolean z10, boolean z11) {
        this.f23603a = z10;
        this.f23604b = z11;
    }

    public static a c() {
        return new a();
    }

    boolean a() {
        return this.f23603a;
    }

    boolean b() {
        return this.f23604b;
    }
}
