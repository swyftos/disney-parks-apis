package zr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeRawBannerError;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, d2 = {"Lzr/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/a;", "Lzr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", StringUtils.EMPTY, StringUtils.EMPTY, "Lyr/a$e;", "errorMap", "Lwq/e;", "a", "(Ljava/util/Map;)Ljava/util/Map;", "input", "b", "(Lyr/a;)Lzr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeScanTabScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeScanTabScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/scan/HawkeyeScanTabScreenContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1#2:96\n1563#3:97\n1634#3,3:98\n1563#3:101\n1634#3,3:102\n1563#3:105\n1634#3,3:106\n*S KotlinDebug\n*F\n+ 1 HawkeyeScanTabScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/scan/HawkeyeScanTabScreenContentMapper\n*L\n30#1:97\n30#1:98,3\n46#1:101\n46#1:102,3\n84#1:105\n84#1:106,3\n*E\n"})
public final class b implements ModelMapper<yr.a, HawkeyeScanTabScreenContent> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    public b(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    private final Map<String, HawkeyeTextWithIcon> a(Map<String, yr.a.ScanMediaError> errorMap) {
        Set<Map.Entry<String, yr.a.ScanMediaError>> setEntrySet;
        MAAssetType mAAssetTypeC;
        if (errorMap != null && (setEntrySet = errorMap.entrySet()) != null) {
            Set<Map.Entry<String, yr.a.ScanMediaError>> set = setEntrySet;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(((yr.a.ScanMediaError) entry.getValue()).getMessageText(), ((yr.a.ScanMediaError) entry.getValue()).getMessageTextAccessibility());
                String assetId = ((yr.a.ScanMediaError) entry.getValue()).getAssetId();
                if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
                    mAAssetTypeC = vq.c.INSTANCE.c();
                }
                arrayList.add(TuplesKt.to(key, new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC)));
            }
            Map<String, HawkeyeTextWithIcon> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x021e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0230  */
    /* JADX WARN: Code duplicated, block: B:114:0x0246  */
    /* JADX WARN: Code duplicated, block: B:120:0x0258  */
    /* JADX WARN: Code duplicated, block: B:126:0x0273  */
    /* JADX WARN: Code duplicated, block: B:132:0x0285  */
    /* JADX WARN: Code duplicated, block: B:138:0x029b  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b1  */
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScanTabScreenContent map(@NotNull yr.a input) {
        List listEmptyList;
        MAAssetType mAAssetTypeC;
        TextWithAccessibility textWithAccessibility;
        HawkeyeScanTabScreenContent.HawkeyeScanDialog hawkeyeScanDialog;
        Map mapEmptyMap;
        yr.a.HawkeyeRawScanErrorBanners errorBanners;
        String title;
        yr.a.HawkeyeRawScanErrorBanners errorBanners2;
        String titleAccessibility;
        yr.a.HawkeyeRawScanErrorBanners errorBanners3;
        String message;
        yr.a.HawkeyeRawScanErrorBanners errorBanners4;
        String messageAccessibility;
        yr.a.HawkeyeRawScanErrorBanners errorBanners5;
        String title2;
        yr.a.HawkeyeRawScanErrorBanners errorBanners6;
        String titleAccessibility2;
        yr.a.HawkeyeRawScanErrorBanners errorBanners7;
        String message2;
        yr.a.HawkeyeRawScanErrorBanners errorBanners8;
        String messageAccessibility2;
        HawkeyeRawBannerError scanServiceErrorBanner;
        HawkeyeRawBannerError scanServiceErrorBanner2;
        HawkeyeRawBannerError scanServiceErrorBanner3;
        HawkeyeRawBannerError scanServiceErrorBanner4;
        HawkeyeRawBannerError scanNFCGenericError;
        HawkeyeRawBannerError scanNFCGenericError2;
        HawkeyeRawBannerError scanNFCGenericError3;
        HawkeyeRawBannerError scanNFCGenericError4;
        Set<Map.Entry<String, yr.a.ScanMediaError>> setEntrySet;
        MAAssetType mAAssetTypeC2;
        String assetId;
        MAAssetType mAAssetTypeC3;
        Intrinsics.checkNotNullParameter(input, "input");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        yr.a.ScanMediaError scanNFCUnavailableError = input.getScanNFCUnavailableError();
        if (scanNFCUnavailableError != null) {
            linkedHashMap.put("NO_NFC", scanNFCUnavailableError);
        }
        yr.a.ScanMediaError scanNFCDisabledError = input.getScanNFCDisabledError();
        if (scanNFCDisabledError != null) {
            linkedHashMap.put("DISABLED", scanNFCDisabledError);
        }
        String scanLoadingDescription = input.getScanLoadingDescription();
        if (scanLoadingDescription == null) {
            scanLoadingDescription = StringUtils.EMPTY;
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(scanLoadingDescription, (String) null, 2, (DefaultConstructorMarker) null);
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getScannableMediaTitleText(), input.getScannableMediaTitleAccessibility());
        List<yr.a.ScannableMedia> listJ = input.j();
        if (listJ != null) {
            List<yr.a.ScannableMedia> list = listJ;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (yr.a.ScannableMedia scannableMedia : list) {
                TextWithAccessibility accessibilityText2 = TextWithAccessibility.Companion.toAccessibilityText(scannableMedia.getMediaNameText(), scannableMedia.getMediaNameAccessibility());
                String mediaAssetId = scannableMedia.getMediaAssetId();
                if (mediaAssetId == null || (mAAssetTypeC3 = this.assetCache.get(mediaAssetId)) == null) {
                    mAAssetTypeC3 = vq.c.INSTANCE.c();
                }
                listEmptyList.add(new HawkeyeTextWithIcon(accessibilityText2, mAAssetTypeC3));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        yr.a.HawkeyeScanDialog scanDialog = input.getScanDialog();
        String titleText = scanDialog != null ? scanDialog.getTitleText() : null;
        yr.a.HawkeyeScanDialog scanDialog2 = input.getScanDialog();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(titleText, scanDialog2 != null ? scanDialog2.getTitleAccessibility() : null);
        yr.a.HawkeyeScanDialog scanDialog3 = input.getScanDialog();
        String descriptionText = scanDialog3 != null ? scanDialog3.getDescriptionText() : null;
        yr.a.HawkeyeScanDialog scanDialog4 = input.getScanDialog();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(descriptionText, scanDialog4 != null ? scanDialog4.getDescriptionAccessibility() : null);
        yr.a.HawkeyeScanDialog scanDialog5 = input.getScanDialog();
        String cancelText = scanDialog5 != null ? scanDialog5.getCancelText() : null;
        yr.a.HawkeyeScanDialog scanDialog6 = input.getScanDialog();
        HawkeyeScanTabScreenContent.HawkeyeScanDialog hawkeyeScanDialog2 = new HawkeyeScanTabScreenContent.HawkeyeScanDialog(accessibilityText3, accessibilityText4, companion.toAccessibilityText(cancelText, scanDialog6 != null ? scanDialog6.getCancelAccessibility() : null));
        yr.a.HawkeyeScanExplanation scanExplanation = input.getScanExplanation();
        String titleText2 = scanExplanation != null ? scanExplanation.getTitleText() : null;
        yr.a.HawkeyeScanExplanation scanExplanation2 = input.getScanExplanation();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(titleText2, scanExplanation2 != null ? scanExplanation2.getTitleAccessibility() : null);
        yr.a.HawkeyeScanExplanation scanExplanation3 = input.getScanExplanation();
        String descriptionText2 = scanExplanation3 != null ? scanExplanation3.getDescriptionText() : null;
        yr.a.HawkeyeScanExplanation scanExplanation4 = input.getScanExplanation();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(descriptionText2, scanExplanation4 != null ? scanExplanation4.getDescriptionAccessibility() : null);
        yr.a.HawkeyeScanDisclaimer scanDisclaimer = input.getScanDisclaimer();
        String text = scanDisclaimer != null ? scanDisclaimer.getText() : null;
        yr.a.HawkeyeScanDisclaimer scanDisclaimer2 = input.getScanDisclaimer();
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(text, scanDisclaimer2 != null ? scanDisclaimer2.getTextAccessibility() : null);
        yr.a.HawkeyeScanExplanation scanExplanation5 = input.getScanExplanation();
        if (scanExplanation5 == null || (assetId = scanExplanation5.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(input.getStartScanCtaText(), input.getStartScanCtaAccessibility());
        Map<String, yr.a.ScanMediaError> mapG = input.g();
        if (mapG != null && (setEntrySet = mapG.entrySet()) != null) {
            Set<Map.Entry<String, yr.a.ScanMediaError>> set = setEntrySet;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                TextWithAccessibility textWithAccessibility3 = accessibilityText;
                HawkeyeScanTabScreenContent.HawkeyeScanDialog hawkeyeScanDialog3 = hawkeyeScanDialog2;
                TextWithAccessibility accessibilityText9 = TextWithAccessibility.Companion.toAccessibilityText(((yr.a.ScanMediaError) entry.getValue()).getMessageText(), ((yr.a.ScanMediaError) entry.getValue()).getMessageTextAccessibility());
                String assetId2 = ((yr.a.ScanMediaError) entry.getValue()).getAssetId();
                if (assetId2 == null || (mAAssetTypeC2 = this.assetCache.get(assetId2)) == null) {
                    mAAssetTypeC2 = vq.c.INSTANCE.c();
                }
                arrayList.add(TuplesKt.to(key, new HawkeyeTextWithIcon(accessibilityText9, mAAssetTypeC2)));
                accessibilityText = textWithAccessibility3;
                hawkeyeScanDialog2 = hawkeyeScanDialog3;
            }
            textWithAccessibility = accessibilityText;
            hawkeyeScanDialog = hawkeyeScanDialog2;
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
            }
            Map map = mapEmptyMap;
            Map<String, HawkeyeTextWithIcon> mapA = a(input.b());
            Map<String, HawkeyeTextWithIcon> mapA2 = a(linkedHashMap);
            TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
            errorBanners = input.getErrorBanners();
            if (errorBanners != null || (scanNFCGenericError4 = errorBanners.getScanNFCGenericError()) == null) {
                title = null;
            } else {
                title = scanNFCGenericError4.getTitle();
            }
            errorBanners2 = input.getErrorBanners();
            if (errorBanners2 != null || (scanNFCGenericError3 = errorBanners2.getScanNFCGenericError()) == null) {
                titleAccessibility = null;
            } else {
                titleAccessibility = scanNFCGenericError3.getTitleAccessibility();
            }
            TextWithAccessibility accessibilityText10 = companion2.toAccessibilityText(title, titleAccessibility);
            errorBanners3 = input.getErrorBanners();
            if (errorBanners3 != null || (scanNFCGenericError2 = errorBanners3.getScanNFCGenericError()) == null) {
                message = null;
            } else {
                message = scanNFCGenericError2.getMessage();
            }
            errorBanners4 = input.getErrorBanners();
            if (errorBanners4 != null || (scanNFCGenericError = errorBanners4.getScanNFCGenericError()) == null) {
                messageAccessibility = null;
            } else {
                messageAccessibility = scanNFCGenericError.getMessageAccessibility();
            }
            HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent = new HawkeyeErrorBannerScreenContent(accessibilityText10, companion2.toAccessibilityText(message, messageAccessibility));
            errorBanners5 = input.getErrorBanners();
            if (errorBanners5 != null || (scanServiceErrorBanner4 = errorBanners5.getScanServiceErrorBanner()) == null) {
                title2 = null;
            } else {
                title2 = scanServiceErrorBanner4.getTitle();
            }
            errorBanners6 = input.getErrorBanners();
            if (errorBanners6 != null || (scanServiceErrorBanner3 = errorBanners6.getScanServiceErrorBanner()) == null) {
                titleAccessibility2 = null;
            } else {
                titleAccessibility2 = scanServiceErrorBanner3.getTitleAccessibility();
            }
            TextWithAccessibility accessibilityText11 = companion2.toAccessibilityText(title2, titleAccessibility2);
            errorBanners7 = input.getErrorBanners();
            if (errorBanners7 != null || (scanServiceErrorBanner2 = errorBanners7.getScanServiceErrorBanner()) == null) {
                message2 = null;
            } else {
                message2 = scanServiceErrorBanner2.getMessage();
            }
            errorBanners8 = input.getErrorBanners();
            if (errorBanners8 != null || (scanServiceErrorBanner = errorBanners8.getScanServiceErrorBanner()) == null) {
                messageAccessibility2 = null;
            } else {
                messageAccessibility2 = scanServiceErrorBanner.getMessageAccessibility();
            }
            return new HawkeyeScanTabScreenContent(textWithAccessibility2, textWithAccessibility, listEmptyList, hawkeyeScanDialog, accessibilityText5, accessibilityText6, accessibilityText7, mAAssetTypeC, accessibilityText8, map, mapA, mapA2, new HawkeyeScanTabScreenContent.HawkeyeScanErrors(hawkeyeErrorBannerScreenContent, new HawkeyeErrorBannerScreenContent(accessibilityText11, companion2.toAccessibilityText(message2, messageAccessibility2))));
        }
        textWithAccessibility = accessibilityText;
        hawkeyeScanDialog = hawkeyeScanDialog2;
        mapEmptyMap = MapsKt.emptyMap();
        Map map2 = mapEmptyMap;
        Map<String, HawkeyeTextWithIcon> mapA3 = a(input.b());
        Map<String, HawkeyeTextWithIcon> mapA4 = a(linkedHashMap);
        TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
        errorBanners = input.getErrorBanners();
        if (errorBanners != null) {
            title = null;
        } else {
            title = null;
        }
        errorBanners2 = input.getErrorBanners();
        if (errorBanners2 != null) {
            titleAccessibility = null;
        } else {
            titleAccessibility = null;
        }
        TextWithAccessibility accessibilityText12 = companion3.toAccessibilityText(title, titleAccessibility);
        errorBanners3 = input.getErrorBanners();
        if (errorBanners3 != null) {
            message = null;
        } else {
            message = null;
        }
        errorBanners4 = input.getErrorBanners();
        if (errorBanners4 != null) {
            messageAccessibility = null;
        } else {
            messageAccessibility = null;
        }
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent2 = new HawkeyeErrorBannerScreenContent(accessibilityText12, companion3.toAccessibilityText(message, messageAccessibility));
        errorBanners5 = input.getErrorBanners();
        if (errorBanners5 != null) {
            title2 = null;
        } else {
            title2 = null;
        }
        errorBanners6 = input.getErrorBanners();
        if (errorBanners6 != null) {
            titleAccessibility2 = null;
        } else {
            titleAccessibility2 = null;
        }
        TextWithAccessibility accessibilityText13 = companion3.toAccessibilityText(title2, titleAccessibility2);
        errorBanners7 = input.getErrorBanners();
        if (errorBanners7 != null) {
            message2 = null;
        } else {
            message2 = null;
        }
        errorBanners8 = input.getErrorBanners();
        if (errorBanners8 != null) {
            messageAccessibility2 = null;
        } else {
            messageAccessibility2 = null;
        }
        return new HawkeyeScanTabScreenContent(textWithAccessibility2, textWithAccessibility, listEmptyList, hawkeyeScanDialog, accessibilityText5, accessibilityText6, accessibilityText7, mAAssetTypeC, accessibilityText8, map2, mapA3, mapA4, new HawkeyeScanTabScreenContent.HawkeyeScanErrors(hawkeyeErrorBannerScreenContent2, new HawkeyeErrorBannerScreenContent(accessibilityText13, companion3.toAccessibilityText(message2, messageAccessibility2))));
    }
}
