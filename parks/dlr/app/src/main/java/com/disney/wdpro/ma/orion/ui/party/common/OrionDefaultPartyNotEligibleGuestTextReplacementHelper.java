package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultPartyNotEligibleGuestTextReplacementHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyNotEligibleGuestTextReplacementHelper;", "<init>", "()V", "getTooEarlyNotEligibleGuestMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "notEligibleDescription", "displayEligibleAfter", "", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDefaultPartyNotEligibleGuestTextReplacementHelper implements OrionPartyNotEligibleGuestTextReplacementHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String TIME = "{time}";

    @Inject
    public OrionDefaultPartyNotEligibleGuestTextReplacementHelper() {
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyNotEligibleGuestTextReplacementHelper
    @NotNull
    public TextWithAccessibility getTooEarlyNotEligibleGuestMessage(@NotNull TextWithAccessibility notEligibleDescription, @NotNull String displayEligibleAfter) {
        Intrinsics.checkNotNullParameter(notEligibleDescription, "notEligibleDescription");
        Intrinsics.checkNotNullParameter(displayEligibleAfter, "displayEligibleAfter");
        return new TextWithAccessibility(StringsKt.replace$default(notEligibleDescription.getText(), TIME, displayEligibleAfter, false, 4, (Object) null), StringsKt.replace$default(notEligibleDescription.getAccessibilityText(), TIME, displayEligibleAfter, false, 4, (Object) null));
    }
}
