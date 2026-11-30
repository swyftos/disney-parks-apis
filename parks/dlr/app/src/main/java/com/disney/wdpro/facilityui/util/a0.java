package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facility.model.ExperienceInfo;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/util/a0;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/utils/q;", "bounds", "Lcom/google/android/gms/maps/model/LatLngBounds;", "c", "(Lcom/disney/wdpro/commons/utils/q;)Lcom/google/android/gms/maps/model/LatLngBounds;", "Lcom/disney/wdpro/commons/utils/p;", "latitudeLongitude", "Lcom/google/android/gms/maps/model/LatLng;", "b", "(Lcom/disney/wdpro/commons/utils/p;)Lcom/google/android/gms/maps/model/LatLng;", "Lcom/disney/wdpro/facility/model/ExperienceInfo$DefaultLocation;", "location", "", "a", "(Lcom/disney/wdpro/facility/model/ExperienceInfo$DefaultLocation;)Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a0 {

    @NotNull
    public static final a0 INSTANCE = new a0();

    private a0() {
    }

    @JvmStatic
    public static final boolean a(@Nullable ExperienceInfo.DefaultLocation location) {
        if (location == null || location.getLatitude() == null) {
            return false;
        }
        String latitude = location.getLatitude();
        Intrinsics.checkNotNull(latitude);
        if (latitude.length() <= 0 || location.getLongitude() == null) {
            return false;
        }
        String longitude = location.getLongitude();
        Intrinsics.checkNotNull(longitude);
        return longitude.length() > 0;
    }

    @JvmStatic
    @NotNull
    public static final LatLng b(@NotNull com.disney.wdpro.commons.utils.p latitudeLongitude) {
        Intrinsics.checkNotNullParameter(latitudeLongitude, "latitudeLongitude");
        return new LatLng(latitudeLongitude.getLatitude(), latitudeLongitude.getLongitude());
    }

    @JvmStatic
    @NotNull
    public static final LatLngBounds c(@NotNull com.disney.wdpro.commons.utils.q bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        com.disney.wdpro.commons.utils.p pVarC = bounds.c();
        Intrinsics.checkNotNullExpressionValue(pVarC, "getNortheast(...)");
        LatLngBounds.Builder builderInclude = builder.include(b(pVarC));
        com.disney.wdpro.commons.utils.p pVarD = bounds.d();
        Intrinsics.checkNotNullExpressionValue(pVarD, "getSouthwest(...)");
        LatLngBounds latLngBoundsBuild = builderInclude.include(b(pVarD)).build();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
        return latLngBoundsBuild;
    }
}
