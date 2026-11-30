package com.disney.wdpro.fastpassui.business.tranformer;

import com.disney.wdpro.fastpassui.business.model.PartyGuestResponse;
import com.disney.wdpro.fastpassui.model.PartyMember;
import com.disney.wdpro.fastpassui.model.StandardEntitlement;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class StandardEntitlementTransformer {
    private StandardEntitlementTransformer() {
    }

    public static Function<PartyGuestResponse, StandardEntitlement> getTransformStandardEntitlementFunction() {
        return new Function<PartyGuestResponse, StandardEntitlement>() { // from class: com.disney.wdpro.fastpassui.business.tranformer.StandardEntitlementTransformer.1
            @Override // com.google.common.base.Function
            public StandardEntitlement apply(PartyGuestResponse partyGuestResponse) {
                Preconditions.checkNotNull(partyGuestResponse, TransformerConstants.Error.SERVER_INPUT_SHOULD_NOT_BE_NULL);
                return new StandardEntitlement(partyGuestResponse.getEntitlementId(), new PartyMember(partyGuestResponse.getGuestId()), partyGuestResponse.getStatus(), partyGuestResponse.isCanModify(), partyGuestResponse.isCanCancel());
            }
        };
    }
}
