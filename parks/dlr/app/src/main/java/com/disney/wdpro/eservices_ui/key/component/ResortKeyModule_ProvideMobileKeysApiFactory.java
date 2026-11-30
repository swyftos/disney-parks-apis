package com.disney.wdpro.eservices_ui.key.component;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideMobileKeysApiFactory implements e<MobileKeysApi> {
    private final j<ApiConfiguration> apiConfigurationProvider;
    private final j<Context> contextProvider;
    private final ResortKeyModule module;
    private final j<ScanConfiguration> scanConfigurationProvider;

    private ResortKeyModule_ProvideMobileKeysApiFactory(ResortKeyModule resortKeyModule, j<Context> jVar, j<ApiConfiguration> jVar2, j<ScanConfiguration> jVar3) {
        this.module = resortKeyModule;
        this.contextProvider = jVar;
        this.apiConfigurationProvider = jVar2;
        this.scanConfigurationProvider = jVar3;
    }

    public static ResortKeyModule_ProvideMobileKeysApiFactory create(ResortKeyModule resortKeyModule, j<Context> jVar, j<ApiConfiguration> jVar2, j<ScanConfiguration> jVar3) {
        return new ResortKeyModule_ProvideMobileKeysApiFactory(resortKeyModule, jVar, jVar2, jVar3);
    }

    public static MobileKeysApi provideMobileKeysApi(ResortKeyModule resortKeyModule, Context context, ApiConfiguration apiConfiguration, ScanConfiguration scanConfiguration) {
        return (MobileKeysApi) i.e(resortKeyModule.provideMobileKeysApi(context, apiConfiguration, scanConfiguration));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileKeysApi m57get() {
        return provideMobileKeysApi(this.module, (Context) this.contextProvider.get(), (ApiConfiguration) this.apiConfigurationProvider.get(), (ScanConfiguration) this.scanConfigurationProvider.get());
    }
}
