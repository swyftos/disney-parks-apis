package com.disney.wdpro.ma.support.images;

import android.os.Parcel;
import android.os.Parcelable;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: MAImageAssetType.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "Landroid/os/Parcelable;", "()V", "MAImageUrl", "MAPeptasiaIcon", "MAResourceImage", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MAImageAssetType implements Parcelable {
    public /* synthetic */ MAImageAssetType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MAImageAssetType() {
    }

    /* JADX INFO: compiled from: MAImageAssetType.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ \u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "", "url", "", "placeholderResId", "", "sizeInDp", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "placeholderSpec", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getUrl", "Ljava/lang/Integer;", "getPlaceholderResId", "()Ljava/lang/Integer;", "Ljava/lang/Float;", "getSizeInDp", "()Ljava/lang/Float;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "getPlaceholderSpec", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAImageUrl extends MAImageAssetType {
        public static final Parcelable.Creator<MAImageUrl> CREATOR = new Creator();
        private final Integer placeholderResId;
        private final MADrawableSpec placeholderSpec;
        private final Float sizeInDp;
        private final String url;

        /* JADX INFO: compiled from: MAImageAssetType.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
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

        @Override // android.os.Parcelable
        public int describeContents() {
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
            return Intrinsics.areEqual(this.url, mAImageUrl.url) && Intrinsics.areEqual(this.placeholderResId, mAImageUrl.placeholderResId) && Intrinsics.areEqual((Object) this.sizeInDp, (Object) mAImageUrl.sizeInDp) && Intrinsics.areEqual(this.placeholderSpec, mAImageUrl.placeholderSpec);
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
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.url);
            Integer num = this.placeholderResId;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            Float f = this.sizeInDp;
            if (f == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeFloat(f.floatValue());
            }
            parcel.writeParcelable(this.placeholderSpec, flags);
        }

        public /* synthetic */ MAImageUrl(String str, Integer num, Float f, MADrawableSpec mADrawableSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : f, (i & 8) != 0 ? null : mADrawableSpec);
        }

        public final String getUrl() {
            return this.url;
        }

        public final Integer getPlaceholderResId() {
            return this.placeholderResId;
        }

        public final Float getSizeInDp() {
            return this.sizeInDp;
        }

        public final MADrawableSpec getPlaceholderSpec() {
            return this.placeholderSpec;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAImageUrl(String url, Integer num, Float f, MADrawableSpec mADrawableSpec) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.placeholderResId = num;
            this.sizeInDp = f;
            this.placeholderSpec = mADrawableSpec;
        }
    }

    /* JADX INFO: compiled from: MAImageAssetType.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "", "resourceId", "", "sizeInDp", "<init>", "(ILjava/lang/Float;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getResourceId", "Ljava/lang/Float;", "getSizeInDp", "()Ljava/lang/Float;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAResourceImage extends MAImageAssetType {
        public static final Parcelable.Creator<MAResourceImage> CREATOR = new Creator();
        private final int resourceId;
        private final Float sizeInDp;

        /* JADX INFO: compiled from: MAImageAssetType.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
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

        @Override // android.os.Parcelable
        public int describeContents() {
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
            return this.resourceId == mAResourceImage.resourceId && Intrinsics.areEqual((Object) this.sizeInDp, (Object) mAResourceImage.sizeInDp);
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
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeInt(this.resourceId);
            Float f = this.sizeInDp;
            if (f == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeFloat(f.floatValue());
            }
        }

        public MAResourceImage(int i, Float f) {
            super(null);
            this.resourceId = i;
            this.sizeInDp = f;
        }

        public /* synthetic */ MAResourceImage(int i, Float f, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : f);
        }

        public final int getResourceId() {
            return this.resourceId;
        }

        public final Float getSizeInDp() {
            return this.sizeInDp;
        }
    }

    /* JADX INFO: compiled from: MAImageAssetType.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "", "peptasiaText", "", JingleFileTransferChild.ELEM_SIZE, "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "colorType", "<init>", "(Ljava/lang/String;FLcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getPeptasiaText", CoreConstants.Wrapper.Type.FLUTTER, "getSize", "()F", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getColorType", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "Companion", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAPeptasiaIcon extends MAImageAssetType {
        private final MAColorType colorType;
        private final String peptasiaText;
        private final float size;
        public static final Parcelable.Creator<MAPeptasiaIcon> CREATOR = new Creator();

        /* JADX INFO: compiled from: MAImageAssetType.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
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

        @Override // android.os.Parcelable
        public int describeContents() {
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

        public int hashCode() {
            int iHashCode = ((this.peptasiaText.hashCode() * 31) + Float.hashCode(this.size)) * 31;
            MAColorType mAColorType = this.colorType;
            return iHashCode + (mAColorType == null ? 0 : mAColorType.hashCode());
        }

        public String toString() {
            return "MAPeptasiaIcon(peptasiaText=" + this.peptasiaText + ", size=" + this.size + ", colorType=" + this.colorType + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.peptasiaText);
            parcel.writeFloat(this.size);
            parcel.writeParcelable(this.colorType, flags);
        }

        public /* synthetic */ MAPeptasiaIcon(String str, float f, MAColorType mAColorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? 18.0f : f, (i & 4) != 0 ? null : mAColorType);
        }

        public final String getPeptasiaText() {
            return this.peptasiaText;
        }

        public final float getSize() {
            return this.size;
        }

        public final MAColorType getColorType() {
            return this.colorType;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAPeptasiaIcon(String peptasiaText, float f, MAColorType mAColorType) {
            super(null);
            Intrinsics.checkNotNullParameter(peptasiaText, "peptasiaText");
            this.peptasiaText = peptasiaText;
            this.size = f;
            this.colorType = mAColorType;
        }
    }
}
