package com.disney.wdpro.ma.das.services.models;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailabilityV2;", _UrlKt.FRAGMENT_ENCODE_SET, "id", _UrlKt.FRAGMENT_ENCODE_SET, "type", "Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailabilityV2$Type;", "name", "available", _UrlKt.FRAGMENT_ENCODE_SET, "nextAvailableStartDateTime", "Ljava/time/LocalDateTime;", "nextAvailableEndDateTime", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailabilityV2$Type;Ljava/lang/String;ZLjava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailabilityV2$Type;", "getName", "getAvailable", "()Z", "getNextAvailableStartDateTime", "()Ljava/time/LocalDateTime;", "getNextAvailableEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "Type", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAvailabilityV2 {
    private final boolean available;

    @NotNull
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final LocalDateTime nextAvailableEndDateTime;

    @Nullable
    private final LocalDateTime nextAvailableStartDateTime;

    @NotNull
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/ExperienceAvailabilityV2$Type;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceAvailabilityV2(@NotNull String str, @NotNull Type type, @Nullable String str2, boolean z, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = str;
        this.type = type;
        this.name = str2;
        this.available = z;
        this.nextAvailableStartDateTime = localDateTime;
        this.nextAvailableEndDateTime = localDateTime2;
    }

    public static /* synthetic */ ExperienceAvailabilityV2 copy$default(ExperienceAvailabilityV2 experienceAvailabilityV2, String str, Type type, String str2, boolean z, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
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
            z = experienceAvailabilityV2.available;
        }
        if ((i & 16) != 0) {
            localDateTime = experienceAvailabilityV2.nextAvailableStartDateTime;
        }
        if ((i & 32) != 0) {
            localDateTime2 = experienceAvailabilityV2.nextAvailableEndDateTime;
        }
        LocalDateTime localDateTime3 = localDateTime;
        LocalDateTime localDateTime4 = localDateTime2;
        return experienceAvailabilityV2.copy(str, type, str2, z, localDateTime3, localDateTime4);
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
    public final LocalDateTime getNextAvailableStartDateTime() {
        return this.nextAvailableStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getNextAvailableEndDateTime() {
        return this.nextAvailableEndDateTime;
    }

    @NotNull
    public final ExperienceAvailabilityV2 copy(@NotNull String id, @NotNull Type type, @Nullable String name, boolean available, @Nullable LocalDateTime nextAvailableStartDateTime, @Nullable LocalDateTime nextAvailableEndDateTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ExperienceAvailabilityV2(id, type, name, available, nextAvailableStartDateTime, nextAvailableEndDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceAvailabilityV2)) {
            return false;
        }
        ExperienceAvailabilityV2 experienceAvailabilityV2 = (ExperienceAvailabilityV2) other;
        return Intrinsics.areEqual(this.id, experienceAvailabilityV2.id) && this.type == experienceAvailabilityV2.type && Intrinsics.areEqual(this.name, experienceAvailabilityV2.name) && this.available == experienceAvailabilityV2.available && Intrinsics.areEqual(this.nextAvailableStartDateTime, experienceAvailabilityV2.nextAvailableStartDateTime) && Intrinsics.areEqual(this.nextAvailableEndDateTime, experienceAvailabilityV2.nextAvailableEndDateTime);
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
    public final LocalDateTime getNextAvailableEndDateTime() {
        return this.nextAvailableEndDateTime;
    }

    @Nullable
    public final LocalDateTime getNextAvailableStartDateTime() {
        return this.nextAvailableStartDateTime;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.available)) * 31;
        LocalDateTime localDateTime = this.nextAvailableStartDateTime;
        int iHashCode3 = (iHashCode2 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.nextAvailableEndDateTime;
        return iHashCode3 + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExperienceAvailabilityV2(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", available=" + this.available + ", nextAvailableStartDateTime=" + this.nextAvailableStartDateTime + ", nextAvailableEndDateTime=" + this.nextAvailableEndDateTime + ")";
    }
}
