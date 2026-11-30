package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Instrumented
final class zzi extends GmsClient<zzp> {
    zzi(Context context, Looper looper, ClientSettings clientSettings, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 224, clientSettings, connectionCallbacks, onConnectionFailedListener);
    }

    protected final /* bridge */ /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        return iInterfaceQueryLocalInterface instanceof zzp ? (zzp) iInterfaceQueryLocalInterface : new zzp(iBinder);
    }

    public final void disconnect(String str) {
        String strValueOf = String.valueOf(str);
        LogInstrumentation.w("GoogleAuthSvcClientImpl", strValueOf.length() != 0 ? "GoogleAuthServiceClientImpl disconnected with reason: ".concat(strValueOf) : new String("GoogleAuthServiceClientImpl disconnected with reason: "));
        super/*com.google.android.gms.common.internal.BaseGmsClient*/.disconnect(str);
    }

    public final Feature[] getApiFeatures() {
        return new Feature[]{com.google.android.gms.auth.zze.zzf, com.google.android.gms.auth.zze.zzg, com.google.android.gms.auth.zze.zza};
    }

    public final int getMinApkVersion() {
        return 17895000;
    }

    protected final String getServiceDescriptor() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    protected final String getStartServiceAction() {
        return "com.google.android.gms.auth.account.authapi.START";
    }

    protected final boolean getUseDynamicLookup() {
        return true;
    }

    public final boolean usesClientTelemetry() {
        return true;
    }
}
