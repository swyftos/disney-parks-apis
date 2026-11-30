package com.disney.wdpro.facilityui.business;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements jm0.e<v> {
    private final jm0.j<List<x>> strategiesProvider;

    private w(jm0.j<List<x>> jVar) {
        this.strategiesProvider = jVar;
    }

    public static w a(jm0.j<List<x>> jVar) {
        return new w(jVar);
    }

    public static v c(List<x> list) {
        return new v(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((List) this.strategiesProvider.get());
    }
}
