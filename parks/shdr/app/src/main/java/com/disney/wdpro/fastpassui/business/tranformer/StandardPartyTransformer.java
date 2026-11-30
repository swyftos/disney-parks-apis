package com.disney.wdpro.fastpassui.business.tranformer;

import com.disney.wdpro.fastpassui.business.model.StandardPartyResponse;
import com.disney.wdpro.fastpassui.model.StandardParty;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class StandardPartyTransformer {
    private StandardPartyTransformer() {
    }

    private static Function<StandardPartyResponse, StandardParty> getTransformStandardPartyFunction() {
        return new Function<StandardPartyResponse, StandardParty>() { // from class: com.disney.wdpro.fastpassui.business.tranformer.StandardPartyTransformer.1
            @Override // com.google.common.base.Function
            public StandardParty apply(StandardPartyResponse standardPartyResponse) {
                Preconditions.checkNotNull(standardPartyResponse, TransformerConstants.Error.SERVER_INPUT_SHOULD_NOT_BE_NULL);
                return new StandardParty(ExperienceTransformer.transformExperience(standardPartyResponse), FluentIterable.from(standardPartyResponse.getPartyGuests()).transform(StandardEntitlementTransformer.getTransformStandardEntitlementFunction()).toList(), standardPartyResponse.getParkId(), standardPartyResponse.getOperationalDate(), standardPartyResponse.getShowTime(), standardPartyResponse.getStartDateTime(), standardPartyResponse.getEndDateTime(), standardPartyResponse.isBonus(), standardPartyResponse.getShowTime(), standardPartyResponse.getShowEndTime());
            }
        };
    }

    public static List<StandardParty> transformStandardParties(List<StandardPartyResponse> list) {
        return list != null ? FluentIterable.from(list).transform(getTransformStandardPartyFunction()).toList() : Collections.EMPTY_LIST;
    }
}
