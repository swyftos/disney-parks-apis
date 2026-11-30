package com.disney.wdpro.ma.support.images;

import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "Landroid/os/Parcelable;", "<init>", "()V", "MAImageUrl", "MAResourceImage", "MAPeptasiaIcon", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public abstract class MAImageAssetType implements Parcelable {
    public /* synthetic */ MAImageAssetType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0003J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "resourceId", MMEConstants.EMPTY, "sizeInDp", MMEConstants.EMPTY, "<init>", "(ILjava/lang/Float;)V", "getResourceId", "()I", "getSizeInDp", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "copy", "(ILjava/lang/Float;)Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", MMEConstants.EMPTY, "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MAResourceImage extends MAImageAssetType {
        public static final Parcelable.Creator<MAResourceImage> CREATOR = new Creator();
        private final int resourceId;
        private final Float sizeInDp;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAResourceImage> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAResourceImage createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAResourceImage(parcel.readInt(), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAResourceImage[] newArray(int i) {
                return new MAResourceImage[i];
            }
        }

        public MAResourceImage(int i, Float f) {
            super(null);
            this.resourceId = i;
            this.sizeInDp = f;
        }

        public static /* synthetic */ MAResourceImage copy$default(MAResourceImage mAResourceImage, int i, Float f, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mAResourceImage.resourceId;
            }
            if ((i2 & 2) != 0) {
                f = mAResourceImage.sizeInDp;
            }
            return mAResourceImage.copy(i, f);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getResourceId() {
            return this.resourceId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Float getSizeInDp() {
            return this.sizeInDp;
        }

        public final MAResourceImage copy(int resourceId, Float sizeInDp) {
            return new MAResourceImage(resourceId, sizeInDp);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAResourceImage)) {
                return false;
            }
            MAResourceImage mAResourceImage = (MAResourceImage) other;
            return this.resourceId == mAResourceImage.resourceId && Intrinsics.areEqual(this.sizeInDp, mAResourceImage.sizeInDp);
        }

        public final int getResourceId() {
            return this.resourceId;
        }

        public final Float getSizeInDp() {
            return this.sizeInDp;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.resourceId) * 31;
            Float f = this.sizeInDp;
            return iHashCode + (f == null ? 0 : f.hashCode());
        }

        public String toString() {
            return "MAResourceImage(resourceId=" + this.resourceId + ", sizeInDp=" + this.sizeInDp + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.resourceId);
            Float f = this.sizeInDp;
            if (f == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeFloat(f.floatValue());
            }
        }

        public /* synthetic */ MAResourceImage(int i, Float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : f);
        }
    }

    private MAImageAssetType() {
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "peptasiaText", MMEConstants.EMPTY, "size", MMEConstants.EMPTY, "colorType", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "<init>", "(Ljava/lang/String;FLcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "getPeptasiaText", "()Ljava/lang/String;", "getSize", "()F", "getColorType", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "component1", "component2", "component3", "copy", "describeContents", MMEConstants.EMPTY, "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "Companion", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MAPeptasiaIcon extends MAImageAssetType {
        private static final float DEFAULT_ICON_SIZE = 18.0f;
        private final MAColorType colorType;
        private final String peptasiaText;
        private final float size;
        public static final Parcelable.Creator<MAPeptasiaIcon> CREATOR = new Creator();

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAPeptasiaIcon> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAPeptasiaIcon createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAPeptasiaIcon(parcel.readString(), parcel.readFloat(), (MAColorType) parcel.readParcelable(MAPeptasiaIcon.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAPeptasiaIcon[] newArray(int i) {
                return new MAPeptasiaIcon[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAPeptasiaIcon(String str, float f, MAColorType mAColorType) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "peptasiaText");
            this.peptasiaText = str;
            this.size = f;
            this.colorType = mAColorType;
        }

        public static /* synthetic */ MAPeptasiaIcon copy$default(MAPeptasiaIcon mAPeptasiaIcon, String str, float f, MAColorType mAColorType, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAPeptasiaIcon.peptasiaText;
            }
            if ((i & 2) != 0) {
                f = mAPeptasiaIcon.size;
            }
            if ((i & 4) != 0) {
                mAColorType = mAPeptasiaIcon.colorType;
            }
            return mAPeptasiaIcon.copy(str, f, mAColorType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPeptasiaText() {
            return this.peptasiaText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAColorType getColorType() {
            return this.colorType;
        }

        public final MAPeptasiaIcon copy(String peptasiaText, float size, MAColorType colorType) {
            Intrinsics.checkNotNullParameter(peptasiaText, "peptasiaText");
            return new MAPeptasiaIcon(peptasiaText, size, colorType);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAPeptasiaIcon)) {
                return false;
            }
            MAPeptasiaIcon mAPeptasiaIcon = (MAPeptasiaIcon) other;
            return Intrinsics.areEqual(this.peptasiaText, mAPeptasiaIcon.peptasiaText) && Float.compare(this.size, mAPeptasiaIcon.size) == 0 && Intrinsics.areEqual(this.colorType, mAPeptasiaIcon.colorType);
        }

        public final MAColorType getColorType() {
            return this.colorType;
        }

        public final String getPeptasiaText() {
            return this.peptasiaText;
        }

        public final float getSize() {
            return this.size;
        }

        public int hashCode() {
            int iHashCode = ((this.peptasiaText.hashCode() * 31) + Float.hashCode(this.size)) * 31;
            MAColorType mAColorType = this.colorType;
            return iHashCode + (mAColorType == null ? 0 : mAColorType.hashCode());
        }

        public String toString() {
            return "MAPeptasiaIcon(peptasiaText=" + this.peptasiaText + ", size=" + this.size + ", colorType=" + this.colorType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.peptasiaText);
            dest.writeFloat(this.size);
            dest.writeParcelable(this.colorType, flags);
        }

        public /* synthetic */ MAPeptasiaIcon(String str, float f, MAColorType mAColorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? DEFAULT_ICON_SIZE : f, (i & 4) != 0 ? null : mAColorType);
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J<\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0005J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "url", MMEConstants.EMPTY, "placeholderResId", MMEConstants.EMPTY, "sizeInDp", MMEConstants.EMPTY, "placeholderSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)V", "getUrl", "()Ljava/lang/String;", "getPlaceholderResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSizeInDp", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getPlaceholderSpec", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "describeContents", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", "toString", "writeToParcel", MMEConstants.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final /* data */ class MAImageUrl extends MAImageAssetType {
        public static final Parcelable.Creator<MAImageUrl> CREATOR = new Creator();
        private final Integer placeholderResId;
        private final MADrawableSpec placeholderSpec;
        private final Float sizeInDp;
        private final String url;

        @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAImageUrl> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAImageUrl createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAImageUrl(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null, (MADrawableSpec) parcel.readParcelable(MAImageUrl.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAImageUrl[] newArray(int i) {
                return new MAImageUrl[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAImageUrl(String str, Integer num, Float f, MADrawableSpec mADrawableSpec) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
            this.placeholderResId = num;
            this.sizeInDp = f;
            this.placeholderSpec = mADrawableSpec;
        }

        public static /* synthetic */ MAImageUrl copy$default(MAImageUrl mAImageUrl, String str, Integer num, Float f, MADrawableSpec mADrawableSpec, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAImageUrl.url;
            }
            if ((i & 2) != 0) {
                num = mAImageUrl.placeholderResId;
            }
            if ((i & 4) != 0) {
                f = mAImageUrl.sizeInDp;
            }
            if ((i & 8) != 0) {
                mADrawableSpec = mAImageUrl.placeholderSpec;
            }
            return mAImageUrl.copy(str, num, f, mADrawableSpec);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getPlaceholderResId() {
            return this.placeholderResId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Float getSizeInDp() {
            return this.sizeInDp;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MADrawableSpec getPlaceholderSpec() {
            return this.placeholderSpec;
        }

        public final MAImageUrl copy(String url, Integer placeholderResId, Float sizeInDp, MADrawableSpec placeholderSpec) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new MAImageUrl(url, placeholderResId, sizeInDp, placeholderSpec);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAImageUrl)) {
                return false;
            }
            MAImageUrl mAImageUrl = (MAImageUrl) other;
            return Intrinsics.areEqual(this.url, mAImageUrl.url) && Intrinsics.areEqual(this.placeholderResId, mAImageUrl.placeholderResId) && Intrinsics.areEqual(this.sizeInDp, mAImageUrl.sizeInDp) && Intrinsics.areEqual(this.placeholderSpec, mAImageUrl.placeholderSpec);
        }

        public final Integer getPlaceholderResId() {
            return this.placeholderResId;
        }

        public final MADrawableSpec getPlaceholderSpec() {
            return this.placeholderSpec;
        }

        public final Float getSizeInDp() {
            return this.sizeInDp;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            Integer num = this.placeholderResId;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Float f = this.sizeInDp;
            int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
            MADrawableSpec mADrawableSpec = this.placeholderSpec;
            return iHashCode3 + (mADrawableSpec != null ? mADrawableSpec.hashCode() : 0);
        }

        public String toString() {
            return "MAImageUrl(url=" + this.url + ", placeholderResId=" + this.placeholderResId + ", sizeInDp=" + this.sizeInDp + ", placeholderSpec=" + this.placeholderSpec + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.url);
            Integer num = this.placeholderResId;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            Float f = this.sizeInDp;
            if (f == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeFloat(f.floatValue());
            }
            dest.writeParcelable(this.placeholderSpec, flags);
        }

        public /* synthetic */ MAImageUrl(String str, Integer num, Float f, MADrawableSpec mADrawableSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : f, (i & 8) != 0 ? null : mADrawableSpec);
        }
    }
}
