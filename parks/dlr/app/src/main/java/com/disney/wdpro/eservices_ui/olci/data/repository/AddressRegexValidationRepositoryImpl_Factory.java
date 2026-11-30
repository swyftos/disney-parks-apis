package com.disney.wdpro.eservices_ui.olci.data.repository;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AddressRegexValidationRepositoryImpl_Factory implements e<AddressRegexValidationRepositoryImpl> {
    private final j<Context> contextProvider;

    private AddressRegexValidationRepositoryImpl_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static AddressRegexValidationRepositoryImpl_Factory create(j<Context> jVar) {
        return new AddressRegexValidationRepositoryImpl_Factory(jVar);
    }

    public static AddressRegexValidationRepositoryImpl newInstance(Context context) {
        return new AddressRegexValidationRepositoryImpl(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddressRegexValidationRepositoryImpl m164get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
