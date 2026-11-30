package com.disney.wdpro.ma.support.core.graphics;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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
    public MACrossFadeAnimator m9get() {
        return newInstance();
    }
}
