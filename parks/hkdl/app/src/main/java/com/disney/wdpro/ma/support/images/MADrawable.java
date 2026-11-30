package com.disney.wdpro.ma.support.images;

import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MADrawable;", "Landroid/os/Parcelable;", "<init>", "()V", "MADrawableRes", "MADrawableSpecWrapper", "Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableRes;", "Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableSpecWrapper;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public abstract class MADrawable implements Parcelable {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableRes;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "resourceId", MMEConstants.EMPTY, "<init>", "(I)V", "getResourceId", "()I", "component1", "copy", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MADrawableRes extends MADrawable {
        public static final Parcelable.Creator<MADrawableRes> CREATOR = new Creator();
        private final int resourceId;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MADrawableRes> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADrawableRes createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MADrawableRes(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADrawableRes[] newArray(int i) {
                return new MADrawableRes[i];
            }
        }

        public MADrawableRes(int i) {
            super(null);
            this.resourceId = i;
        }

        public static /* synthetic */ MADrawableRes copy$default(MADrawableRes mADrawableRes, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mADrawableRes.resourceId;
            }
            return mADrawableRes.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getResourceId() {
            return this.resourceId;
        }

        public final MADrawableRes copy(int resourceId) {
            return new MADrawableRes(resourceId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MADrawableRes) && this.resourceId == ((MADrawableRes) other).resourceId;
        }

        public final int getResourceId() {
            return this.resourceId;
        }

        public int hashCode() {
            return Integer.hashCode(this.resourceId);
        }

        public String toString() {
            return "MADrawableRes(resourceId=" + this.resourceId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.resourceId);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableSpecWrapper;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "drawableSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "<init>", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)V", "getDrawableSpec", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "component1", "copy", "describeContents", MMEConstants.EMPTY, "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MADrawableSpecWrapper extends MADrawable {
        public static final Parcelable.Creator<MADrawableSpecWrapper> CREATOR = new Creator();
        private final MADrawableSpec drawableSpec;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MADrawableSpecWrapper> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADrawableSpecWrapper createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MADrawableSpecWrapper((MADrawableSpec) parcel.readParcelable(MADrawableSpecWrapper.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADrawableSpecWrapper[] newArray(int i) {
                return new MADrawableSpecWrapper[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MADrawableSpecWrapper(MADrawableSpec mADrawableSpec) {
            super(null);
            Intrinsics.checkNotNullParameter(mADrawableSpec, "drawableSpec");
            this.drawableSpec = mADrawableSpec;
        }

        public static /* synthetic */ MADrawableSpecWrapper copy$default(MADrawableSpecWrapper mADrawableSpecWrapper, MADrawableSpec mADrawableSpec, int i, Object obj) {
            if ((i & 1) != 0) {
                mADrawableSpec = mADrawableSpecWrapper.drawableSpec;
            }
            return mADrawableSpecWrapper.copy(mADrawableSpec);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MADrawableSpec getDrawableSpec() {
            return this.drawableSpec;
        }

        public final MADrawableSpecWrapper copy(MADrawableSpec drawableSpec) {
            Intrinsics.checkNotNullParameter(drawableSpec, "drawableSpec");
            return new MADrawableSpecWrapper(drawableSpec);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MADrawableSpecWrapper) && Intrinsics.areEqual(this.drawableSpec, ((MADrawableSpecWrapper) other).drawableSpec);
        }

        public final MADrawableSpec getDrawableSpec() {
            return this.drawableSpec;
        }

        public int hashCode() {
            return this.drawableSpec.hashCode();
        }

        public String toString() {
            return "MADrawableSpecWrapper(drawableSpec=" + this.drawableSpec + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.drawableSpec, flags);
        }
    }

    public /* synthetic */ MADrawable(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MADrawable() {
    }
}
