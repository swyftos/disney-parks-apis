package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class RoomNumberAdapterPresenter_Factory implements e<RoomNumberAdapterPresenter> {
    private final j<AccessManager> accessManagerProvider;
    private final j<oo.c> buildingRepositoryProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private RoomNumberAdapterPresenter_Factory(j<DateTimeUtils> jVar, j<oo.c> jVar2, j<AccessManager> jVar3) {
        this.dateTimeUtilsProvider = jVar;
        this.buildingRepositoryProvider = jVar2;
        this.accessManagerProvider = jVar3;
    }

    public static RoomNumberAdapterPresenter_Factory create(j<DateTimeUtils> jVar, j<oo.c> jVar2, j<AccessManager> jVar3) {
        return new RoomNumberAdapterPresenter_Factory(jVar, jVar2, jVar3);
    }

    public static RoomNumberAdapterPresenter newInstance(DateTimeUtils dateTimeUtils, oo.c cVar, AccessManager accessManager) {
        return new RoomNumberAdapterPresenter(dateTimeUtils, cVar, accessManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RoomNumberAdapterPresenter m345get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (oo.c) this.buildingRepositoryProvider.get(), (AccessManager) this.accessManagerProvider.get());
    }
}
