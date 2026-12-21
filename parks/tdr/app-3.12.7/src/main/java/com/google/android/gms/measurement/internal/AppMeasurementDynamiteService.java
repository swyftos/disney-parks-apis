package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzcb;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.internal.measurement.zzck;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends zzcb {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @VisibleForTesting
    W1 f29492f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f29493g = new S.a();

    private final void S(zzcf zzcfVar, String str) {
        zzb();
        this.f29492f.N().J(zzcfVar, str);
    }

    @EnsuresNonNull({"scion"})
    private final void zzb() {
        if (this.f29492f == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void beginAdUnitExposure(String str, long j10) throws RemoteException {
        zzb();
        this.f29492f.y().l(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        zzb();
        this.f29492f.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearMeasurementEnabled(long j10) throws RemoteException {
        zzb();
        this.f29492f.I().I(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void endAdUnitExposure(String str, long j10) throws RemoteException {
        zzb();
        this.f29492f.y().m(str, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void generateEventId(zzcf zzcfVar) throws RemoteException {
        zzb();
        long jR0 = this.f29492f.N().r0();
        zzb();
        this.f29492f.N().I(zzcfVar, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getAppInstanceId(zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f29492f.a().z(new L2(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCachedAppInstanceId(zzcf zzcfVar) throws RemoteException {
        zzb();
        S(zzcfVar, this.f29492f.I().V());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getConditionalUserProperties(String str, String str2, zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f29492f.a().z(new u4(this, zzcfVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenClass(zzcf zzcfVar) throws RemoteException {
        zzb();
        S(zzcfVar, this.f29492f.I().W());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenName(zzcf zzcfVar) throws RemoteException {
        zzb();
        S(zzcfVar, this.f29492f.I().X());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getGmpAppId(zzcf zzcfVar) throws RemoteException {
        String strB;
        zzb();
        U2 u2I = this.f29492f.I();
        if (u2I.f30193a.O() != null) {
            strB = u2I.f30193a.O();
        } else {
            try {
                strB = S4.v.b(u2I.f30193a.f(), "google_app_id", u2I.f30193a.R());
            } catch (IllegalStateException e10) {
                u2I.f30193a.b().r().b("getGoogleAppId failed with exception", e10);
                strB = null;
            }
        }
        S(zzcfVar, strB);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getMaxUserProperties(String str, zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f29492f.I().Q(str);
        zzb();
        this.f29492f.N().H(zzcfVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getTestFlag(zzcf zzcfVar, int i10) throws RemoteException {
        zzb();
        if (i10 == 0) {
            this.f29492f.N().J(zzcfVar, this.f29492f.I().Y());
            return;
        }
        if (i10 == 1) {
            this.f29492f.N().I(zzcfVar, this.f29492f.I().U().longValue());
            return;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                this.f29492f.N().H(zzcfVar, this.f29492f.I().T().intValue());
                return;
            } else {
                if (i10 != 4) {
                    return;
                }
                this.f29492f.N().D(zzcfVar, this.f29492f.I().R().booleanValue());
                return;
            }
        }
        t4 t4VarN = this.f29492f.N();
        double dDoubleValue = this.f29492f.I().S().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            t4VarN.f30193a.b().w().b("Error returning double value to wrapper", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getUserProperties(String str, String str2, boolean z10, zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f29492f.a().z(new I3(this, zzcfVar, str, str2, z10));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initForTests(Map map) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initialize(IObjectWrapper iObjectWrapper, com.google.android.gms.internal.measurement.Y y10, long j10) throws RemoteException {
        W1 w10 = this.f29492f;
        if (w10 == null) {
            this.f29492f = W1.H((Context) C2608m.l((Context) ObjectWrapper.V(iObjectWrapper)), y10, Long.valueOf(j10));
        } else {
            w10.b().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void isDataCollectionEnabled(zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f29492f.a().z(new v4(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) throws RemoteException {
        zzb();
        this.f29492f.I().s(str, str2, bundle, z10, z11, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzcf zzcfVar, long j10) throws RemoteException {
        zzb();
        C2608m.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f29492f.a().z(new RunnableC3152i3(this, zzcfVar, new C3212v(str2, new C3202t(bundle), "app", j10), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logHealthData(int i10, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        zzb();
        this.f29492f.b().F(i10, true, false, str, iObjectWrapper == null ? null : ObjectWrapper.V(iObjectWrapper), iObjectWrapper2 == null ? null : ObjectWrapper.V(iObjectWrapper2), iObjectWrapper3 != null ? ObjectWrapper.V(iObjectWrapper3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j10) throws RemoteException {
        zzb();
        T2 t10 = this.f29492f.I().f29755c;
        if (t10 != null) {
            this.f29492f.I().p();
            t10.onActivityCreated((Activity) ObjectWrapper.V(iObjectWrapper), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        zzb();
        T2 t10 = this.f29492f.I().f29755c;
        if (t10 != null) {
            this.f29492f.I().p();
            t10.onActivityDestroyed((Activity) ObjectWrapper.V(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityPaused(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        zzb();
        T2 t10 = this.f29492f.I().f29755c;
        if (t10 != null) {
            this.f29492f.I().p();
            t10.onActivityPaused((Activity) ObjectWrapper.V(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityResumed(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        zzb();
        T2 t10 = this.f29492f.I().f29755c;
        if (t10 != null) {
            this.f29492f.I().p();
            t10.onActivityResumed((Activity) ObjectWrapper.V(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzcf zzcfVar, long j10) throws RemoteException {
        zzb();
        T2 t10 = this.f29492f.I().f29755c;
        Bundle bundle = new Bundle();
        if (t10 != null) {
            this.f29492f.I().p();
            t10.onActivitySaveInstanceState((Activity) ObjectWrapper.V(iObjectWrapper), bundle);
        }
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e10) {
            this.f29492f.b().w().b("Error returning bundle value to wrapper", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStarted(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        zzb();
        if (this.f29492f.I().f29755c != null) {
            this.f29492f.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStopped(IObjectWrapper iObjectWrapper, long j10) throws RemoteException {
        zzb();
        if (this.f29492f.I().f29755c != null) {
            this.f29492f.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void performAction(Bundle bundle, zzcf zzcfVar, long j10) throws RemoteException {
        zzb();
        zzcfVar.J(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void registerOnMeasurementEventListener(zzci zzciVar) throws RemoteException {
        S4.s x4Var;
        zzb();
        synchronized (this.f29493g) {
            try {
                x4Var = (S4.s) this.f29493g.get(Integer.valueOf(zzciVar.d()));
                if (x4Var == null) {
                    x4Var = new x4(this, zzciVar);
                    this.f29493g.put(Integer.valueOf(zzciVar.d()), x4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f29492f.I().x(x4Var);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void resetAnalyticsData(long j10) throws RemoteException {
        zzb();
        this.f29492f.I().y(j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        zzb();
        if (bundle == null) {
            this.f29492f.b().r().a("Conditional user property must not be null");
        } else {
            this.f29492f.I().E(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsent(final Bundle bundle, final long j10) throws RemoteException {
        zzb();
        final U2 u2I = this.f29492f.I();
        u2I.f30193a.a().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.u2
            @Override // java.lang.Runnable
            public final void run() {
                U2 u10 = u2I;
                Bundle bundle2 = bundle;
                long j11 = j10;
                if (TextUtils.isEmpty(u10.f30193a.B().t())) {
                    u10.F(bundle2, 0, j11);
                } else {
                    u10.f30193a.b().x().a("Using developer consent only; google app id found");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsentThirdParty(Bundle bundle, long j10) throws RemoteException {
        zzb();
        this.f29492f.I().F(bundle, -20, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j10) throws RemoteException {
        zzb();
        this.f29492f.K().E((Activity) ObjectWrapper.V(iObjectWrapper), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDataCollectionEnabled(boolean z10) throws RemoteException {
        zzb();
        U2 u2I = this.f29492f.I();
        u2I.i();
        u2I.f30193a.a().z(new R2(u2I, z10));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDefaultEventParameters(Bundle bundle) {
        zzb();
        final U2 u2I = this.f29492f.I();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        u2I.f30193a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.v2
            @Override // java.lang.Runnable
            public final void run() {
                u2I.q(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setEventInterceptor(zzci zzciVar) throws RemoteException {
        zzb();
        w4 w4Var = new w4(this, zzciVar);
        if (this.f29492f.a().C()) {
            this.f29492f.I().H(w4Var);
        } else {
            this.f29492f.a().z(new i4(this, w4Var));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setInstanceIdProvider(zzck zzckVar) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMeasurementEnabled(boolean z10, long j10) throws RemoteException {
        zzb();
        this.f29492f.I().I(Boolean.valueOf(z10));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMinimumSessionDuration(long j10) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setSessionTimeoutDuration(long j10) throws RemoteException {
        zzb();
        U2 u2I = this.f29492f.I();
        u2I.f30193a.a().z(new RunnableC3235z2(u2I, j10));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserId(final String str, long j10) throws RemoteException {
        zzb();
        final U2 u2I = this.f29492f.I();
        if (str != null && TextUtils.isEmpty(str)) {
            u2I.f30193a.b().w().a("User ID must be non-empty or null");
        } else {
            u2I.f30193a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.w2
                @Override // java.lang.Runnable
                public final void run() {
                    U2 u10 = u2I;
                    if (u10.f30193a.B().w(str)) {
                        u10.f30193a.B().v();
                    }
                }
            });
            u2I.L(null, "_id", str, true, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z10, long j10) throws RemoteException {
        zzb();
        this.f29492f.I().L(str, str2, ObjectWrapper.V(iObjectWrapper), z10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void unregisterOnMeasurementEventListener(zzci zzciVar) throws RemoteException {
        S4.s x4Var;
        zzb();
        synchronized (this.f29493g) {
            x4Var = (S4.s) this.f29493g.remove(Integer.valueOf(zzciVar.d()));
        }
        if (x4Var == null) {
            x4Var = new x4(this, zzciVar);
        }
        this.f29492f.I().N(x4Var);
    }
}
