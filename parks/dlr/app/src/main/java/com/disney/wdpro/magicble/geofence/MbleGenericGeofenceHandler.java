package com.disney.wdpro.magicble.geofence;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.geofence.handler.GeofenceAction;
import com.disney.wdpro.geofence.handler.GeofenceHandler;
import com.disney.wdpro.geofence.model.GeofenceWrapper;
import com.disney.wdpro.magicble.Constants;
import com.disney.wdpro.magicble.common.MbleGeofence;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.magicble.utils.MbleUtils;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/magicble/geofence/MbleGenericGeofenceHandler;", "Lcom/disney/wdpro/geofence/handler/GeofenceHandler;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "mbleCoreManager", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "mbleGeofenceManager", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "mbleLocalStorageManager", "<init>", "(Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;)V", "Lcom/disney/wdpro/geofence/handler/GeofenceAction;", "geofenceAction", "", "onHandleGeofence", "(Lcom/disney/wdpro/geofence/handler/GeofenceAction;)V", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "getMbleCoreManager", "()Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "getConfigProvider", "()Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "getMbleGeofenceManager", "()Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "getMbleLocalStorageManager", "()Lcom/disney/wdpro/magicble/manager/MbleLocalStorageManager;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleGenericGeofenceHandler implements GeofenceHandler {

    @NotNull
    private final MbleConfigProvider configProvider;

    @NotNull
    private final MbleCoreManager mbleCoreManager;

    @NotNull
    private final MbleGeofenceManager mbleGeofenceManager;

    @NotNull
    private final MbleLocalStorageManager mbleLocalStorageManager;

    @NotNull
    private final x time;

    @Inject
    public MbleGenericGeofenceHandler(@NotNull MbleCoreManager mbleCoreManager, @NotNull MbleConfigProvider mbleConfigProvider, @NotNull MbleGeofenceManager mbleGeofenceManager, @NotNull x xVar, @NotNull MbleLocalStorageManager mbleLocalStorageManager) {
        Intrinsics.checkNotNullParameter(mbleCoreManager, "mbleCoreManager");
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(mbleGeofenceManager, "mbleGeofenceManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mbleLocalStorageManager, "mbleLocalStorageManager");
        this.mbleCoreManager = mbleCoreManager;
        this.configProvider = mbleConfigProvider;
        this.mbleGeofenceManager = mbleGeofenceManager;
        this.time = xVar;
        this.mbleLocalStorageManager = mbleLocalStorageManager;
    }

    @NotNull
    public final MbleConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    @NotNull
    public final MbleCoreManager getMbleCoreManager() {
        return this.mbleCoreManager;
    }

    @NotNull
    public final MbleGeofenceManager getMbleGeofenceManager() {
        return this.mbleGeofenceManager;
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
        GeofenceWrapper geofence = geofenceAction.getGeofence();
        MbleUtils mbleUtils = MbleUtils.INSTANCE;
        mbleUtils.showLog("MbleGenericGeofenceHandler onHandleGeofence " + geofenceAction.getTransition() + " group : " + geofence.getGroupId());
        if (!geofence.getGroupId().equals(Constants.MBLE_GEOFENCE_GROUP_ID) && geofenceAction.getTransition() == 1) {
            String id = geofence.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            if (!mbleUtils.isGeofenceAreaWithinGeofence(new MbleGeofence(id, geofence.getLat(), geofence.getLng(), geofence.getRadius()), this.mbleGeofenceManager.getGeofenceRegions()) || mbleUtils.isAdvertisingDisabledInCastArea(this.configProvider, this.time, this.mbleLocalStorageManager)) {
                return;
            }
            this.mbleCoreManager.startAdvertising(2);
        }
    }
}
