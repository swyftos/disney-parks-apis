package com.disney.wdpro.ma.orion.ui.jam.commons.enums;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.jam.MAJamConflictType;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\tH\u0016J\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;", ServicesConstants.TYPE, "", "<init>", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "equals", "", "other", "", "hasConflict", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionConflictType implements MAJamConflictType {
    public static final int $stable = 0;

    @NotNull
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<OrionConflictType> CREATOR = new Creator();

    @NotNull
    private static final OrionConflictType ELIGIBLE = new OrionConflictType("ELIGIBLE");

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType$Companion;", "", "<init>", "()V", "ELIGIBLE", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "getELIGIBLE", "()Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionConflictType getELIGIBLE() {
            return OrionConflictType.ELIGIBLE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionConflictType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionConflictType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionConflictType(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionConflictType[] newArray(int i) {
            return new OrionConflictType[i];
        }
    }

    public OrionConflictType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, ServicesConstants.TYPE);
        this.type = str;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other == null ? true : other instanceof OrionConflictType)) {
            return other instanceof OrionConflictType ? Intrinsics.areEqual(this.type, ((OrionConflictType) other).type) : super.equals(other);
        }
        OrionConflictType orionConflictType = (OrionConflictType) other;
        return Intrinsics.areEqual(this.type, orionConflictType != null ? orionConflictType.type : null);
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public boolean hasConflict() {
        return !Intrinsics.areEqual(this.type, ELIGIBLE.type);
    }

    public /* bridge */ boolean hasNoConflict() {
        return super.hasNoConflict();
    }

    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
    }
}
