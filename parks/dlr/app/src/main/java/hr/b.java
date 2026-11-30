package hr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import cr.HawkeyeGuestSelectionContent;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yq.DeepLinkDestination;
import yr.HawkeyeRawLearnMoreContent;
import yr.l;
import yr.m;
import yr.p;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lhr/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/l;", "Lhr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)V", "input", "a", "(Lyr/l;)Lhr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusListScreenMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusListScreenMapper.kt\ncom/disney/wdpro/hawkeye/cms/magicbands/HawkeyeMagicBandPlusListScreenMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1#2:119\n1563#3:120\n1634#3,3:121\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusListScreenMapper.kt\ncom/disney/wdpro/hawkeye/cms/magicbands/HawkeyeMagicBandPlusListScreenMapper\n*L\n48#1:120\n48#1:121,3\n*E\n"})
public final class b implements ModelMapper<l, HawkeyeMagicBandPlusListScreenContent> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final yq.c externalDeeplinkCache;

    @Inject
    public b(@NotNull MAAssetCache<l> mAAssetCache, @NotNull yq.c cVar) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(cVar, "externalDeeplinkCache");
        this.assetCache = mAAssetCache;
        this.externalDeeplinkCache = cVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeMagicBandPlusListScreenContent map(@NotNull l input) {
        List listEmptyList;
        MAAssetType mAAssetTypeC;
        MAAssetType mAAssetTypeC2;
        String bandTitleAccessibility;
        MAAssetType mAAssetTypeC3;
        MAAssetType mAAssetTypeC4;
        p.CallToActions callToActions;
        p.TextWithAsset activateCta;
        String assetId;
        p.CallToActions callToActions2;
        p.TextWithAsset activateCta2;
        p.CallToActions callToActions3;
        p.TextWithAsset activateCta3;
        p.CallToActions callToActions4;
        p.TextWithAsset assignCta;
        String assetId2;
        p.CallToActions callToActions5;
        p.TextWithAsset assignCta2;
        p.CallToActions callToActions6;
        p.TextWithAsset assignCta3;
        p.Loaders loaders;
        p.TextWithAsset refresh;
        p.Loaders loaders2;
        p.TextWithAsset refresh2;
        p.BandRowContent bandRow;
        String deactivatedBandTitleAccessibility;
        p.BandRowContent bandRow2;
        p.ErrorStates errorStates;
        p.FullScreenError fullScreenError;
        p.ErrorBanner errorBanner;
        p.ErrorStates errorStates2;
        p.FullScreenError fullScreenError2;
        p.ErrorBanner errorBanner2;
        p.ErrorStates errorStates3;
        p.FullScreenError fullScreenError3;
        p.ErrorBanner errorBanner3;
        p.ErrorStates errorStates4;
        p.FullScreenError fullScreenError4;
        p.ErrorBanner errorBanner4;
        p.ErrorStates errorStates5;
        p.FullScreenError fullScreenError5;
        p.ErrorStates errorStates6;
        p.FullScreenError fullScreenError6;
        p.ErrorStates errorStates7;
        p.FullScreenError fullScreenError7;
        String assetId3;
        String deeplinkId;
        String assetId4;
        MAAssetType mAAssetTypeC5;
        HawkeyeRawLearnMoreContent learnMoreContent;
        HawkeyeRawLearnMoreContent learnMoreContent2;
        p.CallToActions callToActions7;
        p.TextWithAsset emptyStateCta;
        String deeplinkId2;
        p.CallToActions callToActions8;
        p.TextWithAsset emptyStateCta2;
        p.CallToActions callToActions9;
        p.TextWithAsset emptyStateCta3;
        p.TextWithAsset emptyStateMessage;
        p.TextWithAsset emptyStateMessage2;
        p.TextWithAsset screenTitle;
        p.TextWithAsset screenTitle2;
        p.CallToActions callToActions10;
        HawkeyeRawLearnMoreContent learnMoreContent3;
        Intrinsics.checkNotNullParameter(input, "input");
        m guestSelectionContent = input.getGuestSelectionContent();
        String textAccessibility = null;
        List<HawkeyeRawLearnMoreContent.HawkeyeRawLearnMoreItem> listA = (guestSelectionContent == null || (learnMoreContent3 = guestSelectionContent.getLearnMoreContent()) == null) ? null : learnMoreContent3.a();
        p magicBandList = input.getMagicBandList();
        p.TextWithAsset navBarAddButtonCta = (magicBandList == null || (callToActions10 = magicBandList.getCallToActions()) == null) ? null : callToActions10.getNavBarAddButtonCta();
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText((magicBandList == null || (screenTitle2 = magicBandList.getScreenTitle()) == null) ? null : screenTitle2.getText(), (magicBandList == null || (screenTitle = magicBandList.getScreenTitle()) == null) ? null : screenTitle.getTextAccessibility());
        HawkeyeMagicBandPlusListScreenContent.EmptyState emptyState = new HawkeyeMagicBandPlusListScreenContent.EmptyState(companion.toAccessibilityText((magicBandList == null || (emptyStateMessage2 = magicBandList.getEmptyStateMessage()) == null) ? null : emptyStateMessage2.getText(), (magicBandList == null || (emptyStateMessage = magicBandList.getEmptyStateMessage()) == null) ? null : emptyStateMessage.getTextAccessibility()), companion.toAccessibilityText((magicBandList == null || (callToActions9 = magicBandList.getCallToActions()) == null || (emptyStateCta3 = callToActions9.getEmptyStateCta()) == null) ? null : emptyStateCta3.getText(), (magicBandList == null || (callToActions8 = magicBandList.getCallToActions()) == null || (emptyStateCta2 = callToActions8.getEmptyStateCta()) == null) ? null : emptyStateCta2.getTextAccessibility()), (magicBandList == null || (callToActions7 = magicBandList.getCallToActions()) == null || (emptyStateCta = callToActions7.getEmptyStateCta()) == null || (deeplinkId2 = emptyStateCta.getDeeplinkId()) == null) ? null : this.externalDeeplinkCache.a(deeplinkId2));
        m guestSelectionContent2 = input.getGuestSelectionContent();
        String sectionTitle = (guestSelectionContent2 == null || (learnMoreContent2 = guestSelectionContent2.getLearnMoreContent()) == null) ? null : learnMoreContent2.getSectionTitle();
        m guestSelectionContent3 = input.getGuestSelectionContent();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(sectionTitle, (guestSelectionContent3 == null || (learnMoreContent = guestSelectionContent3.getLearnMoreContent()) == null) ? null : learnMoreContent.getSectionTitleAccessibility());
        String str = StringUtils.EMPTY;
        if (listA != null) {
            List<HawkeyeRawLearnMoreContent.HawkeyeRawLearnMoreItem> list = listA;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (HawkeyeRawLearnMoreContent.HawkeyeRawLearnMoreItem hawkeyeRawLearnMoreItem : list) {
                String id = hawkeyeRawLearnMoreItem.getId();
                String str2 = id == null ? StringUtils.EMPTY : id;
                String assetId5 = hawkeyeRawLearnMoreItem.getAssetId();
                if (assetId5 == null || (mAAssetTypeC5 = this.assetCache.get(assetId5)) == null) {
                    mAAssetTypeC5 = vq.c.INSTANCE.c();
                }
                MAAssetType mAAssetType = mAAssetTypeC5;
                String deeplinkId3 = hawkeyeRawLearnMoreItem.getDeeplinkId();
                DeepLinkDestination deepLinkDestinationA = deeplinkId3 != null ? this.externalDeeplinkCache.a(deeplinkId3) : null;
                TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                listEmptyList.add(new HawkeyeGuestSelectionContent.HawkeyeLearnMoreItem(str2, mAAssetType, deepLinkDestinationA, companion2.toAccessibilityText(hawkeyeRawLearnMoreItem.getTitle(), hawkeyeRawLearnMoreItem.getTitleAccessibility()), companion2.toAccessibilityText(hawkeyeRawLearnMoreItem.getDescription(), hawkeyeRawLearnMoreItem.getDescriptionAccessibility())));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText3 = companion3.toAccessibilityText(navBarAddButtonCta != null ? navBarAddButtonCta.getText() : null, navBarAddButtonCta != null ? navBarAddButtonCta.getTextAccessibility() : null);
        if (navBarAddButtonCta == null || (assetId4 = navBarAddButtonCta.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId4)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        HawkeyeMagicBandPlusListScreenContent.NavBarAddButton navBarAddButton = new HawkeyeMagicBandPlusListScreenContent.NavBarAddButton(accessibilityText3, mAAssetTypeC, (navBarAddButtonCta == null || (deeplinkId = navBarAddButtonCta.getDeeplinkId()) == null) ? null : this.externalDeeplinkCache.a(deeplinkId));
        if (magicBandList == null || (errorStates7 = magicBandList.getErrorStates()) == null || (fullScreenError7 = errorStates7.getFullScreenError()) == null || (assetId3 = fullScreenError7.getAssetId()) == null || (mAAssetTypeC2 = this.assetCache.get(assetId3)) == null) {
            mAAssetTypeC2 = vq.c.INSTANCE.c();
        }
        HawkeyeMagicBandPlusListScreenContent.ErrorStates errorStates8 = new HawkeyeMagicBandPlusListScreenContent.ErrorStates(new HawkeyeMagicBandPlusListScreenContent.FullScreenError(mAAssetTypeC2, companion3.toAccessibilityText((magicBandList == null || (errorStates6 = magicBandList.getErrorStates()) == null || (fullScreenError6 = errorStates6.getFullScreenError()) == null) ? null : fullScreenError6.getMessage(), (magicBandList == null || (errorStates5 = magicBandList.getErrorStates()) == null || (fullScreenError5 = errorStates5.getFullScreenError()) == null) ? null : fullScreenError5.getMessageAccessibility()), new HawkeyeMagicBandPlusListScreenContent.ErrorBanner(companion3.toAccessibilityText((magicBandList == null || (errorStates4 = magicBandList.getErrorStates()) == null || (fullScreenError4 = errorStates4.getFullScreenError()) == null || (errorBanner4 = fullScreenError4.getErrorBanner()) == null) ? null : errorBanner4.getTitle(), (magicBandList == null || (errorStates3 = magicBandList.getErrorStates()) == null || (fullScreenError3 = errorStates3.getFullScreenError()) == null || (errorBanner3 = fullScreenError3.getErrorBanner()) == null) ? null : errorBanner3.getTitleAccessibility()), companion3.toAccessibilityText((magicBandList == null || (errorStates2 = magicBandList.getErrorStates()) == null || (fullScreenError2 = errorStates2.getFullScreenError()) == null || (errorBanner2 = fullScreenError2.getErrorBanner()) == null) ? null : errorBanner2.getMessage(), (magicBandList == null || (errorStates = magicBandList.getErrorStates()) == null || (fullScreenError = errorStates.getFullScreenError()) == null || (errorBanner = fullScreenError.getErrorBanner()) == null) ? null : errorBanner.getMessageAccessibility()))));
        if (magicBandList == null || (bandRow2 = magicBandList.getBandRow()) == null || (bandTitleAccessibility = bandRow2.getBandTitleAccessibility()) == null) {
            bandTitleAccessibility = StringUtils.EMPTY;
        }
        if (magicBandList != null && (bandRow = magicBandList.getBandRow()) != null && (deactivatedBandTitleAccessibility = bandRow.getDeactivatedBandTitleAccessibility()) != null) {
            str = deactivatedBandTitleAccessibility;
        }
        HawkeyeMagicBandPlusListScreenContent.BandRowContent bandRowContent = new HawkeyeMagicBandPlusListScreenContent.BandRowContent(bandTitleAccessibility, str);
        HawkeyeMagicBandPlusListScreenContent.Loaders loaders3 = new HawkeyeMagicBandPlusListScreenContent.Loaders(companion3.toAccessibilityText((magicBandList == null || (loaders2 = magicBandList.getLoaders()) == null || (refresh2 = loaders2.getRefresh()) == null) ? null : refresh2.getText(), (magicBandList == null || (loaders = magicBandList.getLoaders()) == null || (refresh = loaders.getRefresh()) == null) ? null : refresh.getTextAccessibility()));
        TextWithAccessibility accessibilityText4 = companion3.toAccessibilityText((magicBandList == null || (callToActions6 = magicBandList.getCallToActions()) == null || (assignCta3 = callToActions6.getAssignCta()) == null) ? null : assignCta3.getText(), (magicBandList == null || (callToActions5 = magicBandList.getCallToActions()) == null || (assignCta2 = callToActions5.getAssignCta()) == null) ? null : assignCta2.getTextAccessibility());
        if (magicBandList == null || (callToActions4 = magicBandList.getCallToActions()) == null || (assignCta = callToActions4.getAssignCta()) == null || (assetId2 = assignCta.getAssetId()) == null || (mAAssetTypeC3 = this.assetCache.get(assetId2)) == null) {
            mAAssetTypeC3 = vq.c.INSTANCE.c();
        }
        HawkeyeMagicBandPlusListScreenContent.CtaDataHolder ctaDataHolder = new HawkeyeMagicBandPlusListScreenContent.CtaDataHolder(accessibilityText4, mAAssetTypeC3);
        String text = (magicBandList == null || (callToActions3 = magicBandList.getCallToActions()) == null || (activateCta3 = callToActions3.getActivateCta()) == null) ? null : activateCta3.getText();
        if (magicBandList != null && (callToActions2 = magicBandList.getCallToActions()) != null && (activateCta2 = callToActions2.getActivateCta()) != null) {
            textAccessibility = activateCta2.getTextAccessibility();
        }
        TextWithAccessibility accessibilityText5 = companion3.toAccessibilityText(text, textAccessibility);
        if (magicBandList == null || (callToActions = magicBandList.getCallToActions()) == null || (activateCta = callToActions.getActivateCta()) == null || (assetId = activateCta.getAssetId()) == null || (mAAssetTypeC4 = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC4 = vq.c.INSTANCE.c();
        }
        return new HawkeyeMagicBandPlusListScreenContent(accessibilityText, emptyState, accessibilityText2, list2, navBarAddButton, errorStates8, loaders3, ctaDataHolder, new HawkeyeMagicBandPlusListScreenContent.CtaDataHolder(accessibilityText5, mAAssetTypeC4), bandRowContent);
    }
}
