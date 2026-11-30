package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCacheUtils_Factory implements e<ResortCacheUtils> {
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private ResortCacheUtils_Factory(j<DateTimeUtils> jVar) {
        this.dateTimeUtilsProvider = jVar;
    }

    public static ResortCacheUtils_Factory create(j<DateTimeUtils> jVar) {
        return new ResortCacheUtils_Factory(jVar);
    }

    public static ResortCacheUtils newInstance(DateTimeUtils dateTimeUtils) {
        return new ResortCacheUtils(dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCacheUtils m362get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
