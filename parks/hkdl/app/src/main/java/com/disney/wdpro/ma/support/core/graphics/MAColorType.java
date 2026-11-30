package com.disney.wdpro.ma.support.core.graphics;

import android.content.Context;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.result.Result;
import h4.h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "Landroid/os/Parcelable;", "<init>", "()V", "toColorInt", "Lcom/disney/wdpro/ma/support/core/result/Result;", MMEConstants.EMPTY, "context", "Landroid/content/Context;", "MAResourceColor", "MAIntColor", "MAHexColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType$MAHexColor;", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType$MAIntColor;", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType$MAResourceColor;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public abstract class MAColorType implements Parcelable {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MAColorType$MAHexColor;", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "hexCode", MMEConstants.EMPTY, "<init>", "(Ljava/lang/String;)V", "getHexCode", "()Ljava/lang/String;", "component1", "copy", "describeContents", MMEConstants.EMPTY, "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MAHexColor extends MAColorType {
        public static final Parcelable.Creator<MAHexColor> CREATOR = new Creator();
        private final String hexCode;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAHexColor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAHexColor createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAHexColor(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAHexColor[] newArray(int i) {
                return new MAHexColor[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAHexColor(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "hexCode");
            this.hexCode = str;
        }

        public static /* synthetic */ MAHexColor copy$default(MAHexColor mAHexColor, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAHexColor.hexCode;
            }
            return mAHexColor.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHexCode() {
            return this.hexCode;
        }

        public final MAHexColor copy(String hexCode) {
            Intrinsics.checkNotNullParameter(hexCode, "hexCode");
            return new MAHexColor(hexCode);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAHexColor) && Intrinsics.areEqual(this.hexCode, ((MAHexColor) other).hexCode);
        }

        public final String getHexCode() {
            return this.hexCode;
        }

        public int hashCode() {
            return this.hexCode.hashCode();
        }

        public String toString() {
            return "MAHexColor(hexCode=" + this.hexCode + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.hexCode);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MAColorType$MAIntColor;", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "color", MMEConstants.EMPTY, "<init>", "(I)V", "getColor", "()I", "component1", "copy", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MAIntColor extends MAColorType {
        public static final Parcelable.Creator<MAIntColor> CREATOR = new Creator();
        private final int color;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAIntColor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAIntColor createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAIntColor(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAIntColor[] newArray(int i) {
                return new MAIntColor[i];
            }
        }

        public MAIntColor(int i) {
            super(null);
            this.color = i;
        }

        public static /* synthetic */ MAIntColor copy$default(MAIntColor mAIntColor, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mAIntColor.color;
            }
            return mAIntColor.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        public final MAIntColor copy(int color) {
            return new MAIntColor(color);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAIntColor) && this.color == ((MAIntColor) other).color;
        }

        public final int getColor() {
            return this.color;
        }

        public int hashCode() {
            return Integer.hashCode(this.color);
        }

        public String toString() {
            return "MAIntColor(color=" + this.color + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.color);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/core/graphics/MAColorType$MAResourceColor;", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "colorReference", MMEConstants.EMPTY, "<init>", "(I)V", "getColorReference", "()I", "component1", "copy", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MAResourceColor extends MAColorType {
        public static final Parcelable.Creator<MAResourceColor> CREATOR = new Creator();
        private final int colorReference;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAResourceColor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAResourceColor createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAResourceColor(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAResourceColor[] newArray(int i) {
                return new MAResourceColor[i];
            }
        }

        public MAResourceColor(int i) {
            super(null);
            this.colorReference = i;
        }

        public static /* synthetic */ MAResourceColor copy$default(MAResourceColor mAResourceColor, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mAResourceColor.colorReference;
            }
            return mAResourceColor.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getColorReference() {
            return this.colorReference;
        }

        public final MAResourceColor copy(int colorReference) {
            return new MAResourceColor(colorReference);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MAResourceColor) && this.colorReference == ((MAResourceColor) other).colorReference;
        }

        public final int getColorReference() {
            return this.colorReference;
        }

        public int hashCode() {
            return Integer.hashCode(this.colorReference);
        }

        public String toString() {
            return "MAResourceColor(colorReference=" + this.colorReference + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.colorReference);
        }
    }

    public /* synthetic */ MAColorType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ Result toColorInt$default(MAColorType mAColorType, Context context, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toColorInt");
        }
        if ((i & 1) != 0) {
            context = null;
        }
        return mAColorType.toColorInt(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Result<Integer> toColorInt(Context context) throws NoWhenBranchMatchedException {
        if (this instanceof MAResourceColor) {
            return context != null ? new Result.Success(Integer.valueOf(h.d(context.getResources(), ((MAResourceColor) this).getColorReference(), context.getTheme()))) : new Result.Failure(new MAUnableToParseContextWasNullException());
        }
        if (!(this instanceof MAHexColor)) {
            if (this instanceof MAIntColor) {
                return new Result.Success(Integer.valueOf(((MAIntColor) this).getColor()));
            }
            throw new NoWhenBranchMatchedException();
        }
        try {
            return new Result.Success(Integer.valueOf(Color.parseColor(((MAHexColor) this).getHexCode())));
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = MMEConstants.EMPTY;
            }
            return new Result.Failure(new MAUnableToParseColorException(message));
        }
    }

    private MAColorType() {
    }
}
