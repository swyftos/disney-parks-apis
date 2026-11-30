package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RealTimeHelper_Factory implements e<RealTimeHelper> {
    private final j<AccessManager> accessManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private RealTimeHelper_Factory(j<DateTimeUtils> jVar, j<AccessManager> jVar2) {
        this.dateTimeUtilsProvider = jVar;
        this.accessManagerProvider = jVar2;
    }

    public static RealTimeHelper_Factory create(j<DateTimeUtils> jVar, j<AccessManager> jVar2) {
        return new RealTimeHelper_Factory(jVar, jVar2);
    }

    public static RealTimeHelper newInstance(DateTimeUtils dateTimeUtils, AccessManager accessManager) {
        return new RealTimeHelper(dateTimeUtils, accessManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RealTimeHelper m361get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get());
    }
}
