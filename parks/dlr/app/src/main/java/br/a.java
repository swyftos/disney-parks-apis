package br;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import cr.HawkeyeGuestSelectionContent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import wq.HawkeyeTextWithIcon;
import yq.DeepLinkDestination;
import yq.c;
import yr.HawkeyeRawLearnMoreContent;
import yr.l;
import yr.m;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lbr/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/m;", "Lcr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)V", "Lyr/n;", "learnMoreContent", StringUtils.EMPTY, "Lcr/a$c;", "b", "(Lyr/n;)Ljava/util/List;", "input", "Lcr/a$b;", "a", "(Lyr/m;)Lcr/a$b;", "Lyr/m$a;", "suggestion", "Lwq/e;", "d", "(Lyr/m$a;)Lwq/e;", "c", "(Lyr/m;)Lcr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGuestSelectionContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGuestSelectionContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/guest_selection/mapper/HawkeyeGuestSelectionContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1#2:83\n1563#3:84\n1634#3,3:85\n*S KotlinDebug\n*F\n+ 1 HawkeyeGuestSelectionContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/guest_selection/mapper/HawkeyeGuestSelectionContentMapper\n*L\n43#1:84\n43#1:85,3\n*E\n"})
public final class a implements ModelMapper<m, HawkeyeGuestSelectionContent> {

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

    private final HawkeyeGuestSelectionContent.HawkeyeActionSuggestions a(m input) {
        return new HawkeyeGuestSelectionContent.HawkeyeActionSuggestions(d(input.getActionSuggestionContentNothingLinked()), d(input.getActionSuggestionContentMagicBandPlusLinked()), d(input.getActionSuggestionContentMagicBandPLusLinkedNotPaired()), d(input.getActionSuggestionContentMagicBandPlusFirmwareUpdate()), d(input.getActionSuggestionContentStandardMagicBand()), d(input.getActionSuggestionContentAdmissionCard()));
    }

    private final List<HawkeyeGuestSelectionContent.HawkeyeLearnMoreItem> b(HawkeyeRawLearnMoreContent learnMoreContent) {
        List<HawkeyeRawLearnMoreContent.HawkeyeRawLearnMoreItem> listA;
        MAAssetType mAAssetTypeC;
        if (learnMoreContent == null || (listA = learnMoreContent.a()) == null) {
            return CollectionsKt.emptyList();
        }
        List<HawkeyeRawLearnMoreContent.HawkeyeRawLearnMoreItem> list = listA;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HawkeyeRawLearnMoreContent.HawkeyeRawLearnMoreItem hawkeyeRawLearnMoreItem : list) {
            String id = hawkeyeRawLearnMoreItem.getId();
            if (id == null) {
                id = StringUtils.EMPTY;
            }
            String str = id;
            String assetId = hawkeyeRawLearnMoreItem.getAssetId();
            if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
                mAAssetTypeC = vq.c.INSTANCE.c();
            }
            MAAssetType mAAssetType = mAAssetTypeC;
            String deeplinkId = hawkeyeRawLearnMoreItem.getDeeplinkId();
            DeepLinkDestination deepLinkDestinationA = deeplinkId != null ? this.externalDeeplinkCache.a(deeplinkId) : null;
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            arrayList.add(new HawkeyeGuestSelectionContent.HawkeyeLearnMoreItem(str, mAAssetType, deepLinkDestinationA, companion.toAccessibilityText(hawkeyeRawLearnMoreItem.getTitle(), hawkeyeRawLearnMoreItem.getTitleAccessibility()), companion.toAccessibilityText(hawkeyeRawLearnMoreItem.getDescription(), hawkeyeRawLearnMoreItem.getDescriptionAccessibility())));
        }
        return arrayList;
    }

    private final HawkeyeTextWithIcon d(m.HawkeyeRawGuestActionSuggestion suggestion) {
        MAAssetType mAAssetTypeC;
        if (suggestion == null) {
            return HawkeyeTextWithIcon.INSTANCE.a();
        }
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(suggestion.getTitle(), suggestion.getTitleAccessibility());
        String assetId = suggestion.getAssetId();
        if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        return new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public HawkeyeGuestSelectionContent map(@NotNull m input) {
        MAAssetType mAAssetTypeB;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getScreenTitle(), (String) null);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getLoadingTitle(), input.getLoadingTitleAccessibility());
        String moreButtonAccessibility = input.getMoreButtonAccessibility();
        String str = StringUtils.EMPTY;
        String str2 = moreButtonAccessibility == null ? StringUtils.EMPTY : moreButtonAccessibility;
        String guestTrailingIconAssetId = input.getGuestTrailingIconAssetId();
        if (guestTrailingIconAssetId == null || (mAAssetTypeB = this.assetCache.get(guestTrailingIconAssetId)) == null) {
            mAAssetTypeB = vq.c.INSTANCE.b();
        }
        MAAssetType mAAssetType = mAAssetTypeB;
        HawkeyeGuestSelectionContent.HawkeyeActionSuggestions hawkeyeActionSuggestionsA = a(input);
        HawkeyeRawLearnMoreContent learnMoreContent = input.getLearnMoreContent();
        String sectionTitle = learnMoreContent != null ? learnMoreContent.getSectionTitle() : null;
        HawkeyeRawLearnMoreContent learnMoreContent2 = input.getLearnMoreContent();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(sectionTitle, learnMoreContent2 != null ? learnMoreContent2.getSectionTitleAccessibility() : null);
        List<HawkeyeGuestSelectionContent.HawkeyeLearnMoreItem> listB = b(input.getLearnMoreContent());
        String guestTitleAccessibility = input.getGuestTitleAccessibility();
        String str3 = guestTitleAccessibility == null ? StringUtils.EMPTY : guestTitleAccessibility;
        String managedGuestsHeader = input.getManagedGuestsHeader();
        if (managedGuestsHeader != null) {
            str = managedGuestsHeader;
        }
        return new HawkeyeGuestSelectionContent(accessibilityText, accessibilityText2, str2, mAAssetType, hawkeyeActionSuggestionsA, accessibilityText3, listB, str3, companion.toAccessibilityText(str, input.getManagedGuestsHeaderAccessibility()));
    }
}
