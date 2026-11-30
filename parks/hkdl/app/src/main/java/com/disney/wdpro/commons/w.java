package com.disney.wdpro.commons;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class w implements dl0.e<v> {
    private final dl0.j<v.a> actionsProvider;
    private final dl0.j<Bus> busProvider;

    private w(dl0.j<v.a> jVar, dl0.j<Bus> jVar2) {
        this.actionsProvider = jVar;
        this.busProvider = jVar2;
    }

    public static w a(dl0.j<v.a> jVar, dl0.j<Bus> jVar2) {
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
