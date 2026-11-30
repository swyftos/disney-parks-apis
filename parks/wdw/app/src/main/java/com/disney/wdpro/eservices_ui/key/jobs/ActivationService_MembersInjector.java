package com.disney.wdpro.eservices_ui.key.jobs;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.utils.KeyAnalyticsUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.gson.Gson;
import im0.b;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ActivationService_MembersInjector implements b<ActivationService> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Gson> gsonProvider;
    private final j<KeyAnalyticsUtils> keyAnalyticsUtilsProvider;
    private final j<MobileKeys> mobileKeysProvider;
    private final j<PreferencesUtils> preferencesUtilsProvider;
    private final j<ResortKeyManager> resortKeyManagerProvider;

    private ActivationService_MembersInjector(j<MobileKeys> jVar, j<PreferencesUtils> jVar2, j<AuthenticationManager> jVar3, j<ResortKeyManager> jVar4, j<KeyAnalyticsUtils> jVar5, j<Gson> jVar6) {
        this.mobileKeysProvider = jVar;
        this.preferencesUtilsProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.resortKeyManagerProvider = jVar4;
        this.keyAnalyticsUtilsProvider = jVar5;
        this.gsonProvider = jVar6;
    }

    public static b<ActivationService> create(j<MobileKeys> jVar, j<PreferencesUtils> jVar2, j<AuthenticationManager> jVar3, j<ResortKeyManager> jVar4, j<KeyAnalyticsUtils> jVar5, j<Gson> jVar6) {
        return new ActivationService_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectAuthenticationManager(ActivationService activationService, AuthenticationManager authenticationManager) {
        activationService.authenticationManager = authenticationManager;
    }

    public static void injectGson(ActivationService activationService, Gson gson) {
        activationService.gson = gson;
    }

    public static void injectKeyAnalyticsUtils(ActivationService activationService, KeyAnalyticsUtils keyAnalyticsUtils) {
        activationService.keyAnalyticsUtils = keyAnalyticsUtils;
    }

    public static void injectMobileKeys(ActivationService activationService, MobileKeys mobileKeys) {
        activationService.mobileKeys = mobileKeys;
    }

    public static void injectPreferencesUtils(ActivationService activationService, PreferencesUtils preferencesUtils) {
        activationService.preferencesUtils = preferencesUtils;
    }

    public static void injectResortKeyManager(ActivationService activationService, ResortKeyManager resortKeyManager) {
        activationService.resortKeyManager = resortKeyManager;
    }

    public void injectMembers(ActivationService activationService) {
        injectMobileKeys(activationService, (MobileKeys) this.mobileKeysProvider.get());
        injectPreferencesUtils(activationService, (PreferencesUtils) this.preferencesUtilsProvider.get());
        injectAuthenticationManager(activationService, (AuthenticationManager) this.authenticationManagerProvider.get());
        injectResortKeyManager(activationService, (ResortKeyManager) this.resortKeyManagerProvider.get());
        injectKeyAnalyticsUtils(activationService, (KeyAnalyticsUtils) this.keyAnalyticsUtilsProvider.get());
        injectGson(activationService, (Gson) this.gsonProvider.get());
    }
}
