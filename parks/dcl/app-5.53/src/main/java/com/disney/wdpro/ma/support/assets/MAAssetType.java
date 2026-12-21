package com.disney.wdpro.ma.support.assets;

import android.animation.Animator;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAAssetType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Landroid/os/Parcelable;", "()V", "MAImageAsset", "MALottieAsset", "MAVideoAsset", "MAVideoLoopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MAAssetType implements Parcelable {

    /* JADX INFO: compiled from: MAAssetType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "", "(Ljava/lang/String;I)V", "ONCE", "LOOP", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum MAVideoLoopMode {
        ONCE,
        LOOP
    }

    public /* synthetic */ MAAssetType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MAAssetType() {
    }

    /* JADX INFO: compiled from: MAAssetType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "()V", "Landroid/animation/Animator$AnimatorListener;", "animatorListener", "Landroid/animation/Animator$AnimatorListener;", "getAnimatorListener", "()Landroid/animation/Animator$AnimatorListener;", "setAnimatorListener", "(Landroid/animation/Animator$AnimatorListener;)V", "MALocalLottieAsset", "MANetworkLottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MANetworkLottieAsset;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class MALottieAsset extends MAAssetType {
        private Animator.AnimatorListener animatorListener;

        public /* synthetic */ MALottieAsset(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MALottieAsset() {
            super(null);
        }

        public final Animator.AnimatorListener getAnimatorListener() {
            return this.animatorListener;
        }

        /* JADX INFO: compiled from: MAAssetType.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MANetworkLottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "", "url", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "loopMode", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getUrl", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "getLoopMode", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class MANetworkLottieAsset extends MALottieAsset {
            public static final Parcelable.Creator<MANetworkLottieAsset> CREATOR = new Creator();
            private final MAVideoLoopMode loopMode;
            private final String url;

            /* JADX INFO: compiled from: MAAssetType.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<MANetworkLottieAsset> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MANetworkLottieAsset createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new MANetworkLottieAsset(parcel.readString(), MAVideoLoopMode.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MANetworkLottieAsset[] newArray(int i) {
                    return new MANetworkLottieAsset[i];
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
                if (!(other instanceof MANetworkLottieAsset)) {
                    return false;
                }
                MANetworkLottieAsset mANetworkLottieAsset = (MANetworkLottieAsset) other;
                return Intrinsics.areEqual(this.url, mANetworkLottieAsset.url) && this.loopMode == mANetworkLottieAsset.loopMode;
            }

            public int hashCode() {
                return (this.url.hashCode() * 31) + this.loopMode.hashCode();
            }

            public String toString() {
                return "MANetworkLottieAsset(url=" + this.url + ", loopMode=" + this.loopMode + ")";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.checkNotNullParameter(parcel, "out");
                parcel.writeString(this.url);
                parcel.writeString(this.loopMode.name());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MANetworkLottieAsset(String url, MAVideoLoopMode loopMode) {
                super(null);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(loopMode, "loopMode");
                this.url = url;
                this.loopMode = loopMode;
            }

            public final MAVideoLoopMode getLoopMode() {
                return this.loopMode;
            }

            public final String getUrl() {
                return this.url;
            }
        }

        /* JADX INFO: compiled from: MAAssetType.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "", "resourceId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "loopMode", "<init>", "(ILcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getResourceId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "getLoopMode", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class MALocalLottieAsset extends MALottieAsset {
            public static final Parcelable.Creator<MALocalLottieAsset> CREATOR = new Creator();
            private final MAVideoLoopMode loopMode;
            private final int resourceId;

            /* JADX INFO: compiled from: MAAssetType.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<MALocalLottieAsset> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MALocalLottieAsset createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new MALocalLottieAsset(parcel.readInt(), MAVideoLoopMode.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final MALocalLottieAsset[] newArray(int i) {
                    return new MALocalLottieAsset[i];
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
                if (!(other instanceof MALocalLottieAsset)) {
                    return false;
                }
                MALocalLottieAsset mALocalLottieAsset = (MALocalLottieAsset) other;
                return this.resourceId == mALocalLottieAsset.resourceId && this.loopMode == mALocalLottieAsset.loopMode;
            }

            public int hashCode() {
                return (Integer.hashCode(this.resourceId) * 31) + this.loopMode.hashCode();
            }

            public String toString() {
                return "MALocalLottieAsset(resourceId=" + this.resourceId + ", loopMode=" + this.loopMode + ")";
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.checkNotNullParameter(parcel, "out");
                parcel.writeInt(this.resourceId);
                parcel.writeString(this.loopMode.name());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MALocalLottieAsset(int i, MAVideoLoopMode loopMode) {
                super(null);
                Intrinsics.checkNotNullParameter(loopMode, "loopMode");
                this.resourceId = i;
                this.loopMode = loopMode;
            }

            public final MAVideoLoopMode getLoopMode() {
                return this.loopMode;
            }

            public final int getResourceId() {
                return this.resourceId;
            }
        }
    }

    /* JADX INFO: compiled from: MAAssetType.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "", "url", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "loopMode", "", "videoBackgroundColor", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getUrl", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "getLoopMode", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "I", "getVideoBackgroundColor", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAVideoAsset extends MAAssetType {
        public static final Parcelable.Creator<MAVideoAsset> CREATOR = new Creator();
        private final MAVideoLoopMode loopMode;
        private final String url;
        private final int videoBackgroundColor;

        /* JADX INFO: compiled from: MAAssetType.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAVideoAsset> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAVideoAsset createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAVideoAsset(parcel.readString(), MAVideoLoopMode.valueOf(parcel.readString()), parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAVideoAsset[] newArray(int i) {
                return new MAVideoAsset[i];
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
            if (!(other instanceof MAVideoAsset)) {
                return false;
            }
            MAVideoAsset mAVideoAsset = (MAVideoAsset) other;
            return Intrinsics.areEqual(this.url, mAVideoAsset.url) && this.loopMode == mAVideoAsset.loopMode && this.videoBackgroundColor == mAVideoAsset.videoBackgroundColor;
        }

        public int hashCode() {
            return (((this.url.hashCode() * 31) + this.loopMode.hashCode()) * 31) + Integer.hashCode(this.videoBackgroundColor);
        }

        public String toString() {
            return "MAVideoAsset(url=" + this.url + ", loopMode=" + this.loopMode + ", videoBackgroundColor=" + this.videoBackgroundColor + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.url);
            parcel.writeString(this.loopMode.name());
            parcel.writeInt(this.videoBackgroundColor);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAVideoAsset(String url, MAVideoLoopMode loopMode, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(loopMode, "loopMode");
            this.url = url;
            this.loopMode = loopMode;
            this.videoBackgroundColor = i;
        }

        public /* synthetic */ MAVideoAsset(String str, MAVideoLoopMode mAVideoLoopMode, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, mAVideoLoopMode, (i2 & 4) != 0 ? -16777216 : i);
        }

        public final MAVideoLoopMode getLoopMode() {
            return this.loopMode;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: MAAssetType.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "imageType", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getImageType", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "getCropStrategy", "()Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAImageAsset extends MAAssetType {
        public static final Parcelable.Creator<MAImageAsset> CREATOR = new Creator();
        private final MAImageCropStrategy cropStrategy;
        private final MAImageAssetType imageType;

        /* JADX INFO: compiled from: MAAssetType.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAImageAsset> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAImageAsset createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAImageAsset((MAImageAssetType) parcel.readParcelable(MAImageAsset.class.getClassLoader()), MAImageCropStrategy.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAImageAsset[] newArray(int i) {
                return new MAImageAsset[i];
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
            if (!(other instanceof MAImageAsset)) {
                return false;
            }
            MAImageAsset mAImageAsset = (MAImageAsset) other;
            return Intrinsics.areEqual(this.imageType, mAImageAsset.imageType) && this.cropStrategy == mAImageAsset.cropStrategy;
        }

        public int hashCode() {
            return (this.imageType.hashCode() * 31) + this.cropStrategy.hashCode();
        }

        public String toString() {
            return "MAImageAsset(imageType=" + this.imageType + ", cropStrategy=" + this.cropStrategy + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeParcelable(this.imageType, flags);
            parcel.writeString(this.cropStrategy.name());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAImageAsset(MAImageAssetType imageType, MAImageCropStrategy cropStrategy) {
            super(null);
            Intrinsics.checkNotNullParameter(imageType, "imageType");
            Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
            this.imageType = imageType;
            this.cropStrategy = cropStrategy;
        }

        public /* synthetic */ MAImageAsset(MAImageAssetType mAImageAssetType, MAImageCropStrategy mAImageCropStrategy, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAImageAssetType, (i & 2) != 0 ? MAImageCropStrategy.NONE : mAImageCropStrategy);
        }

        public final MAImageCropStrategy getCropStrategy() {
            return this.cropStrategy;
        }

        public final MAImageAssetType getImageType() {
            return this.imageType;
        }
    }
}
