package com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility;

import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.das.ui.booking.party_selection.model.DasPartySelectUiModel;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAGuestAccessibilityFocusHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityFocusHelper;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAGuestAccessibilityFocusHelper;", "partyManager", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;)V", "getNextGuestIdToFocus", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "guestId", _UrlKt.FRAGMENT_ENCODE_SET, "getNextGuest", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "tappedGuest", "getNextGuestIndex", _UrlKt.FRAGMENT_ENCODE_SET, "guestList", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingPartyAccessibilityFocusHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyAccessibilityFocusHelper.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityFocusHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,45:1\n295#2,2:46\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyAccessibilityFocusHelper.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityFocusHelper\n*L\n17#1:46,2\n*E\n"})
public final class DasBookingPartyAccessibilityFocusHelper implements MAGuestAccessibilityFocusHelper {
    public static final int $stable = 8;

    @NotNull
    private final DasBookingPartyManager partyManager;

    @Inject
    public DasBookingPartyAccessibilityFocusHelper(@NotNull DasBookingPartyManager dasBookingPartyManager) {
        Intrinsics.checkNotNullParameter(dasBookingPartyManager, "partyManager");
        this.partyManager = dasBookingPartyManager;
    }

    private final DasPartySelectUiModel getNextGuest(DasPartySelectUiModel tappedGuest) {
        List<DasPartySelectUiModel> list = CollectionsKt.toList(this.partyManager.getSelectedParty());
        List<DasPartySelectUiModel> list2 = CollectionsKt.toList(this.partyManager.getUnselectedParty());
        if (!tappedGuest.isSelected() || list.size() == 1) {
            return (tappedGuest.isSelected() || list2.size() == 1) ? (DasPartySelectUiModel) CollectionsKt.firstOrNull(CollectionsKt.toList(this.partyManager.getAllSelectableGuests())) : (DasPartySelectUiModel) CollectionsKt.getOrNull(list2, getNextGuestIndex(tappedGuest, list2));
        }
        return (DasPartySelectUiModel) CollectionsKt.getOrNull(list, getNextGuestIndex(tappedGuest, list));
    }

    private final int getNextGuestIndex(DasPartySelectUiModel tappedGuest, List<DasPartySelectUiModel> guestList) {
        int iIndexOf = guestList.indexOf(tappedGuest);
        return iIndexOf == CollectionsKt.getLastIndex(guestList) ? iIndexOf - 1 : iIndexOf + 1;
    }

    @Nullable
    public MAAccessibilityGuest getNextGuestIdToFocus(@NotNull String guestId) {
        Object next;
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Iterator<T> it = this.partyManager.getAllSelectableGuests().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DasPartySelectUiModel) next).getId(), guestId));
        DasPartySelectUiModel dasPartySelectUiModel = (DasPartySelectUiModel) next;
        if (dasPartySelectUiModel == null) {
            return null;
        }
        DasPartySelectUiModel nextGuest = getNextGuest(dasPartySelectUiModel);
        dasPartySelectUiModel.getDisplayedName();
        dasPartySelectUiModel.isSelected();
        if (nextGuest != null) {
            nextGuest.getDisplayedName();
        }
        return nextGuest;
    }
}
