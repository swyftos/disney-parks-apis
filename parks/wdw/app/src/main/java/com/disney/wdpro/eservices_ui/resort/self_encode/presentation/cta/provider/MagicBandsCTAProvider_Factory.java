package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.cta.provider;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class MagicBandsCTAProvider_Factory implements e<MagicBandsCTAProvider> {
    private final j<AccessManager> accessManagerProvider;
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ResortAnalyticsUtils> resortAnalyticsUtilsProvider;
    private final j<SelfEncodeAnalyticsUtils> selfEncodeAnalyticsUtilsProvider;
    private final j<SelfEncodeNewRelicUtils> selfEncodeNewRelicUtilsProvider;

    private MagicBandsCTAProvider_Factory(j<ResortAnalyticsUtils> jVar, j<SelfEncodeAnalyticsUtils> jVar2, j<SelfEncodeNewRelicUtils> jVar3, j<AccessManager> jVar4, j<Context> jVar5, j<DateTimeUtils> jVar6) {
        this.resortAnalyticsUtilsProvider = jVar;
        this.selfEncodeAnalyticsUtilsProvider = jVar2;
        this.selfEncodeNewRelicUtilsProvider = jVar3;
        this.accessManagerProvider = jVar4;
        this.contextProvider = jVar5;
        this.dateTimeUtilsProvider = jVar6;
    }

    public static MagicBandsCTAProvider_Factory create(j<ResortAnalyticsUtils> jVar, j<SelfEncodeAnalyticsUtils> jVar2, j<SelfEncodeNewRelicUtils> jVar3, j<AccessManager> jVar4, j<Context> jVar5, j<DateTimeUtils> jVar6) {
        return new MagicBandsCTAProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MagicBandsCTAProvider newInstance(ResortAnalyticsUtils resortAnalyticsUtils, SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, SelfEncodeNewRelicUtils selfEncodeNewRelicUtils, AccessManager accessManager, Context context, DateTimeUtils dateTimeUtils) {
        return new MagicBandsCTAProvider(resortAnalyticsUtils, selfEncodeAnalyticsUtils, selfEncodeNewRelicUtils, accessManager, context, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandsCTAProvider m360get() {
        return newInstance((ResortAnalyticsUtils) this.resortAnalyticsUtilsProvider.get(), (SelfEncodeAnalyticsUtils) this.selfEncodeAnalyticsUtilsProvider.get(), (SelfEncodeNewRelicUtils) this.selfEncodeNewRelicUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get(), (Context) this.contextProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
