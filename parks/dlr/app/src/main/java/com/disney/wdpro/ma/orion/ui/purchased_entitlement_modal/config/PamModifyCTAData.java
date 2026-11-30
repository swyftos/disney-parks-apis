package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamModifyCTAData;", "Landroid/os/Parcelable;", "data", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/HalfStackCTARowData;", "config", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/HalfStackCTARowData;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/HalfStackCTARowData;", "getConfig", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamModifyCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PamModifyCTAData> CREATOR = new Creator();

    @Nullable
    private final ModifyConfigData config;

    @NotNull
    private final HalfStackCTARowData data;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PamModifyCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamModifyCTAData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PamModifyCTAData(HalfStackCTARowData.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ModifyConfigData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamModifyCTAData[] newArray(int i) {
            return new PamModifyCTAData[i];
        }
    }

    public PamModifyCTAData(@NotNull HalfStackCTARowData halfStackCTARowData, @Nullable ModifyConfigData modifyConfigData) {
        Intrinsics.checkNotNullParameter(halfStackCTARowData, "data");
        this.data = halfStackCTARowData;
        this.config = modifyConfigData;
    }

    public static /* synthetic */ PamModifyCTAData copy$default(PamModifyCTAData pamModifyCTAData, HalfStackCTARowData halfStackCTARowData, ModifyConfigData modifyConfigData, int i, Object obj) {
        if ((i & 1) != 0) {
            halfStackCTARowData = pamModifyCTAData.data;
        }
        if ((i & 2) != 0) {
            modifyConfigData = pamModifyCTAData.config;
        }
        return pamModifyCTAData.copy(halfStackCTARowData, modifyConfigData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HalfStackCTARowData getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModifyConfigData getConfig() {
        return this.config;
    }

    @NotNull
    public final PamModifyCTAData copy(@NotNull HalfStackCTARowData data, @Nullable ModifyConfigData config) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new PamModifyCTAData(data, config);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamModifyCTAData)) {
            return false;
        }
        PamModifyCTAData pamModifyCTAData = (PamModifyCTAData) other;
        return Intrinsics.areEqual(this.data, pamModifyCTAData.data) && Intrinsics.areEqual(this.config, pamModifyCTAData.config);
    }

    @Nullable
    public final ModifyConfigData getConfig() {
        return this.config;
    }

    @NotNull
    public final HalfStackCTARowData getData() {
        return this.data;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        ModifyConfigData modifyConfigData = this.config;
        return iHashCode + (modifyConfigData == null ? 0 : modifyConfigData.hashCode());
    }

    @NotNull
    public String toString() {
        return "PamModifyCTAData(data=" + this.data + ", config=" + this.config + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.data.writeToParcel(dest, flags);
        ModifyConfigData modifyConfigData = this.config;
        if (modifyConfigData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            modifyConfigData.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ PamModifyCTAData(HalfStackCTARowData halfStackCTARowData, ModifyConfigData modifyConfigData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(halfStackCTARowData, (i & 2) != 0 ? null : modifyConfigData);
    }
}
