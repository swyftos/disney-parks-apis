package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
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
    public ResortCacheUtils m264get() {
        return newInstance((DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
