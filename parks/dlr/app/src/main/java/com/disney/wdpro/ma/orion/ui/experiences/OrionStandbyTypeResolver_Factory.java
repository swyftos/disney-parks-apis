package com.disney.wdpro.ma.orion.ui.experiences;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionStandbyTypeResolver_Factory implements tk0.e<OrionStandbyTypeResolver> {

    private static final class InstanceHolder {
        static final OrionStandbyTypeResolver_Factory INSTANCE = new OrionStandbyTypeResolver_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionStandbyTypeResolver_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionStandbyTypeResolver newInstance() {
        return new OrionStandbyTypeResolver();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionStandbyTypeResolver m234get() {
        return newInstance();
    }
}
