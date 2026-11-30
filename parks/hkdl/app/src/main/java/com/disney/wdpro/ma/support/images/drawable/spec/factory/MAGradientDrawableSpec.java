package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001'B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u001aHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "type", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;", "orientation", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "colors", MMEConstants.EMPTY, "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "positions", MMEConstants.EMPTY, "<init>", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;Landroid/graphics/drawable/GradientDrawable$Orientation;Ljava/util/List;Ljava/util/List;)V", "getType", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;", "getOrientation", "()Landroid/graphics/drawable/GradientDrawable$Orientation;", "getColors", "()Ljava/util/List;", "getPositions", "component1", "component2", "component3", "component4", "copy", "describeContents", MMEConstants.EMPTY, "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "GradientType", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class MAGradientDrawableSpec implements MADrawableSpec {
    public static final Parcelable.Creator<MAGradientDrawableSpec> CREATOR = new Creator();
    private final List<MAColorType> colors;
    private final GradientDrawable.Orientation orientation;
    private final List<Float> positions;
    private final GradientType type;

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAGradientDrawableSpec$GradientType;", MMEConstants.EMPTY, "<init>", "(Ljava/lang/String;I)V", "AXIAL", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public enum GradientType {
        AXIAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<GradientType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MAGradientDrawableSpec(GradientType gradientType, GradientDrawable.Orientation orientation, List<? extends MAColorType> list, List<Float> list2) {
        Intrinsics.checkNotNullParameter(gradientType, "type");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(list, "colors");
        this.type = gradientType;
        this.orientation = orientation;
        this.colors = list;
        this.positions = list2;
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
    public final int describeContents() {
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

    public final List<MAColorType> getColors() {
        return this.colors;
    }

    public final GradientDrawable.Orientation getOrientation() {
        return this.orientation;
    }

    public final List<Float> getPositions() {
        return this.positions;
    }

    public final GradientType getType() {
        return this.type;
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
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeString(this.orientation.name());
        List<MAColorType> list = this.colors;
        dest.writeInt(list.size());
        Iterator<MAColorType> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
        List<Float> list2 = this.positions;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<Float> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeFloat(it2.next().floatValue());
        }
    }

    public /* synthetic */ MAGradientDrawableSpec(GradientType gradientType, GradientDrawable.Orientation orientation, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? GradientType.AXIAL : gradientType, (i & 2) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : orientation, list, (i & 8) != 0 ? null : list2);
    }
}
