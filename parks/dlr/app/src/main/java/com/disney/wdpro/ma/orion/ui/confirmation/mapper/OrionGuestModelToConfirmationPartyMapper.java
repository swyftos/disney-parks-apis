package com.disney.wdpro.ma.orion.ui.confirmation.mapper;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086\u0002¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionGuestModelToConfirmationPartyMapper;", "", "<init>", "()V", "invoke", "", "Lcom/disney/wdpro/ma/support/review_selection/MAReviewSelectionGuestModel;", "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestModelToConfirmationPartyMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestModelToConfirmationPartyMapper.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionGuestModelToConfirmationPartyMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,18:1\n1563#2:19\n1634#2,3:20\n*S KotlinDebug\n*F\n+ 1 OrionGuestModelToConfirmationPartyMapper.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/mapper/OrionGuestModelToConfirmationPartyMapper\n*L\n10#1:19\n10#1:20,3\n*E\n"})
public final class OrionGuestModelToConfirmationPartyMapper {
    public static final int $stable = 0;

    @Inject
    public OrionGuestModelToConfirmationPartyMapper() {
    }

    @NotNull
    public final List<MAReviewSelectionGuestModel> invoke(@NotNull Set<OrionGuestModel> party) {
        Intrinsics.checkNotNullParameter(party, "party");
        Set<OrionGuestModel> set = party;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (OrionGuestModel orionGuestModel : set) {
            arrayList.add(new MAReviewSelectionGuestModel(orionGuestModel.getGuestImage(), orionGuestModel.getDisplayedText(), ""));
        }
        return arrayList;
    }
}
