package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FacetDescriptionDA_Factory implements tk0.e<FacetDescriptionDA> {

    private static final class InstanceHolder {
        static final FacetDescriptionDA_Factory INSTANCE = new FacetDescriptionDA_Factory();

        private InstanceHolder() {
        }
    }

    public static FacetDescriptionDA_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FacetDescriptionDA newInstance() {
        return new FacetDescriptionDA();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FacetDescriptionDA m380get() {
        return newInstance();
    }
}
