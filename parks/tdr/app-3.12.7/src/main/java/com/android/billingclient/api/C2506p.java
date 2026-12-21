package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.AbstractC3091z;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.android.billingclient.api.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C2506p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC3091z f23663a;

    /* JADX INFO: renamed from: com.android.billingclient.api.p$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC3091z f23664a;

        /* synthetic */ a(o0 o0Var) {
        }

        public C2506p a() {
            if (this.f23664a != null) {
                return new C2506p(this, null);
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
            this.f23664a = AbstractC3091z.s(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.p$b */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23666b;

        /* JADX INFO: renamed from: com.android.billingclient.api.p$b$a */
        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f23667a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f23668b;

            /* synthetic */ a(o0 o0Var) {
            }

            public b a() {
                if ("first_party".equals(this.f23668b)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f23667a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (this.f23668b != null) {
                    return new b(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            public a b(String str) {
                this.f23667a = str;
                return this;
            }

            public a c(String str) {
                this.f23668b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, o0 o0Var) {
            this.f23665a = aVar.f23667a;
            this.f23666b = aVar.f23668b;
        }

        public static a a() {
            return new a(null);
        }

        public final String b() {
            return this.f23665a;
        }

        public final String c() {
            return this.f23666b;
        }
    }

    /* synthetic */ C2506p(a aVar, o0 o0Var) {
        this.f23663a = aVar.f23664a;
    }

    public static a a() {
        return new a(null);
    }

    public final AbstractC3091z b() {
        return this.f23663a;
    }

    public final String c() {
        return ((b) this.f23663a.get(0)).c();
    }
}
