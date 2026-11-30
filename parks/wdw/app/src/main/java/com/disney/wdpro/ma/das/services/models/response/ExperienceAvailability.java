package com.disney.wdpro.ma.das.services.models.response;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailability;", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "type", "Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailability$Type;", "name", "available", _UrlKt.FRAGMENT_ENCODE_SET, "nextAvailableTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailability$Type;Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalTime;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailability$Type;", "getName", "getAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNextAvailableTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailability$Type;Ljava/lang/String;Ljava/lang/Boolean;Ljava/time/LocalTime;)Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailability;", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "Type", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAvailability {

    @Nullable
    private final Boolean available;

    @Nullable
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final LocalTime nextAvailableTime;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/ExperienceAvailability$Type;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceAvailability(@Nullable String str, @Nullable Type type, @Nullable String str2, @Nullable Boolean bool, @Nullable LocalTime localTime) {
        this.id = str;
        this.type = type;
        this.name = str2;
        this.available = bool;
        this.nextAvailableTime = localTime;
    }

    public static /* synthetic */ ExperienceAvailability copy$default(ExperienceAvailability experienceAvailability, String str, Type type, String str2, Boolean bool, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experienceAvailability.id;
        }
        if ((i & 2) != 0) {
            type = experienceAvailability.type;
        }
        if ((i & 4) != 0) {
            str2 = experienceAvailability.name;
        }
        if ((i & 8) != 0) {
            bool = experienceAvailability.available;
        }
        if ((i & 16) != 0) {
            localTime = experienceAvailability.nextAvailableTime;
        }
        LocalTime localTime2 = localTime;
        String str3 = str2;
        return experienceAvailability.copy(str, type, str3, bool, localTime2);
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
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @NotNull
    public final ExperienceAvailability copy(@Nullable String id, @Nullable Type type, @Nullable String name, @Nullable Boolean available, @Nullable LocalTime nextAvailableTime) {
        return new ExperienceAvailability(id, type, name, available, nextAvailableTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceAvailability)) {
            return false;
        }
        ExperienceAvailability experienceAvailability = (ExperienceAvailability) other;
        return Intrinsics.areEqual(this.id, experienceAvailability.id) && this.type == experienceAvailability.type && Intrinsics.areEqual(this.name, experienceAvailability.name) && Intrinsics.areEqual(this.available, experienceAvailability.available) && Intrinsics.areEqual(this.nextAvailableTime, experienceAvailability.nextAvailableTime);
    }

    @Nullable
    public final Boolean getAvailable() {
        return this.available;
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
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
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
        LocalTime localTime = this.nextAvailableTime;
        return iHashCode4 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceAvailability(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", available=" + this.available + ", nextAvailableTime=" + this.nextAvailableTime + ")";
    }
}
