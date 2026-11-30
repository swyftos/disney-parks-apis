package com.disney.hkdlar;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLARNavEntriesBuilderProviderImpl_Factory implements e<HKDLARNavEntriesBuilderProviderImpl> {

    private static final class InstanceHolder {
        static final HKDLARNavEntriesBuilderProviderImpl_Factory INSTANCE = new HKDLARNavEntriesBuilderProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static HKDLARNavEntriesBuilderProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HKDLARNavEntriesBuilderProviderImpl newInstance() {
        return new HKDLARNavEntriesBuilderProviderImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLARNavEntriesBuilderProviderImpl m251get() {
        return newInstance();
    }
}
