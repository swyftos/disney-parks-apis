package com.disney.wdpro.ma.orion.ui.common.models;

import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u0007*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\b"}, d2 = {"OrionGuestModelUi", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "getConflictType", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState;", "includesPrimaryGuest", "", "", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGuestModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGuestModel.kt\ncom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModelKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1761#2,3:44\n*S KotlinDebug\n*F\n+ 1 OrionGuestModel.kt\ncom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModelKt\n*L\n42#1:44,3\n*E\n"})
public final class OrionGuestModelKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final OrionConflictType getConflictType(@NotNull com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState guestEligibilityState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(guestEligibilityState, "<this>");
        if (Intrinsics.areEqual(guestEligibilityState, com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.Eligible.INSTANCE)) {
            return OrionConflictType.INSTANCE.getELIGIBLE();
        }
        if (guestEligibilityState instanceof com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible) {
            return new OrionConflictType(((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible) guestEligibilityState).getReason());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean includesPrimaryGuest(@NotNull List<OrionGuestModel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<OrionGuestModel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((OrionGuestModel) it.next()).isAccountHolder()) {
                return true;
            }
        }
        return false;
    }
}
