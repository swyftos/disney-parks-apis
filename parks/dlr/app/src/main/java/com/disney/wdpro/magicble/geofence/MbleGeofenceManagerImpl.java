package com.disney.wdpro.magicble.geofence;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.geofence.model.GeofenceWrapper;
import com.disney.wdpro.geofence.service.GeofenceIntentService;
import com.disney.wdpro.magicble.Constants;
import com.disney.wdpro.magicble.common.MbleGeofence;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.utils.MbleUtils;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManagerImpl;", "Lcom/disney/wdpro/magicble/geofence/MbleGeofenceManager;", "context", "Landroid/content/Context;", "configProvider", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;)V", "getContext", "()Landroid/content/Context;", "getConfigProvider", "()Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "getGeofenceRegions", "", "Lcom/disney/wdpro/magicble/common/MbleGeofence;", "registerGeofences", "Lcom/disney/wdpro/geofence/model/GeofenceWrapper;", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleGeofenceManagerImpl implements MbleGeofenceManager {

    @NotNull
    private final MbleConfigProvider configProvider;

    @NotNull
    private final Context context;

    @Inject
    public MbleGeofenceManagerImpl(@NotNull Context context, @NotNull MbleConfigProvider mbleConfigProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mbleConfigProvider, "configProvider");
        this.context = context;
        this.configProvider = mbleConfigProvider;
    }

    @NotNull
    public final MbleConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.magicble.geofence.MbleGeofenceManager
    @NotNull
    public List<MbleGeofence> getGeofenceRegions() {
        return this.configProvider.getBeaconConfig().getGeofences();
    }

    @Override // com.disney.wdpro.magicble.geofence.MbleGeofenceManager
    @NotNull
    public List<GeofenceWrapper> registerGeofences() {
        List<MbleGeofence> geofenceRegions = getGeofenceRegions();
        MbleUtils.INSTANCE.showLog("Init Geofence geofenceRegionList : " + geofenceRegions.size());
        ArrayList arrayList = new ArrayList();
        for (MbleGeofence mbleGeofence : geofenceRegions) {
            arrayList.add(new GeofenceWrapper.Builder().setExpiration(x.I(Constants.MBLE_GEOFENCE_DEFAULT_EXPIRATION_IN_HOURS)).setCircularRegion(mbleGeofence.getLat(), mbleGeofence.getLon(), mbleGeofence.getRadius()).setGroupId(Constants.MBLE_GEOFENCE_GROUP_ID).setTransition(7).setLoitering(Constants.MBLE_GEOFENCE_DEFAULT_LOITERING).setId(mbleGeofence.getRegionId()).build());
        }
        if (!arrayList.isEmpty()) {
            GeofenceIntentService.enqueueCreateGeofences(this.context, Constants.MBLE_GEOFENCE_GROUP_ID, arrayList);
        }
        return arrayList;
    }
}
