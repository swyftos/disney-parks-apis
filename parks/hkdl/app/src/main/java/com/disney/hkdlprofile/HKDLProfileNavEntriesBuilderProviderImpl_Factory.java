package com.disney.hkdlprofile;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileNavEntriesBuilderProviderImpl_Factory implements dl0.e<HKDLProfileNavEntriesBuilderProviderImpl> {

    private static final class InstanceHolder {
        static final HKDLProfileNavEntriesBuilderProviderImpl_Factory INSTANCE = new HKDLProfileNavEntriesBuilderProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static HKDLProfileNavEntriesBuilderProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HKDLProfileNavEntriesBuilderProviderImpl newInstance() {
        return new HKDLProfileNavEntriesBuilderProviderImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLProfileNavEntriesBuilderProviderImpl m0get() {
        return newInstance();
    }
}
