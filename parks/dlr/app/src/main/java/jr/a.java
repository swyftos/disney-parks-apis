package jr;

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
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yq.c;
import yr.HawkeyeManageScreenSectionRawContent;
import yr.HawkeyeRawAdmissionTabBarContent;
import yr.HawkeyeTabBarProductTypesContent;
import yr.LinkCtaTypeRawContent;
import yr.RawProductFetchError;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0016"}, d2 = {"Ljr/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/g;", "Lwr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)V", "Lyr/f0;", "linkCtaType", "Lwq/e;", "a", "(Lyr/f0;)Lwq/e;", "input", "b", "(Lyr/g;)Lwr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyq/c;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageAdmissionCardsContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageAdmissionCardsContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/admission/HawkeyeManageAdmissionCardsContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1193#2,2:96\n1267#2,4:98\n1#3:102\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageAdmissionCardsContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/admission/HawkeyeManageAdmissionCardsContentMapper\n*L\n32#1:96,2\n32#1:98,4\n*E\n"})
public final class a implements ModelMapper<HawkeyeRawAdmissionTabBarContent, wr.b> {

    @NotNull
    private static final String ACTIVATED_STATE = "ACTIVATED";

    @NotNull
    private static final String CURRENT_CARD_POSITION_PLACEHOLDER = "{currentCardPosition}";

    @NotNull
    private static final String DEACTIVATED_STATE = "DEACTIVATED";

    @NotNull
    private static final String PRODUCT_ADMISSION_CARD = "Admission Card";

    @NotNull
    private static final String PRODUCT_ADMISSION_CARD_PLACEHOLDER = "{productName}";

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final c externalDeeplinkCache;

    public a(@NotNull MAAssetCache<l> mAAssetCache, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(cVar, "externalDeeplinkCache");
        this.assetCache = mAAssetCache;
        this.externalDeeplinkCache = cVar;
    }

    private final HawkeyeTextWithIcon a(LinkCtaTypeRawContent linkCtaType) {
        MAAssetType mAAssetTypeC;
        String assetID;
        String titleAccessibility;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String strReplace$default = null;
        String title = linkCtaType != null ? linkCtaType.getTitle() : null;
        if (linkCtaType != null && (titleAccessibility = linkCtaType.getTitleAccessibility()) != null) {
            strReplace$default = StringsKt.replace$default(titleAccessibility, "{productName}", PRODUCT_ADMISSION_CARD, false, 4, (Object) null);
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(title, strReplace$default);
        if (linkCtaType == null || (assetID = linkCtaType.getAssetID()) == null || (mAAssetTypeC = this.assetCache.get(assetID)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        return new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wr.b map(@NotNull HawkeyeRawAdmissionTabBarContent input) {
        Map mapEmptyMap;
        MAAssetType mAAssetTypeC;
        String backgroundScreenAssetId;
        String noAdmissionCardLinkedAccessibility;
        String noAdmissionCardLinkedAccessibility2;
        Set<Map.Entry<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage>> setEntrySet;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getLoadingText(), input.getLoadingTextAccessibility());
        c cVar = this.externalDeeplinkCache;
        LinkCtaTypeRawContent linkCtaType = input.getLinkCtaType();
        wr.b.HawkeyeLinkMoreCta hawkeyeLinkMoreCta = new wr.b.HawkeyeLinkMoreCta(cVar.a(linkCtaType != null ? linkCtaType.getCtaDeeplinkId() : null), a(input.getLinkCtaType()));
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getDateAddedPrefix(), input.getDateAddedPrefixAccessibility());
        Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> mapJ = input.j();
        if (mapJ == null || (setEntrySet = mapJ.entrySet()) == null) {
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
        wr.b.Companion companion2 = wr.b.INSTANCE;
        Map<String, HawkeyeManageScreenSectionRawContent> mapA = input.a();
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA = companion2.a(mapA != null ? mapA.get(ACTIVATED_STATE) : null);
        Map<String, HawkeyeManageScreenSectionRawContent> mapA2 = input.a();
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA2 = companion2.a(mapA2 != null ? mapA2.get(DEACTIVATED_STATE) : null);
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA3 = companion2.a(input.getCardInPossessionSection());
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentA4 = companion2.a(input.getReportCardFoundSection());
        HawkeyeRawAdmissionTabBarContent.HawkeyeCardNoItemsRawContent noItems = input.getNoItems();
        String str = StringUtils.EMPTY;
        String str2 = (noItems == null || (noAdmissionCardLinkedAccessibility2 = noItems.getNoAdmissionCardLinkedAccessibility()) == null) ? StringUtils.EMPTY : noAdmissionCardLinkedAccessibility2;
        String selectedActivatedCardAccessibility = input.getSelectedActivatedCardAccessibility();
        String str3 = selectedActivatedCardAccessibility == null ? StringUtils.EMPTY : selectedActivatedCardAccessibility;
        String unselectedActivatedCardAccessibility = input.getUnselectedActivatedCardAccessibility();
        String str4 = unselectedActivatedCardAccessibility == null ? StringUtils.EMPTY : unselectedActivatedCardAccessibility;
        String selectedDeactivatedCardAccessibility = input.getSelectedDeactivatedCardAccessibility();
        String str5 = selectedDeactivatedCardAccessibility == null ? StringUtils.EMPTY : selectedDeactivatedCardAccessibility;
        String unselectedDeactivatedCardAccessibility = input.getUnselectedDeactivatedCardAccessibility();
        String str6 = unselectedDeactivatedCardAccessibility == null ? StringUtils.EMPTY : unselectedDeactivatedCardAccessibility;
        HawkeyeRawAdmissionTabBarContent.HawkeyeCardNoItemsRawContent noItems2 = input.getNoItems();
        String str7 = (noItems2 == null || (noAdmissionCardLinkedAccessibility = noItems2.getNoAdmissionCardLinkedAccessibility()) == null) ? StringUtils.EMPTY : noAdmissionCardLinkedAccessibility;
        String idAccessibility = input.getIdAccessibility();
        String str8 = idAccessibility == null ? StringUtils.EMPTY : idAccessibility;
        String cardNameAccessibility = input.getCardNameAccessibility();
        String str9 = cardNameAccessibility == null ? StringUtils.EMPTY : cardNameAccessibility;
        TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
        HawkeyeRawAdmissionTabBarContent.HawkeyeCardNoItemsRawContent noItems3 = input.getNoItems();
        String text = noItems3 != null ? noItems3.getText() : null;
        HawkeyeRawAdmissionTabBarContent.HawkeyeCardNoItemsRawContent noItems4 = input.getNoItems();
        TextWithAccessibility accessibilityText3 = companion3.toAccessibilityText(text, noItems4 != null ? noItems4.getTextAccessibility() : null);
        String cardPositionText = input.getCardPositionText();
        if (cardPositionText != null) {
            str = cardPositionText;
        }
        wr.b.TextWithPositionReplacementPlaceholder textWithPositionReplacementPlaceholder = new wr.b.TextWithPositionReplacementPlaceholder(str, CURRENT_CARD_POSITION_PLACEHOLDER);
        RawProductFetchError fetchingProductError = input.getFetchingProductError();
        String backgroundScreenMessage = fetchingProductError != null ? fetchingProductError.getBackgroundScreenMessage() : null;
        RawProductFetchError fetchingProductError2 = input.getFetchingProductError();
        TextWithAccessibility accessibilityText4 = companion3.toAccessibilityText(backgroundScreenMessage, fetchingProductError2 != null ? fetchingProductError2.getBackgroundScreenMessageAccessibility() : null);
        RawProductFetchError fetchingProductError3 = input.getFetchingProductError();
        if (fetchingProductError3 == null || (backgroundScreenAssetId = fetchingProductError3.getBackgroundScreenAssetId()) == null || (mAAssetTypeC = this.assetCache.get(backgroundScreenAssetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText4, mAAssetTypeC);
        RawProductFetchError fetchingProductError4 = input.getFetchingProductError();
        String bannerTitle = fetchingProductError4 != null ? fetchingProductError4.getBannerTitle() : null;
        RawProductFetchError fetchingProductError5 = input.getFetchingProductError();
        TextWithAccessibility accessibilityText5 = companion3.toAccessibilityText(bannerTitle, fetchingProductError5 != null ? fetchingProductError5.getBannerTitleAccessibility() : null);
        RawProductFetchError fetchingProductError6 = input.getFetchingProductError();
        String bannerMessage = fetchingProductError6 != null ? fetchingProductError6.getBannerMessage() : null;
        RawProductFetchError fetchingProductError7 = input.getFetchingProductError();
        return new wr.b.SimpleMediaWithLinkAndNoMediaContent(accessibilityText, accessibilityText2, mapEmptyMap, hawkeyeManageScreenSectionContentA, hawkeyeManageScreenSectionContentA2, hawkeyeManageScreenSectionContentA3, hawkeyeManageScreenSectionContentA4, str3, str4, str5, str6, str8, str9, textWithPositionReplacementPlaceholder, new wr.b.HawkeyeProductError(hawkeyeTextWithIcon, new HawkeyeErrorBannerScreenContent(accessibilityText5, companion3.toAccessibilityText(bannerMessage, fetchingProductError7 != null ? fetchingProductError7.getBannerMessageAccessibility() : null))), str2, str7, hawkeyeLinkMoreCta, accessibilityText3);
    }
}
