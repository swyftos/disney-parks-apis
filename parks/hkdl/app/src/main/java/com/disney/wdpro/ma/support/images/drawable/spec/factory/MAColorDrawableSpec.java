package com.disney.wdpro.ma.support.images.drawable.spec.factory;

import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MAColorDrawableSpec;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "color", MMEConstants.EMPTY, "<init>", "(I)V", "getColor", "()I", "component1", "copy", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class MAColorDrawableSpec implements MADrawableSpec {
    public static final Parcelable.Creator<MAColorDrawableSpec> CREATOR = new Creator();
    private final int color;

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MAColorDrawableSpec> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAColorDrawableSpec createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MAColorDrawableSpec(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MAColorDrawableSpec[] newArray(int i) {
            return new MAColorDrawableSpec[i];
        }
    }

    public MAColorDrawableSpec(int i) {
        this.color = i;
    }

    public static /* synthetic */ MAColorDrawableSpec copy$default(MAColorDrawableSpec mAColorDrawableSpec, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mAColorDrawableSpec.color;
        }
        return mAColorDrawableSpec.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    public final MAColorDrawableSpec copy(int color) {
        return new MAColorDrawableSpec(color);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MAColorDrawableSpec) && this.color == ((MAColorDrawableSpec) other).color;
    }

    public final int getColor() {
        return this.color;
    }

    public int hashCode() {
        return Integer.hashCode(this.color);
    }

    public String toString() {
        return "MAColorDrawableSpec(color=" + this.color + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.color);
    }
}
