package com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility;

import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.das.ui.booking.party_selection.model.DasPartySelectUiModel;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 32\u00020\u0001:\u000223B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ \u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\"\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J0\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0016J\u0018\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020 H\u0016J0\u0010$\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J\n\u0010&\u001a\u0004\u0018\u00010'H\u0002J\b\u0010(\u001a\u00020\u000bH\u0002J\u0010\u0010%\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u001dH\u0002J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J \u0010-\u001a\u00020 2\b\u0010.\u001a\u0004\u0018\u00010\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", "partyManager", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/manager/DasBookingPartyManager;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "createPrimaryGuestMessage", _UrlKt.FRAGMENT_ENCODE_SET, "disabledTemplate", "primaryGuestTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "displayedName", "createSelectAllMessage", "text", "accessibilityText", "isSelected", _UrlKt.FRAGMENT_ENCODE_SET, "createSelectionMessage", "template", "displayedText", "createCheckboxStateMessage", "focusedGuest", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "createMessageFromTemplate", "checkboxState", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper$MACheckBoxState;", "displayName", "guestPosition", _UrlKt.FRAGMENT_ENCODE_SET, "totalGuestCount", "createMessageFromTemplateWithCount", "count", "fillGuestRow", "stateWord", "common", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "controlWord", "state", "getDataWhenSelected", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper$DasFocusedItemData;", "getDataWhenUnSelected", "getFocusedItemIndex", "focusedItemId", "partyList", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "DasFocusedItemData", "Companion", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingPartyAccessibilityMessageHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyAccessibilityMessageHelper.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
public final class DasBookingPartyAccessibilityMessageHelper implements MAAccessibilityPartyMessageHelper {

    @NotNull
    private static final String CONTROL_TYPE = "{controlType}";

    @NotNull
    private static final String CONTROL_WORD_FALLBACK = "checkbox";

    @NotNull
    private static final String DISPLAY_NAME = "{displayName}";

    @NotNull
    private static final String GUEST_COUNT = "{guestCount}";

    @NotNull
    private static final String GUEST_NUMBER = "{guestNumber}";

    @NotNull
    private static final String ITEM_COUNT = "{itemCount}";

    @NotNull
    private static final String ITEM_POSITION = "{itemPosition}";

    @NotNull
    private static final String PARTY = "{party}";

    @NotNull
    private static final String SELECTED_STATE_STRING = "{selectedStateString}";

    @NotNull
    private static final String TITLE = "{title}";

    @NotNull
    private final MagicAccessDynamicData<DasCMSDocument> dynamicData;

    @NotNull
    private final DasBookingPartyManager partyManager;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper$DasFocusedItemData;", _UrlKt.FRAGMENT_ENCODE_SET, "checkBoxState", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper$MACheckBoxState;", "partyList", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper$MACheckBoxState;Ljava/util/Set;)V", "getCheckBoxState", "()Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper$MACheckBoxState;", "getPartyList", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DasFocusedItemData {
        public static final int $stable = 8;

        @NotNull
        private final MAAccessibilityPartyMessageHelper.MACheckBoxState checkBoxState;

        @NotNull
        private final Set<DasPartySelectUiModel> partyList;

        public DasFocusedItemData(@NotNull MAAccessibilityPartyMessageHelper.MACheckBoxState mACheckBoxState, @NotNull Set<DasPartySelectUiModel> set) {
            Intrinsics.checkNotNullParameter(mACheckBoxState, "checkBoxState");
            Intrinsics.checkNotNullParameter(set, "partyList");
            this.checkBoxState = mACheckBoxState;
            this.partyList = set;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DasFocusedItemData copy$default(DasFocusedItemData dasFocusedItemData, MAAccessibilityPartyMessageHelper.MACheckBoxState mACheckBoxState, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                mACheckBoxState = dasFocusedItemData.checkBoxState;
            }
            if ((i & 2) != 0) {
                set = dasFocusedItemData.partyList;
            }
            return dasFocusedItemData.copy(mACheckBoxState, set);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAccessibilityPartyMessageHelper.MACheckBoxState getCheckBoxState() {
            return this.checkBoxState;
        }

        @NotNull
        public final Set<DasPartySelectUiModel> component2() {
            return this.partyList;
        }

        @NotNull
        public final DasFocusedItemData copy(@NotNull MAAccessibilityPartyMessageHelper.MACheckBoxState checkBoxState, @NotNull Set<DasPartySelectUiModel> partyList) {
            Intrinsics.checkNotNullParameter(checkBoxState, "checkBoxState");
            Intrinsics.checkNotNullParameter(partyList, "partyList");
            return new DasFocusedItemData(checkBoxState, partyList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasFocusedItemData)) {
                return false;
            }
            DasFocusedItemData dasFocusedItemData = (DasFocusedItemData) other;
            return this.checkBoxState == dasFocusedItemData.checkBoxState && Intrinsics.areEqual(this.partyList, dasFocusedItemData.partyList);
        }

        @NotNull
        public final MAAccessibilityPartyMessageHelper.MACheckBoxState getCheckBoxState() {
            return this.checkBoxState;
        }

        @NotNull
        public final Set<DasPartySelectUiModel> getPartyList() {
            return this.partyList;
        }

        public int hashCode() {
            return (this.checkBoxState.hashCode() * 31) + this.partyList.hashCode();
        }

        @NotNull
        public String toString() {
            return "DasFocusedItemData(checkBoxState=" + this.checkBoxState + ", partyList=" + this.partyList + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAAccessibilityPartyMessageHelper.MACheckBoxState.values().length];
            try {
                iArr[MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAAccessibilityPartyMessageHelper.MACheckBoxState.NOT_CHECKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DasBookingPartyAccessibilityMessageHelper(@NotNull DasBookingPartyManager dasBookingPartyManager, @NotNull MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(dasBookingPartyManager, "partyManager");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.partyManager = dasBookingPartyManager;
        this.dynamicData = magicAccessDynamicData;
    }

    private final CommonContent common() {
        DasCMSDocument dasCMSDocument = (DasCMSDocument) this.dynamicData.getDocument();
        if (dasCMSDocument != null) {
            return dasCMSDocument.getCommon();
        }
        return null;
    }

    private final String controlWord() {
        String checkbox;
        CommonContent commonContentCommon = common();
        if (commonContentCommon == null || (checkbox = commonContentCommon.getCheckbox()) == null) {
            return CONTROL_WORD_FALLBACK;
        }
        if (StringsKt.isBlank(checkbox)) {
            checkbox = null;
        }
        return checkbox == null ? CONTROL_WORD_FALLBACK : checkbox;
    }

    private final String fillGuestRow(String template, String stateWord, String displayName, int guestPosition, int totalGuestCount) {
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(template, DISPLAY_NAME, displayName, false, 4, (Object) null), CONTROL_TYPE, controlWord(), false, 4, (Object) null), ITEM_POSITION, String.valueOf(guestPosition), false, 4, (Object) null), ITEM_COUNT, String.valueOf(totalGuestCount), false, 4, (Object) null), GUEST_NUMBER, String.valueOf(guestPosition), false, 4, (Object) null), GUEST_COUNT, String.valueOf(totalGuestCount), false, 4, (Object) null);
        if (StringsKt.contains$default(template, SELECTED_STATE_STRING, false, 2, (Object) null)) {
            return StringsKt.replace$default(strReplace$default, SELECTED_STATE_STRING, stateWord, false, 4, (Object) null);
        }
        if (stateWord.length() == 0) {
            return strReplace$default;
        }
        return stateWord + ", " + strReplace$default;
    }

    private final DasFocusedItemData getDataWhenSelected() {
        SortedSet<DasPartySelectUiModel> selectedParty = this.partyManager.getSelectedParty();
        return !selectedParty.isEmpty() ? new DasFocusedItemData(MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED, selectedParty) : new DasFocusedItemData(MAAccessibilityPartyMessageHelper.MACheckBoxState.NOT_CHECKED, this.partyManager.getUnselectedParty());
    }

    private final DasFocusedItemData getDataWhenUnSelected() {
        Set<DasPartySelectUiModel> unselectedParty = this.partyManager.getUnselectedParty();
        return !unselectedParty.isEmpty() ? new DasFocusedItemData(MAAccessibilityPartyMessageHelper.MACheckBoxState.NOT_CHECKED, unselectedParty) : new DasFocusedItemData(MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED, this.partyManager.getSelectedParty());
    }

    private final int getFocusedItemIndex(String focusedItemId, Set<DasPartySelectUiModel> partyList) {
        Object next;
        Set<DasPartySelectUiModel> set = partyList;
        Iterator<T> it = set.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DasPartySelectUiModel) next).getUniqueId(), focusedItemId));
        int iIndexOf = CollectionsKt.indexOf(set, (DasPartySelectUiModel) next) + 1;
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String stateWord(MAAccessibilityPartyMessageHelper.MACheckBoxState state) throws NoWhenBranchMatchedException {
        String checkboxChecked;
        String str;
        String checkboxUnchecked;
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            CommonContent commonContentCommon = common();
            if (commonContentCommon != null && (checkboxChecked = commonContentCommon.getCheckboxChecked()) != null) {
                str = StringsKt.isBlank(checkboxChecked) ? null : checkboxChecked;
                if (str != null) {
                    return str;
                }
            }
            return MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED.getText();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        CommonContent commonContentCommon2 = common();
        if (commonContentCommon2 != null && (checkboxUnchecked = commonContentCommon2.getCheckboxUnchecked()) != null) {
            str = StringsKt.isBlank(checkboxUnchecked) ? null : checkboxUnchecked;
            if (str != null) {
                return str;
            }
        }
        return MAAccessibilityPartyMessageHelper.MACheckBoxState.NOT_CHECKED.getText();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public String createCheckboxStateMessage(@NotNull MAAccessibilityGuest focusedGuest) throws NoWhenBranchMatchedException {
        String strReplace$default;
        String itemPositionInList;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(focusedGuest, "focusedGuest");
        DasFocusedItemData dataWhenSelected = focusedGuest.isSelected() ? getDataWhenSelected() : getDataWhenUnSelected();
        int focusedItemIndex = getFocusedItemIndex(focusedGuest.getId(), dataWhenSelected.getPartyList());
        CommonContent commonContentCommon = common();
        if (commonContentCommon == null || (itemPositionInList = commonContentCommon.getItemPositionInList()) == null || (strReplace$default2 = StringsKt.replace$default(itemPositionInList, ITEM_POSITION, String.valueOf(focusedItemIndex), false, 4, (Object) null)) == null || (strReplace$default = StringsKt.replace$default(strReplace$default2, ITEM_COUNT, String.valueOf(dataWhenSelected.getPartyList().size()), false, 4, (Object) null)) == null) {
            strReplace$default = focusedItemIndex + " of " + dataWhenSelected.getPartyList().size();
        }
        return stateWord(dataWhenSelected.getCheckBoxState()) + ", " + focusedGuest.getText() + ", " + strReplace$default;
    }

    @NotNull
    public String createMessageFromTemplate(@NotNull String template, @NotNull MAAccessibilityPartyMessageHelper.MACheckBoxState checkboxState, @NotNull String displayName, int guestPosition, int totalGuestCount) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(checkboxState, "checkboxState");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return fillGuestRow(template, stateWord(checkboxState), displayName, guestPosition, totalGuestCount);
    }

    @NotNull
    public String createMessageFromTemplateWithCount(@NotNull String template, int count) {
        Intrinsics.checkNotNullParameter(template, "template");
        return StringsKt.replace$default(template, PARTY, String.valueOf(count), false, 4, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String createPrimaryGuestMessage(@NotNull String disabledTemplate, @NotNull TextWithAccessibility primaryGuestTitle, @NotNull String displayedName) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(disabledTemplate, "disabledTemplate");
        Intrinsics.checkNotNullParameter(primaryGuestTitle, "primaryGuestTitle");
        Intrinsics.checkNotNullParameter(displayedName, "displayedName");
        if (disabledTemplate.length() > 0) {
            String accessibilityText = primaryGuestTitle.getAccessibilityText();
            if (StringsKt.isBlank(accessibilityText) || StringsKt.contains$default(accessibilityText, '{', false, 2, (Object) null)) {
                accessibilityText = null;
            }
            if (accessibilityText == null) {
                accessibilityText = primaryGuestTitle.getText();
            }
            return accessibilityText + "\n\n" + createMessageFromTemplate(disabledTemplate, MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED, displayedName, 1, 1);
        }
        String accessibilityText2 = primaryGuestTitle.getAccessibilityText();
        if (accessibilityText2.length() > 0) {
            return StringsKt.replace$default(accessibilityText2, DISPLAY_NAME, displayedName, false, 4, (Object) null);
        }
        return primaryGuestTitle.getText() + "\n\n" + stateWord(MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED) + ", " + displayedName + ", " + controlWord() + ", disabled, 1 of 1";
    }

    @NotNull
    public String createSelectAllMessage(@NotNull String text, @NotNull String accessibilityText, boolean isSelected) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        return StringsKt.replace$default(StringsKt.replace$default(accessibilityText, SELECTED_STATE_STRING, stateWord(isSelected ? MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED : MAAccessibilityPartyMessageHelper.MACheckBoxState.NOT_CHECKED), false, 4, (Object) null), TITLE, text, false, 4, (Object) null);
    }

    @NotNull
    public String createSelectionMessage(@Nullable String template, boolean isSelected, @NotNull String displayedText) {
        String strReplace$default;
        String str;
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        if (!isSelected) {
            if (template != null && (strReplace$default = StringsKt.replace$default(template, DISPLAY_NAME, displayedText, false, 4, (Object) null)) != null) {
                return strReplace$default;
            }
            return displayedText + " has been added to Your Party of " + this.partyManager.getSelectedPartyCount() + ".";
        }
        if (template != null) {
            str = displayedText;
            String strReplace$default2 = StringsKt.replace$default(template, DISPLAY_NAME, str, false, 4, (Object) null);
            if (strReplace$default2 != null) {
                return strReplace$default2;
            }
        } else {
            str = displayedText;
        }
        return str + " has been removed from Your Party of " + this.partyManager.getSelectedPartyCount() + ".";
    }
}
