package com.google.android.gms.signin.internal;

import T4.f;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC2597b;
import com.google.android.gms.common.internal.AbstractC2602g;
import com.google.android.gms.common.internal.C2599d;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.H;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends AbstractC2602g<zaf> implements f {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ int f30431X = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f30432I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final C2599d f30433J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Bundle f30434V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final Integer f30435W;

    public a(Context context, Looper looper, boolean z10, C2599d c2599d, Bundle bundle, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
        super(context, looper, 44, c2599d, aVar, bVar);
        this.f30432I = true;
        this.f30433J = c2599d;
        this.f30434V = bundle;
        this.f30435W = c2599d.g();
    }

    public static Bundle l0(C2599d c2599d) {
        c2599d.f();
        Integer numG = c2599d.g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c2599d.a());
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

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final Bundle A() {
        if (!y().getPackageName().equals(this.f30433J.d())) {
            this.f30434V.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f30433J.d());
        }
        return this.f30434V;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String E() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String F() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b, com.google.android.gms.common.api.a.f
    public final boolean h() {
        return this.f30432I;
    }

    @Override // T4.f
    public final void i() {
        f(new AbstractC2597b.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // T4.f
    public final void m(zae zaeVar) {
        C2608m.m(zaeVar, "Expecting a valid ISignInCallbacks");
        try {
            Account accountB = this.f30433J.b();
            ((zaf) D()).r4(new b(1, new H(accountB, ((Integer) C2608m.l(this.f30435W)).intValue(), "<<default account>>".equals(accountB.name) ? p279v4.a.a(y()).b() : null)), zaeVar);
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                zaeVar.A0(new d(1, new com.google.android.gms.common.b(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof zaf ? (zaf) iInterfaceQueryLocalInterface : new zaf(iBinder);
    }
}
