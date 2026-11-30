package com.disney.wdpro.magicble.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/magicble/common/MbleGeofence;", "", "regionId", "", "lat", "", "lon", "radius", "", "<init>", "(Ljava/lang/String;DDJ)V", "getRegionId", "()Ljava/lang/String;", "getLat", "()D", "getLon", "getRadius", "()J", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleGeofence {
    private final double lat;
    private final double lon;
    private final long radius;

    @NotNull
    private final String regionId;

    public MbleGeofence(@NotNull String str, double d, double d2, long j) {
        Intrinsics.checkNotNullParameter(str, "regionId");
        this.regionId = str;
        this.lat = d;
        this.lon = d2;
        this.radius = j;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLon() {
        return this.lon;
    }

    public final long getRadius() {
        return this.radius;
    }

    @NotNull
    public final String getRegionId() {
        return this.regionId;
    }
}
