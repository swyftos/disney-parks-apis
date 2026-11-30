package com.disney.wdpro.fnb.commons.compose.ui.components.location.utils;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isPark", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HomeScreenExtKt {
    public static final boolean isPark(@NotNull Facility.FacilityDataType facilityDataType) {
        Intrinsics.checkNotNullParameter(facilityDataType, "<this>");
        return facilityDataType == Facility.FacilityDataType.THEME_PARK || facilityDataType == Facility.FacilityDataType.WATER_PARK;
    }
}
