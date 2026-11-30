package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressDetailView;
import com.disney.wdpro.service.model.Address;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;", "", "getStaticCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;", "getSavedData", "Lcom/disney/wdpro/service/model/Address;", "saveData", "", "address", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AddressRepository {
    @Nullable
    Address getSavedData();

    @Nullable
    AddressDetailView getStaticCopies();

    void saveData(@NotNull Address address);
}
