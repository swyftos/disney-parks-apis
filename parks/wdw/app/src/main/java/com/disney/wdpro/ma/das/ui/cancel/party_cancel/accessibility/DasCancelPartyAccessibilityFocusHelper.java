package com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.model.DasCancelPartyUIModel;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/accessibility/DasCancelPartyAccessibilityFocusHelper;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAGuestAccessibilityFocusHelper;", "partyManager", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/manager/DasCancelPartyManager;)V", "getNextGuestIdToFocus", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "guestId", _UrlKt.FRAGMENT_ENCODE_SET, "getNextGuest", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/model/DasCancelPartyUIModel;", "tappedGuest", "getNextGuestIndex", _UrlKt.FRAGMENT_ENCODE_SET, "guestList", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCancelPartyAccessibilityFocusHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyAccessibilityFocusHelper.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/accessibility/DasCancelPartyAccessibilityFocusHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n295#2,2:48\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyAccessibilityFocusHelper.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/accessibility/DasCancelPartyAccessibilityFocusHelper\n*L\n19#1:48,2\n*E\n"})
public final class DasCancelPartyAccessibilityFocusHelper implements MAGuestAccessibilityFocusHelper {
    public static final int $stable = 8;

    @NotNull
    private final DasCancelPartyManager partyManager;

    @Inject
    public DasCancelPartyAccessibilityFocusHelper(@NotNull DasCancelPartyManager dasCancelPartyManager) {
        Intrinsics.checkNotNullParameter(dasCancelPartyManager, "partyManager");
        this.partyManager = dasCancelPartyManager;
    }

    private final DasCancelPartyUIModel getNextGuest(DasCancelPartyUIModel tappedGuest) {
        List<DasCancelPartyUIModel> list = CollectionsKt.toList(this.partyManager.getSelectedParty());
        List<DasCancelPartyUIModel> list2 = CollectionsKt.toList(this.partyManager.getUnSelectedParty());
        if (!tappedGuest.isSelected() || list.size() == 1) {
            return (tappedGuest.isSelected() || list2.size() == 1) ? (DasCancelPartyUIModel) CollectionsKt.firstOrNull(CollectionsKt.toList(this.partyManager.getAllSelectableGuests())) : (DasCancelPartyUIModel) CollectionsKt.getOrNull(list2, getNextGuestIndex(tappedGuest, list2));
        }
        return (DasCancelPartyUIModel) CollectionsKt.getOrNull(list, getNextGuestIndex(tappedGuest, list));
    }

    private final int getNextGuestIndex(DasCancelPartyUIModel tappedGuest, List<DasCancelPartyUIModel> guestList) {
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
        } while (!Intrinsics.areEqual(((DasCancelPartyUIModel) next).getId(), guestId));
        DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) next;
        if (dasCancelPartyUIModel == null) {
            return null;
        }
        DasCancelPartyUIModel nextGuest = getNextGuest(dasCancelPartyUIModel);
        dasCancelPartyUIModel.getDisplayedName();
        dasCancelPartyUIModel.isSelected();
        if (nextGuest != null) {
            nextGuest.getDisplayedName();
        }
        return nextGuest;
    }
}
