package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class OlciWidgetPresenter_Factory implements e<OlciWidgetPresenter> {
    private final j<AccessManager> accessManagerProvider;
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ResortAnalyticsUtils> resortAnalyticsUtilsProvider;
    private final j<ResortCardInfoManager> resortCardInfoManagerProvider;

    private OlciWidgetPresenter_Factory(j<DateTimeUtils> jVar, j<Context> jVar2, j<AccessManager> jVar3, j<ResortAnalyticsUtils> jVar4, j<ResortCardInfoManager> jVar5) {
        this.dateTimeUtilsProvider = jVar;
        this.contextProvider = jVar2;
        this.accessManagerProvider = jVar3;
        this.resortAnalyticsUtilsProvider = jVar4;
        this.resortCardInfoManagerProvider = jVar5;
    }

    public static OlciWidgetPresenter_Factory create(j<DateTimeUtils> jVar, j<Context> jVar2, j<AccessManager> jVar3, j<ResortAnalyticsUtils> jVar4, j<ResortCardInfoManager> jVar5) {
        return new OlciWidgetPresenter_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OlciWidgetPresenter newInstance(DateTimeUtils dateTimeUtils, Context context, AccessManager accessManager, ResortAnalyticsUtils resortAnalyticsUtils, ResortCardInfoManager resortCardInfoManager) {
        return new OlciWidgetPresenter(dateTimeUtils, context, accessManager, resortAnalyticsUtils, resortCardInfoManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciWidgetPresenter m339get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (Context) this.contextProvider.get(), (AccessManager) this.accessManagerProvider.get(), (ResortAnalyticsUtils) this.resortAnalyticsUtilsProvider.get(), (ResortCardInfoManager) this.resortCardInfoManagerProvider.get());
    }
}
