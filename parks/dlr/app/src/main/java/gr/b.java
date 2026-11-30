package gr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import tq.d;
import wq.HawkeyeAlertDialogScreenContent;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeRawAlertContent;
import yr.l;
import yr.v;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004:\u0001\u000eB\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lgr/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/v;", "Lgr/a;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", StringUtils.EMPTY, "Lyr/v$a;", "input", "Lwq/e;", "a", "(Ljava/util/List;)Ljava/util/List;", "Lyr/v$d;", "b", "c", "(Lyr/v;)Lgr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePairingScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/link/pairing/HawkeyePairingScreenContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1#2:107\n1563#3:108\n1634#3,3:109\n1563#3:112\n1634#3,3:113\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/link/pairing/HawkeyePairingScreenContentMapper\n*L\n62#1:108\n62#1:109,3\n82#1:112\n82#1:113,3\n*E\n"})
public final class b implements ModelMapper<v, HawkeyePairingScreenContent>, MACoreCollectionExtensions {

    @NotNull
    private static final String KEY_PAIRING_CONNECTION_ERROR = "connectionErrorAlert";

    @NotNull
    private static final String KEY_PAIRING_SCAN_ERROR = "scanErrorAlert";

    @NotNull
    private final MAAssetCache<l> assetCache;

    public b(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    private final List<HawkeyeTextWithIcon> a(List<v.HawkeyeRawPairBenefitsInfoList> input) {
        MAAssetType mAAssetTypeC;
        if (input == null) {
            return CollectionsKt.emptyList();
        }
        List<v.HawkeyeRawPairBenefitsInfoList> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (v.HawkeyeRawPairBenefitsInfoList hawkeyeRawPairBenefitsInfoList : list) {
            TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(hawkeyeRawPairBenefitsInfoList.getText(), hawkeyeRawPairBenefitsInfoList.getTextAccessibility());
            String assetId = hawkeyeRawPairBenefitsInfoList.getAssetId();
            if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
                mAAssetTypeC = vq.c.INSTANCE.c();
            } else {
                if (mAAssetTypeC instanceof MAAssetType.MAImageAsset) {
                    MAImageAssetType.MAImageUrl imageType = ((MAAssetType.MAImageAsset) mAAssetTypeC).getImageType();
                    if ((imageType instanceof MAImageAssetType.MAImageUrl) && imageType.getUrl().length() == 0) {
                        mAAssetTypeC = null;
                    }
                }
                if (mAAssetTypeC == null) {
                    mAAssetTypeC = vq.c.INSTANCE.c();
                }
            }
            arrayList.add(new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    private final List<HawkeyeTextWithIcon> b(List<v.HawkeyeRawTextAndIcon> input) {
        MAAssetType mAAssetTypeC;
        if (input == null) {
            return CollectionsKt.emptyList();
        }
        List<v.HawkeyeRawTextAndIcon> list = input;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (v.HawkeyeRawTextAndIcon hawkeyeRawTextAndIcon : list) {
            TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(hawkeyeRawTextAndIcon.getText(), hawkeyeRawTextAndIcon.getTextAccessibility());
            String assetId = hawkeyeRawTextAndIcon.getAssetId();
            if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
                mAAssetTypeC = vq.c.INSTANCE.c();
            } else {
                if (mAAssetTypeC instanceof MAAssetType.MAImageAsset) {
                    MAImageAssetType.MAImageUrl imageType = ((MAAssetType.MAImageAsset) mAAssetTypeC).getImageType();
                    if ((imageType instanceof MAImageAssetType.MAImageUrl) && imageType.getUrl().length() == 0) {
                        mAAssetTypeC = null;
                    }
                }
                if (mAAssetTypeC == null) {
                    mAAssetTypeC = vq.c.INSTANCE.c();
                }
            }
            arrayList.add(new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public HawkeyePairingScreenContent map(@NotNull v input) {
        MAAssetType mALocalLottieAsset;
        MAAssetType mALocalLottieAsset2;
        MAAssetType mAAssetTypeC;
        MAAssetType mAImageAsset;
        MAAssetType mAAssetTypeC2;
        String assetId;
        String assetId2;
        String assetId3;
        Intrinsics.checkNotNullParameter(input, "input");
        String bandPairingHeroAssetId = input.getBandPairingHeroAssetId();
        if (bandPairingHeroAssetId == null || (mALocalLottieAsset = this.assetCache.get(bandPairingHeroAssetId)) == null) {
            mALocalLottieAsset = new MAAssetType.MALottieAsset.MALocalLottieAsset(d.hawkeye_anim_pairing_band, MAAssetType.MAVideoLoopMode.LOOP);
        }
        MAAssetType mAAssetType = mALocalLottieAsset;
        String bandPairingBackgroundAssetId = input.getBandPairingBackgroundAssetId();
        if (bandPairingBackgroundAssetId == null || (mALocalLottieAsset2 = this.assetCache.get(bandPairingBackgroundAssetId)) == null) {
            mALocalLottieAsset2 = new MAAssetType.MALottieAsset.MALocalLottieAsset(d.hawkeye_anim_pairing_bg, MAAssetType.MAVideoLoopMode.LOOP);
        }
        MAAssetType mAAssetType2 = mALocalLottieAsset2;
        String bandPairingAnimationAccessibility = input.getBandPairingAnimationAccessibility();
        if (bandPairingAnimationAccessibility == null) {
            bandPairingAnimationAccessibility = StringUtils.EMPTY;
        }
        String str = bandPairingAnimationAccessibility;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getPairingStepsTitle(), input.getPairingStepsTitleAccessibility());
        v.HawkeyeRawTextAndIcon scanningForBand = input.getScanningForBand();
        String text = scanningForBand != null ? scanningForBand.getText() : null;
        v.HawkeyeRawTextAndIcon scanningForBand2 = input.getScanningForBand();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text, scanningForBand2 != null ? scanningForBand2.getTextAccessibility() : null);
        v.HawkeyeRawTextAndIcon scanningForBand3 = input.getScanningForBand();
        if (scanningForBand3 == null || (assetId3 = scanningForBand3.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId3)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        MAAssetType mAAssetType3 = mAAssetTypeC;
        v.HawkeyeRawPairingBenefits pairBenefits = input.getPairBenefits();
        String heading = pairBenefits != null ? pairBenefits.getHeading() : null;
        v.HawkeyeRawPairingBenefits pairBenefits2 = input.getPairBenefits();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(heading, pairBenefits2 != null ? pairBenefits2.getHeadingAccessibility() : null);
        v.HawkeyeRawPairingBenefits pairBenefits3 = input.getPairBenefits();
        if (pairBenefits3 == null || (assetId2 = pairBenefits3.getAssetId()) == null || (mAImageAsset = this.assetCache.get(assetId2)) == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(tq.c.mbp_logo, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText3, mAImageAsset);
        v.HawkeyeRawPairingBenefits pairBenefits4 = input.getPairBenefits();
        String pairingInfo = pairBenefits4 != null ? pairBenefits4.getPairingInfo() : null;
        v.HawkeyeRawPairingBenefits pairBenefits5 = input.getPairBenefits();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(pairingInfo, pairBenefits5 != null ? pairBenefits5.getPairingInfoAccessibility() : null);
        List<HawkeyeTextWithIcon> listB = b(input.i());
        List<HawkeyeTextWithIcon> listA = a(input.h());
        v.HawkeyeRawText pairingInProgress = input.getPairingInProgress();
        String text2 = pairingInProgress != null ? pairingInProgress.getText() : null;
        v.HawkeyeRawText pairingInProgress2 = input.getPairingInProgress();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text2, pairingInProgress2 != null ? pairingInProgress2.getTextAccessibility() : null);
        v.HawkeyeRawTextAndIcon pairingComplete = input.getPairingComplete();
        String text3 = pairingComplete != null ? pairingComplete.getText() : null;
        v.HawkeyeRawTextAndIcon pairingComplete2 = input.getPairingComplete();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(text3, pairingComplete2 != null ? pairingComplete2.getTextAccessibility() : null);
        v.HawkeyeRawTextAndIcon pairingComplete3 = input.getPairingComplete();
        if (pairingComplete3 == null || (assetId = pairingComplete3.getAssetId()) == null || (mAAssetTypeC2 = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC2 = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon2 = new HawkeyeTextWithIcon(accessibilityText6, mAAssetTypeC2);
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(input.getSkipButtonTitle(), input.getSkipButtonAccessibility());
        Map<String, HawkeyeRawAlertContent> mapF = input.f();
        HawkeyeAlertDialogScreenContent hawkeyeAlertDialogScreenContentA = wq.b.a(mapF != null ? mapF.get(KEY_PAIRING_CONNECTION_ERROR) : null);
        Map<String, HawkeyeRawAlertContent> mapF2 = input.f();
        return new HawkeyePairingScreenContent(mAAssetType, mAAssetType2, str, accessibilityText, accessibilityText2, mAAssetType3, hawkeyeTextWithIcon, accessibilityText4, listB, listA, accessibilityText5, hawkeyeTextWithIcon2, accessibilityText7, hawkeyeAlertDialogScreenContentA, wq.b.a(mapF2 != null ? mapF2.get(KEY_PAIRING_SCAN_ERROR) : null));
    }
}
