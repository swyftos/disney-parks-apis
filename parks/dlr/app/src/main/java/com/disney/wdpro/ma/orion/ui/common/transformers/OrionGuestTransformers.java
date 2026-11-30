package com.disney.wdpro.ma.orion.ui.common.transformers;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionGuestTransformers;", "", "<init>", "()V", "transformOrionChoosePartyGuestModelIntoOrionGuestModel", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "model", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "conflictType", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGuestTransformers {
    public static final int $stable = 0;

    @NotNull
    public static final OrionGuestTransformers INSTANCE = new OrionGuestTransformers();

    private OrionGuestTransformers() {
    }

    @NotNull
    public final OrionGuestModel transformOrionChoosePartyGuestModelIntoOrionGuestModel(@NotNull OrionPartyUIModel model, @NotNull OrionConflictType conflictType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        OrionPartyUIModel.OrionEligibilityState eligibilityState = model.getEligibilityState();
        OrionPartyUIModel.OrionEligibilityState.NotEligible notEligible = eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible ? (OrionPartyUIModel.OrionEligibilityState.NotEligible) eligibilityState : null;
        return new OrionGuestModel(model.isAccountHolder(), model.getGuestId(), model.getImageAssetType(), model.getDisplayedText(), model.isCastIssuedPass(), conflictType, model.getAdmissionType(), notEligible != null ? new OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getNotEligibleReason(), notEligible.getAdditionalReasonInfo()) : null);
    }
}
