package com.disney.wdpro.eservices_ui.folio.detail.adapter;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAccessibilityUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioAdapterPresenter_Factory implements e<FolioAdapterPresenter> {
    private final j<FolioAccessibilityUtils> accessibilityUtilsProvider;
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private FolioAdapterPresenter_Factory(j<Context> jVar, j<DateTimeUtils> jVar2, j<FolioAccessibilityUtils> jVar3) {
        this.contextProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.accessibilityUtilsProvider = jVar3;
    }

    public static FolioAdapterPresenter_Factory create(j<Context> jVar, j<DateTimeUtils> jVar2, j<FolioAccessibilityUtils> jVar3) {
        return new FolioAdapterPresenter_Factory(jVar, jVar2, jVar3);
    }

    public static FolioAdapterPresenter newInstance(Context context, DateTimeUtils dateTimeUtils, FolioAccessibilityUtils folioAccessibilityUtils) {
        return new FolioAdapterPresenter(context, dateTimeUtils, folioAccessibilityUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioAdapterPresenter m41get() {
        return newInstance((Context) this.contextProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (FolioAccessibilityUtils) this.accessibilityUtilsProvider.get());
    }
}
