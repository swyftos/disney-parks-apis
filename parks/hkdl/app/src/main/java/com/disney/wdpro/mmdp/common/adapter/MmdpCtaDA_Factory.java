package com.disney.wdpro.mmdp.common.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpCtaDA_Factory implements e<MmdpCtaDA> {

    private static final class InstanceHolder {
        static final MmdpCtaDA_Factory INSTANCE = new MmdpCtaDA_Factory();

        private InstanceHolder() {
        }
    }

    public static MmdpCtaDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MmdpCtaDA newInstance() {
        return new MmdpCtaDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpCtaDA m43get() {
        return newInstance();
    }
}
