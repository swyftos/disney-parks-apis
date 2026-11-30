package com.disney.wdpro.eservices_ui.commons.domain;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCardManager_Factory implements tk0.e<ResortCardManager> {
    private final j<AccessManager> accessManagerProvider;
    private final j<CommonAnalyticsUtils> commonAnalyticsUtilsProvider;
    private final j<Context> contextProvider;
    private final j<ResortCardInfoManager> resortCardInfoManagerProvider;

    private ResortCardManager_Factory(j<Context> jVar, j<AccessManager> jVar2, j<ResortCardInfoManager> jVar3, j<CommonAnalyticsUtils> jVar4) {
        this.contextProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.resortCardInfoManagerProvider = jVar3;
        this.commonAnalyticsUtilsProvider = jVar4;
    }

    public static ResortCardManager_Factory create(j<Context> jVar, j<AccessManager> jVar2, j<ResortCardInfoManager> jVar3, j<CommonAnalyticsUtils> jVar4) {
        return new ResortCardManager_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ResortCardManager newInstance(Context context, AccessManager accessManager, ResortCardInfoManager resortCardInfoManager, CommonAnalyticsUtils commonAnalyticsUtils) {
        return new ResortCardManager(context, accessManager, resortCardInfoManager, commonAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCardManager m34get() {
        return newInstance((Context) this.contextProvider.get(), (AccessManager) this.accessManagerProvider.get(), (ResortCardInfoManager) this.resortCardInfoManagerProvider.get(), (CommonAnalyticsUtils) this.commonAnalyticsUtilsProvider.get());
    }
}
