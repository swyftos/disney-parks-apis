package com.disney.wdpro.ma.assets.adapter;

import com.disney.wdpro.ma.support.core.serialization.MASerializedTypeName;
import com.google.ar.core.ImageMetadata;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0002\r\u000eB9\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\f\u001a\u00020\u0004H\u0016R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "", "assets", "", "", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "visionAssets", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getAssets", "()Ljava/util/Map;", "getVisionAssets", "toString", "MACouchbaseAsset", "MACouchbaseAssetRepeatMode", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public class MAAssetDocument {

    @Nullable
    private final Map<String, MACouchbaseAsset> assets;

    @Nullable
    private final Map<String, MACouchbaseAsset> visionAssets;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "", "<init>", "()V", "MACouchbaseRemoteImage", "MACouchbaseVisionImage", "MACouchbasePepetasiaImage", "MACouchbaseVideoAsset", "MACouchbaseLottieAsset", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseLottieAsset;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbasePepetasiaImage;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseRemoteImage;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVideoAsset;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVisionImage;", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static abstract class MACouchbaseAsset {

        @MASerializedTypeName("lottie")
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseLottieAsset;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "lottieUrl", "", "repeatMode", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;)V", "getLottieUrl", "()Ljava/lang/String;", "getRepeatMode", "()Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
        public static final /* data */ class MACouchbaseLottieAsset extends MACouchbaseAsset {

            @Nullable
            private final String lottieUrl;

            @Nullable
            private final MACouchbaseAssetRepeatMode repeatMode;

            public MACouchbaseLottieAsset(@Nullable String str, @Nullable MACouchbaseAssetRepeatMode mACouchbaseAssetRepeatMode) {
                super(null);
                this.lottieUrl = str;
                this.repeatMode = mACouchbaseAssetRepeatMode;
            }

            public static /* synthetic */ MACouchbaseLottieAsset copy$default(MACouchbaseLottieAsset mACouchbaseLottieAsset, String str, MACouchbaseAssetRepeatMode mACouchbaseAssetRepeatMode, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mACouchbaseLottieAsset.lottieUrl;
                }
                if ((i & 2) != 0) {
                    mACouchbaseAssetRepeatMode = mACouchbaseLottieAsset.repeatMode;
                }
                return mACouchbaseLottieAsset.copy(str, mACouchbaseAssetRepeatMode);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLottieUrl() {
                return this.lottieUrl;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MACouchbaseAssetRepeatMode getRepeatMode() {
                return this.repeatMode;
            }

            @NotNull
            public final MACouchbaseLottieAsset copy(@Nullable String lottieUrl, @Nullable MACouchbaseAssetRepeatMode repeatMode) {
                return new MACouchbaseLottieAsset(lottieUrl, repeatMode);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MACouchbaseLottieAsset)) {
                    return false;
                }
                MACouchbaseLottieAsset mACouchbaseLottieAsset = (MACouchbaseLottieAsset) other;
                return Intrinsics.areEqual(this.lottieUrl, mACouchbaseLottieAsset.lottieUrl) && this.repeatMode == mACouchbaseLottieAsset.repeatMode;
            }

            @Nullable
            public final String getLottieUrl() {
                return this.lottieUrl;
            }

            @Nullable
            public final MACouchbaseAssetRepeatMode getRepeatMode() {
                return this.repeatMode;
            }

            public int hashCode() {
                String str = this.lottieUrl;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                MACouchbaseAssetRepeatMode mACouchbaseAssetRepeatMode = this.repeatMode;
                return iHashCode + (mACouchbaseAssetRepeatMode != null ? mACouchbaseAssetRepeatMode.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MACouchbaseLottieAsset(lottieUrl=" + this.lottieUrl + ", repeatMode=" + this.repeatMode + ")";
            }
        }

        @MASerializedTypeName("peptasia")
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbasePepetasiaImage;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "characterCode", "", "hexColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCharacterCode", "()Ljava/lang/String;", "getHexColor", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
        public static final /* data */ class MACouchbasePepetasiaImage extends MACouchbaseAsset {

            @Nullable
            private final String characterCode;

            @Nullable
            private final String hexColor;

            public MACouchbasePepetasiaImage(@Nullable String str, @Nullable String str2) {
                super(null);
                this.characterCode = str;
                this.hexColor = str2;
            }

            public static /* synthetic */ MACouchbasePepetasiaImage copy$default(MACouchbasePepetasiaImage mACouchbasePepetasiaImage, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mACouchbasePepetasiaImage.characterCode;
                }
                if ((i & 2) != 0) {
                    str2 = mACouchbasePepetasiaImage.hexColor;
                }
                return mACouchbasePepetasiaImage.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCharacterCode() {
                return this.characterCode;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getHexColor() {
                return this.hexColor;
            }

            @NotNull
            public final MACouchbasePepetasiaImage copy(@Nullable String characterCode, @Nullable String hexColor) {
                return new MACouchbasePepetasiaImage(characterCode, hexColor);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MACouchbasePepetasiaImage)) {
                    return false;
                }
                MACouchbasePepetasiaImage mACouchbasePepetasiaImage = (MACouchbasePepetasiaImage) other;
                return Intrinsics.areEqual(this.characterCode, mACouchbasePepetasiaImage.characterCode) && Intrinsics.areEqual(this.hexColor, mACouchbasePepetasiaImage.hexColor);
            }

            @Nullable
            public final String getCharacterCode() {
                return this.characterCode;
            }

            @Nullable
            public final String getHexColor() {
                return this.hexColor;
            }

            public int hashCode() {
                String str = this.characterCode;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.hexColor;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MACouchbasePepetasiaImage(characterCode=" + this.characterCode + ", hexColor=" + this.hexColor + ")";
            }
        }

        @MASerializedTypeName("url")
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseRemoteImage;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "fileType", "", "urlTemplate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFileType", "()Ljava/lang/String;", "getUrlTemplate", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
        public static final /* data */ class MACouchbaseRemoteImage extends MACouchbaseAsset {

            @Nullable
            private final String fileType;

            @Nullable
            private final String urlTemplate;

            public MACouchbaseRemoteImage(@Nullable String str, @Nullable String str2) {
                super(null);
                this.fileType = str;
                this.urlTemplate = str2;
            }

            public static /* synthetic */ MACouchbaseRemoteImage copy$default(MACouchbaseRemoteImage mACouchbaseRemoteImage, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mACouchbaseRemoteImage.fileType;
                }
                if ((i & 2) != 0) {
                    str2 = mACouchbaseRemoteImage.urlTemplate;
                }
                return mACouchbaseRemoteImage.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getFileType() {
                return this.fileType;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrlTemplate() {
                return this.urlTemplate;
            }

            @NotNull
            public final MACouchbaseRemoteImage copy(@Nullable String fileType, @Nullable String urlTemplate) {
                return new MACouchbaseRemoteImage(fileType, urlTemplate);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MACouchbaseRemoteImage)) {
                    return false;
                }
                MACouchbaseRemoteImage mACouchbaseRemoteImage = (MACouchbaseRemoteImage) other;
                return Intrinsics.areEqual(this.fileType, mACouchbaseRemoteImage.fileType) && Intrinsics.areEqual(this.urlTemplate, mACouchbaseRemoteImage.urlTemplate);
            }

            @Nullable
            public final String getFileType() {
                return this.fileType;
            }

            @Nullable
            public final String getUrlTemplate() {
                return this.urlTemplate;
            }

            public int hashCode() {
                String str = this.fileType;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.urlTemplate;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MACouchbaseRemoteImage(fileType=" + this.fileType + ", urlTemplate=" + this.urlTemplate + ")";
            }
        }

        @MASerializedTypeName("video")
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVideoAsset;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "videoUrl", "", "repeatMode", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;)V", "getVideoUrl", "()Ljava/lang/String;", "getRepeatMode", "()Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
        public static final /* data */ class MACouchbaseVideoAsset extends MACouchbaseAsset {

            @Nullable
            private final MACouchbaseAssetRepeatMode repeatMode;

            @Nullable
            private final String videoUrl;

            public MACouchbaseVideoAsset(@Nullable String str, @Nullable MACouchbaseAssetRepeatMode mACouchbaseAssetRepeatMode) {
                super(null);
                this.videoUrl = str;
                this.repeatMode = mACouchbaseAssetRepeatMode;
            }

            public static /* synthetic */ MACouchbaseVideoAsset copy$default(MACouchbaseVideoAsset mACouchbaseVideoAsset, String str, MACouchbaseAssetRepeatMode mACouchbaseAssetRepeatMode, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mACouchbaseVideoAsset.videoUrl;
                }
                if ((i & 2) != 0) {
                    mACouchbaseAssetRepeatMode = mACouchbaseVideoAsset.repeatMode;
                }
                return mACouchbaseVideoAsset.copy(str, mACouchbaseAssetRepeatMode);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getVideoUrl() {
                return this.videoUrl;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MACouchbaseAssetRepeatMode getRepeatMode() {
                return this.repeatMode;
            }

            @NotNull
            public final MACouchbaseVideoAsset copy(@Nullable String videoUrl, @Nullable MACouchbaseAssetRepeatMode repeatMode) {
                return new MACouchbaseVideoAsset(videoUrl, repeatMode);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MACouchbaseVideoAsset)) {
                    return false;
                }
                MACouchbaseVideoAsset mACouchbaseVideoAsset = (MACouchbaseVideoAsset) other;
                return Intrinsics.areEqual(this.videoUrl, mACouchbaseVideoAsset.videoUrl) && this.repeatMode == mACouchbaseVideoAsset.repeatMode;
            }

            @Nullable
            public final MACouchbaseAssetRepeatMode getRepeatMode() {
                return this.repeatMode;
            }

            @Nullable
            public final String getVideoUrl() {
                return this.videoUrl;
            }

            public int hashCode() {
                String str = this.videoUrl;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                MACouchbaseAssetRepeatMode mACouchbaseAssetRepeatMode = this.repeatMode;
                return iHashCode + (mACouchbaseAssetRepeatMode != null ? mACouchbaseAssetRepeatMode.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MACouchbaseVideoAsset(videoUrl=" + this.videoUrl + ", repeatMode=" + this.repeatMode + ")";
            }
        }

        @MASerializedTypeName("imageUrl")
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\n\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVisionImage;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "resolutions", "", "", "<init>", "(Ljava/util/Map;)V", "getResolutions", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
        public static final /* data */ class MACouchbaseVisionImage extends MACouchbaseAsset {

            @Nullable
            private final Map<String, String> resolutions;

            public MACouchbaseVisionImage(@Nullable Map<String, String> map) {
                super(null);
                this.resolutions = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ MACouchbaseVisionImage copy$default(MACouchbaseVisionImage mACouchbaseVisionImage, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = mACouchbaseVisionImage.resolutions;
                }
                return mACouchbaseVisionImage.copy(map);
            }

            @Nullable
            public final Map<String, String> component1() {
                return this.resolutions;
            }

            @NotNull
            public final MACouchbaseVisionImage copy(@Nullable Map<String, String> resolutions) {
                return new MACouchbaseVisionImage(resolutions);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MACouchbaseVisionImage) && Intrinsics.areEqual(this.resolutions, ((MACouchbaseVisionImage) other).resolutions);
            }

            @Nullable
            public final Map<String, String> getResolutions() {
                return this.resolutions;
            }

            public int hashCode() {
                Map<String, String> map = this.resolutions;
                if (map == null) {
                    return 0;
                }
                return map.hashCode();
            }

            @NotNull
            public String toString() {
                return "MACouchbaseVisionImage(resolutions=" + this.resolutions + ")";
            }
        }

        public /* synthetic */ MACouchbaseAsset(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MACouchbaseAsset() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;", "", "<init>", "(Ljava/lang/String;I)V", "ONCE", "LOOP", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public enum MACouchbaseAssetRepeatMode {
        ONCE,
        LOOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MACouchbaseAssetRepeatMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MAAssetDocument(@Nullable Map<String, ? extends MACouchbaseAsset> map, @Nullable Map<String, ? extends MACouchbaseAsset> map2) {
        this.assets = map;
        this.visionAssets = map2;
    }

    @Nullable
    public final Map<String, MACouchbaseAsset> getAssets() {
        return this.assets;
    }

    @Nullable
    public final Map<String, MACouchbaseAsset> getVisionAssets() {
        return this.visionAssets;
    }

    @NotNull
    public String toString() {
        return this.visionAssets + "," + this.assets;
    }

    public /* synthetic */ MAAssetDocument(Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? null : map2);
    }
}
