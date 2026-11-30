package com.disney.wdpro.ma.support.choose_party.accessibility.helper;

import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u0017J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J0\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0013H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper;", OppStringUtils.EMPTY_STRING, "createSelectAllMessage", OppStringUtils.EMPTY_STRING, "text", "accessibilityText", "isSelected", OppStringUtils.EMPTY_STRING, "createSelectionMessage", "template", "displayedText", "createCheckboxStateMessage", "focusedGuest", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "createMessageFromTemplate", "checkboxState", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper$MACheckBoxState;", "displayName", "guestPosition", OppStringUtils.EMPTY_STRING, "totalGuestCount", "createMessageFromTemplateWithCount", "count", "MACheckBoxState", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAAccessibilityPartyMessageHelper {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAAccessibilityPartyMessageHelper$MACheckBoxState;", OppStringUtils.EMPTY_STRING, "text", OppStringUtils.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "CHECKED", "NOT_CHECKED", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MACheckBoxState {
        CHECKED("Checked"),
        NOT_CHECKED("Not Checked");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String text;

        MACheckBoxState(String str) {
            this.text = str;
        }

        @NotNull
        public static EnumEntries<MACheckBoxState> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }
    }

    @NotNull
    String createCheckboxStateMessage(@NotNull MAAccessibilityGuest focusedGuest);

    @NotNull
    String createMessageFromTemplate(@NotNull String template, @NotNull MACheckBoxState checkboxState, @NotNull String displayName, int guestPosition, int totalGuestCount);

    @NotNull
    String createMessageFromTemplateWithCount(@NotNull String template, int count);

    @NotNull
    String createSelectAllMessage(@NotNull String text, @NotNull String accessibilityText, boolean isSelected);

    @NotNull
    String createSelectionMessage(@Nullable String template, boolean isSelected, @NotNull String displayedText);
}
