package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_country_code;

import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper;
import com.disney.wdpro.locationservices.location_regions.data.storage.UsersEnteredRegionsSavedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.CountryCodePrefs;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class GetCountryCodeUseCase_Factory implements e<GetCountryCodeUseCase> {
    private final j<CountryCodePrefs> countryCodePrefsProvider;
    private final j<DisneyLocationManager> disneyLocationManagerProvider;
    private final j<UsersEnteredRegionsSavedPrefs> enteredRegionsSavedPrefsProvider;
    private final j<GeocoderHelper> geocoderHelperProvider;

    private GetCountryCodeUseCase_Factory(j<UsersEnteredRegionsSavedPrefs> jVar, j<CountryCodePrefs> jVar2, j<GeocoderHelper> jVar3, j<DisneyLocationManager> jVar4) {
        this.enteredRegionsSavedPrefsProvider = jVar;
        this.countryCodePrefsProvider = jVar2;
        this.geocoderHelperProvider = jVar3;
        this.disneyLocationManagerProvider = jVar4;
    }

    public static GetCountryCodeUseCase_Factory create(j<UsersEnteredRegionsSavedPrefs> jVar, j<CountryCodePrefs> jVar2, j<GeocoderHelper> jVar3, j<DisneyLocationManager> jVar4) {
        return new GetCountryCodeUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static GetCountryCodeUseCase newInstance(UsersEnteredRegionsSavedPrefs usersEnteredRegionsSavedPrefs, CountryCodePrefs countryCodePrefs, GeocoderHelper geocoderHelper, DisneyLocationManager disneyLocationManager) {
        return new GetCountryCodeUseCase(usersEnteredRegionsSavedPrefs, countryCodePrefs, geocoderHelper, disneyLocationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCountryCodeUseCase m175get() {
        return newInstance((UsersEnteredRegionsSavedPrefs) this.enteredRegionsSavedPrefsProvider.get(), (CountryCodePrefs) this.countryCodePrefsProvider.get(), (GeocoderHelper) this.geocoderHelperProvider.get(), (DisneyLocationManager) this.disneyLocationManagerProvider.get());
    }
}
