package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPeptasiaDrawableFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010 J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\u0019\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAPeptasiaDrawableSpec;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "peptasiaIcon", "", "sizeInDp", "", "color", "", "backgroundColor", "gravity", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "(Ljava/lang/String;FILjava/lang/Integer;ILcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)V", "getBackgroundColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getColor", "()I", "getCropStrategy", "()Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "getGravity", "getPeptasiaIcon", "()Ljava/lang/String;", "getSizeInDp", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;FILjava/lang/Integer;ILcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAPeptasiaDrawableSpec;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MAPeptasiaDrawableSpec implements MADrawableSpec {
    public static final Parcelable.Creator<MAPeptasiaDrawableSpec> CREATOR = new Creator();
    private final Integer backgroundColor;
    private final int color;
    private final MAImageCropStrategy cropStrategy;
    private final int gravity;
    private final String peptasiaIcon;
    private final float sizeInDp;

    /* JADX INFO: compiled from: MAPeptasiaDrawableFactory.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAPeptasiaDrawableSpec> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAPeptasiaDrawableSpec createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MAPeptasiaDrawableSpec(parcel.readString(), parcel.readFloat(), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt(), MAImageCropStrategy.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAPeptasiaDrawableSpec[] newArray(int i) {
            return new MAPeptasiaDrawableSpec[i];
        }
    }

    public static /* synthetic */ MAPeptasiaDrawableSpec copy$default(MAPeptasiaDrawableSpec mAPeptasiaDrawableSpec, String str, float f, int i, Integer num, int i2, MAImageCropStrategy mAImageCropStrategy, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mAPeptasiaDrawableSpec.peptasiaIcon;
        }
        if ((i3 & 2) != 0) {
            f = mAPeptasiaDrawableSpec.sizeInDp;
        }
        if ((i3 & 4) != 0) {
            i = mAPeptasiaDrawableSpec.color;
        }
        if ((i3 & 8) != 0) {
            num = mAPeptasiaDrawableSpec.backgroundColor;
        }
        if ((i3 & 16) != 0) {
            i2 = mAPeptasiaDrawableSpec.gravity;
        }
        if ((i3 & 32) != 0) {
            mAImageCropStrategy = mAPeptasiaDrawableSpec.cropStrategy;
        }
        int i4 = i2;
        MAImageCropStrategy mAImageCropStrategy2 = mAImageCropStrategy;
        return mAPeptasiaDrawableSpec.copy(str, f, i, num, i4, mAImageCropStrategy2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getSizeInDp() {
        return this.sizeInDp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MAImageCropStrategy getCropStrategy() {
        return this.cropStrategy;
    }

    public final MAPeptasiaDrawableSpec copy(String peptasiaIcon, float sizeInDp, int color, Integer backgroundColor, int gravity, MAImageCropStrategy cropStrategy) {
        Intrinsics.checkNotNullParameter(peptasiaIcon, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        return new MAPeptasiaDrawableSpec(peptasiaIcon, sizeInDp, color, backgroundColor, gravity, cropStrategy);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPeptasiaDrawableSpec)) {
            return false;
        }
        MAPeptasiaDrawableSpec mAPeptasiaDrawableSpec = (MAPeptasiaDrawableSpec) other;
        return Intrinsics.areEqual(this.peptasiaIcon, mAPeptasiaDrawableSpec.peptasiaIcon) && Float.compare(this.sizeInDp, mAPeptasiaDrawableSpec.sizeInDp) == 0 && this.color == mAPeptasiaDrawableSpec.color && Intrinsics.areEqual(this.backgroundColor, mAPeptasiaDrawableSpec.backgroundColor) && this.gravity == mAPeptasiaDrawableSpec.gravity && this.cropStrategy == mAPeptasiaDrawableSpec.cropStrategy;
    }

    public int hashCode() {
        int iHashCode = ((((this.peptasiaIcon.hashCode() * 31) + Float.hashCode(this.sizeInDp)) * 31) + Integer.hashCode(this.color)) * 31;
        Integer num = this.backgroundColor;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.gravity)) * 31) + this.cropStrategy.hashCode();
    }

    public String toString() {
        return "MAPeptasiaDrawableSpec(peptasiaIcon=" + this.peptasiaIcon + ", sizeInDp=" + this.sizeInDp + ", color=" + this.color + ", backgroundColor=" + this.backgroundColor + ", gravity=" + this.gravity + ", cropStrategy=" + this.cropStrategy + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.peptasiaIcon);
        parcel.writeFloat(this.sizeInDp);
        parcel.writeInt(this.color);
        Integer num = this.backgroundColor;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeInt(this.gravity);
        parcel.writeString(this.cropStrategy.name());
    }

    public MAPeptasiaDrawableSpec(String peptasiaIcon, float f, int i, Integer num, int i2, MAImageCropStrategy cropStrategy) {
        Intrinsics.checkNotNullParameter(peptasiaIcon, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        this.peptasiaIcon = peptasiaIcon;
        this.sizeInDp = f;
        this.color = i;
        this.backgroundColor = num;
        this.gravity = i2;
        this.cropStrategy = cropStrategy;
    }

    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    public final float getSizeInDp() {
        return this.sizeInDp;
    }

    public final int getColor() {
        return this.color;
    }

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public /* synthetic */ MAPeptasiaDrawableSpec(String str, float f, int i, Integer num, int i2, MAImageCropStrategy mAImageCropStrategy, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, i, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? 17 : i2, (i3 & 32) != 0 ? MAImageCropStrategy.NONE : mAImageCropStrategy);
    }

    public final MAImageCropStrategy getCropStrategy() {
        return this.cropStrategy;
    }
}
