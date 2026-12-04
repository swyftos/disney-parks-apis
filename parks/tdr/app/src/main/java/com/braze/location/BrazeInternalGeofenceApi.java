package com.braze.location;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.braze.models.BrazeGeofence;
import com.braze.storage.GeofenceDataStoreProvider;
import com.braze.support.IntentUtils;
import com.google.android.gms.location.LocationServices;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: BrazeInternalGeofenceApi.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/braze/location/BrazeInternalGeofenceApi;", "Lcom/braze/location/IBrazeGeofenceApi;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/PendingIntent;", "getGeofenceTransitionPendingIntent", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "applicationContext", "intent", "Lza/G;", "teardownGeofences", "(Landroid/content/Context;Landroid/app/PendingIntent;)V", "", "Lcom/braze/models/BrazeGeofence;", "geofenceList", "geofenceRequestIntent", "Lcom/braze/storage/GeofenceDataStoreProvider;", "dataStoreProvider", "registerGeofences", "(Landroid/content/Context;Ljava/util/List;Landroid/app/PendingIntent;Lcom/braze/storage/GeofenceDataStoreProvider;)V", "deleteRegisteredGeofenceCache", "(Lcom/braze/storage/GeofenceDataStoreProvider;)V", "android-sdk-location_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrazeInternalGeofenceApi implements IBrazeGeofenceApi {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.location.IBrazeGeofenceApi
    public void deleteRegisteredGeofenceCache(GeofenceDataStoreProvider dataStoreProvider) throws NoWhenBranchMatchedException {
        t.f(dataStoreProvider, "dataStoreProvider");
        GooglePlayLocationUtils.deleteRegisteredGeofenceCache(dataStoreProvider);
    }

    @Override // com.braze.location.IBrazeGeofenceApi
    public PendingIntent getGeofenceTransitionPendingIntent(Context context) {
        t.f(context, "context");
        Intent intent = new Intent("com.braze.action.receiver.BRAZE_GEOFENCE_UPDATE").setClass(context, BrazeActionReceiver.class);
        t.e(intent, "setClass(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 134217728 | IntentUtils.getMutablePendingIntentFlags());
        t.e(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.location.IBrazeGeofenceApi
    public void registerGeofences(Context context, List<BrazeGeofence> geofenceList, PendingIntent geofenceRequestIntent, GeofenceDataStoreProvider dataStoreProvider) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        t.f(geofenceList, "geofenceList");
        t.f(geofenceRequestIntent, "geofenceRequestIntent");
        t.f(dataStoreProvider, "dataStoreProvider");
        GooglePlayLocationUtils.registerGeofencesWithGooglePlayIfNecessary$default(context, geofenceList, geofenceRequestIntent, dataStoreProvider, null, null, 48, null);
    }

    @Override // com.braze.location.IBrazeGeofenceApi
    public void teardownGeofences(Context applicationContext, PendingIntent intent) {
        t.f(applicationContext, "applicationContext");
        t.f(intent, "intent");
        LocationServices.b(applicationContext).g(intent);
    }
}
