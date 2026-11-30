package com.disney.wdpro.mmdp.landing.adapter;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class FeatureListDA_Factory implements e<FeatureListDA> {

    private static final class InstanceHolder {
        static final FeatureListDA_Factory INSTANCE = new FeatureListDA_Factory();

        private InstanceHolder() {
        }
    }

    public static FeatureListDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FeatureListDA newInstance() {
        return new FeatureListDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FeatureListDA m188get() {
        return newInstance();
    }
}
