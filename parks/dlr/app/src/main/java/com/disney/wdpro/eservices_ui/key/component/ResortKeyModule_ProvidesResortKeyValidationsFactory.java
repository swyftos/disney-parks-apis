package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.key.business.ResortKeyValidations;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvidesResortKeyValidationsFactory implements e<ResortKeyValidations> {
    private final j<CommonsManager> commonsManagerProvider;
    private final ResortKeyModule module;
    private final j<ResortConfiguration> resortConfigurationProvider;
    private final j<ResortKeyManager> resortKeyManagerProvider;

    private ResortKeyModule_ProvidesResortKeyValidationsFactory(ResortKeyModule resortKeyModule, j<ResortConfiguration> jVar, j<CommonsManager> jVar2, j<ResortKeyManager> jVar3) {
        this.module = resortKeyModule;
        this.resortConfigurationProvider = jVar;
        this.commonsManagerProvider = jVar2;
        this.resortKeyManagerProvider = jVar3;
    }

    public static ResortKeyModule_ProvidesResortKeyValidationsFactory create(ResortKeyModule resortKeyModule, j<ResortConfiguration> jVar, j<CommonsManager> jVar2, j<ResortKeyManager> jVar3) {
        return new ResortKeyModule_ProvidesResortKeyValidationsFactory(resortKeyModule, jVar, jVar2, jVar3);
    }

    public static ResortKeyValidations providesResortKeyValidations(ResortKeyModule resortKeyModule, ResortConfiguration resortConfiguration, CommonsManager commonsManager, ResortKeyManager resortKeyManager) {
        return (ResortKeyValidations) i.e(resortKeyModule.providesResortKeyValidations(resortConfiguration, commonsManager, resortKeyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortKeyValidations m65get() {
        return providesResortKeyValidations(this.module, (ResortConfiguration) this.resortConfigurationProvider.get(), (CommonsManager) this.commonsManagerProvider.get(), (ResortKeyManager) this.resortKeyManagerProvider.get());
    }
}
