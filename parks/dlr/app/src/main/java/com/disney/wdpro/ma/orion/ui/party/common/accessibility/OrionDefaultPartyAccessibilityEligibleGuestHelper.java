package com.disney.wdpro.ma.orion.ui.party.common.accessibility;

import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModelKt;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J0\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0016J(\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J \u0010\u001c\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0016\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016J\f\u0010!\u001a\u00020\u0005*\u00020\tH\u0002¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "<init>", "()V", "getSelectAllMessage", "", "selectAllContent", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "isSelected", "", "getSelectedGuestsTitleMessage", "titleContent", "selectedCount", "", "getGuestFocusedMessage", "focusMessageContent", "displayedText", "position", "count", "getGuestOnClickMessage", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartyAccessibilityScreenContent;", "getFocusId", "combineAnnouncementWithFocusMessage", "checkBoxState", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper$OrionCheckBoxState;", "onClickMessageContent", "focusOnMessage", "getTitleContent", "getIneligibleReasonGroup", "ineligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "toCheckBoxStateString", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPartyAccessibilityEligibleGuestHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPartyAccessibilityEligibleGuestHelper.kt\ncom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityEligibleGuestHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,115:1\n1491#2:116\n1516#2,3:117\n1519#2,3:127\n382#3,7:120\n126#4:130\n153#4,3:131\n*S KotlinDebug\n*F\n+ 1 OrionPartyAccessibilityEligibleGuestHelper.kt\ncom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityEligibleGuestHelper\n*L\n96#1:116\n96#1:117,3\n96#1:127,3\n96#1:120,7\n98#1:130\n98#1:131,3\n*E\n"})
public final class OrionDefaultPartyAccessibilityEligibleGuestHelper implements OrionPartyAccessibilityEligibleGuestHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String DISPLAY_NAME = "{displayName}";

    @NotNull
    private static final String GUEST_COUNT = "{guestCount}";

    @NotNull
    private static final String GUEST_NUMBER = "{guestNumber}";

    @NotNull
    private static final String PARTY = "{partyCount}";

    @NotNull
    private static final String SELECTED_STATE_STRING = "{selectedStateString}";

    @NotNull
    private static final String TITLE = "{title}";

    @Inject
    public OrionDefaultPartyAccessibilityEligibleGuestHelper() {
    }

    private final String combineAnnouncementWithFocusMessage(OrionPartyAccessibilityEligibleGuestHelper.OrionCheckBoxState checkBoxState, String onClickMessageContent, String displayedText, String focusOnMessage) {
        String strReplace$default = StringsKt.replace$default(onClickMessageContent, DISPLAY_NAME, displayedText, false, 4, (Object) null);
        return checkBoxState.getText() + ", " + strReplace$default + "\n\n" + focusOnMessage;
    }

    private final String getTitleContent(boolean isSelected, int selectedCount, OrionPartyAccessibilityScreenContent screenContent) {
        if (!isSelected && selectedCount == 0) {
            String accessibilityText = screenContent.getNoGuestsSelectedTitle().getAccessibilityText();
            return accessibilityText.length() > 0 ? accessibilityText : screenContent.getNoGuestsSelectedTitle().getText();
        }
        if (!isSelected && selectedCount > 0) {
            return getSelectedGuestsTitleMessage(screenContent.getSelectPartyTitle(), selectedCount);
        }
        String accessibilityText2 = screenContent.getUnSelectedPartyTitle().getAccessibilityText();
        return accessibilityText2.length() > 0 ? accessibilityText2 : screenContent.getUnSelectedPartyTitle().getText();
    }

    private final String toCheckBoxStateString(boolean z) {
        return (z ? OrionPartyAccessibilityEligibleGuestHelper.OrionCheckBoxState.CHECKED : OrionPartyAccessibilityEligibleGuestHelper.OrionCheckBoxState.NOT_CHECKED).getText();
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper
    public int getFocusId(boolean isSelected, int selectedCount) {
        return (isSelected || selectedCount <= 0) ? R.id.orion_accessibility_not_selected_title_id : R.id.orion_accessibility_selected_title_id;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper
    @NotNull
    public String getGuestFocusedMessage(@NotNull String focusMessageContent, boolean isSelected, @NotNull String displayedText, int position, int count) {
        Intrinsics.checkNotNullParameter(focusMessageContent, "focusMessageContent");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(focusMessageContent, SELECTED_STATE_STRING, toCheckBoxStateString(isSelected), false, 4, (Object) null), DISPLAY_NAME, displayedText, false, 4, (Object) null), GUEST_NUMBER, String.valueOf(position), false, 4, (Object) null), GUEST_COUNT, String.valueOf(count), false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper
    @NotNull
    public String getGuestOnClickMessage(boolean isSelected, @NotNull String displayedText, int selectedCount, @NotNull OrionPartyAccessibilityScreenContent screenContent) {
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        return combineAnnouncementWithFocusMessage(isSelected ? OrionPartyAccessibilityEligibleGuestHelper.OrionCheckBoxState.CHECKED : OrionPartyAccessibilityEligibleGuestHelper.OrionCheckBoxState.NOT_CHECKED, isSelected ? screenContent.getGuestAddedAnnouncement() : screenContent.getGuestRemovedAnnouncement(), displayedText, getTitleContent(isSelected, selectedCount, screenContent));
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper
    @NotNull
    public String getIneligibleReasonGroup(@NotNull List<OrionGuestModel> ineligibleGuests) {
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : ineligibleGuests) {
            String type = OrionGuestModelKt.getConflictType(((OrionGuestModel) obj).getEligibilityState()).getType();
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList2.add(entry.getKey() + ":" + ((Collection) entry.getValue()).size());
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper
    @NotNull
    public String getSelectAllMessage(@NotNull TextWithAccessibility selectAllContent, boolean isSelected) {
        Intrinsics.checkNotNullParameter(selectAllContent, "selectAllContent");
        return StringsKt.replace$default(StringsKt.replace$default(selectAllContent.getAccessibilityText(), SELECTED_STATE_STRING, toCheckBoxStateString(isSelected), false, 4, (Object) null), TITLE, selectAllContent.getText(), false, 4, (Object) null);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper
    @NotNull
    public String getSelectedGuestsTitleMessage(@NotNull TextWithAccessibility titleContent, int selectedCount) {
        Intrinsics.checkNotNullParameter(titleContent, "titleContent");
        return StringsKt.replace$default(titleContent.getAccessibilityText(), PARTY, String.valueOf(selectedCount), false, 4, (Object) null);
    }
}
