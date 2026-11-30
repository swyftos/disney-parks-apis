package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.CheckInStaticCopiesLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.CheckInTermsAndConditions;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.GeneralInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInAllCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsCopies;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciTermsAndConditionsRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/OlciTermsAndConditionsRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciTermsAndConditionsRepository;", "checkInStaticCopiesLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/CheckInStaticCopiesLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;)V", "fetchScreenContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/CheckInTermsAndConditions;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OlciTermsAndConditionsRepositoryImpl implements OlciTermsAndConditionsRepository {
    public static final int $stable = 0;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource;

    @Inject
    public OlciTermsAndConditionsRepositoryImpl(@NotNull CheckInStaticCopiesLocalDataSource checkInStaticCopiesLocalDataSource, @NotNull CheckInLocalDataSource checkInLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInStaticCopiesLocalDataSource, "checkInStaticCopiesLocalDataSource");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        this.checkInStaticCopiesLocalDataSource = checkInStaticCopiesLocalDataSource;
        this.checkInLocalDataSource = checkInLocalDataSource;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.OlciTermsAndConditionsRepository
    @NotNull
    public CheckInTermsAndConditions fetchScreenContent() {
        GeneralInfo generalInfo;
        CheckInAllCopies strings;
        TermsAndConditionsCopies termsAndConditions;
        CheckInStaticCopies checkInStaticCopies = this.checkInStaticCopiesLocalDataSource.getCheckInStaticCopies();
        String termsConditions = null;
        String title = (checkInStaticCopies == null || (strings = checkInStaticCopies.getStrings()) == null || (termsAndConditions = strings.getTermsAndConditions()) == null) ? null : termsAndConditions.getTitle();
        if (title == null) {
            title = "";
        }
        RoomCheckInDetails roomCheckInDetailsFetchRoomCheckInDetails = this.checkInLocalDataSource.fetchRoomCheckInDetails();
        if (roomCheckInDetailsFetchRoomCheckInDetails != null && (generalInfo = roomCheckInDetailsFetchRoomCheckInDetails.getGeneralInfo()) != null) {
            termsConditions = generalInfo.getTermsConditions();
        }
        return new CheckInTermsAndConditions(title, termsConditions != null ? termsConditions : "");
    }
}
