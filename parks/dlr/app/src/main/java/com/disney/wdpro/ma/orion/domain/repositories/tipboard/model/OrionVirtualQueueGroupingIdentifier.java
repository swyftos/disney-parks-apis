package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifier;", "Landroid/os/Parcelable;", EADetailsManagerImpl.TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;", "value", "", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueueGroupingIdentifierType;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionVirtualQueueGroupingIdentifier implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionVirtualQueueGroupingIdentifier> CREATOR = new Creator();

    @NotNull
    private final OrionVirtualQueueGroupingIdentifierType type;

    @NotNull
    private final String value;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionVirtualQueueGroupingIdentifier> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionVirtualQueueGroupingIdentifier createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionVirtualQueueGroupingIdentifier(OrionVirtualQueueGroupingIdentifierType.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionVirtualQueueGroupingIdentifier[] newArray(int i) {
            return new OrionVirtualQueueGroupingIdentifier[i];
        }
    }

    public OrionVirtualQueueGroupingIdentifier(@NotNull OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(orionVirtualQueueGroupingIdentifierType, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str, "value");
        this.type = orionVirtualQueueGroupingIdentifierType;
        this.value = str;
    }

    public static /* synthetic */ OrionVirtualQueueGroupingIdentifier copy$default(OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier, OrionVirtualQueueGroupingIdentifierType orionVirtualQueueGroupingIdentifierType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            orionVirtualQueueGroupingIdentifierType = orionVirtualQueueGroupingIdentifier.type;
        }
        if ((i & 2) != 0) {
            str = orionVirtualQueueGroupingIdentifier.value;
        }
        return orionVirtualQueueGroupingIdentifier.copy(orionVirtualQueueGroupingIdentifierType, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionVirtualQueueGroupingIdentifierType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final OrionVirtualQueueGroupingIdentifier copy(@NotNull OrionVirtualQueueGroupingIdentifierType type, @NotNull String value) {
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(value, "value");
        return new OrionVirtualQueueGroupingIdentifier(type, value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionVirtualQueueGroupingIdentifier)) {
            return false;
        }
        OrionVirtualQueueGroupingIdentifier orionVirtualQueueGroupingIdentifier = (OrionVirtualQueueGroupingIdentifier) other;
        return this.type == orionVirtualQueueGroupingIdentifier.type && Intrinsics.areEqual(this.value, orionVirtualQueueGroupingIdentifier.value);
    }

    @NotNull
    public final OrionVirtualQueueGroupingIdentifierType getType() {
        return this.type;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionVirtualQueueGroupingIdentifier(type=" + this.type + ", value=" + this.value + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeString(this.value);
    }
}
