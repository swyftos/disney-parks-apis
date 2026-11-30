package com.disney.wdpro.ma.support.assets;

import android.animation.Animator;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Landroid/os/Parcelable;", "<init>", "()V", "MALottieAsset", "MAVideoAsset", "MAImageAsset", "MAVideoLoopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAAssetType implements Parcelable {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "()V", "animatorListener", "Landroid/animation/Animator$AnimatorListener;", "getAnimatorListener", "()Landroid/animation/Animator$AnimatorListener;", "setAnimatorListener", "(Landroid/animation/Animator$AnimatorListener;)V", "MANetworkLottieAsset", "MALocalLottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MANetworkLottieAsset;", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MALottieAsset extends MAAssetType {

        @Nullable
        private Animator.AnimatorListener animatorListener;

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0003J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MALocalLottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "resourceId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "<init>", "(ILcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;)V", "getResourceId", "()I", "getLoopMode", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "component1", "component2", "copy", "describeContents", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dest", "Landroid/os/Parcel;", "flags", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MALocalLottieAsset extends MALottieAsset {

            @NotNull
            public static final Parcelable.Creator<MALocalLottieAsset> CREATOR = new Creator();

            @NotNull
            private final MAVideoLoopMode loopMode;
            private final int resourceId;

            @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MALocalLottieAsset(int i, @NotNull MAVideoLoopMode mAVideoLoopMode) {
                super(null);
                Intrinsics.checkNotNullParameter(mAVideoLoopMode, "loopMode");
                this.resourceId = i;
                this.loopMode = mAVideoLoopMode;
            }

            public static /* synthetic */ MALocalLottieAsset copy$default(MALocalLottieAsset mALocalLottieAsset, int i, MAVideoLoopMode mAVideoLoopMode, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = mALocalLottieAsset.resourceId;
                }
                if ((i2 & 2) != 0) {
                    mAVideoLoopMode = mALocalLottieAsset.loopMode;
                }
                return mALocalLottieAsset.copy(i, mAVideoLoopMode);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getResourceId() {
                return this.resourceId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAVideoLoopMode getLoopMode() {
                return this.loopMode;
            }

            @NotNull
            public final MALocalLottieAsset copy(int resourceId, @NotNull MAVideoLoopMode loopMode) {
                Intrinsics.checkNotNullParameter(loopMode, "loopMode");
                return new MALocalLottieAsset(resourceId, loopMode);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MALocalLottieAsset)) {
                    return false;
                }
                MALocalLottieAsset mALocalLottieAsset = (MALocalLottieAsset) other;
                return this.resourceId == mALocalLottieAsset.resourceId && this.loopMode == mALocalLottieAsset.loopMode;
            }

            @NotNull
            public final MAVideoLoopMode getLoopMode() {
                return this.loopMode;
            }

            public final int getResourceId() {
                return this.resourceId;
            }

            public int hashCode() {
                return (Integer.hashCode(this.resourceId) * 31) + this.loopMode.hashCode();
            }

            @NotNull
            public String toString() {
                return "MALocalLottieAsset(resourceId=" + this.resourceId + ", loopMode=" + this.loopMode + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(this.resourceId);
                dest.writeString(this.loopMode.name());
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset$MANetworkLottieAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;)V", "getUrl", "()Ljava/lang/String;", "getLoopMode", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "component1", "component2", "copy", "describeContents", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", "writeToParcel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dest", "Landroid/os/Parcel;", "flags", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MANetworkLottieAsset extends MALottieAsset {

            @NotNull
            public static final Parcelable.Creator<MANetworkLottieAsset> CREATOR = new Creator();

            @NotNull
            private final MAVideoLoopMode loopMode;

            @NotNull
            private final String url;

            @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MANetworkLottieAsset(@NotNull String str, @NotNull MAVideoLoopMode mAVideoLoopMode) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                Intrinsics.checkNotNullParameter(mAVideoLoopMode, "loopMode");
                this.url = str;
                this.loopMode = mAVideoLoopMode;
            }

            public static /* synthetic */ MANetworkLottieAsset copy$default(MANetworkLottieAsset mANetworkLottieAsset, String str, MAVideoLoopMode mAVideoLoopMode, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mANetworkLottieAsset.url;
                }
                if ((i & 2) != 0) {
                    mAVideoLoopMode = mANetworkLottieAsset.loopMode;
                }
                return mANetworkLottieAsset.copy(str, mAVideoLoopMode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAVideoLoopMode getLoopMode() {
                return this.loopMode;
            }

            @NotNull
            public final MANetworkLottieAsset copy(@NotNull String url, @NotNull MAVideoLoopMode loopMode) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(loopMode, "loopMode");
                return new MANetworkLottieAsset(url, loopMode);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MANetworkLottieAsset)) {
                    return false;
                }
                MANetworkLottieAsset mANetworkLottieAsset = (MANetworkLottieAsset) other;
                return Intrinsics.areEqual(this.url, mANetworkLottieAsset.url) && this.loopMode == mANetworkLottieAsset.loopMode;
            }

            @NotNull
            public final MAVideoLoopMode getLoopMode() {
                return this.loopMode;
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return (this.url.hashCode() * 31) + this.loopMode.hashCode();
            }

            @NotNull
            public String toString() {
                return "MANetworkLottieAsset(url=" + this.url + ", loopMode=" + this.loopMode + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.url);
                dest.writeString(this.loopMode.name());
            }
        }

        public /* synthetic */ MALottieAsset(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Animator.AnimatorListener getAnimatorListener() {
            return this.animatorListener;
        }

        public final void setAnimatorListener(@Nullable Animator.AnimatorListener animatorListener) {
            this.animatorListener = animatorListener;
        }

        private MALottieAsset() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "ONCE", "LOOP", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MAVideoLoopMode {
        ONCE,
        LOOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MAVideoLoopMode> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ MAAssetType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "imageType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)V", "getImageType", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getCropStrategy", "()Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "component1", "component2", "copy", "describeContents", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dest", "Landroid/os/Parcel;", "flags", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAImageAsset extends MAAssetType {

        @NotNull
        public static final Parcelable.Creator<MAImageAsset> CREATOR = new Creator();

        @NotNull
        private final MAImageCropStrategy cropStrategy;

        @NotNull
        private final MAImageAssetType imageType;

        @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAImageAsset> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAImageAsset createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAImageAsset(parcel.readParcelable(MAImageAsset.class.getClassLoader()), MAImageCropStrategy.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAImageAsset[] newArray(int i) {
                return new MAImageAsset[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAImageAsset(@NotNull MAImageAssetType mAImageAssetType, @NotNull MAImageCropStrategy mAImageCropStrategy) {
            super(null);
            Intrinsics.checkNotNullParameter(mAImageAssetType, "imageType");
            Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
            this.imageType = mAImageAssetType;
            this.cropStrategy = mAImageCropStrategy;
        }

        public static /* synthetic */ MAImageAsset copy$default(MAImageAsset mAImageAsset, MAImageAssetType mAImageAssetType, MAImageCropStrategy mAImageCropStrategy, int i, Object obj) {
            if ((i & 1) != 0) {
                mAImageAssetType = mAImageAsset.imageType;
            }
            if ((i & 2) != 0) {
                mAImageCropStrategy = mAImageAsset.cropStrategy;
            }
            return mAImageAsset.copy(mAImageAssetType, mAImageCropStrategy);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAImageAssetType getImageType() {
            return this.imageType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAImageCropStrategy getCropStrategy() {
            return this.cropStrategy;
        }

        @NotNull
        public final MAImageAsset copy(@NotNull MAImageAssetType imageType, @NotNull MAImageCropStrategy cropStrategy) {
            Intrinsics.checkNotNullParameter(imageType, "imageType");
            Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
            return new MAImageAsset(imageType, cropStrategy);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAImageAsset)) {
                return false;
            }
            MAImageAsset mAImageAsset = (MAImageAsset) other;
            return Intrinsics.areEqual(this.imageType, mAImageAsset.imageType) && this.cropStrategy == mAImageAsset.cropStrategy;
        }

        @NotNull
        public final MAImageCropStrategy getCropStrategy() {
            return this.cropStrategy;
        }

        @NotNull
        public final MAImageAssetType getImageType() {
            return this.imageType;
        }

        public int hashCode() {
            return (this.imageType.hashCode() * 31) + this.cropStrategy.hashCode();
        }

        @NotNull
        public String toString() {
            return "MAImageAsset(imageType=" + this.imageType + ", cropStrategy=" + this.cropStrategy + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.imageType, flags);
            dest.writeString(this.cropStrategy.name());
        }

        public /* synthetic */ MAImageAsset(MAImageAssetType mAImageAssetType, MAImageCropStrategy mAImageCropStrategy, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAImageAssetType, (i & 2) != 0 ? MAImageCropStrategy.NONE : mAImageCropStrategy);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0007J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "videoBackgroundColor", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;I)V", "getUrl", "()Ljava/lang/String;", "getLoopMode", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "getVideoBackgroundColor", "()I", "component1", "component2", "component3", "copy", "describeContents", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "toString", "writeToParcel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dest", "Landroid/os/Parcel;", "flags", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAVideoAsset extends MAAssetType {

        @NotNull
        public static final Parcelable.Creator<MAVideoAsset> CREATOR = new Creator();

        @NotNull
        private final MAVideoLoopMode loopMode;

        @NotNull
        private final String url;
        private final int videoBackgroundColor;

        @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAVideoAsset(@NotNull String str, @NotNull MAVideoLoopMode mAVideoLoopMode, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(mAVideoLoopMode, "loopMode");
            this.url = str;
            this.loopMode = mAVideoLoopMode;
            this.videoBackgroundColor = i;
        }

        public static /* synthetic */ MAVideoAsset copy$default(MAVideoAsset mAVideoAsset, String str, MAVideoLoopMode mAVideoLoopMode, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = mAVideoAsset.url;
            }
            if ((i2 & 2) != 0) {
                mAVideoLoopMode = mAVideoAsset.loopMode;
            }
            if ((i2 & 4) != 0) {
                i = mAVideoAsset.videoBackgroundColor;
            }
            return mAVideoAsset.copy(str, mAVideoLoopMode, i);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAVideoLoopMode getLoopMode() {
            return this.loopMode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getVideoBackgroundColor() {
            return this.videoBackgroundColor;
        }

        @NotNull
        public final MAVideoAsset copy(@NotNull String url, @NotNull MAVideoLoopMode loopMode, int videoBackgroundColor) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(loopMode, "loopMode");
            return new MAVideoAsset(url, loopMode, videoBackgroundColor);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAVideoAsset)) {
                return false;
            }
            MAVideoAsset mAVideoAsset = (MAVideoAsset) other;
            return Intrinsics.areEqual(this.url, mAVideoAsset.url) && this.loopMode == mAVideoAsset.loopMode && this.videoBackgroundColor == mAVideoAsset.videoBackgroundColor;
        }

        @NotNull
        public final MAVideoLoopMode getLoopMode() {
            return this.loopMode;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final int getVideoBackgroundColor() {
            return this.videoBackgroundColor;
        }

        public int hashCode() {
            return (((this.url.hashCode() * 31) + this.loopMode.hashCode()) * 31) + Integer.hashCode(this.videoBackgroundColor);
        }

        @NotNull
        public String toString() {
            return "MAVideoAsset(url=" + this.url + ", loopMode=" + this.loopMode + ", videoBackgroundColor=" + this.videoBackgroundColor + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.url);
            dest.writeString(this.loopMode.name());
            dest.writeInt(this.videoBackgroundColor);
        }

        public /* synthetic */ MAVideoAsset(String str, MAVideoLoopMode mAVideoLoopMode, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, mAVideoLoopMode, (i2 & 4) != 0 ? -16777216 : i);
        }
    }

    private MAAssetType() {
    }
}
