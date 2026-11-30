package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getWalkUpFacet", "", "Lcom/disney/wdpro/service/business/DestinationCode;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DestinationCodeExtKt {
    @NotNull
    public static final String getWalkUpFacet(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<this>");
        return Intrinsics.areEqual(destinationCode.getDestinationCode(), DestinationCode.WDW.getDestinationCode()) ? CheckInConstantsKt.WDW_FACET_ID_WALK_UP_LIST : CheckInConstantsKt.DLR_FACET_ID_WALK_UP_LIST;
    }
}
