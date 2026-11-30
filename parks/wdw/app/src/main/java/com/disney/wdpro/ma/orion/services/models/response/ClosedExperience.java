package com.disney.wdpro.ma.orion.services.models.response;

import com.disney.wdpro.support.dialog.p;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Type;", "reason", "Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Reason;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Type;Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Reason;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Type;", "getReason", "()Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Reason;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "Reason", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClosedExperience {

    @Nullable
    private final String id;

    @Nullable
    private final Reason reason;

    @Nullable
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "CLOSED", "REFURBISHMENT", "TEMPORARILY_DOWN", "SCHEDULE_UNAVAILABLE", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Reason {
        CLOSED,
        REFURBISHMENT,
        TEMPORARILY_DOWN,
        SCHEDULE_UNAVAILABLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/response/ClosedExperience$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "NOT_FOUND", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT,
        NOT_FOUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ClosedExperience(@Nullable String str, @Nullable Type type, @Nullable Reason reason) {
        this.id = str;
        this.type = type;
        this.reason = reason;
    }

    public static /* synthetic */ ClosedExperience copy$default(ClosedExperience closedExperience, String str, Type type, Reason reason, int i, Object obj) {
        if ((i & 1) != 0) {
            str = closedExperience.id;
        }
        if ((i & 2) != 0) {
            type = closedExperience.type;
        }
        if ((i & 4) != 0) {
            reason = closedExperience.reason;
        }
        return closedExperience.copy(str, type, reason);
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
    public final Reason getReason() {
        return this.reason;
    }

    @NotNull
    public final ClosedExperience copy(@Nullable String id, @Nullable Type type, @Nullable Reason reason) {
        return new ClosedExperience(id, type, reason);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClosedExperience)) {
            return false;
        }
        ClosedExperience closedExperience = (ClosedExperience) other;
        return Intrinsics.areEqual(this.id, closedExperience.id) && this.type == closedExperience.type && this.reason == closedExperience.reason;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Reason getReason() {
        return this.reason;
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
        Reason reason = this.reason;
        return iHashCode2 + (reason != null ? reason.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClosedExperience(id=" + this.id + ", type=" + this.type + ", reason=" + this.reason + ")";
    }
}
