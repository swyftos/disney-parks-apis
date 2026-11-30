package com.disney.wdpro.commons;

import com.squareup.otto.Bus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class w implements tk0.e<v> {
    private final tk0.j<v.a> actionsProvider;
    private final tk0.j<Bus> busProvider;

    private w(tk0.j<v.a> jVar, tk0.j<Bus> jVar2) {
        this.actionsProvider = jVar;
        this.busProvider = jVar2;
    }

    public static w a(tk0.j<v.a> jVar, tk0.j<Bus> jVar2) {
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
