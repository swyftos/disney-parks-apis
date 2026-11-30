package com.disney.wdpro.ma.view_commons.dimension;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class MAPaddingFactory_Factory implements e<MAPaddingFactory> {
    private final j<Context> contextProvider;

    private MAPaddingFactory_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MAPaddingFactory_Factory create(j<Context> jVar) {
        return new MAPaddingFactory_Factory(jVar);
    }

    public static MAPaddingFactory newInstance(Context context) {
        return new MAPaddingFactory(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPaddingFactory m234get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
