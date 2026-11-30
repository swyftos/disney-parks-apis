package com.disney.wdpro.geofence.location;

import android.app.PendingIntent;
import android.content.Context;
import com.disney.wdpro.geofence.util.analytics.GeofenceCrashHelper;
import com.google.android.gms.location.GeofencingClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class LocationServiceWrapperImpl_Factory implements e<LocationServiceWrapperImpl> {
    private final j<Context> contextProvider;
    private final j<GeofenceCrashHelper> geofenceCrashHelperProvider;
    private final j<GeofencingClient> geofencingClientProvider;
    private final j<PendingIntent> pendingIntentProvider;

    private LocationServiceWrapperImpl_Factory(j<Context> jVar, j<GeofencingClient> jVar2, j<PendingIntent> jVar3, j<GeofenceCrashHelper> jVar4) {
        this.contextProvider = jVar;
        this.geofencingClientProvider = jVar2;
        this.pendingIntentProvider = jVar3;
        this.geofenceCrashHelperProvider = jVar4;
    }

    public static LocationServiceWrapperImpl_Factory create(j<Context> jVar, j<GeofencingClient> jVar2, j<PendingIntent> jVar3, j<GeofenceCrashHelper> jVar4) {
        return new LocationServiceWrapperImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static LocationServiceWrapperImpl newInstance(Context context, GeofencingClient geofencingClient, PendingIntent pendingIntent, GeofenceCrashHelper geofenceCrashHelper) {
        return new LocationServiceWrapperImpl(context, geofencingClient, pendingIntent, geofenceCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationServiceWrapperImpl m36get() {
        return newInstance((Context) this.contextProvider.get(), (GeofencingClient) this.geofencingClientProvider.get(), (PendingIntent) this.pendingIntentProvider.get(), (GeofenceCrashHelper) this.geofenceCrashHelperProvider.get());
    }
}
