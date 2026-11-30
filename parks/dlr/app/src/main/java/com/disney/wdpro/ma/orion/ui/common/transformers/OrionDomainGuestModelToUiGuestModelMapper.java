package com.disney.wdpro.ma.orion.ui.common.transformers;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.extensions.AdmissionTypeExtensionsKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionDomainGuestModelToUiGuestModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModelUi;", "<init>", "()V", "map", "input", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDomainGuestModelToUiGuestModelMapper implements ModelMapper<OrionGuestModel, com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> {
    public static final int $stable = 0;

    @Inject
    public OrionDomainGuestModelToUiGuestModelMapper() {
    }

    @NotNull
    public com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel map(@NotNull OrionGuestModel input) {
        Intrinsics.checkNotNullParameter(input, "input");
        OrionGuestModel.GuestEligibilityState.NotEligible eligibilityState = input.getEligibilityState();
        OrionGuestModel.GuestEligibilityState.NotEligible notEligible = eligibilityState instanceof OrionGuestModel.GuestEligibilityState.NotEligible ? eligibilityState : null;
        com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel.PartyIneligibleReasonInfo partyIneligibleReasonInfo = notEligible != null ? new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getReason(), notEligible.getAdditionalReasonInfo()) : null;
        boolean zIsAccountHolder = input.isAccountHolder();
        String guestId = input.getGuestId();
        MAAssetType guestAssetType = input.getGuestAssetType();
        String displayedText = input.getDisplayedText();
        boolean zIsCastIssuedPass = input.isCastIssuedPass();
        OrionGuestModel.AdmissionType admissionType = input.getAdmissionType();
        return new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel(zIsAccountHolder, guestId, guestAssetType, displayedText, zIsCastIssuedPass, null, admissionType != null ? AdmissionTypeExtensionsKt.toOrionAdmissionType(admissionType) : null, partyIneligibleReasonInfo);
    }
}
