package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredMagicBandsAdapter_Factory implements tk0.e<RequiredMagicBandsAdapter> {

    private static final class InstanceHolder {
        static final RequiredMagicBandsAdapter_Factory INSTANCE = new RequiredMagicBandsAdapter_Factory();

        private InstanceHolder() {
        }
    }

    public static RequiredMagicBandsAdapter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RequiredMagicBandsAdapter newInstance() {
        return new RequiredMagicBandsAdapter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredMagicBandsAdapter m282get() {
        return newInstance();
    }
}
