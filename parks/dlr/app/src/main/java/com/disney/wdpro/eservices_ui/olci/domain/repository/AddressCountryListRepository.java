package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.commons.dto.Country;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;", "", "fetchCountryList", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/Country;", "fetchProvinceList", "", "fetchStatesList", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AddressCountryListRepository {
    @NotNull
    List<Country> fetchCountryList();

    @NotNull
    List<String> fetchProvinceList();

    @NotNull
    List<String> fetchStatesList();
}
