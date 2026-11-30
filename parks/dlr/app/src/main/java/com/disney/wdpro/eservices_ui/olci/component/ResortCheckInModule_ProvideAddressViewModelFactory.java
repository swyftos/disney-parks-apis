package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideAddressViewModelFactory implements e<r1> {
    private final j<AddressCountryListRepository> addressCountryListRepositoryProvider;
    private final j<AddressRegexValidationRepository> addressRegexValidationRepositoryProvider;
    private final j<AddressRepository> addressRepositoryProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideAddressViewModelFactory(ResortCheckInModule resortCheckInModule, j<AddressRepository> jVar, j<AddressCountryListRepository> jVar2, j<AddressRegexValidationRepository> jVar3) {
        this.module = resortCheckInModule;
        this.addressRepositoryProvider = jVar;
        this.addressCountryListRepositoryProvider = jVar2;
        this.addressRegexValidationRepositoryProvider = jVar3;
    }

    public static ResortCheckInModule_ProvideAddressViewModelFactory create(ResortCheckInModule resortCheckInModule, j<AddressRepository> jVar, j<AddressCountryListRepository> jVar2, j<AddressRegexValidationRepository> jVar3) {
        return new ResortCheckInModule_ProvideAddressViewModelFactory(resortCheckInModule, jVar, jVar2, jVar3);
    }

    public static r1 provideAddressViewModel(ResortCheckInModule resortCheckInModule, AddressRepository addressRepository, AddressCountryListRepository addressCountryListRepository, AddressRegexValidationRepository addressRegexValidationRepository) {
        return (r1) i.e(resortCheckInModule.provideAddressViewModel(addressRepository, addressCountryListRepository, addressRegexValidationRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m98get() {
        return provideAddressViewModel(this.module, (AddressRepository) this.addressRepositoryProvider.get(), (AddressCountryListRepository) this.addressCountryListRepositoryProvider.get(), (AddressRegexValidationRepository) this.addressRegexValidationRepositoryProvider.get());
    }
}
