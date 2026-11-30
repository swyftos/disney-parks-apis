package com.disney.wdpro.ma.das.services.models;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability;", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "type", "Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability$Type;", "name", "available", _UrlKt.FRAGMENT_ENCODE_SET, "nextAvailableTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability$Type;Ljava/lang/String;ZLjava/time/LocalTime;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability$Type;", "getName", "getAvailable", "()Z", "getNextAvailableTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "Type", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAvailability {
    private final boolean available;

    @NotNull
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final LocalTime nextAvailableTime;

    @NotNull
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailability$Type;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceAvailability(@NotNull String str, @NotNull Type type, @Nullable String str2, boolean z, @Nullable LocalTime localTime) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = str;
        this.type = type;
        this.name = str2;
        this.available = z;
        this.nextAvailableTime = localTime;
    }

    public static /* synthetic */ ExperienceAvailability copy$default(ExperienceAvailability experienceAvailability, String str, Type type, String str2, boolean z, LocalTime localTime, int i, Object obj) {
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
            z = experienceAvailability.available;
        }
        if ((i & 16) != 0) {
            localTime = experienceAvailability.nextAvailableTime;
        }
        LocalTime localTime2 = localTime;
        String str3 = str2;
        return experienceAvailability.copy(str, type, str3, z, localTime2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @NotNull
    public final ExperienceAvailability copy(@NotNull String id, @NotNull Type type, @Nullable String name, boolean available, @Nullable LocalTime nextAvailableTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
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
        return Intrinsics.areEqual(this.id, experienceAvailability.id) && this.type == experienceAvailability.type && Intrinsics.areEqual(this.name, experienceAvailability.name) && this.available == experienceAvailability.available && Intrinsics.areEqual(this.nextAvailableTime, experienceAvailability.nextAvailableTime);
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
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

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.available)) * 31;
        LocalTime localTime = this.nextAvailableTime;
        return iHashCode2 + (localTime != null ? localTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceAvailability(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", available=" + this.available + ", nextAvailableTime=" + this.nextAvailableTime + ")";
    }
}
