package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import dl0.e;
import dl0.i;
import dl0.j;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_detail_cms_releaseFactory implements e<MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument>> {
    private final j<Set<MagicAccessDynamicDataChangeListener<MADetailCMSDocument>>> listenersProvider;
    private final MADetailDynamicDataConfigurationModule module;

    private MADetailDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_detail_cms_releaseFactory(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<MADetailCMSDocument>>> jVar) {
        this.module = mADetailDynamicDataConfigurationModule;
        this.listenersProvider = jVar;
    }

    public static MADetailDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_detail_cms_releaseFactory create(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, j<Set<MagicAccessDynamicDataChangeListener<MADetailCMSDocument>>> jVar) {
        return new MADetailDynamicDataConfigurationModule_ProvideConfigDynamicDataChangeNotifier$ma_detail_cms_releaseFactory(mADetailDynamicDataConfigurationModule, jVar);
    }

    public static MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument> provideConfigDynamicDataChangeNotifier$ma_detail_cms_release(MADetailDynamicDataConfigurationModule mADetailDynamicDataConfigurationModule, Set<MagicAccessDynamicDataChangeListener<MADetailCMSDocument>> set) {
        return (MagicAccessDynamicDataChangeNotifier) i.e(mADetailDynamicDataConfigurationModule.provideConfigDynamicDataChangeNotifier$ma_detail_cms_release(set));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument> m3get() {
        return provideConfigDynamicDataChangeNotifier$ma_detail_cms_release(this.module, (Set) this.listenersProvider.get());
    }
}
