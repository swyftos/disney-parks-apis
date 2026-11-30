package com.disney.wdpro.virtualqueue.core.di.configuration;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.virtualqueue.couchbase.dto.configuration.VQRawCmsConfiguration;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VQConfigurationDynamicDataModule_ProvideConfigDynamicDataFactory implements e<MagicAccessDynamicData<VQRawCmsConfiguration>> {
    private final j<MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration>> changeNotifierProvider;
    private final j<o> crashHelperProvider;
    private final j<w> databaseProvider;
    private final j<a> disneyLocaleProvider;
    private final j<Gson> gsonProvider;
    private final VQConfigurationDynamicDataModule module;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private VQConfigurationDynamicDataModule_ProvideConfigDynamicDataFactory(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule, j<w> jVar, j<MAParkAppConfiguration> jVar2, j<o> jVar3, j<Gson> jVar4, j<a> jVar5, j<MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration>> jVar6) {
        this.module = vQConfigurationDynamicDataModule;
        this.databaseProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.gsonProvider = jVar4;
        this.disneyLocaleProvider = jVar5;
        this.changeNotifierProvider = jVar6;
    }

    public static VQConfigurationDynamicDataModule_ProvideConfigDynamicDataFactory create(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule, j<w> jVar, j<MAParkAppConfiguration> jVar2, j<o> jVar3, j<Gson> jVar4, j<a> jVar5, j<MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration>> jVar6) {
        return new VQConfigurationDynamicDataModule_ProvideConfigDynamicDataFactory(vQConfigurationDynamicDataModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MagicAccessDynamicData<VQRawCmsConfiguration> provideConfigDynamicData(VQConfigurationDynamicDataModule vQConfigurationDynamicDataModule, w wVar, MAParkAppConfiguration mAParkAppConfiguration, o oVar, Gson gson, a aVar, MagicAccessDynamicDataChangeNotifier<VQRawCmsConfiguration> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessDynamicData) i.e(vQConfigurationDynamicDataModule.provideConfigDynamicData(wVar, mAParkAppConfiguration, oVar, gson, aVar, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicData<VQRawCmsConfiguration> m116get() {
        return provideConfigDynamicData(this.module, (w) this.databaseProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (o) this.crashHelperProvider.get(), (Gson) this.gsonProvider.get(), (a) this.disneyLocaleProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.changeNotifierProvider.get());
    }
}
