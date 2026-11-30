package com.disney.wdpro.ma.orion.ui.common.extensions;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.services.ea.models.IneligibleGuest;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u0005H\u0016J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/extensions/OrionGuestsExtensions;", "", "toListOfIneligibleGuest", "", "Lcom/disney/wdpro/ma/orion/services/ea/models/IneligibleGuest;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestsExtensions.kt\ncom/disney/wdpro/ma/orion/ui/common/extensions/OrionGuestsExtensions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n774#2:32\n865#2,2:33\n1563#2:35\n1634#2,3:36\n1563#2:39\n1634#2,3:40\n*S KotlinDebug\n*F\n+ 1 OrionGuestsExtensions.kt\ncom/disney/wdpro/ma/orion/ui/common/extensions/OrionGuestsExtensions\n*L\n14#1:32\n14#1:33,2\n16#1:35\n16#1:36,3\n24#1:39\n24#1:40,3\n*E\n"})
public interface OrionGuestsExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static List<IneligibleGuest> toListOfIneligibleGuest(@NotNull OrionGuestsExtensions orionGuestsExtensions, @NotNull OrionGuests orionGuests) {
            Intrinsics.checkNotNullParameter(orionGuests, "$receiver");
            return OrionGuestsExtensions.super.toListOfIneligibleGuest(orionGuests);
        }

        @Deprecated
        @NotNull
        public static List<IneligibleGuest> toListOfIneligibleGuest(@NotNull OrionGuestsExtensions orionGuestsExtensions, @NotNull Iterable<OrionGuestModel> iterable) {
            Intrinsics.checkNotNullParameter(iterable, "$receiver");
            return OrionGuestsExtensions.super.toListOfIneligibleGuest(iterable);
        }
    }

    @NotNull
    default List<IneligibleGuest> toListOfIneligibleGuest(@NotNull OrionGuests orionGuests) {
        Intrinsics.checkNotNullParameter(orionGuests, "<this>");
        List ineligibleGuests = orionGuests.getIneligibleGuests();
        ArrayList<com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel> arrayList = new ArrayList();
        for (Object obj : ineligibleGuests) {
            if (((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) obj).getEligibilityState() instanceof com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel orionGuestModel : arrayList) {
            String guestId = orionGuestModel.getGuestId();
            com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible eligibilityState = orionGuestModel.getEligibilityState();
            Intrinsics.checkNotNull(eligibilityState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible");
            arrayList2.add(new IneligibleGuest(guestId, eligibilityState.getReason()));
        }
        return arrayList2;
    }

    @NotNull
    default List<IneligibleGuest> toListOfIneligibleGuest(@NotNull Iterable<OrionGuestModel> iterable) {
        String type;
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (OrionGuestModel orionGuestModel : iterable) {
            String guestId = orionGuestModel.getGuestId();
            OrionConflictType conflictType = orionGuestModel.getConflictType();
            if (conflictType == null || (type = conflictType.getType()) == null) {
                type = "";
            }
            arrayList.add(new IneligibleGuest(guestId, type));
        }
        return arrayList;
    }
}
