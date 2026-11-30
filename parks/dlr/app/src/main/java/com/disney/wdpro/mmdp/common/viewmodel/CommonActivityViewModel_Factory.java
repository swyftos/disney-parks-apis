package com.disney.wdpro.mmdp.common.viewmodel;

import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class CommonActivityViewModel_Factory implements e<CommonActivityViewModel> {
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicCMSDataProvider;
    private final j<MmdpDynamicData<MmdpConfigDocument>> dynamicConfigDataProvider;

    private CommonActivityViewModel_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<MmdpDynamicData<MmdpConfigDocument>> jVar2) {
        this.dynamicCMSDataProvider = jVar;
        this.dynamicConfigDataProvider = jVar2;
    }

    public static CommonActivityViewModel_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<MmdpDynamicData<MmdpConfigDocument>> jVar2) {
        return new CommonActivityViewModel_Factory(jVar, jVar2);
    }

    public static CommonActivityViewModel newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, MmdpDynamicData<MmdpConfigDocument> mmdpDynamicData2) {
        return new CommonActivityViewModel(mmdpDynamicData, mmdpDynamicData2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonActivityViewModel m64get() {
        return newInstance((MmdpDynamicData) this.dynamicCMSDataProvider.get(), (MmdpDynamicData) this.dynamicConfigDataProvider.get());
    }
}
