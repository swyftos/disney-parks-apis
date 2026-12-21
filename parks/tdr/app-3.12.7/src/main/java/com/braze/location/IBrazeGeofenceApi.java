package com.braze.location;

import android.app.PendingIntent;
import android.content.Context;
import com.braze.models.BrazeGeofence;
import com.braze.storage.GeofenceDataStoreProvider;
import java.util.List;
import p144kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/braze/location/IBrazeGeofenceApi;", "", "Landroid/content/Context;", "context", "Landroid/app/PendingIntent;", "getGeofenceTransitionPendingIntent", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "applicationContext", "intent", "Lza/G;", "teardownGeofences", "(Landroid/content/Context;Landroid/app/PendingIntent;)V", "", "Lcom/braze/models/BrazeGeofence;", "geofenceList", "geofenceRequestIntent", "Lcom/braze/storage/GeofenceDataStoreProvider;", "dataStoreProvider", "registerGeofences", "(Landroid/content/Context;Ljava/util/List;Landroid/app/PendingIntent;Lcom/braze/storage/GeofenceDataStoreProvider;)V", "deleteRegisteredGeofenceCache", "(Lcom/braze/storage/GeofenceDataStoreProvider;)V", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBrazeGeofenceApi {
    void deleteRegisteredGeofenceCache(GeofenceDataStoreProvider dataStoreProvider);

    PendingIntent getGeofenceTransitionPendingIntent(Context context);

    void registerGeofences(Context context, List<BrazeGeofence> geofenceList, PendingIntent geofenceRequestIntent, GeofenceDataStoreProvider dataStoreProvider);

    void teardownGeofences(Context applicationContext, PendingIntent intent);
}
