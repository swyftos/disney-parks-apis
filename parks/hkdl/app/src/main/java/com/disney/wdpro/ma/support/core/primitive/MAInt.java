package com.disney.wdpro.ma.support.core.primitive;

import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\u0011\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002J\u0010\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/core/primitive/MAInt;", MMEConstants.EMPTY, "value", MMEConstants.EMPTY, "<init>", "(I)V", "getValue", "()I", "unaryMinus", "plus", "other", "minus", "times", "div", "rem", "discernResult", "result", "MANonNegativeInt", "MANegativeInt", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANegativeInt;", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANonNegativeInt;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public abstract class MAInt {
    private final int value;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\u0004J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANegativeInt;", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt;", "Landroid/os/Parcelable;", "value", MMEConstants.EMPTY, "<init>", "(I)V", "getValue", "()I", "component1", "copy", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MANegativeInt extends MAInt implements Parcelable {
        public static final Parcelable.Creator<MANegativeInt> CREATOR = new Creator();
        private final int value;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MANegativeInt> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MANegativeInt createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MANegativeInt(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MANegativeInt[] newArray(int i) {
                return new MANegativeInt[i];
            }
        }

        public MANegativeInt(int i) {
            super(i, null);
            this.value = i;
            if (getValue() >= 0) {
                throw new IllegalArgumentException("Value must be negative for MANegativeInt");
            }
        }

        public static /* synthetic */ MANegativeInt copy$default(MANegativeInt mANegativeInt, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mANegativeInt.value;
            }
            return mANegativeInt.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        public final MANegativeInt copy(int value) {
            return new MANegativeInt(value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MANegativeInt) && this.value == ((MANegativeInt) other).value;
        }

        @Override // com.disney.wdpro.ma.support.core.primitive.MAInt
        public int getValue() {
            return this.value;
        }

        public int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return "MANegativeInt(value=" + this.value + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.value);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\u0004J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/support/core/primitive/MAInt$MANonNegativeInt;", "Lcom/disney/wdpro/ma/support/core/primitive/MAInt;", "Landroid/os/Parcelable;", "value", MMEConstants.EMPTY, "<init>", "(I)V", "getValue", "()I", "component1", "copy", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MANonNegativeInt extends MAInt implements Parcelable {
        public static final Parcelable.Creator<MANonNegativeInt> CREATOR = new Creator();
        private final int value;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MANonNegativeInt> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MANonNegativeInt createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MANonNegativeInt(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MANonNegativeInt[] newArray(int i) {
                return new MANonNegativeInt[i];
            }
        }

        public MANonNegativeInt(int i) {
            super(i, null);
            this.value = i;
            if (getValue() < 0) {
                throw new IllegalArgumentException("Value must be non-negative for MANonNegativeInt");
            }
        }

        public static /* synthetic */ MANonNegativeInt copy$default(MANonNegativeInt mANonNegativeInt, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mANonNegativeInt.value;
            }
            return mANonNegativeInt.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        public final MANonNegativeInt copy(int value) {
            return new MANonNegativeInt(value);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MANonNegativeInt) && this.value == ((MANonNegativeInt) other).value;
        }

        @Override // com.disney.wdpro.ma.support.core.primitive.MAInt
        public int getValue() {
            return this.value;
        }

        public int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return "MANonNegativeInt(value=" + this.value + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.value);
        }
    }

    public /* synthetic */ MAInt(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private final MAInt discernResult(int result) {
        return result >= 0 ? new MANonNegativeInt(result) : new MANegativeInt(result);
    }

    public final MAInt div(MAInt other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return discernResult(getValue() / other.getValue());
    }

    public int getValue() {
        return this.value;
    }

    public final MAInt minus(MAInt other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return discernResult(getValue() - other.getValue());
    }

    public final MAInt plus(MAInt other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return discernResult(getValue() + other.getValue());
    }

    public final MAInt rem(MAInt other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return discernResult(getValue() % other.getValue());
    }

    public final MAInt times(MAInt other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return discernResult(getValue() * other.getValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final MAInt unaryMinus() throws NoWhenBranchMatchedException {
        if (this instanceof MANegativeInt) {
            return new MANonNegativeInt(-((MANegativeInt) this).getValue());
        }
        if (!(this instanceof MANonNegativeInt)) {
            throw new NoWhenBranchMatchedException();
        }
        MANonNegativeInt mANonNegativeInt = (MANonNegativeInt) this;
        return mANonNegativeInt.getValue() > 0 ? new MANegativeInt(-mANonNegativeInt.getValue()) : this;
    }

    private MAInt(int i) {
        this.value = i;
    }
}
