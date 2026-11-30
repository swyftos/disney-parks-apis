package com.disney.wdpro.mmdp.common.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/common/mapper/MmdpPassUiModelToDigitalPassInformationMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "<init>", "()V", "map", "input", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPassUiModelToDigitalPassInformationMapper implements ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> {
    @Inject
    public MmdpPassUiModelToDigitalPassInformationMapper() {
    }

    @NotNull
    public MmdpDigitalPassInformation map(@NotNull MmdpUiPass input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new MmdpDigitalPassInformation(input.getOwner(), input.getId(), input.isActive() ? MmdpDigitalPassInformation.DigitalPassStatus.ACTIVE : MmdpDigitalPassInformation.DigitalPassStatus.SUSPENDED, input.isActive() ? MmdpDigitalPassInformation.DigitalProvisionStatus.PROVISIONED : MmdpDigitalPassInformation.DigitalProvisionStatus.NEW, input.getTheme().getThemeId());
    }
}
