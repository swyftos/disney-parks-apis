package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

/* JADX INFO: loaded from: classes3.dex */
public final class RequiredAdapter_Factory implements jm0.e<RequiredAdapter> {
    private final jm0.j<RequiredDelegateAdapterFactory> factoryProvider;

    private RequiredAdapter_Factory(jm0.j<RequiredDelegateAdapterFactory> jVar) {
        this.factoryProvider = jVar;
    }

    public static RequiredAdapter_Factory create(jm0.j<RequiredDelegateAdapterFactory> jVar) {
        return new RequiredAdapter_Factory(jVar);
    }

    public static RequiredAdapter newInstance(RequiredDelegateAdapterFactory requiredDelegateAdapterFactory) {
        return new RequiredAdapter(requiredDelegateAdapterFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredAdapter m178get() {
        return newInstance((RequiredDelegateAdapterFactory) this.factoryProvider.get());
    }
}
