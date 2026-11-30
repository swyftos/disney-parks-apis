package com.disney.wdpro.ma.das.services.models.response;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002&'BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JO\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3;", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "type", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$Type;", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "showTimeSchedule", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "experienceEndsBeforeParkClose", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$Type;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;Z)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$Type;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "getShowTimeSchedule", "()Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "getExperienceEndsBeforeParkClose", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "Type", "ShowTimeSchedule", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SingleExperienceAvailabilityResponseV3 {

    @Nullable
    private final LocalDateTime endDateTime;
    private final boolean experienceEndsBeforeParkClose;

    @Nullable
    private final String id;

    @Nullable
    private final ShowTimeSchedule showTimeSchedule;

    @Nullable
    private final LocalDateTime startDateTime;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", _UrlKt.FRAGMENT_ENCODE_SET, "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShowTimeSchedule {

        @NotNull
        private final LocalDateTime endDateTime;

        @NotNull
        private final LocalDateTime startDateTime;

        public ShowTimeSchedule(@NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
            this.startDateTime = localDateTime;
            this.endDateTime = localDateTime2;
        }

        public static /* synthetic */ ShowTimeSchedule copy$default(ShowTimeSchedule showTimeSchedule, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                localDateTime = showTimeSchedule.startDateTime;
            }
            if ((i & 2) != 0) {
                localDateTime2 = showTimeSchedule.endDateTime;
            }
            return showTimeSchedule.copy(localDateTime, localDateTime2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final ShowTimeSchedule copy(@NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime) {
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new ShowTimeSchedule(startDateTime, endDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowTimeSchedule)) {
                return false;
            }
            ShowTimeSchedule showTimeSchedule = (ShowTimeSchedule) other;
            return Intrinsics.areEqual(this.startDateTime, showTimeSchedule.startDateTime) && Intrinsics.areEqual(this.endDateTime, showTimeSchedule.endDateTime);
        }

        @NotNull
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (this.startDateTime.hashCode() * 31) + this.endDateTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowTimeSchedule(startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$Type;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public SingleExperienceAvailabilityResponseV3(@Nullable String str, @Nullable Type type, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable ShowTimeSchedule showTimeSchedule, boolean z) {
        this.id = str;
        this.type = type;
        this.startDateTime = localDateTime;
        this.endDateTime = localDateTime2;
        this.showTimeSchedule = showTimeSchedule;
        this.experienceEndsBeforeParkClose = z;
    }

    public static /* synthetic */ SingleExperienceAvailabilityResponseV3 copy$default(SingleExperienceAvailabilityResponseV3 singleExperienceAvailabilityResponseV3, String str, Type type, LocalDateTime localDateTime, LocalDateTime localDateTime2, ShowTimeSchedule showTimeSchedule, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = singleExperienceAvailabilityResponseV3.id;
        }
        if ((i & 2) != 0) {
            type = singleExperienceAvailabilityResponseV3.type;
        }
        if ((i & 4) != 0) {
            localDateTime = singleExperienceAvailabilityResponseV3.startDateTime;
        }
        if ((i & 8) != 0) {
            localDateTime2 = singleExperienceAvailabilityResponseV3.endDateTime;
        }
        if ((i & 16) != 0) {
            showTimeSchedule = singleExperienceAvailabilityResponseV3.showTimeSchedule;
        }
        if ((i & 32) != 0) {
            z = singleExperienceAvailabilityResponseV3.experienceEndsBeforeParkClose;
        }
        ShowTimeSchedule showTimeSchedule2 = showTimeSchedule;
        boolean z2 = z;
        return singleExperienceAvailabilityResponseV3.copy(str, type, localDateTime, localDateTime2, showTimeSchedule2, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ShowTimeSchedule getShowTimeSchedule() {
        return this.showTimeSchedule;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @NotNull
    public final SingleExperienceAvailabilityResponseV3 copy(@Nullable String id, @Nullable Type type, @Nullable LocalDateTime startDateTime, @Nullable LocalDateTime endDateTime, @Nullable ShowTimeSchedule showTimeSchedule, boolean experienceEndsBeforeParkClose) {
        return new SingleExperienceAvailabilityResponseV3(id, type, startDateTime, endDateTime, showTimeSchedule, experienceEndsBeforeParkClose);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleExperienceAvailabilityResponseV3)) {
            return false;
        }
        SingleExperienceAvailabilityResponseV3 singleExperienceAvailabilityResponseV3 = (SingleExperienceAvailabilityResponseV3) other;
        return Intrinsics.areEqual(this.id, singleExperienceAvailabilityResponseV3.id) && this.type == singleExperienceAvailabilityResponseV3.type && Intrinsics.areEqual(this.startDateTime, singleExperienceAvailabilityResponseV3.startDateTime) && Intrinsics.areEqual(this.endDateTime, singleExperienceAvailabilityResponseV3.endDateTime) && Intrinsics.areEqual(this.showTimeSchedule, singleExperienceAvailabilityResponseV3.showTimeSchedule) && this.experienceEndsBeforeParkClose == singleExperienceAvailabilityResponseV3.experienceEndsBeforeParkClose;
    }

    @Nullable
    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final ShowTimeSchedule getShowTimeSchedule() {
        return this.showTimeSchedule;
    }

    @Nullable
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        int iHashCode2 = (iHashCode + (type == null ? 0 : type.hashCode())) * 31;
        LocalDateTime localDateTime = this.startDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.endDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        ShowTimeSchedule showTimeSchedule = this.showTimeSchedule;
        return ((iHashCode4 + (showTimeSchedule != null ? showTimeSchedule.hashCode() : 0)) * 31) + Boolean.hashCode(this.experienceEndsBeforeParkClose);
    }

    @NotNull
    public String toString() {
        return "SingleExperienceAvailabilityResponseV3(id=" + this.id + ", type=" + this.type + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", showTimeSchedule=" + this.showTimeSchedule + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ")";
    }
}
