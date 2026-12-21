package com.disney.wdpro.ma.support.images;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MADrawable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MADrawable;", "Landroid/os/Parcelable;", "()V", "MADrawableRes", "MADrawableSpecWrapper", "Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableRes;", "Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableSpecWrapper;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MADrawable implements Parcelable {
    public /* synthetic */ MADrawable(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MADrawable() {
    }

    /* JADX INFO: compiled from: MADrawable.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableRes;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "", "resourceId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getResourceId", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MADrawableRes extends MADrawable {
        public static final Parcelable.Creator<MADrawableRes> CREATOR = new Creator();
        private final int resourceId;

        /* JADX INFO: compiled from: MADrawable.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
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

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MADrawableRes) && this.resourceId == ((MADrawableRes) other).resourceId;
        }

        public int hashCode() {
            return Integer.hashCode(this.resourceId);
        }

        public String toString() {
            return "MADrawableRes(resourceId=" + this.resourceId + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeInt(this.resourceId);
        }

        public MADrawableRes(int i) {
            super(null);
            this.resourceId = i;
        }

        public final int getResourceId() {
            return this.resourceId;
        }
    }

    /* JADX INFO: compiled from: MADrawable.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MADrawable$MADrawableSpecWrapper;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "drawableSpec", "<init>", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "getDrawableSpec", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MADrawableSpecWrapper extends MADrawable {
        public static final Parcelable.Creator<MADrawableSpecWrapper> CREATOR = new Creator();
        private final MADrawableSpec drawableSpec;

        /* JADX INFO: compiled from: MADrawable.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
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

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MADrawableSpecWrapper) && Intrinsics.areEqual(this.drawableSpec, ((MADrawableSpecWrapper) other).drawableSpec);
        }

        public int hashCode() {
            return this.drawableSpec.hashCode();
        }

        public String toString() {
            return "MADrawableSpecWrapper(drawableSpec=" + this.drawableSpec + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeParcelable(this.drawableSpec, flags);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MADrawableSpecWrapper(MADrawableSpec drawableSpec) {
            super(null);
            Intrinsics.checkNotNullParameter(drawableSpec, "drawableSpec");
            this.drawableSpec = drawableSpec;
        }

        public final MADrawableSpec getDrawableSpec() {
            return this.drawableSpec;
        }
    }
}
