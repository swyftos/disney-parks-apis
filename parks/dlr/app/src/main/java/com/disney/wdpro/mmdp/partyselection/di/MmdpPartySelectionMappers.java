package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.mapper.MmdpMmdpDigitalPassInformationToPassUiModelMapper;
import com.disney.wdpro.mmdp.common.mapper.MmdpPassUiModelToDigitalPassInformationMapper;
import com.disney.wdpro.mmdp.common.mapper.MmdpUiPassToAnalyticsPassMapper;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ#\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\b\u001a\u00020\rH\u0001¢\u0006\u0002\b\u000eJ!\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\b\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionMappers;", "", "<init>", "()V", "provideMmdpUiPassToAnalyticsPassMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "Lcom/disney/wdpro/mmdp/common/analytics/model/MmdpAnalyticsPass;", "mapper", "Lcom/disney/wdpro/mmdp/common/mapper/MmdpUiPassToAnalyticsPassMapper;", "provideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_release", "provideUiPassMapper", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lcom/disney/wdpro/mmdp/common/mapper/MmdpMmdpDigitalPassInformationToPassUiModelMapper;", "provideUiPassMapper$mmdp_lib_release", "provideUiPassToMmdpDigitalPassInformationMapper", "Lcom/disney/wdpro/mmdp/common/mapper/MmdpPassUiModelToDigitalPassInformationMapper;", "provideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_release", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPartySelectionMappers {
    @NotNull
    public final ModelMapper<MmdpUiPass, MmdpAnalyticsPass> provideMmdpUiPassToAnalyticsPassMapper$mmdp_lib_release(@NotNull MmdpUiPassToAnalyticsPassMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> provideUiPassMapper$mmdp_lib_release(@NotNull MmdpMmdpDigitalPassInformationToPassUiModelMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> provideUiPassToMmdpDigitalPassInformationMapper$mmdp_lib_release(@NotNull MmdpPassUiModelToDigitalPassInformationMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }
}
