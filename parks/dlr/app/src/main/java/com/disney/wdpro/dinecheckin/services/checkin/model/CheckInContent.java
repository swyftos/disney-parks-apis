package com.disney.wdpro.dinecheckin.services.checkin.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017¨\u0006("}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInContent;", "Ljava/io/Serializable;", "checkinDisabledText", "", "checkinDisabledTitle", "checkinDisabledSectionTitle", "locationServicesTurnedOffText", "locationServicesTurnedOffTitle", "locationServicesTurnedOffSectionTitle", "distanceInMetersMessageText", "distanceInMetersMessageTitle", "alreadyCheckedinMessageTitle", "alreadyCheckedinMessageText", "tableIsReadyMessageTitle", "tableIsReadyMessageText", "checkinOutOfWindowText", "checkinWithinWindowText", "checkinWithinWindowOutOfRangeText", "checkinLateWindowText", "unableToModifyCancelReservationText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCheckinDisabledText", "()Ljava/lang/String;", "getCheckinDisabledTitle", "getCheckinDisabledSectionTitle", "getLocationServicesTurnedOffText", "getLocationServicesTurnedOffTitle", "getLocationServicesTurnedOffSectionTitle", "getDistanceInMetersMessageText", "getDistanceInMetersMessageTitle", "getAlreadyCheckedinMessageTitle", "getAlreadyCheckedinMessageText", "getTableIsReadyMessageTitle", "getTableIsReadyMessageText", "getCheckinOutOfWindowText", "getCheckinWithinWindowText", "getCheckinWithinWindowOutOfRangeText", "getCheckinLateWindowText", "getUnableToModifyCancelReservationText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInContent implements Serializable {
    public static final int $stable = 0;

    @NotNull
    private final String alreadyCheckedinMessageText;

    @NotNull
    private final String alreadyCheckedinMessageTitle;

    @NotNull
    private final String checkinDisabledSectionTitle;

    @NotNull
    private final String checkinDisabledText;

    @NotNull
    private final String checkinDisabledTitle;

    @NotNull
    private final String checkinLateWindowText;

    @NotNull
    private final String checkinOutOfWindowText;

    @NotNull
    private final String checkinWithinWindowOutOfRangeText;

    @NotNull
    private final String checkinWithinWindowText;

    @NotNull
    private final String distanceInMetersMessageText;

    @NotNull
    private final String distanceInMetersMessageTitle;

    @NotNull
    private final String locationServicesTurnedOffSectionTitle;

    @NotNull
    private final String locationServicesTurnedOffText;

    @NotNull
    private final String locationServicesTurnedOffTitle;

    @NotNull
    private final String tableIsReadyMessageText;

    @NotNull
    private final String tableIsReadyMessageTitle;

    @NotNull
    private final String unableToModifyCancelReservationText;

    public CheckInContent(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17) {
        Intrinsics.checkNotNullParameter(str, "checkinDisabledText");
        Intrinsics.checkNotNullParameter(str2, "checkinDisabledTitle");
        Intrinsics.checkNotNullParameter(str3, "checkinDisabledSectionTitle");
        Intrinsics.checkNotNullParameter(str4, "locationServicesTurnedOffText");
        Intrinsics.checkNotNullParameter(str5, "locationServicesTurnedOffTitle");
        Intrinsics.checkNotNullParameter(str6, "locationServicesTurnedOffSectionTitle");
        Intrinsics.checkNotNullParameter(str7, "distanceInMetersMessageText");
        Intrinsics.checkNotNullParameter(str8, "distanceInMetersMessageTitle");
        Intrinsics.checkNotNullParameter(str9, "alreadyCheckedinMessageTitle");
        Intrinsics.checkNotNullParameter(str10, "alreadyCheckedinMessageText");
        Intrinsics.checkNotNullParameter(str11, "tableIsReadyMessageTitle");
        Intrinsics.checkNotNullParameter(str12, "tableIsReadyMessageText");
        Intrinsics.checkNotNullParameter(str13, "checkinOutOfWindowText");
        Intrinsics.checkNotNullParameter(str14, "checkinWithinWindowText");
        Intrinsics.checkNotNullParameter(str15, "checkinWithinWindowOutOfRangeText");
        Intrinsics.checkNotNullParameter(str16, "checkinLateWindowText");
        Intrinsics.checkNotNullParameter(str17, "unableToModifyCancelReservationText");
        this.checkinDisabledText = str;
        this.checkinDisabledTitle = str2;
        this.checkinDisabledSectionTitle = str3;
        this.locationServicesTurnedOffText = str4;
        this.locationServicesTurnedOffTitle = str5;
        this.locationServicesTurnedOffSectionTitle = str6;
        this.distanceInMetersMessageText = str7;
        this.distanceInMetersMessageTitle = str8;
        this.alreadyCheckedinMessageTitle = str9;
        this.alreadyCheckedinMessageText = str10;
        this.tableIsReadyMessageTitle = str11;
        this.tableIsReadyMessageText = str12;
        this.checkinOutOfWindowText = str13;
        this.checkinWithinWindowText = str14;
        this.checkinWithinWindowOutOfRangeText = str15;
        this.checkinLateWindowText = str16;
        this.unableToModifyCancelReservationText = str17;
    }

    @NotNull
    public final String getAlreadyCheckedinMessageText() {
        return this.alreadyCheckedinMessageText;
    }

    @NotNull
    public final String getAlreadyCheckedinMessageTitle() {
        return this.alreadyCheckedinMessageTitle;
    }

    @NotNull
    public final String getCheckinDisabledSectionTitle() {
        return this.checkinDisabledSectionTitle;
    }

    @NotNull
    public final String getCheckinDisabledText() {
        return this.checkinDisabledText;
    }

    @NotNull
    public final String getCheckinDisabledTitle() {
        return this.checkinDisabledTitle;
    }

    @NotNull
    public final String getCheckinLateWindowText() {
        return this.checkinLateWindowText;
    }

    @NotNull
    public final String getCheckinOutOfWindowText() {
        return this.checkinOutOfWindowText;
    }

    @NotNull
    public final String getCheckinWithinWindowOutOfRangeText() {
        return this.checkinWithinWindowOutOfRangeText;
    }

    @NotNull
    public final String getCheckinWithinWindowText() {
        return this.checkinWithinWindowText;
    }

    @NotNull
    public final String getDistanceInMetersMessageText() {
        return this.distanceInMetersMessageText;
    }

    @NotNull
    public final String getDistanceInMetersMessageTitle() {
        return this.distanceInMetersMessageTitle;
    }

    @NotNull
    public final String getLocationServicesTurnedOffSectionTitle() {
        return this.locationServicesTurnedOffSectionTitle;
    }

    @NotNull
    public final String getLocationServicesTurnedOffText() {
        return this.locationServicesTurnedOffText;
    }

    @NotNull
    public final String getLocationServicesTurnedOffTitle() {
        return this.locationServicesTurnedOffTitle;
    }

    @NotNull
    public final String getTableIsReadyMessageText() {
        return this.tableIsReadyMessageText;
    }

    @NotNull
    public final String getTableIsReadyMessageTitle() {
        return this.tableIsReadyMessageTitle;
    }

    @NotNull
    public final String getUnableToModifyCancelReservationText() {
        return this.unableToModifyCancelReservationText;
    }
}
