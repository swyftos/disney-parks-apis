package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class MaBeaconBaseLoggerImpl_Factory implements e<MaBeaconBaseLoggerImpl> {

    private static final class InstanceHolder {
        static final MaBeaconBaseLoggerImpl_Factory INSTANCE = new MaBeaconBaseLoggerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static MaBeaconBaseLoggerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MaBeaconBaseLoggerImpl newInstance() {
        return new MaBeaconBaseLoggerImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MaBeaconBaseLoggerImpl m202get() {
        return newInstance();
    }
}
