package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CallResortCTAProvider_Factory implements e<CallResortCTAProvider> {
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ResortAnalyticsUtils> resortAnalyticsUtilsProvider;
    private final j<ResortConfiguration> resortConfigurationProvider;

    private CallResortCTAProvider_Factory(j<Context> jVar, j<ResortAnalyticsUtils> jVar2, j<DateTimeUtils> jVar3, j<ResortConfiguration> jVar4) {
        this.contextProvider = jVar;
        this.resortAnalyticsUtilsProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
        this.resortConfigurationProvider = jVar4;
    }

    public static CallResortCTAProvider_Factory create(j<Context> jVar, j<ResortAnalyticsUtils> jVar2, j<DateTimeUtils> jVar3, j<ResortConfiguration> jVar4) {
        return new CallResortCTAProvider_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CallResortCTAProvider newInstance(Context context, ResortAnalyticsUtils resortAnalyticsUtils, DateTimeUtils dateTimeUtils, ResortConfiguration resortConfiguration) {
        return new CallResortCTAProvider(context, resortAnalyticsUtils, dateTimeUtils, resortConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CallResortCTAProvider m388get() {
        return newInstance((Context) this.contextProvider.get(), (ResortAnalyticsUtils) this.resortAnalyticsUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ResortConfiguration) this.resortConfigurationProvider.get());
    }
}
