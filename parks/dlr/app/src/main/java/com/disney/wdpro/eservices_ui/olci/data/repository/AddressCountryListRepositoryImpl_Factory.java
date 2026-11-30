package com.disney.wdpro.eservices_ui.olci.data.repository;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AddressCountryListRepositoryImpl_Factory implements e<AddressCountryListRepositoryImpl> {
    private final j<Context> contextProvider;

    private AddressCountryListRepositoryImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AddressCountryListRepositoryImpl_Factory create(j<Context> jVar) {
        return new AddressCountryListRepositoryImpl_Factory(jVar);
    }

    public static AddressCountryListRepositoryImpl newInstance(Context context) {
        return new AddressCountryListRepositoryImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddressCountryListRepositoryImpl m163get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
