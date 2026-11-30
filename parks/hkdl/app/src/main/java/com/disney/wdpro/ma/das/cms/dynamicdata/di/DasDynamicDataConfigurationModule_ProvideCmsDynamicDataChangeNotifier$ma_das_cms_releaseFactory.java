package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import dl0.e;
import dl0.i;
import dl0.j;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataConfigurationModule_ProvideCmsDynamicDataChangeNotifier$ma_das_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<DasCMSDocument>> {
    private final j<Set<MagicAccessDynamicDataChangeListener<DasCMSDocument>>> listenersProvider;
    private final DasDynamicDataConfigurationModule module;

    private DasDynamicDataConfigurationModule_ProvideCmsDynamicDataChangeNotifier$ma_das_cms_releaseFactory(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<DasCMSDocument>>> jVar) {
        this.module = dasDynamicDataConfigurationModule;
        this.listenersProvider = jVar;
    }

    public static DasDynamicDataConfigurationModule_ProvideCmsDynamicDataChangeNotifier$ma_das_cms_releaseFactory create(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<DasCMSDocument>>> jVar) {
        return new DasDynamicDataConfigurationModule_ProvideCmsDynamicDataChangeNotifier$ma_das_cms_releaseFactory(dasDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<DasCMSDocument> provideCmsDynamicDataChangeNotifier$ma_das_cms_release(DasDynamicDataConfigurationModule dasDynamicDataConfigurationModule, Set<MagicAccessDynamicDataChangeListener<DasCMSDocument>> set) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(dasDynamicDataConfigurationModule.provideCmsDynamicDataChangeNotifier$ma_das_cms_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<DasCMSDocument> m18get() {
        return provideCmsDynamicDataChangeNotifier$ma_das_cms_release(this.module, (Set) this.listenersProvider.get());
    }
}
