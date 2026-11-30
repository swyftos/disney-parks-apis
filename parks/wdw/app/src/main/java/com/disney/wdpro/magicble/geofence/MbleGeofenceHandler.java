package com.disney.wdpro.magicble.geofence;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.geofence.handler.GeofenceAction;
import com.disney.wdpro.geofence.handler.GeofenceHandler;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.magicble.utils.MbleUtils;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/magicble/geofence/MbleGeofenceHandler;", "Lcom/disney/wdpro/geofence/handler/GeofenceHandler;", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "mbleCoreManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "mbleLocalStorageManager", "<init>", "(Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;Landroid/content/Context;Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;)V", "Lcom/disney/wdpro/geofence/handler/GeofenceAction;", "geofenceAction", "", "onHandleGeofence", "(Lcom/disney/wdpro/geofence/handler/GeofenceAction;)V", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "getConfigProvider", "()Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "getMbleCoreManager", "()Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "getMbleLocalStorageManager", "()Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleGeofenceHandler implements GeofenceHandler {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MbleConfigProvider configProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final MbleCoreManager mbleCoreManager;

    @NotNull
    private final MbleLocalStorageManager mbleLocalStorageManager;

    @NotNull
    private final x time;

    @Inject
    public MbleGeofenceHandler(@NotNull MbleConfigProvider mbleConfigProvider, @NotNull Context context, @NotNull MbleCoreManager mbleCoreManager, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull MbleLocalStorageManager mbleLocalStorageManager) {
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mbleCoreManager, "mbleCoreManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mbleLocalStorageManager, "mbleLocalStorageManager");
        this.configProvider = mbleConfigProvider;
        this.context = context;
        this.mbleCoreManager = mbleCoreManager;
        this.time = xVar;
        this.authenticationManager = authenticationManager;
        this.mbleLocalStorageManager = mbleLocalStorageManager;
    }

    @NotNull
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @NotNull
    public final MbleConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final MbleCoreManager getMbleCoreManager() {
        return this.mbleCoreManager;
    }

    @NotNull
    public final MbleLocalStorageManager getMbleLocalStorageManager() {
        return this.mbleLocalStorageManager;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    public void onHandleGeofence(@NotNull GeofenceAction geofenceAction) {
        Intrinsics.checkNotNullParameter(geofenceAction, "geofenceAction");
        if (this.configProvider.isAdvertiseOutsideGeofenceEnabled()) {
            return;
        }
        MbleUtils mbleUtils = MbleUtils.INSTANCE;
        mbleUtils.showLog("MbleGeofenceHandler onHandleGeofence " + geofenceAction.getTransition());
        if ((geofenceAction.getTransition() == 1 || geofenceAction.getTransition() == 4) && !mbleUtils.isAdvertisingDisabledInCastArea(this.configProvider, this.time, this.mbleLocalStorageManager)) {
            if (mbleUtils.isUserOptIn(this.context, this.authenticationManager)) {
                this.mbleCoreManager.startAdvertising(2);
            }
        } else if (geofenceAction.getTransition() == 2) {
            this.mbleCoreManager.stopAdvertising(2);
        }
    }
}
