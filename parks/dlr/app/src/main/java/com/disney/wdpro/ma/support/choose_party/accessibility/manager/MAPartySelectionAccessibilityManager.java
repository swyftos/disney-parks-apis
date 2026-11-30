package com.disney.wdpro.ma.support.choose_party.accessibility.manager;

import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u001c\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/manager/MAPartySelectionAccessibilityManager;", OppStringUtils.EMPTY_STRING, "setNextGuestToFocus", OppStringUtils.EMPTY_STRING, "guestId", OppStringUtils.EMPTY_STRING, "getAccessibilityFocusId", "getAccessibilityMessage", "tappedGuest", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "template", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAPartySelectionAccessibilityManager {
    @NotNull
    String getAccessibilityFocusId();

    @NotNull
    String getAccessibilityMessage(@Nullable MAAccessibilityGuest tappedGuest, @Nullable String template);

    void setNextGuestToFocus(@NotNull String guestId);
}
