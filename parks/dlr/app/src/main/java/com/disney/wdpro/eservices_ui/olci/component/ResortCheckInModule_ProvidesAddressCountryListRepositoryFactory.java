package com.disney.wdpro.eservices_ui.olci.component;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidesAddressCountryListRepositoryFactory implements e<AddressCountryListRepository> {
    private final j<Context> contextProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidesAddressCountryListRepositoryFactory(ResortCheckInModule resortCheckInModule, j<Context> jVar) {
        this.module = resortCheckInModule;
        this.contextProvider = jVar;
    }

    public static ResortCheckInModule_ProvidesAddressCountryListRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<Context> jVar) {
        return new ResortCheckInModule_ProvidesAddressCountryListRepositoryFactory(resortCheckInModule, jVar);
    }

    public static AddressCountryListRepository providesAddressCountryListRepository(ResortCheckInModule resortCheckInModule, Context context) {
        return (AddressCountryListRepository) i.e(resortCheckInModule.providesAddressCountryListRepository(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddressCountryListRepository m133get() {
        return providesAddressCountryListRepository(this.module, (Context) this.contextProvider.get());
    }
}
