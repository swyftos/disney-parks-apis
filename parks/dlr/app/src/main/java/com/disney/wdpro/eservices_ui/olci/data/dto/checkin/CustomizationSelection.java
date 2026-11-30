package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Deprecated(message = "Do not use")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/CustomizationSelection;", "Landroid/os/Parcelable;", "customizationSelectionId", "", "entitlements", "", "bandProductCode", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCustomizationSelectionId", "()Ljava/lang/String;", "getEntitlements", "()Ljava/util/List;", "getBandProductCode", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CustomizationSelection implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<CustomizationSelection> CREATOR = new Creator();

    @Nullable
    private final String bandProductCode;

    @Nullable
    private final String customizationSelectionId;

    @Nullable
    private final List<String> entitlements;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CustomizationSelection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomizationSelection createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CustomizationSelection(parcel.readString(), parcel.createStringArrayList(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomizationSelection[] newArray(int i) {
            return new CustomizationSelection[i];
        }
    }

    public CustomizationSelection(@Nullable String str, @Nullable List<String> list, @Nullable String str2) {
        this.customizationSelectionId = str;
        this.entitlements = list;
        this.bandProductCode = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomizationSelection copy$default(CustomizationSelection customizationSelection, String str, List list, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customizationSelection.customizationSelectionId;
        }
        if ((i & 2) != 0) {
            list = customizationSelection.entitlements;
        }
        if ((i & 4) != 0) {
            str2 = customizationSelection.bandProductCode;
        }
        return customizationSelection.copy(str, list, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCustomizationSelectionId() {
        return this.customizationSelectionId;
    }

    @Nullable
    public final List<String> component2() {
        return this.entitlements;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBandProductCode() {
        return this.bandProductCode;
    }

    @NotNull
    public final CustomizationSelection copy(@Nullable String customizationSelectionId, @Nullable List<String> entitlements, @Nullable String bandProductCode) {
        return new CustomizationSelection(customizationSelectionId, entitlements, bandProductCode);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomizationSelection)) {
            return false;
        }
        CustomizationSelection customizationSelection = (CustomizationSelection) other;
        return Intrinsics.areEqual(this.customizationSelectionId, customizationSelection.customizationSelectionId) && Intrinsics.areEqual(this.entitlements, customizationSelection.entitlements) && Intrinsics.areEqual(this.bandProductCode, customizationSelection.bandProductCode);
    }

    @Nullable
    public final String getBandProductCode() {
        return this.bandProductCode;
    }

    @Nullable
    public final String getCustomizationSelectionId() {
        return this.customizationSelectionId;
    }

    @Nullable
    public final List<String> getEntitlements() {
        return this.entitlements;
    }

    public int hashCode() {
        String str = this.customizationSelectionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.entitlements;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.bandProductCode;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CustomizationSelection(customizationSelectionId=" + this.customizationSelectionId + ", entitlements=" + this.entitlements + ", bandProductCode=" + this.bandProductCode + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.customizationSelectionId);
        dest.writeStringList(this.entitlements);
        dest.writeString(this.bandProductCode);
    }
}
