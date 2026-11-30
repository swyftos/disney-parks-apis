package com.disney.wdpro.ma.orion.services.tipboard.models;

import com.disney.wdpro.support.dialog.p;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier;", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier$Type;", "externalType", "", "value", "<init>", "(Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier$Type;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier$Type;", "getExternalType", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VirtualQueueGroupingIdentifier {

    @Nullable
    private final String externalType;

    @NotNull
    private final Type type;

    @NotNull
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/VirtualQueueGroupingIdentifier$Type;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE", "MULTIPLE", "HUB", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        SINGLE,
        MULTIPLE,
        HUB,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public VirtualQueueGroupingIdentifier(@NotNull Type type, @Nullable String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        Intrinsics.checkNotNullParameter(str2, "value");
        this.type = type;
        this.externalType = str;
        this.value = str2;
    }

    public static /* synthetic */ VirtualQueueGroupingIdentifier copy$default(VirtualQueueGroupingIdentifier virtualQueueGroupingIdentifier, Type type, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            type = virtualQueueGroupingIdentifier.type;
        }
        if ((i & 2) != 0) {
            str = virtualQueueGroupingIdentifier.externalType;
        }
        if ((i & 4) != 0) {
            str2 = virtualQueueGroupingIdentifier.value;
        }
        return virtualQueueGroupingIdentifier.copy(type, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExternalType() {
        return this.externalType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final VirtualQueueGroupingIdentifier copy(@NotNull Type type, @Nullable String externalType, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        Intrinsics.checkNotNullParameter(value, "value");
        return new VirtualQueueGroupingIdentifier(type, externalType, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualQueueGroupingIdentifier)) {
            return false;
        }
        VirtualQueueGroupingIdentifier virtualQueueGroupingIdentifier = (VirtualQueueGroupingIdentifier) other;
        return this.type == virtualQueueGroupingIdentifier.type && Intrinsics.areEqual(this.externalType, virtualQueueGroupingIdentifier.externalType) && Intrinsics.areEqual(this.value, virtualQueueGroupingIdentifier.value);
    }

    @Nullable
    public final String getExternalType() {
        return this.externalType;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.externalType;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualQueueGroupingIdentifier(type=" + this.type + ", externalType=" + this.externalType + ", value=" + this.value + ")";
    }
}
