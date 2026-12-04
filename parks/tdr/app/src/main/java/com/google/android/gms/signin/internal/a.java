package com.google.android.gms.signin.internal;

import U4.f;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC0808b;
import com.google.android.gms.common.internal.AbstractC0813g;
import com.google.android.gms.common.internal.C0810d;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.internal.H;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends AbstractC0813g<zaf> implements f {
    public static final /* synthetic */ int X = 0;
    private final boolean I;
    private final C0810d J;
    private final Bundle V;
    private final Integer W;

    public a(Context context, Looper looper, boolean z, C0810d c0810d, Bundle bundle, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
        super(context, looper, 44, c0810d, aVar, bVar);
        this.I = true;
        this.J = c0810d;
        this.V = bundle;
        this.W = c0810d.g();
    }

    public static Bundle l0(C0810d c0810d) {
        c0810d.f();
        Integer numG = c0810d.g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c0810d.a());
        if (numG != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numG.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final Bundle A() {
        if (!y().getPackageName().equals(this.J.d())) {
            this.V.putString("com.google.android.gms.signin.internal.realClientPackageName", this.J.d());
        }
        return this.V;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String E() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String F() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b, com.google.android.gms.common.api.a.f
    public final boolean h() {
        return this.I;
    }

    @Override // U4.f
    public final void i() {
        f(new AbstractC0808b.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U4.f
    public final void m(zae zaeVar) {
        C0819m.m(zaeVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountB = this.J.b();
            ((zaf) D()).r4(new b(1, new H(accountB, ((Integer) C0819m.l(this.W)).intValue(), "<<default account>>".equals(accountB.name) ? p066w4.a.a(y()).b() : null)), zaeVar);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                zaeVar.A0(new d(1, new com.google.android.gms.common.b(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof zaf ? (zaf) iInterfaceQueryLocalInterface : new zaf(iBinder);
    }
}
