package com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.d;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiIcon;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "defaultIconColor", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "needsDefaultColor", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", "toUiModel", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiIcon;Ljava/lang/String;Z)Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AvailabilityApiIconKt {
    @NotNull
    public static final d toUiModel(@Nullable AvailabilityApiIcon availabilityApiIcon, @NotNull String str, boolean z) {
        String color;
        Intrinsics.checkNotNullParameter(str, "defaultIconColor");
        if (availabilityApiIcon == null) {
            return new d.a(y.n(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING), str);
        }
        String type = availabilityApiIcon.getType();
        if (Intrinsics.areEqual(type, AvailabilityApiIconType.PEPTASIA.getType())) {
            int iN = y.n(availabilityApiIcon.getValue(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
            if (!z && (color = availabilityApiIcon.getColor()) != null) {
                str = color;
            }
            return new d.a(iN, str);
        }
        if (!Intrinsics.areEqual(type, AvailabilityApiIconType.URL.getType())) {
            return new d.a(y.n(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING), str);
        }
        String value = availabilityApiIcon.getValue();
        if (value == null) {
            value = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return new d.b(value, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
    }
}
