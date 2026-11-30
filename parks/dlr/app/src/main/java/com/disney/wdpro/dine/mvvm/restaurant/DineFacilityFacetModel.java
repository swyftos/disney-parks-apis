package com.disney.wdpro.dine.mvvm.restaurant;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/DineFacilityFacetModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "facetValue", "", "iconResourceId", "", "<init>", "(Ljava/lang/String;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getFacetValue", "()Ljava/lang/String;", "getIconResourceId", "()I", "writeToParcel", "", "flags", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineFacilityFacetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineFacilityFacetModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/DineFacilityFacetModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,29:1\n12#2,4:30\n*S KotlinDebug\n*F\n+ 1 DineFacilityFacetModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/DineFacilityFacetModel\n*L\n25#1:30,4\n*E\n"})
public final class DineFacilityFacetModel implements KParcelable {

    @NotNull
    private final String facetValue;
    private final int iconResourceId;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<DineFacilityFacetModel> CREATOR = new Parcelable.Creator<DineFacilityFacetModel>() { // from class: com.disney.wdpro.dine.mvvm.restaurant.DineFacilityFacetModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public DineFacilityFacetModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new DineFacilityFacetModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public DineFacilityFacetModel[] newArray(int size) {
            return new DineFacilityFacetModel[size];
        }
    };

    public DineFacilityFacetModel(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "facetValue");
        this.facetValue = str;
        this.iconResourceId = i;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    @NotNull
    public final String getFacetValue() {
        return this.facetValue;
    }

    public final int getIconResourceId() {
        return this.iconResourceId;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.facetValue);
        parcel.writeInt(this.iconResourceId);
    }

    public /* synthetic */ DineFacilityFacetModel(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DineFacilityFacetModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this(string == null ? "" : string, parcel.readInt());
    }
}
