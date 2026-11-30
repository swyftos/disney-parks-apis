package com.disney.dpep_core.location;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class SampleDpepCoreLocationRepositoryImpl_Factory implements e<SampleDpepCoreLocationRepositoryImpl> {

    private static final class InstanceHolder {
        static final SampleDpepCoreLocationRepositoryImpl_Factory INSTANCE = new SampleDpepCoreLocationRepositoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static SampleDpepCoreLocationRepositoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SampleDpepCoreLocationRepositoryImpl newInstance() {
        return new SampleDpepCoreLocationRepositoryImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SampleDpepCoreLocationRepositoryImpl m250get() {
        return newInstance();
    }
}
