package com.disney.wdpro.mmdp.common.adapter;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class SpacerDA_Factory implements e<SpacerDA> {

    private static final class InstanceHolder {
        static final SpacerDA_Factory INSTANCE = new SpacerDA_Factory();

        private InstanceHolder() {
        }
    }

    public static SpacerDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SpacerDA newInstance() {
        return new SpacerDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpacerDA m52get() {
        return newInstance();
    }
}
