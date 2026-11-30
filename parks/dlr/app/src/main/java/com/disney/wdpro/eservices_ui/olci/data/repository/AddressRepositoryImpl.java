package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAddressCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository;
import com.disney.wdpro.service.model.Address;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/AddressRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "profileLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;)V", "getStaticCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;", "getSavedData", "Lcom/disney/wdpro/service/model/Address;", "saveData", "", "address", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddressRepositoryImpl implements AddressRepository {
    public static final int $stable = 0;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource;

    @NotNull
    private final ProfileLocalDataSource profileLocalDataSource;

    @Inject
    public AddressRepositoryImpl(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.profileLocalDataSource = profileLocalDataSource;
        this.checkInStaticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository
    @NotNull
    public Address getSavedData() {
        return this.checkInLocalDataSource.fetchAddressForm(this.profileLocalDataSource.getAddress());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository
    @Nullable
    public AddressDetailView getStaticCopies() {
        CheckInAllCopies strings;
        CheckInAddressCopies address;
        CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
        if (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (address = strings.getAddress()) == null) {
            return null;
        }
        return address.getDetailView();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository
    public void saveData(@NotNull Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.checkInLocalDataSource.saveAddress(address);
    }
}
