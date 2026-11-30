package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalKeyCTAProvider_Factory implements e<DigitalKeyCTAProvider> {
    private final j<AccessManager> accessManagerProvider;
    private final j<CommonNewRelicUtils> commonNewRelicUtilsProvider;
    private final j<Context> contextProvider;
    private final j<ResortAnalyticsUtils> resortAnalyticsUtilsProvider;

    private DigitalKeyCTAProvider_Factory(j<Context> jVar, j<AccessManager> jVar2, j<ResortAnalyticsUtils> jVar3, j<CommonNewRelicUtils> jVar4) {
        this.contextProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.resortAnalyticsUtilsProvider = jVar3;
        this.commonNewRelicUtilsProvider = jVar4;
    }

    public static DigitalKeyCTAProvider_Factory create(j<Context> jVar, j<AccessManager> jVar2, j<ResortAnalyticsUtils> jVar3, j<CommonNewRelicUtils> jVar4) {
        return new DigitalKeyCTAProvider_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DigitalKeyCTAProvider newInstance(Context context, AccessManager accessManager, ResortAnalyticsUtils resortAnalyticsUtils, CommonNewRelicUtils commonNewRelicUtils) {
        return new DigitalKeyCTAProvider(context, accessManager, resortAnalyticsUtils, commonNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DigitalKeyCTAProvider m389get() {
        return newInstance((Context) this.contextProvider.get(), (AccessManager) this.accessManagerProvider.get(), (ResortAnalyticsUtils) this.resortAnalyticsUtilsProvider.get(), (CommonNewRelicUtils) this.commonNewRelicUtilsProvider.get());
    }
}
