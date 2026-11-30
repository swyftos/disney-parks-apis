package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredAddressAdapter_Factory implements tk0.e<RequiredAddressAdapter> {

    private static final class InstanceHolder {
        static final RequiredAddressAdapter_Factory INSTANCE = new RequiredAddressAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static RequiredAddressAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RequiredAddressAdapter newInstance() {
        return new RequiredAddressAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredAddressAdapter m277get() {
        return newInstance();
    }
}
