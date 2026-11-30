package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInDetails;", "Ljava/io/Serializable;", "distanceInMeters", "", "distanceInMetersMessage", "", "distanceInMetersMessageTitle", "locationServiceOffMessage", "checkinEnabled", "", "checkinMessage", "checkinTitle", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getDistanceInMeters", "()I", "getDistanceInMetersMessage", "()Ljava/lang/String;", "getDistanceInMetersMessageTitle", "getLocationServiceOffMessage", "getCheckinEnabled", "()Z", "getCheckinMessage", "getCheckinTitle", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInDetails implements Serializable {
    public static final int $stable = 0;
    private final boolean checkinEnabled;

    @NotNull
    private final String checkinMessage;

    @Nullable
    private final String checkinTitle;
    private final int distanceInMeters;

    @NotNull
    private final String distanceInMetersMessage;

    @NotNull
    private final String distanceInMetersMessageTitle;

    @NotNull
    private final String locationServiceOffMessage;

    public CheckInDetails(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, "distanceInMetersMessage");
        Intrinsics.checkNotNullParameter(str2, "distanceInMetersMessageTitle");
        Intrinsics.checkNotNullParameter(str3, "locationServiceOffMessage");
        Intrinsics.checkNotNullParameter(str4, "checkinMessage");
        this.distanceInMeters = i;
        this.distanceInMetersMessage = str;
        this.distanceInMetersMessageTitle = str2;
        this.locationServiceOffMessage = str3;
        this.checkinEnabled = z;
        this.checkinMessage = str4;
        this.checkinTitle = str5;
    }

    public final boolean getCheckinEnabled() {
        return this.checkinEnabled;
    }

    @NotNull
    public final String getCheckinMessage() {
        return this.checkinMessage;
    }

    @Nullable
    public final String getCheckinTitle() {
        return this.checkinTitle;
    }

    public final int getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @NotNull
    public final String getDistanceInMetersMessage() {
        return this.distanceInMetersMessage;
    }

    @NotNull
    public final String getDistanceInMetersMessageTitle() {
        return this.distanceInMetersMessageTitle;
    }

    @NotNull
    public final String getLocationServiceOffMessage() {
        return this.locationServiceOffMessage;
    }
}
