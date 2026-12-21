package com.google.android.gms.common.api;

import W4.AbstractC2002j;
import W4.C2003k;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.AbstractC2586p;
import com.google.android.gms.common.api.internal.C2570a;
import com.google.android.gms.common.api.internal.C2572b;
import com.google.android.gms.common.api.internal.C2575e;
import com.google.android.gms.common.api.internal.C2578h;
import com.google.android.gms.common.api.internal.C2579i;
import com.google.android.gms.common.api.internal.C2583m;
import com.google.android.gms.common.api.internal.C2590u;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.internal.InterfaceC2585o;
import com.google.android.gms.common.api.internal.N;
import com.google.android.gms.common.api.internal.ServiceConnectionC2580j;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.AbstractC2597b;
import com.google.android.gms.common.internal.C2599d;
import com.google.android.gms.common.internal.C2608m;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class b<O extends com.google.android.gms.common.api.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f26367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f26369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.d f26370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2572b f26371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Looper f26372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f26373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotOnlyInitialized
    private final c f26374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC2585o f26375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final C2575e f26376j;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f26377c = new C0287a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC2585o f26378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f26379b;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public static class C0287a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private InterfaceC2585o f26380a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f26381b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.f26380a == null) {
                    this.f26380a = new C2570a();
                }
                if (this.f26381b == null) {
                    this.f26381b = Looper.getMainLooper();
                }
                return new a(this.f26380a, this.f26381b);
            }
        }

        private a(InterfaceC2585o interfaceC2585o, Account account, Looper looper) {
            this.f26378a = interfaceC2585o;
            this.f26379b = looper;
        }
    }

    public b(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o10, a aVar2) {
        this(activity, activity, aVar, o10, aVar2);
    }

    private final AbstractC2002j v(int i10, AbstractC2586p abstractC2586p) {
        C2003k c2003k = new C2003k();
        this.f26376j.B(this, i10, abstractC2586p, c2003k, this.f26375i);
        return c2003k.a();
    }

    protected C2599d.a j() {
        Account accountB;
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        C2599d.a aVar = new C2599d.a();
        com.google.android.gms.common.api.a.d dVar = this.f26370d;
        if (!(dVar instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountA2 = ((com.google.android.gms.common.api.a.d.b) dVar).a()) == null) {
            com.google.android.gms.common.api.a.d dVar2 = this.f26370d;
            accountB = dVar2 instanceof com.google.android.gms.common.api.a.d.InterfaceC0286a ? ((com.google.android.gms.common.api.a.d.InterfaceC0286a) dVar2).b() : null;
        } else {
            accountB = googleSignInAccountA2.h();
        }
        aVar.d(accountB);
        com.google.android.gms.common.api.a.d dVar3 = this.f26370d;
        Set<Scope> setE0 = (!(dVar3 instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountA = ((com.google.android.gms.common.api.a.d.b) dVar3).a()) == null) ? Collections.EMPTY_SET : googleSignInAccountA.e0();
        aVar.c(setE0);
        aVar.e(this.f26367a.getClass().getName());
        aVar.b(this.f26367a.getPackageName());
        return aVar;
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends com.google.android.gms.common.api.a.b> AbstractC2002j<TResult> k(AbstractC2586p<A, TResult> abstractC2586p) {
        return v(2, abstractC2586p);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends com.google.android.gms.common.api.a.b> AbstractC2002j<TResult> l(AbstractC2586p<A, TResult> abstractC2586p) {
        return v(0, abstractC2586p);
    }

    @ResultIgnorabilityUnspecified
    public <A extends com.google.android.gms.common.api.a.b> AbstractC2002j<Void> m(C2583m<A, ?> c2583m) {
        C2608m.l(c2583m);
        C2608m.m(c2583m.f26500a.b(), "Listener has already been released.");
        C2608m.m(c2583m.f26501b.a(), "Listener has already been released.");
        return this.f26376j.v(this, c2583m.f26500a, c2583m.f26501b, c2583m.f26502c);
    }

    @ResultIgnorabilityUnspecified
    public AbstractC2002j<Boolean> n(C2578h.a<?> aVar, int i10) {
        C2608m.m(aVar, "Listener key cannot be null.");
        return this.f26376j.w(this, aVar, i10);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends com.google.android.gms.common.api.a.b> AbstractC2002j<TResult> o(AbstractC2586p<A, TResult> abstractC2586p) {
        return v(1, abstractC2586p);
    }

    public final C2572b<O> p() {
        return this.f26371e;
    }

    protected String q() {
        return this.f26368b;
    }

    public <L> C2578h<L> r(L l10, String str) {
        return C2579i.a(l10, this.f26372f, str);
    }

    public final int s() {
        return this.f26373g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.common.api.a.f t(Looper looper, I i10) {
        C2599d c2599dA = j().a();
        com.google.android.gms.common.api.a.f fVarA = ((com.google.android.gms.common.api.a.AbstractC0285a) C2608m.l(this.f26369c.a())).a(this.f26367a, looper, c2599dA, this.f26370d, i10, i10);
        String strQ = q();
        if (strQ != null && (fVarA instanceof AbstractC2597b)) {
            ((AbstractC2597b) fVarA).P(strQ);
        }
        if (strQ != null && (fVarA instanceof ServiceConnectionC2580j)) {
            ((ServiceConnectionC2580j) fVarA).r(strQ);
        }
        return fVarA;
    }

    public final zact u(Context context, Handler handler) {
        return new zact(context, handler, j().a());
    }

    private b(Context context, Activity activity, com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, a aVar2) {
        C2608m.m(context, "Null context is not permitted.");
        C2608m.m(aVar, "Api must not be null.");
        C2608m.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) C2608m.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f26367a = context2;
        String attributionTag = context.getAttributionTag();
        this.f26368b = attributionTag;
        this.f26369c = aVar;
        this.f26370d = dVar;
        this.f26372f = aVar2.f26379b;
        C2572b c2572bA = C2572b.a(aVar, dVar, attributionTag);
        this.f26371e = c2572bA;
        this.f26374h = new N(this);
        C2575e c2575eT = C2575e.t(context2);
        this.f26376j = c2575eT;
        this.f26373g = c2575eT.k();
        this.f26375i = aVar2.f26378a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C2590u.u(activity, c2575eT, c2572bA);
        }
        c2575eT.F(this);
    }

    public b(Context context, com.google.android.gms.common.api.a<O> aVar, O o10, a aVar2) {
        this(context, null, aVar, o10, aVar2);
    }
}
