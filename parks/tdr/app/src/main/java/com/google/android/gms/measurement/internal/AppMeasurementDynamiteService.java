package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends zzcb {

    @VisibleForTesting
    W1 f = null;
    private final Map g = new S.a();

    private final void S(zzcf zzcfVar, String str) {
        zzb();
        this.f.N().J(zzcfVar, str);
    }

    @EnsuresNonNull({"scion"})
    private final void zzb() {
        if (this.f == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        zzb();
        this.f.y().l(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        zzb();
        this.f.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearMeasurementEnabled(long j) throws RemoteException {
        zzb();
        this.f.I().I(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        zzb();
        this.f.y().m(str, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void generateEventId(zzcf zzcfVar) throws RemoteException {
        zzb();
        long jR0 = this.f.N().r0();
        zzb();
        this.f.N().I(zzcfVar, jR0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getAppInstanceId(zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f.a().z(new L2(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCachedAppInstanceId(zzcf zzcfVar) throws RemoteException {
        zzb();
        S(zzcfVar, this.f.I().V());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getConditionalUserProperties(String str, String str2, zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f.a().z(new u4(this, zzcfVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenClass(zzcf zzcfVar) throws RemoteException {
        zzb();
        S(zzcfVar, this.f.I().W());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenName(zzcf zzcfVar) throws RemoteException {
        zzb();
        S(zzcfVar, this.f.I().X());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getGmpAppId(zzcf zzcfVar) throws RemoteException {
        String strC;
        zzb();
        U2 u2I = this.f.I();
        if (u2I.a.O() != null) {
            strC = u2I.a.O();
        } else {
            try {
                strC = T4.v.c(u2I.a.f(), "google_app_id", u2I.a.R());
            } catch (IllegalStateException e) {
                u2I.a.b().r().b("getGoogleAppId failed with exception", e);
                strC = null;
            }
        }
        S(zzcfVar, strC);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getMaxUserProperties(String str, zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f.I().Q(str);
        zzb();
        this.f.N().H(zzcfVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getTestFlag(zzcf zzcfVar, int i) throws RemoteException {
        zzb();
        if (i == 0) {
            this.f.N().J(zzcfVar, this.f.I().Y());
            return;
        }
        if (i == 1) {
            this.f.N().I(zzcfVar, this.f.I().U().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.f.N().H(zzcfVar, this.f.I().T().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.f.N().D(zzcfVar, this.f.I().R().booleanValue());
                return;
            }
        }
        t4 t4VarN = this.f.N();
        double dDoubleValue = this.f.I().S().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e) {
            t4VarN.a.b().w().b("Error returning double value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getUserProperties(String str, String str2, boolean z, zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f.a().z(new I3(this, zzcfVar, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initForTests(Map map) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initialize(IObjectWrapper iObjectWrapper, com.google.android.gms.internal.measurement.Y y, long j) throws RemoteException {
        W1 w1 = this.f;
        if (w1 == null) {
            this.f = W1.H((Context) C0819m.l((Context) ObjectWrapper.V(iObjectWrapper)), y, Long.valueOf(j));
        } else {
            w1.b().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void isDataCollectionEnabled(zzcf zzcfVar) throws RemoteException {
        zzb();
        this.f.a().z(new v4(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        zzb();
        this.f.I().s(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzcf zzcfVar, long j) throws RemoteException {
        zzb();
        C0819m.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f.a().z(new RunnableC1363i3(this, zzcfVar, new C1423v(str2, new C1413t(bundle), "app", j), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logHealthData(int i, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        zzb();
        this.f.b().F(i, true, false, str, iObjectWrapper == null ? null : ObjectWrapper.V(iObjectWrapper), iObjectWrapper2 == null ? null : ObjectWrapper.V(iObjectWrapper2), iObjectWrapper3 != null ? ObjectWrapper.V(iObjectWrapper3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j) throws RemoteException {
        zzb();
        T2 t2 = this.f.I().c;
        if (t2 != null) {
            this.f.I().p();
            t2.onActivityCreated((Activity) ObjectWrapper.V(iObjectWrapper), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zzb();
        T2 t2 = this.f.I().c;
        if (t2 != null) {
            this.f.I().p();
            t2.onActivityDestroyed((Activity) ObjectWrapper.V(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityPaused(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zzb();
        T2 t2 = this.f.I().c;
        if (t2 != null) {
            this.f.I().p();
            t2.onActivityPaused((Activity) ObjectWrapper.V(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityResumed(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zzb();
        T2 t2 = this.f.I().c;
        if (t2 != null) {
            this.f.I().p();
            t2.onActivityResumed((Activity) ObjectWrapper.V(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzcf zzcfVar, long j) throws RemoteException {
        zzb();
        T2 t2 = this.f.I().c;
        Bundle bundle = new Bundle();
        if (t2 != null) {
            this.f.I().p();
            t2.onActivitySaveInstanceState((Activity) ObjectWrapper.V(iObjectWrapper), bundle);
        }
        try {
            zzcfVar.J(bundle);
        } catch (RemoteException e) {
            this.f.b().w().b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStarted(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zzb();
        if (this.f.I().c != null) {
            this.f.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStopped(IObjectWrapper iObjectWrapper, long j) throws RemoteException {
        zzb();
        if (this.f.I().c != null) {
            this.f.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void performAction(Bundle bundle, zzcf zzcfVar, long j) throws RemoteException {
        zzb();
        zzcfVar.J(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void registerOnMeasurementEventListener(zzci zzciVar) throws RemoteException {
        T4.s x4Var;
        zzb();
        synchronized (this.g) {
            try {
                x4Var = (T4.s) this.g.get(Integer.valueOf(zzciVar.d()));
                if (x4Var == null) {
                    x4Var = new x4(this, zzciVar);
                    this.g.put(Integer.valueOf(zzciVar.d()), x4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f.I().x(x4Var);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void resetAnalyticsData(long j) throws RemoteException {
        zzb();
        this.f.I().y(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        zzb();
        if (bundle == null) {
            this.f.b().r().a("Conditional user property must not be null");
        } else {
            this.f.I().E(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsent(final Bundle bundle, final long j) throws RemoteException {
        zzb();
        final U2 u2I = this.f.I();
        u2I.a.a().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.u2
            @Override // java.lang.Runnable
            public final void run() {
                U2 u2 = u2I;
                Bundle bundle2 = bundle;
                long j2 = j;
                if (TextUtils.isEmpty(u2.a.B().t())) {
                    u2.F(bundle2, 0, j2);
                } else {
                    u2.a.b().x().a("Using developer consent only; google app id found");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        zzb();
        this.f.I().F(bundle, -20, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j) throws RemoteException {
        zzb();
        this.f.K().E((Activity) ObjectWrapper.V(iObjectWrapper), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        zzb();
        U2 u2I = this.f.I();
        u2I.i();
        u2I.a.a().z(new R2(u2I, z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDefaultEventParameters(Bundle bundle) {
        zzb();
        final U2 u2I = this.f.I();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        u2I.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.v2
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
        if (this.f.a().C()) {
            this.f.I().H(w4Var);
        } else {
            this.f.a().z(new i4(this, w4Var));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setInstanceIdProvider(zzck zzckVar) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        zzb();
        this.f.I().I(Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMinimumSessionDuration(long j) throws RemoteException {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        zzb();
        U2 u2I = this.f.I();
        u2I.a.a().z(new RunnableC1446z2(u2I, j));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserId(final String str, long j) throws RemoteException {
        zzb();
        final U2 u2I = this.f.I();
        if (str != null && TextUtils.isEmpty(str)) {
            u2I.a.b().w().a("User ID must be non-empty or null");
        } else {
            u2I.a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.w2
                @Override // java.lang.Runnable
                public final void run() {
                    U2 u2 = u2I;
                    if (u2.a.B().w(str)) {
                        u2.a.B().v();
                    }
                }
            });
            u2I.L(null, "_id", str, true, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z, long j) throws RemoteException {
        zzb();
        this.f.I().L(str, str2, ObjectWrapper.V(iObjectWrapper), z, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void unregisterOnMeasurementEventListener(zzci zzciVar) throws RemoteException {
        T4.s x4Var;
        zzb();
        synchronized (this.g) {
            x4Var = (T4.s) this.g.remove(Integer.valueOf(zzciVar.d()));
        }
        if (x4Var == null) {
            x4Var = new x4(this, zzciVar);
        }
        this.f.I().N(x4Var);
    }
}
