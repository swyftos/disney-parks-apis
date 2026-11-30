package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JL\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0006\u0010\"\u001a\u00020\u0007J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0007HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAPeptasiaDrawableSpec;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "peptasiaIcon", MMEConstants.EMPTY, "sizeInDp", MMEConstants.EMPTY, "color", MMEConstants.EMPTY, "backgroundColor", "gravity", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "<init>", "(Ljava/lang/String;FILjava/lang/Integer;ILcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)V", "getPeptasiaIcon", "()Ljava/lang/String;", "getSizeInDp", "()F", "getColor", "()I", "getBackgroundColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGravity", "getCropStrategy", "()Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;FILjava/lang/Integer;ILcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAPeptasiaDrawableSpec;", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class MAPeptasiaDrawableSpec implements MADrawableSpec {
    public static final Parcelable.Creator<MAPeptasiaDrawableSpec> CREATOR = new Creator();
    private final Integer backgroundColor;
    private final int color;
    private final MAImageCropStrategy cropStrategy;
    private final int gravity;
    private final String peptasiaIcon;
    private final float sizeInDp;

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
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

    public MAPeptasiaDrawableSpec(String str, float f, int i, Integer num, int i2, MAImageCropStrategy mAImageCropStrategy) {
        Intrinsics.checkNotNullParameter(str, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
        this.peptasiaIcon = str;
        this.sizeInDp = f;
        this.color = i;
        this.backgroundColor = num;
        this.gravity = i2;
        this.cropStrategy = mAImageCropStrategy;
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
    public final int describeContents() {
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

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getColor() {
        return this.color;
    }

    public final MAImageCropStrategy getCropStrategy() {
        return this.cropStrategy;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    public final float getSizeInDp() {
        return this.sizeInDp;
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
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.peptasiaIcon);
        dest.writeFloat(this.sizeInDp);
        dest.writeInt(this.color);
        Integer num = this.backgroundColor;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeInt(this.gravity);
        dest.writeString(this.cropStrategy.name());
    }

    public /* synthetic */ MAPeptasiaDrawableSpec(String str, float f, int i, Integer num, int i2, MAImageCropStrategy mAImageCropStrategy, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, i, (i3 & 8) != 0 ? null : num, (i3 & 16) != 0 ? 17 : i2, (i3 & 32) != 0 ? MAImageCropStrategy.NONE : mAImageCropStrategy);
    }
}
