package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredAdapter_Factory implements tk0.e<RequiredAdapter> {
    private final tk0.j<RequiredDelegateAdapterFactory> factoryProvider;

    private RequiredAdapter_Factory(tk0.j<RequiredDelegateAdapterFactory> jVar) {
        this.factoryProvider = jVar;
    }

    public static RequiredAdapter_Factory create(tk0.j<RequiredDelegateAdapterFactory> jVar) {
        return new RequiredAdapter_Factory(jVar);
    }

    public static RequiredAdapter newInstance(RequiredDelegateAdapterFactory requiredDelegateAdapterFactory) {
        return new RequiredAdapter(requiredDelegateAdapterFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredAdapter m276get() {
        return newInstance((RequiredDelegateAdapterFactory) this.factoryProvider.get());
    }
}
