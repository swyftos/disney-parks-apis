package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.PetPolicyDetailView;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/OlciSimplPetPolicyRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;", "checkInStaticCopiesRepository", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;)V", "getContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyContent;", "savePetInformation", "", "numberOfPets", "", "petPolicyAcknowledge", "", "getNumberOfPets", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OlciSimplPetPolicyRepositoryImpl implements OlciSimplPetPolicyRepository {
    public static final int $stable = 0;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesRepository;

    @Inject
    public OlciSimplPetPolicyRepositoryImpl(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesRepository");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        this.checkInStaticCopiesRepository = checkInStaticCopiesLocalDataSource;
        this.checkInLocalDataSource = checkInLocalDataSource;
    }

    private final int getNumberOfPets() {
        PetInfo petInfo;
        PetInfo petInfo2;
        CheckInData checkInDataFetchCheckInData = this.checkInLocalDataSource.fetchCheckInData();
        if (checkInDataFetchCheckInData != null && (petInfo2 = checkInDataFetchCheckInData.getPetInfo()) != null) {
            return petInfo2.getPetCount();
        }
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        if (roomCheckInDetailsFetchRoomCheckInDetails == null || (petInfo = roomCheckInDetailsFetchRoomCheckInDetails.getPetInfo()) == null) {
            return 0;
        }
        return petInfo.getPetCount();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository
    @Nullable
    public PetPolicyContent getContent() {
        GeneralInfo generalInfo;
        CheckInAllCopies strings;
        PetPolicyCopies petPolicy;
        CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesRepository.getCheckInStaticCopies();
        String petTermsConditions = null;
        PetPolicyDetailView detailView = (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (petPolicy = strings.getPetPolicy()) == null) ? null : petPolicy.getDetailView();
        int numberOfPets = getNumberOfPets();
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        if (roomCheckInDetailsFetchRoomCheckInDetails != null && (generalInfo = roomCheckInDetailsFetchRoomCheckInDetails.getGeneralInfo()) != null) {
            petTermsConditions = generalInfo.getPetTermsConditions();
        }
        return new PetPolicyContent(detailView, petTermsConditions, numberOfPets);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository
    public void savePetInformation(int numberOfPets, @Nullable String petPolicyAcknowledge) {
        this.checkInLocalDataSource.setPetsInfo(new PetInfo(numberOfPets, null, numberOfPets > 0 ? DateTimeFormatter.ISO_INSTANT.format(Instant.now()) : null, 2, null));
    }
}
