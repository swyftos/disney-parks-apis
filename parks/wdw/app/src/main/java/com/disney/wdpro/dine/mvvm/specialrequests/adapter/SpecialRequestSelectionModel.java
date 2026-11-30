package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J?\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0019HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\u0014\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "id", "", PassesResourceConstants.AffiliationConstants.NAME, "isSelected", "", "isPreSelected", "isDinnerShow", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZ)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()Ljava/lang/String;", "getName", "()Z", "setSelected", "(Z)V", "setPreSelected", "setDinnerShow", "writeToParcel", "", "flags", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecialRequestSelectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestSelectionModel.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel\n+ 2 ParcelableExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/ParcelableExtensionsKt\n*L\n1#1,41:1\n12#2,4:42\n*S KotlinDebug\n*F\n+ 1 SpecialRequestSelectionModel.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel\n*L\n38#1:42,4\n*E\n"})
public final /* data */ class SpecialRequestSelectionModel implements KParcelable {

    @Nullable
    private final String id;
    private boolean isDinnerShow;
    private boolean isPreSelected;
    private boolean isSelected;

    @Nullable
    private final String name;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<SpecialRequestSelectionModel> CREATOR = new Parcelable.Creator<SpecialRequestSelectionModel>() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestSelectionModel$special$$inlined$parcelableCreator$1
        @Override // android.os.Parcelable.Creator
        public SpecialRequestSelectionModel createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new SpecialRequestSelectionModel(source);
        }

        @Override // android.os.Parcelable.Creator
        public SpecialRequestSelectionModel[] newArray(int size) {
            return new SpecialRequestSelectionModel[size];
        }
    };

    public SpecialRequestSelectionModel(@Nullable String str, @Nullable String str2, boolean z, boolean z2, boolean z3) {
        this.id = str;
        this.name = str2;
        this.isSelected = z;
        this.isPreSelected = z2;
        this.isDinnerShow = z3;
    }

    public static /* synthetic */ SpecialRequestSelectionModel copy$default(SpecialRequestSelectionModel specialRequestSelectionModel, String str, String str2, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = specialRequestSelectionModel.id;
        }
        if ((i & 2) != 0) {
            str2 = specialRequestSelectionModel.name;
        }
        if ((i & 4) != 0) {
            z = specialRequestSelectionModel.isSelected;
        }
        if ((i & 8) != 0) {
            z2 = specialRequestSelectionModel.isPreSelected;
        }
        if ((i & 16) != 0) {
            z3 = specialRequestSelectionModel.isDinnerShow;
        }
        boolean z4 = z3;
        boolean z5 = z;
        return specialRequestSelectionModel.copy(str, str2, z5, z2, z4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsPreSelected() {
        return this.isPreSelected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDinnerShow() {
        return this.isDinnerShow;
    }

    @NotNull
    public final SpecialRequestSelectionModel copy(@Nullable String id, @Nullable String name, boolean isSelected, boolean isPreSelected, boolean isDinnerShow) {
        return new SpecialRequestSelectionModel(id, name, isSelected, isPreSelected, isDinnerShow);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public /* bridge */ int describeContents() {
        return super.describeContents();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialRequestSelectionModel)) {
            return false;
        }
        SpecialRequestSelectionModel specialRequestSelectionModel = (SpecialRequestSelectionModel) other;
        return Intrinsics.areEqual(this.id, specialRequestSelectionModel.id) && Intrinsics.areEqual(this.name, specialRequestSelectionModel.name) && this.isSelected == specialRequestSelectionModel.isSelected && this.isPreSelected == specialRequestSelectionModel.isPreSelected && this.isDinnerShow == specialRequestSelectionModel.isDinnerShow;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isPreSelected)) * 31) + Boolean.hashCode(this.isDinnerShow);
    }

    public final boolean isDinnerShow() {
        return this.isDinnerShow;
    }

    public final boolean isPreSelected() {
        return this.isPreSelected;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setDinnerShow(boolean z) {
        this.isDinnerShow = z;
    }

    public final void setPreSelected(boolean z) {
        this.isPreSelected = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        return "SpecialRequestSelectionModel(id=" + this.id + ", name=" + this.name + ", isSelected=" + this.isSelected + ", isPreSelected=" + this.isPreSelected + ", isDinnerShow=" + this.isDinnerShow + ")";
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPreSelected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDinnerShow ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ SpecialRequestSelectionModel(String str, String str2, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpecialRequestSelectionModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        boolean z = true;
        if (parcel.readByte() != 1) {
            z = false;
        }
        this(string, string2, z, parcel.readByte() == z, parcel.readByte() == z ? z : false);
    }
}
