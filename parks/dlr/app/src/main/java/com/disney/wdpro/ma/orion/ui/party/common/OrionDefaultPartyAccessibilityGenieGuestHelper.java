package com.disney.wdpro.ma.orion.ui.party.common;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyAccessibilityGenieGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyAccessibilityGenieGuestHelper;", "<init>", "()V", "createAccessibilityMessage", "", "displayedName", "position", "", "totalCount", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDefaultPartyAccessibilityGenieGuestHelper implements OrionPartyAccessibilityGenieGuestHelper {
    public static final int $stable = 0;

    @Inject
    public OrionDefaultPartyAccessibilityGenieGuestHelper() {
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyAccessibilityGenieGuestHelper
    @NotNull
    public String createAccessibilityMessage(@NotNull String displayedName, int position, int totalCount) {
        Intrinsics.checkNotNullParameter(displayedName, "displayedName");
        return displayedName + ", " + position + " of " + totalCount;
    }
}
