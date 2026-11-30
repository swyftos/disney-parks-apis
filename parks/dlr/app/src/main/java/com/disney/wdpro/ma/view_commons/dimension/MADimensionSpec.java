package com.disney.wdpro.ma.view_commons.dimension;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "Landroid/os/Parcelable;", "<init>", "()V", "MADimensionInDp", "MADimensionInPx", "MADimensionRes", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInDp;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionRes;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MADimensionSpec implements Parcelable {

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInDp;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "dp", "", "<init>", "(F)V", "getDp", "()F", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MADimensionInDp extends MADimensionSpec {

        @NotNull
        public static final Parcelable.Creator<MADimensionInDp> CREATOR = new Creator();
        private final float dp;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MADimensionInDp> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADimensionInDp createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MADimensionInDp(parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADimensionInDp[] newArray(int i) {
                return new MADimensionInDp[i];
            }
        }

        public MADimensionInDp(float f) {
            super(null);
            this.dp = f;
        }

        public static /* synthetic */ MADimensionInDp copy$default(MADimensionInDp mADimensionInDp, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = mADimensionInDp.dp;
            }
            return mADimensionInDp.copy(f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getDp() {
            return this.dp;
        }

        @NotNull
        public final MADimensionInDp copy(float dp) {
            return new MADimensionInDp(dp);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MADimensionInDp) && Float.compare(this.dp, ((MADimensionInDp) other).dp) == 0;
        }

        public final float getDp() {
            return this.dp;
        }

        public int hashCode() {
            return Float.hashCode(this.dp);
        }

        @NotNull
        public String toString() {
            return "MADimensionInDp(dp=" + this.dp + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeFloat(this.dp);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "px", "", "<init>", "(I)V", "getPx", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MADimensionInPx extends MADimensionSpec {

        @NotNull
        public static final Parcelable.Creator<MADimensionInPx> CREATOR = new Creator();
        private final int px;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MADimensionInPx> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADimensionInPx createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MADimensionInPx(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADimensionInPx[] newArray(int i) {
                return new MADimensionInPx[i];
            }
        }

        public MADimensionInPx(int i) {
            super(null);
            this.px = i;
        }

        public static /* synthetic */ MADimensionInPx copy$default(MADimensionInPx mADimensionInPx, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mADimensionInPx.px;
            }
            return mADimensionInPx.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPx() {
            return this.px;
        }

        @NotNull
        public final MADimensionInPx copy(int px) {
            return new MADimensionInPx(px);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MADimensionInPx) && this.px == ((MADimensionInPx) other).px;
        }

        public final int getPx() {
            return this.px;
        }

        public int hashCode() {
            return Integer.hashCode(this.px);
        }

        @NotNull
        public String toString() {
            return "MADimensionInPx(px=" + this.px + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.px);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionRes;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "ref", "", "<init>", "(I)V", "getRef", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MADimensionRes extends MADimensionSpec {

        @NotNull
        public static final Parcelable.Creator<MADimensionRes> CREATOR = new Creator();
        private final int ref;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MADimensionRes> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADimensionRes createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MADimensionRes(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MADimensionRes[] newArray(int i) {
                return new MADimensionRes[i];
            }
        }

        public MADimensionRes(int i) {
            super(null);
            this.ref = i;
        }

        public static /* synthetic */ MADimensionRes copy$default(MADimensionRes mADimensionRes, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mADimensionRes.ref;
            }
            return mADimensionRes.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRef() {
            return this.ref;
        }

        @NotNull
        public final MADimensionRes copy(int ref) {
            return new MADimensionRes(ref);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MADimensionRes) && this.ref == ((MADimensionRes) other).ref;
        }

        public final int getRef() {
            return this.ref;
        }

        public int hashCode() {
            return Integer.hashCode(this.ref);
        }

        @NotNull
        public String toString() {
            return "MADimensionRes(ref=" + this.ref + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.ref);
        }
    }

    public /* synthetic */ MADimensionSpec(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MADimensionSpec() {
    }
}
