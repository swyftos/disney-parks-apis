package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.commons.x;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class DateTimeUtils_Factory implements e<DateTimeUtils> {
    private final j<x> timeProvider;

    private DateTimeUtils_Factory(j<x> jVar) {
        this.timeProvider = jVar;
    }

    public static DateTimeUtils_Factory create(j<x> jVar) {
        return new DateTimeUtils_Factory(jVar);
    }

    public static DateTimeUtils newInstance(x xVar) {
        return new DateTimeUtils(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeUtils m156get() {
        return newInstance((x) this.timeProvider.get());
    }
}
