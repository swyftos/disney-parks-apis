package com.disney.wdpro.ma.view_commons.opacity;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "Landroid/os/Parcelable;", "<init>", "()V", "MAOpacityAlphaPercentage", "MAOpacityPixelValue", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec$MAOpacityAlphaPercentage;", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec$MAOpacityPixelValue;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAOpacitySpec implements Parcelable {

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec$MAOpacityAlphaPercentage;", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "percentage", "", "<init>", "(F)V", "getPercentage", "()F", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAOpacityAlphaPercentage extends MAOpacitySpec {

        @NotNull
        public static final Parcelable.Creator<MAOpacityAlphaPercentage> CREATOR = new Creator();
        private final float percentage;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAOpacityAlphaPercentage> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAOpacityAlphaPercentage createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAOpacityAlphaPercentage(parcel.readFloat());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAOpacityAlphaPercentage[] newArray(int i) {
                return new MAOpacityAlphaPercentage[i];
            }
        }

        public MAOpacityAlphaPercentage(float f) {
            super(null);
            this.percentage = f;
        }

        public static /* synthetic */ MAOpacityAlphaPercentage copy$default(MAOpacityAlphaPercentage mAOpacityAlphaPercentage, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = mAOpacityAlphaPercentage.percentage;
            }
            return mAOpacityAlphaPercentage.copy(f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getPercentage() {
            return this.percentage;
        }

        @NotNull
        public final MAOpacityAlphaPercentage copy(float percentage) {
            return new MAOpacityAlphaPercentage(percentage);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAOpacityAlphaPercentage) && Float.compare(this.percentage, ((MAOpacityAlphaPercentage) other).percentage) == 0;
        }

        public final float getPercentage() {
            return this.percentage;
        }

        public int hashCode() {
            return Float.hashCode(this.percentage);
        }

        @NotNull
        public String toString() {
            return "MAOpacityAlphaPercentage(percentage=" + this.percentage + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeFloat(this.percentage);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec$MAOpacityPixelValue;", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec;", "opacity", "", "<init>", "(I)V", "getOpacity", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAOpacityPixelValue extends MAOpacitySpec {

        @NotNull
        public static final Parcelable.Creator<MAOpacityPixelValue> CREATOR = new Creator();
        private final int opacity;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAOpacityPixelValue> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAOpacityPixelValue createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAOpacityPixelValue(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAOpacityPixelValue[] newArray(int i) {
                return new MAOpacityPixelValue[i];
            }
        }

        public MAOpacityPixelValue(int i) {
            super(null);
            this.opacity = i;
        }

        public static /* synthetic */ MAOpacityPixelValue copy$default(MAOpacityPixelValue mAOpacityPixelValue, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mAOpacityPixelValue.opacity;
            }
            return mAOpacityPixelValue.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getOpacity() {
            return this.opacity;
        }

        @NotNull
        public final MAOpacityPixelValue copy(int opacity) {
            return new MAOpacityPixelValue(opacity);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAOpacityPixelValue) && this.opacity == ((MAOpacityPixelValue) other).opacity;
        }

        public final int getOpacity() {
            return this.opacity;
        }

        public int hashCode() {
            return Integer.hashCode(this.opacity);
        }

        @NotNull
        public String toString() {
            return "MAOpacityPixelValue(opacity=" + this.opacity + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.opacity);
        }
    }

    public /* synthetic */ MAOpacitySpec(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MAOpacitySpec() {
    }
}
