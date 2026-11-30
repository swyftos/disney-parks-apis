package com.disney.wdpro.ma.orion.ui.party.common.analytics;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilderImpl;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder;", "<init>", "()V", "buildEVar36", "", "data", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "buildEVar104", "partySize", "", "createEVar36String", ServicesConstants.TYPE, "isPreferred", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPartyEVarBuilderImpl implements OrionPartyEVarBuilder {
    public static final int $stable = 0;

    @Inject
    public OrionPartyEVarBuilderImpl() {
    }

    private final String createEVar36String(String type, boolean isPreferred) {
        String str = isPreferred ? "custom" : OrionDeepLinkConstants.PAM_DEFAULT;
        return OrionPartyEVarBuilder.OrionEVars.E_VAR_36.getRawValue() + str + ":" + type;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder
    @NotNull
    public String buildEVar104(int partySize) {
        return OrionPartyEVarBuilder.OrionEVars.E_VAR_104.getRawValue() + partySize;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder
    @NotNull
    public String buildEVar36(@NotNull OrionPartyEVarBuilder.OrionFlowEVar36Data data) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (Intrinsics.areEqual(data, OrionPartyEVarBuilder.OrionFlowEVar36Data.GeniePurchaseEVar36Data.INSTANCE)) {
            return OrionPartyEVarBuilder.OrionEVars.E_VAR_36.getRawValue() + "standard:Other";
        }
        if (data instanceof OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data) {
            OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data flexEVar36Data = (OrionPartyEVarBuilder.OrionFlowEVar36Data.FlexEVar36Data) data;
            return createEVar36String(flexEVar36Data.getFacilityInfo().getType(), flexEVar36Data.getFacilityInfo().isPreferred());
        }
        if (!(data instanceof OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data individualEVar36Data = (OrionPartyEVarBuilder.OrionFlowEVar36Data.IndividualEVar36Data) data;
        return createEVar36String(individualEVar36Data.getFacilityInfo().getType(), individualEVar36Data.getFacilityInfo().isPreferred());
    }
}
