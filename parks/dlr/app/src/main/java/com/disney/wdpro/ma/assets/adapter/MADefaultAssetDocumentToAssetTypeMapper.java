package com.disney.wdpro.ma.assets.adapter;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAContentToAssetTypeMapper;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.google.ar.core.ImageMetadata;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120+2\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "T", "Lcom/disney/wdpro/ma/support/assets/cache/MAContentToAssetTypeMapper;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "placeholderImage", "", "defaultPeptasiaIconSize", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "defaultVideoLoopMode", "", "deviceDpi", "<init>", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/Integer;Ljava/lang/Float;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseLottieAsset;", "lottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mapLottieAssetToLottieAssetType", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseLottieAsset;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVideoAsset;", "videoAsset", "mapVideoAssetToVideoAssetType", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVideoAsset;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;", "repeatMode", "mapVideoMode", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbasePepetasiaImage;", "peptasiaImage", "mapPeptasiaImageToImageAsset", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbasePepetasiaImage;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVisionImage;", "visionImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "mapVisionImageToImageAsset", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVisionImage;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseRemoteImage;", "remoteImage", "mapRemoteImageToImageAsset", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseRemoteImage;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "documentWithAssets", "", "map", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;)Ljava/util/Map;", "Lcom/disney/wdpro/analytics/o;", "Ljava/lang/Integer;", "Ljava/lang/Float;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "Ljava/lang/String;", "ma-assets-couchbase-adapter_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAssetDocumenToAssetTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAssetDocumenToAssetTypeMapper.kt\ncom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n136#2,9:127\n216#2:136\n217#2:138\n145#2:139\n1#3:137\n1#3:140\n*S KotlinDebug\n*F\n+ 1 MAAssetDocumenToAssetTypeMapper.kt\ncom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper\n*L\n37#1:127,9\n37#1:136\n37#1:138\n37#1:139\n37#1:137\n*E\n"})
public abstract class MADefaultAssetDocumentToAssetTypeMapper<T extends MAAssetDocument> implements MAContentToAssetTypeMapper<T> {

    @NotNull
    private final o crashHelper;

    @Nullable
    private final Float defaultPeptasiaIconSize;

    @NotNull
    private final MAAssetType.MAVideoLoopMode defaultVideoLoopMode;

    @NotNull
    private final String deviceDpi;

    @Nullable
    private final Integer placeholderImage;

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAAssetDocument.MACouchbaseAssetRepeatMode.values().length];
            try {
                iArr[MAAssetDocument.MACouchbaseAssetRepeatMode.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAAssetDocument.MACouchbaseAssetRepeatMode.LOOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MADefaultAssetDocumentToAssetTypeMapper(@NotNull o oVar, @Nullable Integer num, @Nullable Float f, @NotNull MAAssetType.MAVideoLoopMode mAVideoLoopMode, @NotNull String str) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAVideoLoopMode, "defaultVideoLoopMode");
        Intrinsics.checkNotNullParameter(str, "deviceDpi");
        this.crashHelper = oVar;
        this.placeholderImage = num;
        this.defaultPeptasiaIconSize = f;
        this.defaultVideoLoopMode = mAVideoLoopMode;
        this.deviceDpi = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MAAssetType mapLottieAssetToLottieAssetType(MAAssetDocument.MACouchbaseAsset.MACouchbaseLottieAsset lottieAsset) throws NoWhenBranchMatchedException {
        String lottieUrl = lottieAsset.getLottieUrl();
        if (lottieUrl == null || lottieUrl.length() == 0) {
            return null;
        }
        String lottieUrl2 = lottieAsset.getLottieUrl();
        MAAssetType.MAVideoLoopMode mAVideoLoopModeMapVideoMode = mapVideoMode(lottieAsset.getRepeatMode());
        if (mAVideoLoopModeMapVideoMode == null) {
            mAVideoLoopModeMapVideoMode = this.defaultVideoLoopMode;
        }
        return new MAAssetType.MALottieAsset.MANetworkLottieAsset(lottieUrl2, mAVideoLoopModeMapVideoMode);
    }

    private final MAAssetType mapPeptasiaImageToImageAsset(MAAssetDocument.MACouchbaseAsset.MACouchbasePepetasiaImage peptasiaImage) {
        String strValueOf;
        String characterCode = peptasiaImage.getCharacterCode();
        if (characterCode == null || characterCode.length() == 0) {
            return null;
        }
        String hexColor = peptasiaImage.getHexColor();
        MAColorType mAHexColor = (hexColor == null || hexColor.length() == 0) ? null : new MAColorType.MAHexColor(peptasiaImage.getHexColor());
        try {
            strValueOf = String.valueOf((char) Integer.parseInt(peptasiaImage.getCharacterCode(), CharsKt.checkRadix(16)));
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
            strValueOf = null;
        }
        if (strValueOf == null) {
            return null;
        }
        Float f = this.defaultPeptasiaIconSize;
        return new MAAssetType.MAImageAsset(f != null ? new MAImageAssetType.MAPeptasiaIcon(strValueOf, f.floatValue(), mAHexColor) : new MAImageAssetType.MAPeptasiaIcon(strValueOf, 0.0f, mAHexColor, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }

    private final MAAssetType.MAImageAsset mapRemoteImageToImageAsset(MAAssetDocument.MACouchbaseAsset.MACouchbaseRemoteImage remoteImage) {
        String fileType;
        String strReplace;
        String strReplace$default;
        String urlTemplate = remoteImage.getUrlTemplate();
        if (urlTemplate != null) {
            if (urlTemplate.length() <= 0) {
                urlTemplate = null;
            }
            if (urlTemplate != null && (fileType = remoteImage.getFileType()) != null && (strReplace = StringsKt.replace(urlTemplate, "{type}", fileType, false)) != null && (strReplace$default = StringsKt.replace$default(strReplace, "{fileName}", this.deviceDpi, false, 4, (Object) null)) != null) {
                return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(strReplace$default, this.placeholderImage, (Float) null, (MADrawableSpec) null, 8, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MAAssetType mapVideoAssetToVideoAssetType(MAAssetDocument.MACouchbaseAsset.MACouchbaseVideoAsset videoAsset) throws NoWhenBranchMatchedException {
        String videoUrl = videoAsset.getVideoUrl();
        if (videoUrl == null || videoUrl.length() == 0) {
            return null;
        }
        String videoUrl2 = videoAsset.getVideoUrl();
        MAAssetType.MAVideoLoopMode mAVideoLoopModeMapVideoMode = mapVideoMode(videoAsset.getRepeatMode());
        if (mAVideoLoopModeMapVideoMode == null) {
            mAVideoLoopModeMapVideoMode = this.defaultVideoLoopMode;
        }
        return new MAAssetType.MAVideoAsset(videoUrl2, mAVideoLoopModeMapVideoMode, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MAAssetType.MAVideoLoopMode mapVideoMode(MAAssetDocument.MACouchbaseAssetRepeatMode repeatMode) throws NoWhenBranchMatchedException {
        int i = repeatMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[repeatMode.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return MAAssetType.MAVideoLoopMode.ONCE;
        }
        if (i == 2) {
            return MAAssetType.MAVideoLoopMode.LOOP;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final MAAssetType.MAImageAsset mapVisionImageToImageAsset(MAAssetDocument.MACouchbaseAsset.MACouchbaseVisionImage visionImage) {
        Map<String, String> resolutions;
        String str;
        Map<String, String> resolutions2 = visionImage.getResolutions();
        if (resolutions2 == null || resolutions2.isEmpty() || (resolutions = visionImage.getResolutions()) == null || (str = resolutions.get(this.deviceDpi)) == null) {
            return null;
        }
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(str, this.placeholderImage, (Float) null, (MADrawableSpec) null, 8, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.wdpro.ma.support.assets.cache.MAContentToAssetTypeMapper$MABadDocumentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[PHI: r3
  0x0075: PHI (r3v11 com.disney.wdpro.ma.support.assets.MAAssetType$MAImageAsset) = 
  (r3v4 com.disney.wdpro.ma.support.assets.MAAssetType$MAImageAsset)
  (r3v6 com.disney.wdpro.ma.support.assets.MAAssetType$MAImageAsset)
  (r3v8 com.disney.wdpro.ma.support.assets.MAAssetType$MAImageAsset)
  (r3v10 com.disney.wdpro.ma.support.assets.MAAssetType$MAImageAsset)
  (r3v13 com.disney.wdpro.ma.support.assets.MAAssetType$MAImageAsset)
 binds: [B:32:0x0072, B:27:0x0065, B:22:0x0058, B:17:0x004b, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public Map<String, MAAssetType> map(@NotNull T documentWithAssets) throws NoWhenBranchMatchedException, MAContentToAssetTypeMapper.MABadDocumentException {
        MAAssetType.MAImageAsset mAImageAssetMapLottieAssetToLottieAssetType;
        Intrinsics.checkNotNullParameter(documentWithAssets, "documentWithAssets");
        documentWithAssets.getVisionAssets();
        Map<String, MAAssetDocument.MACouchbaseAsset> visionAssets = documentWithAssets.getVisionAssets();
        if (visionAssets == null) {
            visionAssets = documentWithAssets.getAssets();
        }
        if (visionAssets != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, MAAssetDocument.MACouchbaseAsset> entry : visionAssets.entrySet()) {
                MAAssetDocument.MACouchbaseAsset value = entry.getValue();
                Pair pair = null;
                if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbaseRemoteImage) {
                    mAImageAssetMapLottieAssetToLottieAssetType = mapRemoteImageToImageAsset((MAAssetDocument.MACouchbaseAsset.MACouchbaseRemoteImage) value);
                    if (mAImageAssetMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), mAImageAssetMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbaseVisionImage) {
                    mAImageAssetMapLottieAssetToLottieAssetType = mapVisionImageToImageAsset((MAAssetDocument.MACouchbaseAsset.MACouchbaseVisionImage) value);
                    if (mAImageAssetMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), mAImageAssetMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbasePepetasiaImage) {
                    mAImageAssetMapLottieAssetToLottieAssetType = mapPeptasiaImageToImageAsset((MAAssetDocument.MACouchbaseAsset.MACouchbasePepetasiaImage) value);
                    if (mAImageAssetMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), mAImageAssetMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbaseVideoAsset) {
                    mAImageAssetMapLottieAssetToLottieAssetType = mapVideoAssetToVideoAssetType((MAAssetDocument.MACouchbaseAsset.MACouchbaseVideoAsset) value);
                    if (mAImageAssetMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), mAImageAssetMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbaseLottieAsset) {
                    mAImageAssetMapLottieAssetToLottieAssetType = mapLottieAssetToLottieAssetType((MAAssetDocument.MACouchbaseAsset.MACouchbaseLottieAsset) value);
                    if (mAImageAssetMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), mAImageAssetMapLottieAssetToLottieAssetType);
                    }
                } else {
                    this.crashHelper.recordHandledException(new MAContentToAssetTypeMapper.MABadDocumentException("Key: " + ((Object) entry.getKey()) + " has no matching value."));
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map<String, MAAssetType> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        throw new MAContentToAssetTypeMapper.MABadDocumentException("No asset could be mapped for document " + documentWithAssets);
    }
}
