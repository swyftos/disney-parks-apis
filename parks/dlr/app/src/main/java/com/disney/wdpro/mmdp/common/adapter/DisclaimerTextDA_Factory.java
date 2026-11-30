package com.disney.wdpro.mmdp.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class DisclaimerTextDA_Factory implements e<DisclaimerTextDA> {

    private static final class InstanceHolder {
        static final DisclaimerTextDA_Factory INSTANCE = new DisclaimerTextDA_Factory();

        private InstanceHolder() {
        }
    }

    public static DisclaimerTextDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DisclaimerTextDA newInstance() {
        return new DisclaimerTextDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisclaimerTextDA m38get() {
        return newInstance();
    }
}
