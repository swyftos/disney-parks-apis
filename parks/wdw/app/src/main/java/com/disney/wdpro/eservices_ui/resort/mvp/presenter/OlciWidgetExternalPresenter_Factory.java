package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class OlciWidgetExternalPresenter_Factory implements e<OlciWidgetExternalPresenter> {
    private final j<AccessManager> accessManagerProvider;
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ResortAnalyticsUtils> resortAnalyticsUtilsProvider;
    private final j<ResortCardInfoManager> resortCardInfoManagerProvider;

    private OlciWidgetExternalPresenter_Factory(j<AccessManager> jVar, j<DateTimeUtils> jVar2, j<Context> jVar3, j<ResortAnalyticsUtils> jVar4, j<ResortCardInfoManager> jVar5) {
        this.accessManagerProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.contextProvider = jVar3;
        this.resortAnalyticsUtilsProvider = jVar4;
        this.resortCardInfoManagerProvider = jVar5;
    }

    public static OlciWidgetExternalPresenter_Factory create(j<AccessManager> jVar, j<DateTimeUtils> jVar2, j<Context> jVar3, j<ResortAnalyticsUtils> jVar4, j<ResortCardInfoManager> jVar5) {
        return new OlciWidgetExternalPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OlciWidgetExternalPresenter newInstance(AccessManager accessManager, DateTimeUtils dateTimeUtils, Context context, ResortAnalyticsUtils resortAnalyticsUtils, ResortCardInfoManager resortCardInfoManager) {
        return new OlciWidgetExternalPresenter(accessManager, dateTimeUtils, context, resortAnalyticsUtils, resortCardInfoManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciWidgetExternalPresenter m338get() {
        return newInstance((AccessManager) this.accessManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (Context) this.contextProvider.get(), (ResortAnalyticsUtils) this.resortAnalyticsUtilsProvider.get(), (ResortCardInfoManager) this.resortCardInfoManagerProvider.get());
    }
}
