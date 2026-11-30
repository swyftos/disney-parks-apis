package com.disney.wdpro.transportation.car_finder_ui.util;

import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getHeader", "(Lcom/disney/wdpro/support/activities/f;)Lcom/disney/wdpro/support/widget/SnowballHeader;", "car-locator-ui_release"}, k = 2, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class HeaderExtensionsKt {
    @NotNull
    public static final SnowballHeader getHeader(@NotNull com.disney.wdpro.support.activities.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        SnowballHeader snowballHeaderFindViewById = fVar.findViewById(h80.g.toolbar);
        Intrinsics.checkNotNullExpressionValue(snowballHeaderFindViewById, "findViewById(...)");
        return snowballHeaderFindViewById;
    }
}
