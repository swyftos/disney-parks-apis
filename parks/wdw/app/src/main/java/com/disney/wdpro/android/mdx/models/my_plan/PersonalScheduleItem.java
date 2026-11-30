package com.disney.wdpro.android.mdx.models.my_plan;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/android/mdx/models/my_plan/PersonalScheduleItem;", "", "endDateTime", "", "reservationSource", "source", "startDateTime", "status", PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_TYPE, "Lcom/disney/wdpro/android/mdx/models/my_plan/Type;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/android/mdx/models/my_plan/Type;)V", "getEndDateTime", "()Ljava/lang/String;", "getReservationSource", "getSource", "getStartDateTime", "getStatus", "getType", "()Lcom/disney/wdpro/android/mdx/models/my_plan/Type;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PersonalScheduleItem {

    @NotNull
    private final String endDateTime;

    @NotNull
    private final String reservationSource;

    @NotNull
    private final String source;

    @NotNull
    private final String startDateTime;

    @NotNull
    private final String status;

    @NotNull
    private final Type type;

    public PersonalScheduleItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(str, "endDateTime");
        Intrinsics.checkNotNullParameter(str2, "reservationSource");
        Intrinsics.checkNotNullParameter(str3, "source");
        Intrinsics.checkNotNullParameter(str4, "startDateTime");
        Intrinsics.checkNotNullParameter(str5, "status");
        Intrinsics.checkNotNullParameter(type, PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_TYPE);
        this.endDateTime = str;
        this.reservationSource = str2;
        this.source = str3;
        this.startDateTime = str4;
        this.status = str5;
        this.type = type;
    }

    public static /* synthetic */ PersonalScheduleItem copy$default(PersonalScheduleItem personalScheduleItem, String str, String str2, String str3, String str4, String str5, Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personalScheduleItem.endDateTime;
        }
        if ((i & 2) != 0) {
            str2 = personalScheduleItem.reservationSource;
        }
        if ((i & 4) != 0) {
            str3 = personalScheduleItem.source;
        }
        if ((i & 8) != 0) {
            str4 = personalScheduleItem.startDateTime;
        }
        if ((i & 16) != 0) {
            str5 = personalScheduleItem.status;
        }
        if ((i & 32) != 0) {
            type = personalScheduleItem.type;
        }
        String str6 = str5;
        Type type2 = type;
        return personalScheduleItem.copy(str, str2, str3, str4, str6, type2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReservationSource() {
        return this.reservationSource;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final PersonalScheduleItem copy(@NotNull String endDateTime, @NotNull String reservationSource, @NotNull String source, @NotNull String startDateTime, @NotNull String status, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
        Intrinsics.checkNotNullParameter(reservationSource, "reservationSource");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_TYPE);
        return new PersonalScheduleItem(endDateTime, reservationSource, source, startDateTime, status, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalScheduleItem)) {
            return false;
        }
        PersonalScheduleItem personalScheduleItem = (PersonalScheduleItem) other;
        return Intrinsics.areEqual(this.endDateTime, personalScheduleItem.endDateTime) && Intrinsics.areEqual(this.reservationSource, personalScheduleItem.reservationSource) && Intrinsics.areEqual(this.source, personalScheduleItem.source) && Intrinsics.areEqual(this.startDateTime, personalScheduleItem.startDateTime) && Intrinsics.areEqual(this.status, personalScheduleItem.status) && Intrinsics.areEqual(this.type, personalScheduleItem.type);
    }

    @NotNull
    public final String getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final String getReservationSource() {
        return this.reservationSource;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final String getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.endDateTime.hashCode() * 31) + this.reservationSource.hashCode()) * 31) + this.source.hashCode()) * 31) + this.startDateTime.hashCode()) * 31) + this.status.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "PersonalScheduleItem(endDateTime=" + this.endDateTime + ", reservationSource=" + this.reservationSource + ", source=" + this.source + ", startDateTime=" + this.startDateTime + ", status=" + this.status + ", type=" + this.type + ")";
    }
}
