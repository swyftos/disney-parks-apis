package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAGradientDrawableFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001&B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0019\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0019HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "type", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;", "orientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "colors", "", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "positions", "", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;Landroid/graphics/drawable/GradientDrawable$Orientation;Ljava/util/List;Ljava/util/List;)V", "getColors", "()Ljava/util/List;", "getOrientation", "()Landroid/graphics/drawable/GradientDrawable$Orientation;", "getPositions", "getType", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "GradientType", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MAGradientDrawableSpec implements MADrawableSpec {
    public static final Parcelable.Creator<MAGradientDrawableSpec> CREATOR = new Creator();
    private final List<MAColorType> colors;
    private final GradientDrawable.Orientation orientation;
    private final List<Float> positions;
    private final GradientType type;

    /* JADX INFO: compiled from: MAGradientDrawableFactory.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAGradientDrawableSpec> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAGradientDrawableSpec createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            GradientType gradientTypeValueOf = GradientType.valueOf(parcel.readString());
            GradientDrawable.Orientation orientationValueOf = GradientDrawable.Orientation.valueOf(parcel.readString());
            int i = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList2.add(parcel.readParcelable(MAGradientDrawableSpec.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList3.add(Float.valueOf(parcel.readFloat()));
                }
                arrayList = arrayList3;
            }
            return new MAGradientDrawableSpec(gradientTypeValueOf, orientationValueOf, arrayList2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAGradientDrawableSpec[] newArray(int i) {
            return new MAGradientDrawableSpec[i];
        }
    }

    /* JADX INFO: compiled from: MAGradientDrawableFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;", "", "(Ljava/lang/String;I)V", "AXIAL", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum GradientType {
        AXIAL
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAGradientDrawableSpec copy$default(MAGradientDrawableSpec mAGradientDrawableSpec, GradientType gradientType, GradientDrawable.Orientation orientation, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            gradientType = mAGradientDrawableSpec.type;
        }
        if ((i & 2) != 0) {
            orientation = mAGradientDrawableSpec.orientation;
        }
        if ((i & 4) != 0) {
            list = mAGradientDrawableSpec.colors;
        }
        if ((i & 8) != 0) {
            list2 = mAGradientDrawableSpec.positions;
        }
        return mAGradientDrawableSpec.copy(gradientType, orientation, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GradientType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GradientDrawable.Orientation getOrientation() {
        return this.orientation;
    }

    public final List<MAColorType> component3() {
        return this.colors;
    }

    public final List<Float> component4() {
        return this.positions;
    }

    public final MAGradientDrawableSpec copy(GradientType type, GradientDrawable.Orientation orientation, List<? extends MAColorType> colors, List<Float> positions) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(colors, "colors");
        return new MAGradientDrawableSpec(type, orientation, colors, positions);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGradientDrawableSpec)) {
            return false;
        }
        MAGradientDrawableSpec mAGradientDrawableSpec = (MAGradientDrawableSpec) other;
        return this.type == mAGradientDrawableSpec.type && this.orientation == mAGradientDrawableSpec.orientation && Intrinsics.areEqual(this.colors, mAGradientDrawableSpec.colors) && Intrinsics.areEqual(this.positions, mAGradientDrawableSpec.positions);
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + this.orientation.hashCode()) * 31) + this.colors.hashCode()) * 31;
        List<Float> list = this.positions;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "MAGradientDrawableSpec(type=" + this.type + ", orientation=" + this.orientation + ", colors=" + this.colors + ", positions=" + this.positions + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.type.name());
        parcel.writeString(this.orientation.name());
        List<MAColorType> list = this.colors;
        parcel.writeInt(list.size());
        Iterator<MAColorType> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable(it.next(), flags);
        }
        List<Float> list2 = this.positions;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        Iterator<Float> it2 = list2.iterator();
        while (it2.hasNext()) {
            parcel.writeFloat(it2.next().floatValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MAGradientDrawableSpec(GradientType type, GradientDrawable.Orientation orientation, List<? extends MAColorType> colors, List<Float> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.type = type;
        this.orientation = orientation;
        this.colors = colors;
        this.positions = list;
    }

    public /* synthetic */ MAGradientDrawableSpec(GradientType gradientType, GradientDrawable.Orientation orientation, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? GradientType.AXIAL : gradientType, (i & 2) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : orientation, list, (i & 8) != 0 ? null : list2);
    }

    public final GradientType getType() {
        return this.type;
    }

    public final GradientDrawable.Orientation getOrientation() {
        return this.orientation;
    }

    public final List<MAColorType> getColors() {
        return this.colors;
    }

    public final List<Float> getPositions() {
        return this.positions;
    }
}
