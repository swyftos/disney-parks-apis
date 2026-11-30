package com.disney.wdpro.ma.das.ui.booking.jam.model.transformers;

import com.disney.wdpro.ma.das.domain.model.DasEligibilityRule;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasGuestModelToDasJamGuestModelTransformer;", "", "dasConflictTransformer", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasConflictTypeToDasJamConflictTypeTransformer;", "imageAssetHelper", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "dasDestination", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasConflictTypeToDasJamConflictTypeTransformer;Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)V", "invoke", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "domainModel", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "conflictType", "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasGuestModelToDasJamGuestModelTransformer {
    public static final int $stable = 8;

    @NotNull
    private final DasConflictTypeToDasJamConflictTypeTransformer dasConflictTransformer;

    @NotNull
    private final DasDestination dasDestination;

    @NotNull
    private final DasGuestImageAssetHelper imageAssetHelper;

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasDestination.values().length];
            try {
                iArr[DasDestination.HKDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DasDestination.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DasGuestModelToDasJamGuestModelTransformer(@NotNull DasConflictTypeToDasJamConflictTypeTransformer dasConflictTypeToDasJamConflictTypeTransformer, @NotNull DasGuestImageAssetHelper dasGuestImageAssetHelper, @NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(dasConflictTypeToDasJamConflictTypeTransformer, "dasConflictTransformer");
        Intrinsics.checkNotNullParameter(dasGuestImageAssetHelper, "imageAssetHelper");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        this.dasConflictTransformer = dasConflictTypeToDasJamConflictTypeTransformer;
        this.imageAssetHelper = dasGuestImageAssetHelper;
        this.dasDestination = dasDestination;
    }

    @NotNull
    public final DasJamGuestModel invoke(@NotNull DasGuestModel domainModel, @NotNull DasEligibilityRule.Type conflictType) {
        Intrinsics.checkNotNullParameter(domainModel, "domainModel");
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        int i = WhenMappings.$EnumSwitchMapping$0[this.dasDestination.ordinal()];
        return new DasJamGuestModel(domainModel.getGuestId(), domainModel.isDasPrimary(), false, (i == 1 || i == 2) ? this.imageAssetHelper.getGuestAssetType((String) null, domainModel.getAdmissionType()) : domainModel.getGuestImage(), domainModel.getDisplayedText(), false, this.dasConflictTransformer.invoke(conflictType));
    }
}
