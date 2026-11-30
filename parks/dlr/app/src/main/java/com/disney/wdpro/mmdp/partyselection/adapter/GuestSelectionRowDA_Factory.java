package com.disney.wdpro.mmdp.partyselection.adapter;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class GuestSelectionRowDA_Factory implements tk0.e<GuestSelectionRowDA> {

    private static final class InstanceHolder {
        static final GuestSelectionRowDA_Factory INSTANCE = new GuestSelectionRowDA_Factory();

        private InstanceHolder() {
        }
    }

    public static GuestSelectionRowDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GuestSelectionRowDA newInstance() {
        return new GuestSelectionRowDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestSelectionRowDA m255get() {
        return newInstance();
    }
}
