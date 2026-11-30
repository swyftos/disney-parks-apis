package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$orion_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<OrionCMSDocument>> {
    private final j<Set<MagicAccessDynamicDataChangeListener<OrionCMSDocument>>> listenersProvider;
    private final OrionDynamicDataConfigurationModule module;

    private OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$orion_cms_releaseFactory(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSDocument>>> jVar) {
        this.module = orionDynamicDataConfigurationModule;
        this.listenersProvider = jVar;
    }

    public static OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$orion_cms_releaseFactory create(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<OrionCMSDocument>>> jVar) {
        return new OrionDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$orion_cms_releaseFactory(orionDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<OrionCMSDocument> provideConfigDynamicDataChangeNotifier$orion_cms_release(OrionDynamicDataConfigurationModule orionDynamicDataConfigurationModule, Set<MagicAccessDynamicDataChangeListener<OrionCMSDocument>> set) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(orionDynamicDataConfigurationModule.provideConfigDynamicDataChangeNotifier$orion_cms_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<OrionCMSDocument> m43get() {
        return provideConfigDynamicDataChangeNotifier$orion_cms_release(this.module, (Set) this.listenersProvider.get());
    }
}
