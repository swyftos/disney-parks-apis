package com.disney.wdpro.ma.das.ui.detail.factory;

import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasFacetRowsFactory_Factory implements e<DasFacetRowsFactory> {
    private final j<DasDisplayDateTimeFormatter> dateTimeFormatterProvider;

    private DasFacetRowsFactory_Factory(j<DasDisplayDateTimeFormatter> jVar) {
        this.dateTimeFormatterProvider = jVar;
    }

    public static DasFacetRowsFactory_Factory create(j<DasDisplayDateTimeFormatter> jVar) {
        return new DasFacetRowsFactory_Factory(jVar);
    }

    public static DasFacetRowsFactory newInstance(DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        return new DasFacetRowsFactory(dasDisplayDateTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasFacetRowsFactory m192get() {
        return newInstance((DasDisplayDateTimeFormatter) this.dateTimeFormatterProvider.get());
    }
}
