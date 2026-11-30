package com.disney.wdpro.beaconservices.manager;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class BeaconConfigImpl_Factory implements e<BeaconConfigImpl> {
    private final j<Context> contextProvider;

    private BeaconConfigImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static BeaconConfigImpl_Factory create(j<Context> jVar) {
        return new BeaconConfigImpl_Factory(jVar);
    }

    public static BeaconConfigImpl newInstance(Context context) {
        return new BeaconConfigImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BeaconConfigImpl m261get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
