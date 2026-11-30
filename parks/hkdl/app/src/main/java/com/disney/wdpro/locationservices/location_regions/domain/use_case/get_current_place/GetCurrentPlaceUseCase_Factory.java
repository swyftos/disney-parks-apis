package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_current_place;

import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.CurrentPlacePrefs;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class GetCurrentPlaceUseCase_Factory implements e<GetCurrentPlaceUseCase> {
    private final j<CurrentPlacePrefs> currentPlacePrefsProvider;
    private final j<DisneyLocationManager> disneyLocationManagerProvider;
    private final j<GeocoderHelper> geocoderHelperProvider;

    private GetCurrentPlaceUseCase_Factory(j<CurrentPlacePrefs> jVar, j<GeocoderHelper> jVar2, j<DisneyLocationManager> jVar3) {
        this.currentPlacePrefsProvider = jVar;
        this.geocoderHelperProvider = jVar2;
        this.disneyLocationManagerProvider = jVar3;
    }

    public static GetCurrentPlaceUseCase_Factory create(j<CurrentPlacePrefs> jVar, j<GeocoderHelper> jVar2, j<DisneyLocationManager> jVar3) {
        return new GetCurrentPlaceUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static GetCurrentPlaceUseCase newInstance(CurrentPlacePrefs currentPlacePrefs, GeocoderHelper geocoderHelper, DisneyLocationManager disneyLocationManager) {
        return new GetCurrentPlaceUseCase(currentPlacePrefs, geocoderHelper, disneyLocationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCurrentPlaceUseCase m438get() {
        return newInstance((CurrentPlacePrefs) this.currentPlacePrefsProvider.get(), (GeocoderHelper) this.geocoderHelperProvider.get(), (DisneyLocationManager) this.disneyLocationManagerProvider.get());
    }
}
