package com.disney.wdpro.locationservices.location_regions.geofence;

import bl0.b;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
