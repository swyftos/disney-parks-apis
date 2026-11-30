package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsPartyCommonTextReplacementHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "<init>", "()V", "getSelectedGuestsSectionTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "titleContent", "selectedCount", "", "accessibilityEligibleGuestHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsPartyCommonTextReplacementHelper implements OrionPartyCommonTextReplacementHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String PARTY = "{partyCount}";

    @Inject
    public OrionFlexModsPartyCommonTextReplacementHelper() {
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper
    @NotNull
    public TextWithAccessibility getSelectedGuestsSectionTitle(@NotNull TextWithAccessibility titleContent, int selectedCount, @NotNull OrionPartyAccessibilityEligibleGuestHelper accessibilityEligibleGuestHelper) {
        Intrinsics.checkNotNullParameter(titleContent, "titleContent");
        Intrinsics.checkNotNullParameter(accessibilityEligibleGuestHelper, "accessibilityEligibleGuestHelper");
        return new TextWithAccessibility(StringsKt.replace$default(titleContent.getText(), PARTY, String.valueOf(selectedCount), false, 4, (Object) null), accessibilityEligibleGuestHelper.getSelectedGuestsTitleMessage(titleContent, selectedCount));
    }
}
