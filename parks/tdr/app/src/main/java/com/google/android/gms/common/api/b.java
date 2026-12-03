package com.google.android.gms.common.api;

import X4.AbstractC0766j;
import X4.C0767k;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.AbstractC0797p;
import com.google.android.gms.common.api.internal.C0781a;
import com.google.android.gms.common.api.internal.C0783b;
import com.google.android.gms.common.api.internal.C0786e;
import com.google.android.gms.common.api.internal.C0789h;
import com.google.android.gms.common.api.internal.C0790i;
import com.google.android.gms.common.api.internal.C0794m;
import com.google.android.gms.common.api.internal.C0801u;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.internal.InterfaceC0796o;
import com.google.android.gms.common.api.internal.N;
import com.google.android.gms.common.api.internal.ServiceConnectionC0791j;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.AbstractC0808b;
import com.google.android.gms.common.internal.C0810d;
import com.google.android.gms.common.internal.C0819m;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class b<O extends com.google.android.gms.common.api.a.d> {
    private final Context a;
    private final String b;
    private final com.google.android.gms.common.api.a c;
    private final com.google.android.gms.common.api.a.d d;
    private final C0783b e;
    private final Looper f;
    private final int g;

    @NotOnlyInitialized
    private final c h;
    private final InterfaceC0796o i;
    protected final C0786e j;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {
        public static final a c = new C0053a().a();
        public final InterfaceC0796o a;
        public final Looper b;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
        public static class C0053a {
            private InterfaceC0796o a;
            private Looper b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.a == null) {
                    this.a = new C0781a();
                }
                if (this.b == null) {
                    this.b = Looper.getMainLooper();
                }
                return new a(this.a, this.b);
            }
        }

        private a(InterfaceC0796o interfaceC0796o, Account account, Looper looper) {
            this.a = interfaceC0796o;
            this.b = looper;
        }
    }

    public b(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        this(activity, activity, aVar, o, aVar2);
    }

    private final AbstractC0766j v(int i, AbstractC0797p abstractC0797p) {
        C0767k c0767k = new C0767k();
        this.j.B(this, i, abstractC0797p, c0767k, this.i);
        return c0767k.a();
    }

    protected C0810d.a j() {
        Account accountB;
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        C0810d.a aVar = new C0810d.a();
        com.google.android.gms.common.api.a.d dVar = this.d;
        if (!(dVar instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountA2 = ((com.google.android.gms.common.api.a.d.b) dVar).a()) == null) {
            com.google.android.gms.common.api.a.d dVar2 = this.d;
            accountB = dVar2 instanceof com.google.android.gms.common.api.a.d.InterfaceC0052a ? ((com.google.android.gms.common.api.a.d.InterfaceC0052a) dVar2).b() : null;
        } else {
            accountB = googleSignInAccountA2.h();
        }
        aVar.d(accountB);
        com.google.android.gms.common.api.a.d dVar3 = this.d;
        Set<Scope> setE0 = (!(dVar3 instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountA = ((com.google.android.gms.common.api.a.d.b) dVar3).a()) == null) ? Collections.EMPTY_SET : googleSignInAccountA.e0();
        aVar.c(setE0);
        aVar.e(this.a.getClass().getName());
        aVar.b(this.a.getPackageName());
        return aVar;
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends com.google.android.gms.common.api.a.b> AbstractC0766j<TResult> k(AbstractC0797p<A, TResult> abstractC0797p) {
        return v(2, abstractC0797p);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends com.google.android.gms.common.api.a.b> AbstractC0766j<TResult> l(AbstractC0797p<A, TResult> abstractC0797p) {
        return v(0, abstractC0797p);
    }

    @ResultIgnorabilityUnspecified
    public <A extends com.google.android.gms.common.api.a.b> AbstractC0766j<Void> m(C0794m<A, ?> c0794m) {
        C0819m.l(c0794m);
        C0819m.m(c0794m.a.b(), "Listener has already been released.");
        C0819m.m(c0794m.b.a(), "Listener has already been released.");
        return this.j.v(this, c0794m.a, c0794m.b, c0794m.c);
    }

    @ResultIgnorabilityUnspecified
    public AbstractC0766j<Boolean> n(C0789h.a<?> aVar, int i) {
        C0819m.m(aVar, "Listener key cannot be null.");
        return this.j.w(this, aVar, i);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends com.google.android.gms.common.api.a.b> AbstractC0766j<TResult> o(AbstractC0797p<A, TResult> abstractC0797p) {
        return v(1, abstractC0797p);
    }

    public final C0783b<O> p() {
        return this.e;
    }

    protected String q() {
        return this.b;
    }

    public <L> C0789h<L> r(L l, String str) {
        return C0790i.a(l, this.f, str);
    }

    public final int s() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.common.api.a.f t(Looper looper, I i) {
        C0810d c0810dA = j().a();
        com.google.android.gms.common.api.a.f fVarA = ((com.google.android.gms.common.api.a.AbstractC0051a) C0819m.l(this.c.a())).a(this.a, looper, c0810dA, this.d, i, i);
        String strQ = q();
        if (strQ != null && (fVarA instanceof AbstractC0808b)) {
            ((AbstractC0808b) fVarA).P(strQ);
        }
        if (strQ != null && (fVarA instanceof ServiceConnectionC0791j)) {
            ((ServiceConnectionC0791j) fVarA).r(strQ);
        }
        return fVarA;
    }

    public final zact u(Context context, Handler handler) {
        return new zact(context, handler, j().a());
    }

    private b(Context context, Activity activity, com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, a aVar2) {
        C0819m.m(context, "Null context is not permitted.");
        C0819m.m(aVar, "Api must not be null.");
        C0819m.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) C0819m.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.a = context2;
        String attributionTag = context.getAttributionTag();
        this.b = attributionTag;
        this.c = aVar;
        this.d = dVar;
        this.f = aVar2.b;
        C0783b c0783bA = C0783b.a(aVar, dVar, attributionTag);
        this.e = c0783bA;
        this.h = new N(this);
        C0786e c0786eT = C0786e.t(context2);
        this.j = c0786eT;
        this.g = c0786eT.k();
        this.i = aVar2.a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C0801u.u(activity, c0786eT, c0783bA);
        }
        c0786eT.F(this);
    }

    public b(Context context, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        this(context, null, aVar, o, aVar2);
    }
}
