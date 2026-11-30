package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import com.disney.wdpro.support.dialog.p;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GuestIdentifier;", "", "value", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GuestIdentifier$Type;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GuestIdentifier$Type;)V", "getValue", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GuestIdentifier$Type;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestIdentifier {

    @Nullable
    private final Type type;

    @Nullable
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GuestIdentifier$Type;", "", "<init>", "(Ljava/lang/String;I)V", "SWID", "GUID", "XID", "TICKETVISUALID", "DASLINKID", "PREFLINKID", "VIRTUALQLINKID", "EALINKID", "VMMSLINKID", "ADMISSIONLINKID", "XBMSLINKID", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        SWID,
        GUID,
        XID,
        TICKETVISUALID,
        DASLINKID,
        PREFLINKID,
        VIRTUALQLINKID,
        EALINKID,
        VMMSLINKID,
        ADMISSIONLINKID,
        XBMSLINKID,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public GuestIdentifier(@Nullable String str, @Nullable Type type) {
        this.value = str;
        this.type = type;
    }

    public static /* synthetic */ GuestIdentifier copy$default(GuestIdentifier guestIdentifier, String str, Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestIdentifier.value;
        }
        if ((i & 2) != 0) {
            type = guestIdentifier.type;
        }
        return guestIdentifier.copy(str, type);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final GuestIdentifier copy(@Nullable String value, @Nullable Type type) {
        return new GuestIdentifier(value, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestIdentifier)) {
            return false;
        }
        GuestIdentifier guestIdentifier = (GuestIdentifier) other;
        return Intrinsics.areEqual(this.value, guestIdentifier.value) && this.type == guestIdentifier.type;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.value;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Type type = this.type;
        return iHashCode + (type != null ? type.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestIdentifier(value=" + this.value + ", type=" + this.type + ")";
    }
}
