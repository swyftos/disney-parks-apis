package com.disney.wdpro.ma.das.services.format;

import android.content.Context;
import com.disney.wdpro.commons.x;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDisplayDateTimeFormatter_Factory implements e<DasDisplayDateTimeFormatter> {
    private final j<Context> contextProvider;
    private final j<so.a> disneyLocaleProvider;
    private final j<x> timeProvider;

    private DasDisplayDateTimeFormatter_Factory(j<x> jVar, j<so.a> jVar2, j<Context> jVar3) {
        this.timeProvider = jVar;
        this.disneyLocaleProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static DasDisplayDateTimeFormatter_Factory create(j<x> jVar, j<so.a> jVar2, j<Context> jVar3) {
        return new DasDisplayDateTimeFormatter_Factory(jVar, jVar2, jVar3);
    }

    public static DasDisplayDateTimeFormatter newInstance(x xVar, so.a aVar, Context context) {
        return new DasDisplayDateTimeFormatter(xVar, aVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDisplayDateTimeFormatter m62get() {
        return newInstance((x) this.timeProvider.get(), (so.a) this.disneyLocaleProvider.get(), (Context) this.contextProvider.get());
    }
}
