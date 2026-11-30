package com.disney.wdpro.locationservices.location_regions.geofence;

import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DisneyLocationRegionsGeofenceBootCompletedReceiver_MembersInjector implements b<DisneyLocationRegionsGeofenceBootCompletedReceiver> {
    private final j<DisneyLocationGeofenceRepository> geofenceRepositoryProvider;

    private DisneyLocationRegionsGeofenceBootCompletedReceiver_MembersInjector(j<DisneyLocationGeofenceRepository> jVar) {
        this.geofenceRepositoryProvider = jVar;
    }

    public static b<DisneyLocationRegionsGeofenceBootCompletedReceiver> create(j<DisneyLocationGeofenceRepository> jVar) {
        return new DisneyLocationRegionsGeofenceBootCompletedReceiver_MembersInjector(jVar);
    }

    public static void injectGeofenceRepository(DisneyLocationRegionsGeofenceBootCompletedReceiver disneyLocationRegionsGeofenceBootCompletedReceiver, DisneyLocationGeofenceRepository disneyLocationGeofenceRepository) {
        disneyLocationRegionsGeofenceBootCompletedReceiver.geofenceRepository = disneyLocationGeofenceRepository;
    }

    public void injectMembers(DisneyLocationRegionsGeofenceBootCompletedReceiver disneyLocationRegionsGeofenceBootCompletedReceiver) {
        injectGeofenceRepository(disneyLocationRegionsGeofenceBootCompletedReceiver, (DisneyLocationGeofenceRepository) this.geofenceRepositoryProvider.get());
    }
}
