package com.android.billingclient.api;

import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1090p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.z f14185a;

    /* JADX INFO: renamed from: com.android.billingclient.api.p$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.z f14186a;

        /* synthetic */ a(o0 o0Var) {
        }

        public C1090p a() {
            if (this.f14186a != null) {
                return new C1090p(this, null);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public a b(List<b> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (b bVar : list) {
                if (!"play_pass_subs".equals(bVar.c())) {
                    hashSet.add(bVar.c());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f14186a = com.google.android.gms.internal.play_billing.z.s(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.p$b */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f14188b;

        /* JADX INFO: renamed from: com.android.billingclient.api.p$b$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f14189a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f14190b;

            /* synthetic */ a(o0 o0Var) {
            }

            public b a() {
                if ("first_party".equals(this.f14190b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f14189a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (this.f14190b != null) {
                    return new b(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            public a b(String str) {
                this.f14189a = str;
                return this;
            }

            public a c(String str) {
                this.f14190b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, o0 o0Var) {
            this.f14187a = aVar.f14189a;
            this.f14188b = aVar.f14190b;
        }

        public static a a() {
            return new a(null);
        }

        public final String b() {
            return this.f14187a;
        }

        public final String c() {
            return this.f14188b;
        }
    }

    /* synthetic */ C1090p(a aVar, o0 o0Var) {
        this.f14185a = aVar.f14186a;
    }

    public static a a() {
        return new a(null);
    }

    public final com.google.android.gms.internal.play_billing.z b() {
        return this.f14185a;
    }

    public final String c() {
        return ((b) this.f14185a.get(0)).c();
    }
}
