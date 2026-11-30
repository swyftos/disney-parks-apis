package com.disney.wdpro.ma.orion.services.models;

import com.disney.wdpro.support.dialog.p;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/GuestConflict;", "", "guestId", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/models/GuestConflict$Type;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/GuestConflict$Type;)V", "getGuestId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/models/GuestConflict$Type;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestConflict {

    @NotNull
    private final String guestId;

    @NotNull
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/GuestConflict$Type;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_IN_PARK", "UNABLE_TO_ACCESS_PARK", "REACHED_TYPE_LIMIT", "REACHED_PRODUCT_LIMIT", "ELIGIBLE", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        NOT_IN_PARK,
        UNABLE_TO_ACCESS_PARK,
        REACHED_TYPE_LIMIT,
        REACHED_PRODUCT_LIMIT,
        ELIGIBLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public GuestConflict(@NotNull String str, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        this.guestId = str;
        this.type = type;
    }

    public static /* synthetic */ GuestConflict copy$default(GuestConflict guestConflict, String str, Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestConflict.guestId;
        }
        if ((i & 2) != 0) {
            type = guestConflict.type;
        }
        return guestConflict.copy(str, type);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final GuestConflict copy(@NotNull String guestId, @NotNull Type type) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        return new GuestConflict(guestId, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestConflict)) {
            return false;
        }
        GuestConflict guestConflict = (GuestConflict) other;
        return Intrinsics.areEqual(this.guestId, guestConflict.guestId) && this.type == guestConflict.type;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.guestId.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestConflict(guestId=" + this.guestId + ", type=" + this.type + ")";
    }
}
