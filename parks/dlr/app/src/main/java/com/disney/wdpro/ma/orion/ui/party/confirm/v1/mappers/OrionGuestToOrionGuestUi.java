package com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModelKt;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\rH\u0002J\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionGuestUi;", "", "nameFormatter", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyGuestNameFormatter;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;)V", "map", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/UiOrionGuestModel;", "input", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "getConflictType", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "gust", "getIneligibleReason", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel$PartyIneligibleReasonInfo;", "toOrionAdmissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestToOrionGuestUi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestToOrionGuestUi.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionGuestUi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1563#2:54\n1634#2,3:55\n*S KotlinDebug\n*F\n+ 1 OrionGuestToOrionGuestUi.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/mappers/OrionGuestToOrionGuestUi\n*L\n22#1:54\n22#1:55,3\n*E\n"})
public final class OrionGuestToOrionGuestUi {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyGuestNameFormatter nameFormatter;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionGuestModel.AdmissionType.values().length];
            try {
                iArr[OrionGuestModel.AdmissionType.SPECIAL_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionGuestModel.AdmissionType.TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionGuestModel.AdmissionType.PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionGuestToOrionGuestUi(@NotNull OrionPartyGuestNameFormatter orionPartyGuestNameFormatter, @NotNull OrionPartyScreenConfig orionPartyScreenConfig) {
        Intrinsics.checkNotNullParameter(orionPartyGuestNameFormatter, "nameFormatter");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        this.nameFormatter = orionPartyGuestNameFormatter;
        this.screenConfig = orionPartyScreenConfig;
    }

    private final OrionConflictType getConflictType(OrionGuestModel gust) {
        return new OrionConflictType(OrionGuestModelKt.getConflictType(gust.getEligibilityState()).getType());
    }

    private final com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel.PartyIneligibleReasonInfo getIneligibleReason(OrionGuestModel input) {
        OrionGuestModel.GuestEligibilityState.NotEligible eligibilityState = input.getEligibilityState();
        OrionGuestModel.GuestEligibilityState.NotEligible notEligible = eligibilityState instanceof OrionGuestModel.GuestEligibilityState.NotEligible ? eligibilityState : null;
        if (notEligible != null) {
            return new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel.PartyIneligibleReasonInfo(notEligible.getReason(), notEligible.getAdditionalReasonInfo());
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionAdmissionType toOrionAdmissionType(OrionGuestModel.AdmissionType admissionType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[admissionType.ordinal()];
        if (i == 1) {
            return OrionAdmissionType.SPECIAL_EVENT;
        }
        if (i == 2) {
            return OrionAdmissionType.TICKET;
        }
        if (i == 3) {
            return OrionAdmissionType.PASS;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final List<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> map(@NotNull List<OrionGuestModel> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        List<OrionGuestModel> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionGuestModel orionGuestModel : list) {
            OrionGuestModel.AdmissionType admissionType = orionGuestModel.getAdmissionType();
            arrayList.add(new com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel(orionGuestModel.isAccountHolder(), orionGuestModel.getGuestId(), orionGuestModel.getGuestAssetType(), this.nameFormatter.formatDisplayName(orionGuestModel.getDisplayedText(), orionGuestModel.isAccountHolder(), this.screenConfig.getUsesAdmissionTypeIcons()), orionGuestModel.isCastIssuedPass(), getConflictType(orionGuestModel), admissionType != null ? toOrionAdmissionType(admissionType) : null, getIneligibleReason(orionGuestModel)));
        }
        return arrayList;
    }
}
