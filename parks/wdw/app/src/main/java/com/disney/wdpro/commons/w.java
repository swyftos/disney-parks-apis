package com.disney.wdpro.commons;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes35.dex */
public final class w implements jm0.e<v> {
    private final jm0.j<v.a> actionsProvider;
    private final jm0.j<Bus> busProvider;

    private w(jm0.j<v.a> jVar, jm0.j<Bus> jVar2) {
        this.actionsProvider = jVar;
        this.busProvider = jVar2;
    }

    public static w a(jm0.j<v.a> jVar, jm0.j<Bus> jVar2) {
        return new w(jVar, jVar2);
    }

    public static v c(v.a aVar, Bus bus) {
        return new v(aVar, bus);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((v.a) this.actionsProvider.get(), (Bus) this.busProvider.get());
    }
}
