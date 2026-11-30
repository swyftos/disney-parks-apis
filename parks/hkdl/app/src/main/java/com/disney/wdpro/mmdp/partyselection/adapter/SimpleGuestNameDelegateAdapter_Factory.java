package com.disney.wdpro.mmdp.partyselection.adapter;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class SimpleGuestNameDelegateAdapter_Factory implements dl0.e<SimpleGuestNameDelegateAdapter> {

    private static final class InstanceHolder {
        static final SimpleGuestNameDelegateAdapter_Factory INSTANCE = new SimpleGuestNameDelegateAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static SimpleGuestNameDelegateAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimpleGuestNameDelegateAdapter newInstance() {
        return new SimpleGuestNameDelegateAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimpleGuestNameDelegateAdapter m259get() {
        return newInstance();
    }
}
