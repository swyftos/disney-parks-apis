package com.disney.wdpro.ma.orion.domain.repositories.common.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.domain.repositories.common.model.OrionCommonScreenContent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/common/mapper/OrionUserEligibilityGateErrorsMapper;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/model/OrionCommonScreenContent$OrionUserEligibilityGateErrors;", "eligibilityError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionUserEligibilityGateErrorsMapper {
    @Inject
    public OrionUserEligibilityGateErrorsMapper() {
    }

    @NotNull
    public final OrionCommonScreenContent.OrionUserEligibilityGateErrors invoke(@NotNull OrionCommonScreenContentV2.OrionUserEligibilityGateErrors eligibilityError) {
        Intrinsics.checkNotNullParameter(eligibilityError, "eligibilityError");
        return new OrionCommonScreenContent.OrionUserEligibilityGateErrors(new OrionGateErrorContentMapper().invoke(eligibilityError.getUserIsUnderAge()), new OrionGateErrorContentMapper().invoke(eligibilityError.getUserIsInWrongCountry()));
    }
}
