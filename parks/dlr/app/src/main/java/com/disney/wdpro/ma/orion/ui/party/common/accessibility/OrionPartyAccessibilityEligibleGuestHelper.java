package com.disney.wdpro.ma.orion.ui.party.common.accessibility;

import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0019J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J0\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH&J(\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "", "getSelectAllMessage", "", "selectAllContent", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "isSelected", "", "getSelectedGuestsTitleMessage", "titleContent", "selectedCount", "", "getGuestFocusedMessage", "focusMessageContent", "displayedText", "position", "count", "getGuestOnClickMessage", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartyAccessibilityScreenContent;", "getFocusId", "getIneligibleReasonGroup", "ineligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "OrionCheckBoxState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyAccessibilityEligibleGuestHelper {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper$OrionCheckBoxState;", "", "text", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "CHECKED", "NOT_CHECKED", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionCheckBoxState {
        CHECKED("Checked"),
        NOT_CHECKED("Not Checked");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String text;

        OrionCheckBoxState(String str) {
            this.text = str;
        }

        @NotNull
        public static EnumEntries<OrionCheckBoxState> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }
    }

    int getFocusId(boolean isSelected, int selectedCount);

    @NotNull
    String getGuestFocusedMessage(@NotNull String focusMessageContent, boolean isSelected, @NotNull String displayedText, int position, int count);

    @NotNull
    String getGuestOnClickMessage(boolean isSelected, @NotNull String displayedText, int selectedCount, @NotNull OrionPartyAccessibilityScreenContent screenContent);

    @NotNull
    String getIneligibleReasonGroup(@NotNull List<OrionGuestModel> ineligibleGuests);

    @NotNull
    String getSelectAllMessage(@NotNull TextWithAccessibility selectAllContent, boolean isSelected);

    @NotNull
    String getSelectedGuestsTitleMessage(@NotNull TextWithAccessibility titleContent, int selectedCount);
}
