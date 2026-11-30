package com.disney.wdpro.park.fragments;

import com.disney.shdr.geo_location.GeoLocationConfiguration;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.facilityui.maps.MapConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SettingsFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AppConfiguration> appConfigurationProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<DisneySqliteOpenHelper> disneySqliteProvider;
    private final Provider<GeoLocationConfiguration> geoLocationConfigurationProvider;
    private final Provider<MapConfiguration> mapConfigurationProvider;
    private final Provider<Map<PaymentType, PaymentTypeRes>> paymentTypeResMapProvider;
    private final Provider<Settings<?>> settingsProvider;

    public SettingsFragment_MembersInjector(Provider<Settings<?>> provider, Provider<AuthenticationManager> provider2, Provider<DisneySqliteOpenHelper> provider3, Provider<AppConfiguration> provider4, Provider<MapConfiguration> provider5, Provider<GeoLocationConfiguration> provider6, Provider<Map<PaymentType, PaymentTypeRes>> provider7, Provider<ACPUtils> provider8) {
        this.settingsProvider = provider;
        this.authenticationManagerProvider = provider2;
        this.disneySqliteProvider = provider3;
        this.appConfigurationProvider = provider4;
        this.mapConfigurationProvider = provider5;
        this.geoLocationConfigurationProvider = provider6;
        this.paymentTypeResMapProvider = provider7;
        this.acpUtilsProvider = provider8;
    }

    public static MembersInjector create(Provider<Settings<?>> provider, Provider<AuthenticationManager> provider2, Provider<DisneySqliteOpenHelper> provider3, Provider<AppConfiguration> provider4, Provider<MapConfiguration> provider5, Provider<GeoLocationConfiguration> provider6, Provider<Map<PaymentType, PaymentTypeRes>> provider7, Provider<ACPUtils> provider8) {
        return new SettingsFragment_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static void injectAcpUtils(SettingsFragment settingsFragment, ACPUtils aCPUtils) {
        settingsFragment.acpUtils = aCPUtils;
    }

    public static void injectAppConfiguration(SettingsFragment settingsFragment, AppConfiguration appConfiguration) {
        settingsFragment.appConfiguration = appConfiguration;
    }

    public static void injectAuthenticationManager(SettingsFragment settingsFragment, AuthenticationManager authenticationManager) {
        settingsFragment.authenticationManager = authenticationManager;
    }

    public static void injectDisneySqlite(SettingsFragment settingsFragment, DisneySqliteOpenHelper disneySqliteOpenHelper) {
        settingsFragment.disneySqlite = disneySqliteOpenHelper;
    }

    public static void injectGeoLocationConfiguration(SettingsFragment settingsFragment, GeoLocationConfiguration geoLocationConfiguration) {
        settingsFragment.geoLocationConfiguration = geoLocationConfiguration;
    }

    public static void injectMapConfiguration(SettingsFragment settingsFragment, MapConfiguration mapConfiguration) {
        settingsFragment.mapConfiguration = mapConfiguration;
    }

    public static void injectPaymentTypeResMap(SettingsFragment settingsFragment, Map<PaymentType, PaymentTypeRes> map) {
        settingsFragment.paymentTypeResMap = map;
    }

    public static void injectSettings(SettingsFragment settingsFragment, Settings<?> settings) {
        settingsFragment.settings = settings;
    }

    public void injectMembers(SettingsFragment settingsFragment) {
        injectSettings(settingsFragment, this.settingsProvider.get());
        injectAuthenticationManager(settingsFragment, this.authenticationManagerProvider.get());
        injectDisneySqlite(settingsFragment, this.disneySqliteProvider.get());
        injectAppConfiguration(settingsFragment, this.appConfigurationProvider.get());
        injectMapConfiguration(settingsFragment, this.mapConfigurationProvider.get());
        injectGeoLocationConfiguration(settingsFragment, this.geoLocationConfigurationProvider.get());
        injectPaymentTypeResMap(settingsFragment, this.paymentTypeResMapProvider.get());
        injectAcpUtils(settingsFragment, this.acpUtilsProvider.get());
    }
}
