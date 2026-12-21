package com.disney.wdpro.ma.assets.adapter;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MAAssetDocumenToAssetTypeMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120+2\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "T", "", "Lcom/disney/wdpro/analytics/CrashHelper;", "crashHelper", "", "placeholderImage", "", "defaultPeptasiaIconSize", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "defaultVideoLoopMode", "", "deviceDpi", "<init>", "(Lcom/disney/wdpro/analytics/CrashHelper;Ljava/lang/Integer;Ljava/lang/Float;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseLottieAsset;", "lottieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mapLottieAssetToLottieAssetType", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseLottieAsset;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVideoAsset;", "videoAsset", "mapVideoAssetToVideoAssetType", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVideoAsset;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;", "repeatMode", "mapVideoMode", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAssetRepeatMode;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbasePepetasiaImage;", "peptasiaImage", "mapPeptasiaImageToImageAsset", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbasePepetasiaImage;)Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVisionImage;", "visionImage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "mapVisionImageToImageAsset", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseVisionImage;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseRemoteImage;", "remoteImage", "mapRemoteImageToImageAsset", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset$MACouchbaseRemoteImage;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "documentWithAssets", "", "map", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;)Ljava/util/Map;", "Lcom/disney/wdpro/analytics/CrashHelper;", "Ljava/lang/Integer;", "Ljava/lang/Float;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "Ljava/lang/String;", "ma-assets-couchbase-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAssetDocumenToAssetTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAssetDocumenToAssetTypeMapper.kt\ncom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n135#2,9:127\n215#2:136\n216#2:138\n144#2:139\n1#3:137\n1#3:140\n*S KotlinDebug\n*F\n+ 1 MAAssetDocumenToAssetTypeMapper.kt\ncom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper\n*L\n37#1:127,9\n37#1:136\n37#1:138\n37#1:139\n37#1:137\n*E\n"})
public abstract class MADefaultAssetDocumentToAssetTypeMapper<T extends MAAssetDocument> {
    private final CrashHelper crashHelper;
    private final Float defaultPeptasiaIconSize;
    private final MAAssetType.MAVideoLoopMode defaultVideoLoopMode;
    private final String deviceDpi;
    private final Integer placeholderImage;

    /* JADX INFO: compiled from: MAAssetDocumenToAssetTypeMapper.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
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

    public MADefaultAssetDocumentToAssetTypeMapper(CrashHelper crashHelper, Integer num, Float f, MAAssetType.MAVideoLoopMode defaultVideoLoopMode, String deviceDpi) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(defaultVideoLoopMode, "defaultVideoLoopMode");
        Intrinsics.checkNotNullParameter(deviceDpi, "deviceDpi");
        this.crashHelper = crashHelper;
        this.placeholderImage = num;
        this.defaultPeptasiaIconSize = f;
        this.defaultVideoLoopMode = defaultVideoLoopMode;
        this.deviceDpi = deviceDpi;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[PHI: r3
  0x0075: PHI (r3v11 java.lang.Object) = 
  (r3v4 java.lang.Object)
  (r3v6 java.lang.Object)
  (r3v8 java.lang.Object)
  (r3v10 java.lang.Object)
  (r3v13 java.lang.Object)
 binds: [B:32:0x0072, B:27:0x0065, B:22:0x0058, B:17:0x004b, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    public Map<String, MAAssetType> map(T documentWithAssets) throws Exception {
        Object objMapLottieAssetToLottieAssetType;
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
                    objMapLottieAssetToLottieAssetType = mapRemoteImageToImageAsset((MAAssetDocument.MACouchbaseAsset.MACouchbaseRemoteImage) value);
                    if (objMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), objMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbaseVisionImage) {
                    objMapLottieAssetToLottieAssetType = mapVisionImageToImageAsset((MAAssetDocument.MACouchbaseAsset.MACouchbaseVisionImage) value);
                    if (objMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), objMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbasePepetasiaImage) {
                    objMapLottieAssetToLottieAssetType = mapPeptasiaImageToImageAsset((MAAssetDocument.MACouchbaseAsset.MACouchbasePepetasiaImage) value);
                    if (objMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), objMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbaseVideoAsset) {
                    objMapLottieAssetToLottieAssetType = mapVideoAssetToVideoAssetType((MAAssetDocument.MACouchbaseAsset.MACouchbaseVideoAsset) value);
                    if (objMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), objMapLottieAssetToLottieAssetType);
                    }
                } else if (value instanceof MAAssetDocument.MACouchbaseAsset.MACouchbaseLottieAsset) {
                    objMapLottieAssetToLottieAssetType = mapLottieAssetToLottieAssetType((MAAssetDocument.MACouchbaseAsset.MACouchbaseLottieAsset) value);
                    if (objMapLottieAssetToLottieAssetType != null) {
                        pair = TuplesKt.to(entry.getKey(), objMapLottieAssetToLottieAssetType);
                    }
                } else {
                    CrashHelper crashHelper = this.crashHelper;
                    final String str = "Key: " + ((Object) entry.getKey()) + " has no matching value.";
                    crashHelper.recordHandledException(new Exception(str) { // from class: com.disney.wdpro.ma.support.assets.cache.MAContentToAssetTypeMapper$MABadDocumentException
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(str);
                            Intrinsics.checkNotNullParameter(str, "message");
                        }
                    });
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
        final String str2 = "No asset could be mapped for document " + documentWithAssets;
        throw new Exception(str2) { // from class: com.disney.wdpro.ma.support.assets.cache.MAContentToAssetTypeMapper$MABadDocumentException
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str2);
                Intrinsics.checkNotNullParameter(str2, "message");
            }
        };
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
        return new MAAssetType.MAVideoAsset(videoUrl2, mAVideoLoopModeMapVideoMode, 0, 4, null);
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

    private final MAAssetType mapPeptasiaImageToImageAsset(MAAssetDocument.MACouchbaseAsset.MACouchbasePepetasiaImage peptasiaImage) {
        String strValueOf;
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon;
        String characterCode = peptasiaImage.getCharacterCode();
        if (characterCode == null || characterCode.length() == 0) {
            return null;
        }
        String hexColor = peptasiaImage.getHexColor();
        MAColorType.MAHexColor mAHexColor = (hexColor == null || hexColor.length() == 0) ? null : new MAColorType.MAHexColor(peptasiaImage.getHexColor());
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
        if (f != null) {
            mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon(strValueOf, f.floatValue(), mAHexColor);
        } else {
            mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon(strValueOf, 0.0f, mAHexColor, 2, null);
        }
        return new MAAssetType.MAImageAsset(mAPeptasiaIcon, null, 2, null);
    }

    private final MAAssetType.MAImageAsset mapVisionImageToImageAsset(MAAssetDocument.MACouchbaseAsset.MACouchbaseVisionImage visionImage) {
        Map<String, String> resolutions;
        String str;
        Map<String, String> resolutions2 = visionImage.getResolutions();
        if (resolutions2 == null || resolutions2.isEmpty() || (resolutions = visionImage.getResolutions()) == null || (str = resolutions.get(this.deviceDpi)) == null) {
            return null;
        }
        return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(str, this.placeholderImage, null, null, 8, null), null, 2, null);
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
                return new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(strReplace$default, this.placeholderImage, null, null, 8, null), null, 2, null);
            }
        }
        return null;
    }
}
