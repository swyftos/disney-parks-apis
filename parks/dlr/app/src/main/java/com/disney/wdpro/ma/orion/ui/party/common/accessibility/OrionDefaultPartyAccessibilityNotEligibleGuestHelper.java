package com.disney.wdpro.ma.orion.ui.party.common.accessibility;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionDefaultPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState$NotEligible;", "", "accessibilityText", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState$NotEligible;)Ljava/lang/String;", "displayedName", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "eligibilityState", "", "position", "totalCount", "createAccessibilityMessage", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;II)Ljava/lang/String;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDefaultPartyAccessibilityNotEligibleGuestHelper implements OrionPartyAccessibilityNotEligibleGuestHelper {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionDefaultPartyAccessibilityNotEligibleGuestHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    private final String accessibilityText(OrionPartyUIModel.OrionEligibilityState.NotEligible notEligible) {
        return notEligible.getMessage().getAccessibilityText().length() > 0 ? notEligible.getMessage().getAccessibilityText() : notEligible.getMessage().getText();
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper
    @NotNull
    public String createAccessibilityMessage(@NotNull String displayedName, @NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState, int position, int totalCount) {
        String strAccessibilityText;
        Intrinsics.checkNotNullParameter(displayedName, "displayedName");
        Intrinsics.checkNotNullParameter(eligibilityState, "eligibilityState");
        if (eligibilityState instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible) {
            strAccessibilityText = accessibilityText((OrionPartyUIModel.OrionEligibilityState.NotEligible) eligibilityState);
        } else {
            this.crashHelper.recordHandledException(new IllegalStateException("Should be an OrionEligibilityState of NotEligible, but it is: " + eligibilityState));
            strAccessibilityText = "";
        }
        return displayedName + " \n" + strAccessibilityText + ", " + position + " of " + totalCount;
    }
}
