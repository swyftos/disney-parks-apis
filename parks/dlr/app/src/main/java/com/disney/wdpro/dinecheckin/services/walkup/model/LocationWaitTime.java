package com.disney.wdpro.dinecheckin.services.walkup.model;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cBO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "Ljava/io/Serializable;", "partySize", "", "locationId", "", "locationName", "siteId", "waitTimeMin", "waitTimeMax", "quotedWaitTime", "roundedWaitTime", EventConstantsKt.CHECK_IN_STATUS, "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime$Status;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime$Status;)V", "getPartySize", "()I", "getLocationId", "()Ljava/lang/String;", "getLocationName", "getSiteId", "getWaitTimeMin", "getWaitTimeMax", "getQuotedWaitTime", "getRoundedWaitTime", "getStatus", "()Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime$Status;", WalkUpAnalyticsHelper.WALK_UP_STATUS, "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationWaitTime implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String locationId;

    @NotNull
    private final String locationName;
    private final int partySize;
    private final int quotedWaitTime;
    private final int roundedWaitTime;

    @NotNull
    private final String siteId;

    @NotNull
    private final Status status;
    private final int waitTimeMax;
    private final int waitTimeMin;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Capacity", "Operating", "Disabled", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Status {
        Capacity,
        Operating,
        Disabled;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public LocationWaitTime(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2, int i3, int i4, int i5, @NotNull Status status) {
        Intrinsics.checkNotNullParameter(str, "locationId");
        Intrinsics.checkNotNullParameter(str2, "locationName");
        Intrinsics.checkNotNullParameter(str3, "siteId");
        Intrinsics.checkNotNullParameter(status, EventConstantsKt.CHECK_IN_STATUS);
        this.partySize = i;
        this.locationId = str;
        this.locationName = str2;
        this.siteId = str3;
        this.waitTimeMin = i2;
        this.waitTimeMax = i3;
        this.quotedWaitTime = i4;
        this.roundedWaitTime = i5;
        this.status = status;
    }

    @NotNull
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    public final String getLocationName() {
        return this.locationName;
    }

    public final int getPartySize() {
        return this.partySize;
    }

    public final int getQuotedWaitTime() {
        return this.quotedWaitTime;
    }

    public final int getRoundedWaitTime() {
        return this.roundedWaitTime;
    }

    @NotNull
    public final String getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    public final int getWaitTimeMax() {
        return this.waitTimeMax;
    }

    public final int getWaitTimeMin() {
        return this.waitTimeMin;
    }
}
