package com.disney.wdpro.magicble.beacon.identifier;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleDetectedBeaconIdentifier_Factory implements e<MbleDetectedBeaconIdentifier> {

    private static final class InstanceHolder {
        static final MbleDetectedBeaconIdentifier_Factory INSTANCE = new MbleDetectedBeaconIdentifier_Factory();

        private InstanceHolder() {
        }
    }

    public static MbleDetectedBeaconIdentifier_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MbleDetectedBeaconIdentifier newInstance() {
        return new MbleDetectedBeaconIdentifier();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleDetectedBeaconIdentifier m15get() {
        return newInstance();
    }
}
