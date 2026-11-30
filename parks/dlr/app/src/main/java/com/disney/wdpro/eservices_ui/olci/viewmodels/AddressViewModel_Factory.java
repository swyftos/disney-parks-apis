package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AddressViewModel_Factory implements e<AddressViewModel> {
    private final j<AddressCountryListRepository> addressCountryListRepositoryProvider;
    private final j<AddressRegexValidationRepository> addressRegexValidationRepositoryProvider;
    private final j<AddressRepository> addressRepositoryProvider;

    private AddressViewModel_Factory(j<AddressRepository> jVar, j<AddressCountryListRepository> jVar2, j<AddressRegexValidationRepository> jVar3) {
        this.addressRepositoryProvider = jVar;
        this.addressCountryListRepositoryProvider = jVar2;
        this.addressRegexValidationRepositoryProvider = jVar3;
    }

    public static AddressViewModel_Factory create(j<AddressRepository> jVar, j<AddressCountryListRepository> jVar2, j<AddressRegexValidationRepository> jVar3) {
        return new AddressViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static AddressViewModel newInstance(AddressRepository addressRepository, AddressCountryListRepository addressCountryListRepository, AddressRegexValidationRepository addressRegexValidationRepository) {
        return new AddressViewModel(addressRepository, addressCountryListRepository, addressRegexValidationRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddressViewModel m364get() {
        return newInstance((AddressRepository) this.addressRepositoryProvider.get(), (AddressCountryListRepository) this.addressCountryListRepositoryProvider.get(), (AddressRegexValidationRepository) this.addressRegexValidationRepositoryProvider.get());
    }
}
