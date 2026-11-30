package com.disney.wdpro.commons.monitor;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements dl0.e<FakeLocationManager> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l.a> listenerProvider;

    private g(dl0.j<Context> jVar, dl0.j<l.a> jVar2) {
        this.contextProvider = jVar;
        this.listenerProvider = jVar2;
    }

    public static g a(dl0.j<Context> jVar, dl0.j<l.a> jVar2) {
        return new g(jVar, jVar2);
    }

    public static FakeLocationManager c(Context context, l.a aVar) {
        return new FakeLocationManager(context, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FakeLocationManager get() {
        return c((Context) this.contextProvider.get(), (l.a) this.listenerProvider.get());
    }
}
