package com.disney.wdpro.ma.support.core.graphics;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class MACrossFadeAnimator_Factory implements e<MACrossFadeAnimator> {

    private static final class InstanceHolder {
        static final MACrossFadeAnimator_Factory INSTANCE = new MACrossFadeAnimator_Factory();

        private InstanceHolder() {
        }
    }

    public static MACrossFadeAnimator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MACrossFadeAnimator newInstance() {
        return new MACrossFadeAnimator();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MACrossFadeAnimator m17get() {
        return newInstance();
    }
}
