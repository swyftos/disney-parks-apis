package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class GuestMessageViewBinder_Factory implements tk0.e<GuestMessageViewBinder> {

    private static final class InstanceHolder {
        static final GuestMessageViewBinder_Factory INSTANCE = new GuestMessageViewBinder_Factory();

        private InstanceHolder() {
        }
    }

    public static GuestMessageViewBinder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GuestMessageViewBinder newInstance() {
        return new GuestMessageViewBinder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestMessageViewBinder m383get() {
        return newInstance();
    }
}
