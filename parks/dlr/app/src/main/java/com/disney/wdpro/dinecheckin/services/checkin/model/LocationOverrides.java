package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationOverrides;", "Ljava/io/Serializable;", "coordinates", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;", "walkUpCoordinates", "distanceInMetersWalkUpFlow", "", "distanceInMetersWalkUpFlowNow", "distanceInMetersWalkUpFlowLong", "waitTimeNowInMinutes", "waitTimeLongInMinutes", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCoordinates", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/Coordinates;", "getWalkUpCoordinates", "getDistanceInMetersWalkUpFlow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDistanceInMetersWalkUpFlowNow", "getDistanceInMetersWalkUpFlowLong", "getWaitTimeNowInMinutes", "getWaitTimeLongInMinutes", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationOverrides implements Serializable {
    public static final int $stable = 0;

    @Nullable
    private final Coordinates coordinates;

    @Nullable
    private final Integer distanceInMetersWalkUpFlow;

    @Nullable
    private final Integer distanceInMetersWalkUpFlowLong;

    @Nullable
    private final Integer distanceInMetersWalkUpFlowNow;

    @Nullable
    private final Integer waitTimeLongInMinutes;

    @Nullable
    private final Integer waitTimeNowInMinutes;

    @Nullable
    private final Coordinates walkUpCoordinates;

    public LocationOverrides(@Nullable Coordinates coordinates, @Nullable Coordinates coordinates2, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5) {
        this.coordinates = coordinates;
        this.walkUpCoordinates = coordinates2;
        this.distanceInMetersWalkUpFlow = num;
        this.distanceInMetersWalkUpFlowNow = num2;
        this.distanceInMetersWalkUpFlowLong = num3;
        this.waitTimeNowInMinutes = num4;
        this.waitTimeLongInMinutes = num5;
    }

    @Nullable
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @Nullable
    public final Integer getDistanceInMetersWalkUpFlow() {
        return this.distanceInMetersWalkUpFlow;
    }

    @Nullable
    public final Integer getDistanceInMetersWalkUpFlowLong() {
        return this.distanceInMetersWalkUpFlowLong;
    }

    @Nullable
    public final Integer getDistanceInMetersWalkUpFlowNow() {
        return this.distanceInMetersWalkUpFlowNow;
    }

    @Nullable
    public final Integer getWaitTimeLongInMinutes() {
        return this.waitTimeLongInMinutes;
    }

    @Nullable
    public final Integer getWaitTimeNowInMinutes() {
        return this.waitTimeNowInMinutes;
    }

    @Nullable
    public final Coordinates getWalkUpCoordinates() {
        return this.walkUpCoordinates;
    }

    public /* synthetic */ LocationOverrides(Coordinates coordinates, Coordinates coordinates2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coordinates, coordinates2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : num4, (i & 64) != 0 ? null : num5);
    }
}
