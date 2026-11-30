package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class MaBeaconConfigImpl_Factory implements e<MaBeaconConfigImpl> {
    private final j<Context> contextProvider;

    private MaBeaconConfigImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static MaBeaconConfigImpl_Factory create(j<Context> jVar) {
        return new MaBeaconConfigImpl_Factory(jVar);
    }

    public static MaBeaconConfigImpl newInstance(Context context) {
        return new MaBeaconConfigImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaBeaconConfigImpl m203get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
