package com.disney.wdpro.dinecheckin.service.manager.reservation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/service/manager/reservation/DiningReservationWalkUpCard;", "", "locationName", "", "waitTime", "timeAdded", "cancelDeepLink", "ctaDisplayText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocationName", "()Ljava/lang/String;", "getWaitTime", "getTimeAdded", "getCancelDeepLink", "getCtaDisplayText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiningReservationWalkUpCard {
    public static final int $stable = 0;

    @NotNull
    private final String cancelDeepLink;

    @NotNull
    private final String ctaDisplayText;

    @NotNull
    private final String locationName;

    @NotNull
    private final String timeAdded;

    @NotNull
    private final String waitTime;

    public DiningReservationWalkUpCard(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "locationName");
        Intrinsics.checkNotNullParameter(str2, "waitTime");
        Intrinsics.checkNotNullParameter(str3, "timeAdded");
        Intrinsics.checkNotNullParameter(str4, "cancelDeepLink");
        Intrinsics.checkNotNullParameter(str5, "ctaDisplayText");
        this.locationName = str;
        this.waitTime = str2;
        this.timeAdded = str3;
        this.cancelDeepLink = str4;
        this.ctaDisplayText = str5;
    }

    @NotNull
    public final String getCancelDeepLink() {
        return this.cancelDeepLink;
    }

    @NotNull
    public final String getCtaDisplayText() {
        return this.ctaDisplayText;
    }

    @NotNull
    public final String getLocationName() {
        return this.locationName;
    }

    @NotNull
    public final String getTimeAdded() {
        return this.timeAdded;
    }

    @NotNull
    public final String getWaitTime() {
        return this.waitTime;
    }
}
