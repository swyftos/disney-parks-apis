package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.service.model.Affiliations;
import java.util.EnumSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/IsGuestDvcMemberUseCase;", "", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "reservationRetriever", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;)V", "invoke", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IsGuestDvcMemberUseCase {
    public static final int $stable = 8;

    @NotNull
    private final ProfileUserInfoManager profileUserInfoManager;

    @NotNull
    private final ReservationRetriever reservationRetriever;

    @Inject
    public IsGuestDvcMemberUseCase(@NotNull ProfileUserInfoManager profileUserInfoManager, @NotNull ReservationRetriever reservationRetriever) {
        Intrinsics.checkNotNullParameter(profileUserInfoManager, "profileUserInfoManager");
        Intrinsics.checkNotNullParameter(reservationRetriever, "reservationRetriever");
        this.profileUserInfoManager = profileUserInfoManager;
        this.reservationRetriever = reservationRetriever;
    }

    public final boolean invoke() {
        EnumSet<Affiliations.Affiliation.AffiliationType> affiliations;
        return this.profileUserInfoManager.isUserAuthenticated() && Intrinsics.areEqual(this.reservationRetriever.getDestinationForReservation(), "WDW") && (affiliations = this.profileUserInfoManager.getAffiliations()) != null && affiliations.contains(Affiliations.Affiliation.AffiliationType.DVC);
    }
}
