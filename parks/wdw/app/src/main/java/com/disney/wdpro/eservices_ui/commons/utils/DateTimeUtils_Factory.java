package com.disney.wdpro.eservices_ui.commons.utils;

import android.content.Context;
import com.disney.wdpro.commons.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class DateTimeUtils_Factory implements e<DateTimeUtils> {
    private final j<Context> contextProvider;
    private final j<x> timeProvider;

    private DateTimeUtils_Factory(j<Context> jVar, j<x> jVar2) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static DateTimeUtils_Factory create(j<Context> jVar, j<x> jVar2) {
        return new DateTimeUtils_Factory(jVar, jVar2);
    }

    public static DateTimeUtils newInstance(Context context, x xVar) {
        return new DateTimeUtils(context, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeUtils m305get() {
        return newInstance((Context) this.contextProvider.get(), (x) this.timeProvider.get());
    }
}
