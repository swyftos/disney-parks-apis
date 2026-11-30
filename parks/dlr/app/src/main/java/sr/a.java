package sr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import ir.HawkeyeManageScreenSectionContent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import vq.c;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeManageScreenSectionRawContent;
import yr.HawkeyeRawMepTabBarContent;
import yr.HawkeyeTabBarProductTypesContent;
import yr.RawProductFetchError;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\u000e"}, d2 = {"Lsr/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/u;", "Lwr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "a", "(Lyr/u;)Lwr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageMepScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageMepScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/mep/HawkeyeManageMepScreenContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1193#2,2:76\n1267#2,4:78\n1#3:82\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageMepScreenContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/mep/HawkeyeManageMepScreenContentMapper\n*L\n27#1:76,2\n27#1:78,4\n*E\n"})
public final class a implements ModelMapper<HawkeyeRawMepTabBarContent, wr.b> {

    @NotNull
    private static final String ACTIVATED_STATE = "ACTIVATED";

    @NotNull
    private static final String CURRENT_PASS_POSITION_PLACEHOLDER = "{currentPassPosition}";

    @NotNull
    private static final String DEACTIVATED_STATE = "DEACTIVATED";

    @NotNull
    private final MAAssetCache<l> assetCache;

    public a(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0162  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0175  */
    /* JADX WARN: Code duplicated, block: B:75:0x0180  */
    /* JADX WARN: Code duplicated, block: B:76:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0195  */
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public wr.b map(@NotNull HawkeyeRawMepTabBarContent input) {
        Map mapEmptyMap;
        wr.b.TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder;
        MAAssetType mAAssetTypeC;
        RawProductFetchError fetchingProductError;
        String bannerTitle;
        RawProductFetchError fetchingProductError2;
        String bannerTitleAccessibility;
        RawProductFetchError fetchingProductError3;
        String bannerMessage;
        RawProductFetchError fetchingProductError4;
        String bannerMessageAccessibility;
        String backgroundScreenAssetId;
        Set<Map.Entry<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage>> setEntrySet;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getLoadingText(), input.getLoadingTextAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getDateAddedPrefix(), input.getDateAddedPrefixAccessibility());
        Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> mapF = input.f();
        if (mapF == null || (setEntrySet = mapF.entrySet()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            Set<Map.Entry<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage>> set = setEntrySet;
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Pair pair = TuplesKt.to(is.a.valueOf((String) entry.getKey()), TextWithAccessibility.Companion.toAccessibilityText(((HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage) entry.getValue()).getTitle(), ((HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage) entry.getValue()).getTitleAccessibility()));
                mapEmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        }
        Map map = mapEmptyMap;
        wr.b.Companion companion2 = wr.b.INSTANCE;
        Map<String, HawkeyeManageScreenSectionRawContent> mapA = input.a();
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA = companion2.a(mapA != null ? mapA.get(ACTIVATED_STATE) : null);
        Map<String, HawkeyeManageScreenSectionRawContent> mapA2 = input.a();
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA2 = companion2.a(mapA2 != null ? mapA2.get(DEACTIVATED_STATE) : null);
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA3 = companion2.a(input.getPassInPossessionSection());
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA4 = companion2.a(input.getPassLost());
        String selectedActivatedPassAccessibility = input.getSelectedActivatedPassAccessibility();
        String str = StringUtils.EMPTY;
        String str2 = selectedActivatedPassAccessibility == null ? StringUtils.EMPTY : selectedActivatedPassAccessibility;
        String unselectedActivatedPassAccessibility = input.getUnselectedActivatedPassAccessibility();
        String str3 = unselectedActivatedPassAccessibility == null ? StringUtils.EMPTY : unselectedActivatedPassAccessibility;
        String selectedDeactivatedPassAccessibility = input.getSelectedDeactivatedPassAccessibility();
        String str4 = selectedDeactivatedPassAccessibility == null ? StringUtils.EMPTY : selectedDeactivatedPassAccessibility;
        String unselectedDeactivatedPassAccessibility = input.getUnselectedDeactivatedPassAccessibility();
        String str5 = unselectedDeactivatedPassAccessibility == null ? StringUtils.EMPTY : unselectedDeactivatedPassAccessibility;
        String idAccessibility = input.getIdAccessibility();
        String str6 = idAccessibility == null ? StringUtils.EMPTY : idAccessibility;
        String nameAccessibility = input.getNameAccessibility();
        String str7 = nameAccessibility == null ? StringUtils.EMPTY : nameAccessibility;
        String passPositionText = input.getPassPositionText();
        if (passPositionText != null) {
            str = passPositionText;
        }
        wr.b.TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder2 = new wr.b.TextWithPositionReplacementPlaceholder(str, CURRENT_PASS_POSITION_PLACEHOLDER);
        TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
        RawProductFetchError fetchingProductError5 = input.getFetchingProductError();
        String backgroundScreenMessage = fetchingProductError5 != null ? fetchingProductError5.getBackgroundScreenMessage() : null;
        RawProductFetchError fetchingProductError6 = input.getFetchingProductError();
        TextWithAccessibility accessibilityText3 = companion3.toAccessibilityText(backgroundScreenMessage, fetchingProductError6 != null ? fetchingProductError6.getBackgroundScreenMessageAccessibility() : null);
        RawProductFetchError fetchingProductError7 = input.getFetchingProductError();
        if (fetchingProductError7 != null && (backgroundScreenAssetId = fetchingProductError7.getBackgroundScreenAssetId()) != null) {
            textWithPositionReplacementPlaceholder = textWithPositionReplacementPlaceholder2;
            mAAssetTypeC = this.assetCache.get(backgroundScreenAssetId);
            if (mAAssetTypeC == null) {
            }
            HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText3, mAAssetTypeC);
            fetchingProductError = input.getFetchingProductError();
            if (fetchingProductError != null) {
                bannerTitle = fetchingProductError.getBannerTitle();
            } else {
                bannerTitle = null;
            }
            fetchingProductError2 = input.getFetchingProductError();
            if (fetchingProductError2 != null) {
                bannerTitleAccessibility = fetchingProductError2.getBannerTitleAccessibility();
            } else {
                bannerTitleAccessibility = null;
            }
            TextWithAccessibility accessibilityText4 = companion3.toAccessibilityText(bannerTitle, bannerTitleAccessibility);
            fetchingProductError3 = input.getFetchingProductError();
            if (fetchingProductError3 != null) {
                bannerMessage = fetchingProductError3.getBannerMessage();
            } else {
                bannerMessage = null;
            }
            fetchingProductError4 = input.getFetchingProductError();
            if (fetchingProductError4 != null) {
                bannerMessageAccessibility = fetchingProductError4.getBannerMessageAccessibility();
            } else {
                bannerMessageAccessibility = null;
            }
            return new wr.b.BaseSimpleMediaContent(accessibilityText, accessibilityText2, map, hawkeyeManageScreenSectionContentA, hawkeyeManageScreenSectionContentA2, hawkeyeManageScreenSectionContentA3, hawkeyeManageScreenSectionContentA4, str2, str3, str4, str5, str6, str7, textWithPositionReplacementPlaceholder, new wr.b.HawkeyeProductError(hawkeyeTextWithIcon, new HawkeyeErrorBannerScreenContent(accessibilityText4, companion3.toAccessibilityText(bannerMessage, bannerMessageAccessibility))));
        }
        textWithPositionReplacementPlaceholder = textWithPositionReplacementPlaceholder2;
        mAAssetTypeC = c.INSTANCE.c();
        HawkeyeTextWithIcon hawkeyeTextWithIcon2 = new HawkeyeTextWithIcon(accessibilityText3, mAAssetTypeC);
        fetchingProductError = input.getFetchingProductError();
        if (fetchingProductError != null) {
            bannerTitle = fetchingProductError.getBannerTitle();
        } else {
            bannerTitle = null;
        }
        fetchingProductError2 = input.getFetchingProductError();
        if (fetchingProductError2 != null) {
            bannerTitleAccessibility = fetchingProductError2.getBannerTitleAccessibility();
        } else {
            bannerTitleAccessibility = null;
        }
        TextWithAccessibility accessibilityText5 = companion3.toAccessibilityText(bannerTitle, bannerTitleAccessibility);
        fetchingProductError3 = input.getFetchingProductError();
        if (fetchingProductError3 != null) {
            bannerMessage = fetchingProductError3.getBannerMessage();
        } else {
            bannerMessage = null;
        }
        fetchingProductError4 = input.getFetchingProductError();
        if (fetchingProductError4 != null) {
            bannerMessageAccessibility = fetchingProductError4.getBannerMessageAccessibility();
        } else {
            bannerMessageAccessibility = null;
        }
        return new wr.b.BaseSimpleMediaContent(accessibilityText, accessibilityText2, map, hawkeyeManageScreenSectionContentA, hawkeyeManageScreenSectionContentA2, hawkeyeManageScreenSectionContentA3, hawkeyeManageScreenSectionContentA4, str2, str3, str4, str5, str6, str7, textWithPositionReplacementPlaceholder, new wr.b.HawkeyeProductError(hawkeyeTextWithIcon2, new HawkeyeErrorBannerScreenContent(accessibilityText5, companion3.toAccessibilityText(bannerMessage, bannerMessageAccessibility))));
    }
}
