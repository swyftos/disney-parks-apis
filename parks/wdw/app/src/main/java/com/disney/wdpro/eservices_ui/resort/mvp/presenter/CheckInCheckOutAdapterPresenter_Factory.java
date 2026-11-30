package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class CheckInCheckOutAdapterPresenter_Factory implements e<CheckInCheckOutAdapterPresenter> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private CheckInCheckOutAdapterPresenter_Factory(j<DateTimeUtils> jVar) {
        this.dateTimeUtilsProvider = jVar;
    }

    public static CheckInCheckOutAdapterPresenter_Factory create(j<DateTimeUtils> jVar) {
        return new CheckInCheckOutAdapterPresenter_Factory(jVar);
    }

    public static CheckInCheckOutAdapterPresenter newInstance(DateTimeUtils dateTimeUtils) {
        return new CheckInCheckOutAdapterPresenter(dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInCheckOutAdapterPresenter m336get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
