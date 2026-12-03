package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.android.billingclient.api.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC1076b {

    /* JADX INFO: renamed from: com.android.billingclient.api.b$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile C1085k f14013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f14014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile InterfaceC1089o f14015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile boolean f14016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f14017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f14018f;

        /* synthetic */ a(Context context, s0 s0Var) {
            this.f14014b = context;
        }

        private final boolean e() {
            try {
                Context context = this.f14014b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e5) {
                com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e5);
                return false;
            }
        }

        public AbstractC1076b a() {
            Context context = this.f14014b;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f14015c == null) {
                if (this.f14016d || this.f14017e) {
                    return e() ? new X(null, context, null, null, this) : new C1077c(null, context, null, null, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f14013a == null || !this.f14013a.a()) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            if (this.f14015c == null) {
                C1085k c1085k = this.f14013a;
                return e() ? new X(null, c1085k, context, null, null, null, this) : new C1077c(null, c1085k, context, null, null, null, this);
            }
            C1085k c1085k2 = this.f14013a;
            InterfaceC1089o interfaceC1089o = this.f14015c;
            return e() ? new X(null, c1085k2, context, interfaceC1089o, null, null, null, this) : new C1077c(null, c1085k2, context, interfaceC1089o, null, null, null, this);
        }

        public a b() {
            this.f14018f = true;
            return this;
        }

        public a c(C1085k c1085k) {
            this.f14013a = c1085k;
            return this;
        }

        public a d(InterfaceC1089o interfaceC1089o) {
            this.f14015c = interfaceC1089o;
            return this;
        }
    }

    public static a d(Context context) {
        return new a(context, null);
    }

    public abstract void a(C1082h c1082h, InterfaceC1083i interfaceC1083i);

    public abstract void b();

    public abstract C1081g c(Activity activity, C1080f c1080f);

    public abstract void e(C1090p c1090p, InterfaceC1087m interfaceC1087m);

    public abstract void f(r rVar, InterfaceC1088n interfaceC1088n);

    public abstract void g(InterfaceC1078d interfaceC1078d);
}
