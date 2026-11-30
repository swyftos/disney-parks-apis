package com.disney.wdpro.ma.support.choose_party.accessibility.helper;

import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAGuestAccessibilityFocusHelper;", OppStringUtils.EMPTY_STRING, "getNextGuestIdToFocus", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "guestId", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAGuestAccessibilityFocusHelper {
    @Nullable
    MAAccessibilityGuest getNextGuestIdToFocus(@NotNull String guestId);
}
