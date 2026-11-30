package com.disney.wdpro.mmdp.data.endpoints.mappers;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.services.models.PassBody;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/endpoints/mappers/MmdpDigitalPassInformationToPassBodyRequestMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lcom/disney/wdpro/mmdp/services/models/PassBody;", "<init>", "()V", "map", "input", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDigitalPassInformationToPassBodyRequestMapper implements ModelMapper<MmdpDigitalPassInformation, PassBody> {
    @Inject
    public MmdpDigitalPassInformationToPassBodyRequestMapper() {
    }

    @Nullable
    public PassBody map(@NotNull MmdpDigitalPassInformation input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.getThemeId() == null) {
            return null;
        }
        return new PassBody(input.getPassId(), input.getThemeId());
    }
}
