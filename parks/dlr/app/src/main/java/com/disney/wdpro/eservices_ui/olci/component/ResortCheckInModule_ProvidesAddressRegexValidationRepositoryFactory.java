package com.disney.wdpro.eservices_ui.olci.component;

import android.content.Context;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidesAddressRegexValidationRepositoryFactory implements e<AddressRegexValidationRepository> {
    private final j<Context> contextProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvidesAddressRegexValidationRepositoryFactory(ResortCheckInModule resortCheckInModule, j<Context> jVar) {
        this.module = resortCheckInModule;
        this.contextProvider = jVar;
    }

    public static ResortCheckInModule_ProvidesAddressRegexValidationRepositoryFactory create(ResortCheckInModule resortCheckInModule, j<Context> jVar) {
        return new ResortCheckInModule_ProvidesAddressRegexValidationRepositoryFactory(resortCheckInModule, jVar);
    }

    public static AddressRegexValidationRepository providesAddressRegexValidationRepository(ResortCheckInModule resortCheckInModule, Context context) {
        return (AddressRegexValidationRepository) i.e(resortCheckInModule.providesAddressRegexValidationRepository(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddressRegexValidationRepository m134get() {
        return providesAddressRegexValidationRepository(this.module, (Context) this.contextProvider.get());
    }
}
