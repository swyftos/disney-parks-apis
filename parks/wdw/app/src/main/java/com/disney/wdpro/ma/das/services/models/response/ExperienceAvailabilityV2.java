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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003Jl\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityV2;", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "type", "Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityV2$Type;", "name", "available", _UrlKt.FRAGMENT_ENCODE_SET, "nextAvailableStartDateTime", "Ljava/time/LocalDateTime;", "nextAvailableEndDateTime", "showTime", "Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "experienceEndsBeforeParkClose", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityV2$Type;Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;Z)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityV2$Type;", "getName", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNextAvailableStartDateTime", "()Ljava/time/LocalDateTime;", "getNextAvailableEndDateTime", "getShowTime", "()Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;", "getExperienceEndsBeforeParkClose", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityV2$Type;Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/das/services/models/response/SingleExperienceAvailabilityResponseV3$ShowTimeSchedule;Z)Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityV2;", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "Type", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAvailabilityV2 {

    @Nullable
    private final Boolean available;
    private final boolean experienceEndsBeforeParkClose;

    @Nullable
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final LocalDateTime nextAvailableEndDateTime;

    @Nullable
    private final LocalDateTime nextAvailableStartDateTime;

    @Nullable
    private final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTime;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailabilityV2$Type;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceAvailabilityV2(@Nullable String str, @Nullable Type type, @Nullable String str2, @Nullable Boolean bool, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2, @Nullable SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean z) {
        this.id = str;
        this.type = type;
        this.name = str2;
        this.available = bool;
        this.nextAvailableStartDateTime = localDateTime;
        this.nextAvailableEndDateTime = localDateTime2;
        this.showTime = showTimeSchedule;
        this.experienceEndsBeforeParkClose = z;
    }

    public static /* synthetic */ ExperienceAvailabilityV2 copy$default(ExperienceAvailabilityV2 experienceAvailabilityV2, String str, Type type, String str2, Boolean bool, LocalDateTime localDateTime, LocalDateTime localDateTime2, SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experienceAvailabilityV2.id;
        }
        if ((i & 2) != 0) {
            type = experienceAvailabilityV2.type;
        }
        if ((i & 4) != 0) {
            str2 = experienceAvailabilityV2.name;
        }
        if ((i & 8) != 0) {
            bool = experienceAvailabilityV2.available;
        }
        if ((i & 16) != 0) {
            localDateTime = experienceAvailabilityV2.nextAvailableStartDateTime;
        }
        if ((i & 32) != 0) {
            localDateTime2 = experienceAvailabilityV2.nextAvailableEndDateTime;
        }
        if ((i & 64) != 0) {
            showTimeSchedule = experienceAvailabilityV2.showTime;
        }
        if ((i & 128) != 0) {
            z = experienceAvailabilityV2.experienceEndsBeforeParkClose;
        }
        SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule2 = showTimeSchedule;
        boolean z2 = z;
        LocalDateTime localDateTime3 = localDateTime;
        LocalDateTime localDateTime4 = localDateTime2;
        return experienceAvailabilityV2.copy(str, type, str2, bool, localDateTime3, localDateTime4, showTimeSchedule2, z2);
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
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getNextAvailableStartDateTime() {
        return this.nextAvailableStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getNextAvailableEndDateTime() {
        return this.nextAvailableEndDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule getShowTime() {
        return this.showTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @NotNull
    public final ExperienceAvailabilityV2 copy(@Nullable String id, @Nullable Type type, @Nullable String name, @Nullable Boolean available, @Nullable LocalDateTime nextAvailableStartDateTime, @Nullable LocalDateTime nextAvailableEndDateTime, @Nullable SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTime, boolean experienceEndsBeforeParkClose) {
        return new ExperienceAvailabilityV2(id, type, name, available, nextAvailableStartDateTime, nextAvailableEndDateTime, showTime, experienceEndsBeforeParkClose);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceAvailabilityV2)) {
            return false;
        }
        ExperienceAvailabilityV2 experienceAvailabilityV2 = (ExperienceAvailabilityV2) other;
        return Intrinsics.areEqual(this.id, experienceAvailabilityV2.id) && this.type == experienceAvailabilityV2.type && Intrinsics.areEqual(this.name, experienceAvailabilityV2.name) && Intrinsics.areEqual(this.available, experienceAvailabilityV2.available) && Intrinsics.areEqual(this.nextAvailableStartDateTime, experienceAvailabilityV2.nextAvailableStartDateTime) && Intrinsics.areEqual(this.nextAvailableEndDateTime, experienceAvailabilityV2.nextAvailableEndDateTime) && Intrinsics.areEqual(this.showTime, experienceAvailabilityV2.showTime) && this.experienceEndsBeforeParkClose == experienceAvailabilityV2.experienceEndsBeforeParkClose;
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
    }

    public final boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final LocalDateTime getNextAvailableEndDateTime() {
        return this.nextAvailableEndDateTime;
    }

    @Nullable
    public final LocalDateTime getNextAvailableStartDateTime() {
        return this.nextAvailableStartDateTime;
    }

    @Nullable
    public final SingleExperienceAvailabilityResponseV3.ShowTimeSchedule getShowTime() {
        return this.showTime;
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
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.available;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        LocalDateTime localDateTime = this.nextAvailableStartDateTime;
        int iHashCode5 = (iHashCode4 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.nextAvailableEndDateTime;
        int iHashCode6 = (iHashCode5 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        SingleExperienceAvailabilityResponseV3.ShowTimeSchedule showTimeSchedule = this.showTime;
        return ((iHashCode6 + (showTimeSchedule != null ? showTimeSchedule.hashCode() : 0)) * 31) + Boolean.hashCode(this.experienceEndsBeforeParkClose);
    }

    @NotNull
    public String toString() {
        return "ExperienceAvailabilityV2(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", available=" + this.available + ", nextAvailableStartDateTime=" + this.nextAvailableStartDateTime + ", nextAvailableEndDateTime=" + this.nextAvailableEndDateTime + ", showTime=" + this.showTime + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ")";
    }
}
