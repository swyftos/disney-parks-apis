package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.android.billingclient.api.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2492b {

    /* JADX INFO: renamed from: com.android.billingclient.api.b$a */
    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile C2501k f23491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f23492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile InterfaceC2505o f23493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile boolean f23494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f23495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f23496f;

        /* synthetic */ a(Context context, s0 s0Var) {
            this.f23492b = context;
        }

        private final boolean e() {
            try {
                Context context = this.f23492b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e10) {
                com.google.android.gms.internal.play_billing.G.m("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e10);
                return false;
            }
        }

        public AbstractC2492b a() {
            Context context = this.f23492b;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f23493c == null) {
                if (this.f23494d || this.f23495e) {
                    return e() ? new X(null, context, null, null, this) : new C2493c(null, context, null, null, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f23491a == null || !this.f23491a.a()) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            if (this.f23493c == null) {
                C2501k c2501k = this.f23491a;
                return e() ? new X(null, c2501k, context, null, null, null, this) : new C2493c(null, c2501k, context, null, null, null, this);
            }
            C2501k c2501k2 = this.f23491a;
            InterfaceC2505o interfaceC2505o = this.f23493c;
            return e() ? new X(null, c2501k2, context, interfaceC2505o, null, null, null, this) : new C2493c(null, c2501k2, context, interfaceC2505o, null, null, null, this);
        }

        public a b() {
            this.f23496f = true;
            return this;
        }

        public a c(C2501k c2501k) {
            this.f23491a = c2501k;
            return this;
        }

        public a d(InterfaceC2505o interfaceC2505o) {
            this.f23493c = interfaceC2505o;
            return this;
        }
    }

    public static a d(Context context) {
        return new a(context, null);
    }

    public abstract void a(C2498h c2498h, InterfaceC2499i interfaceC2499i);

    public abstract void b();

    public abstract C2497g c(Activity activity, C2496f c2496f);

    public abstract void e(C2506p c2506p, InterfaceC2503m interfaceC2503m);

    public abstract void f(r rVar, InterfaceC2504n interfaceC2504n);

    public abstract void g(InterfaceC2494d interfaceC2494d);
}
