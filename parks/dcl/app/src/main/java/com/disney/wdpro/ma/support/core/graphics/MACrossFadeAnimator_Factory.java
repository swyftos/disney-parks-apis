package com.disney.wdpro.ma.support.core.graphics;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class MACrossFadeAnimator_Factory implements Factory<MACrossFadeAnimator> {
    @Override // javax.inject.Provider
    public MACrossFadeAnimator get() {
        return newInstance();
    }

    public static MACrossFadeAnimator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MACrossFadeAnimator newInstance() {
        return new MACrossFadeAnimator();
    }

    private static final class InstanceHolder {
        private static final MACrossFadeAnimator_Factory INSTANCE = new MACrossFadeAnimator_Factory();

        private InstanceHolder() {
        }
    }
}
