package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class FolioChargesCTAProvider_Factory implements e<FolioChargesCTAProvider> {
    private final j<AccessManager> accessManagerProvider;
    private final j<ResortAnalyticsUtils> resortAnalyticsUtilsProvider;

    private FolioChargesCTAProvider_Factory(j<ResortAnalyticsUtils> jVar, j<AccessManager> jVar2) {
        this.resortAnalyticsUtilsProvider = jVar;
        this.accessManagerProvider = jVar2;
    }

    public static FolioChargesCTAProvider_Factory create(j<ResortAnalyticsUtils> jVar, j<AccessManager> jVar2) {
        return new FolioChargesCTAProvider_Factory(jVar, jVar2);
    }

    public static FolioChargesCTAProvider newInstance(ResortAnalyticsUtils resortAnalyticsUtils, AccessManager accessManager) {
        return new FolioChargesCTAProvider(resortAnalyticsUtils, accessManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioChargesCTAProvider m392get() {
        return newInstance((ResortAnalyticsUtils) this.resortAnalyticsUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get());
    }
}
