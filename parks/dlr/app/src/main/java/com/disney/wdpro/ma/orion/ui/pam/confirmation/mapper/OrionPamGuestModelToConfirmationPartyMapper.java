package com.disney.wdpro.ma.orion.ui.pam.confirmation.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.R;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/OrionPamGuestModelToConfirmationPartyMapper;", "", "orionDestination", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;)V", "invoke", "", "Lcom/disney/wdpro/ma/support/review_selection/MAReviewSelectionGuestModel;", "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamGuestModelToConfirmationPartyMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamGuestModelToConfirmationPartyMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/OrionPamGuestModelToConfirmationPartyMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1563#2:31\n1634#2,3:32\n*S KotlinDebug\n*F\n+ 1 OrionPamGuestModelToConfirmationPartyMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/mapper/OrionPamGuestModelToConfirmationPartyMapper\n*L\n18#1:31\n18#1:32,3\n*E\n"})
public final class OrionPamGuestModelToConfirmationPartyMapper {
    public static final int $stable = 0;

    @NotNull
    private final OrionDestination orionDestination;

    @Inject
    public OrionPamGuestModelToConfirmationPartyMapper(@NotNull OrionDestination orionDestination) {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        this.orionDestination = orionDestination;
    }

    @NotNull
    public final List<MAReviewSelectionGuestModel> invoke(@NotNull Set<OrionGuestModel> party) {
        Intrinsics.checkNotNullParameter(party, "party");
        boolean z = this.orionDestination == OrionDestination.DLR;
        Set<OrionGuestModel> set = party;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (OrionGuestModel orionGuestModel : set) {
            arrayList.add(new MAReviewSelectionGuestModel(z ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.default_avatar, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), ""));
        }
        return arrayList;
    }
}
