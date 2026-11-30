package tr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yr.HawkeyeRawPhotoPassPopupContent;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0013"}, d2 = {"Ltr/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/w;", "Ltr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lyr/w$e;", StringUtils.EMPTY, "sharePhotos", "Ltr/a$d;", "b", "(Lyr/w$e;Z)Ltr/a$d;", "input", "a", "(Lyr/w;)Ltr/a;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePhotoPassPopupContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePhotoPassPopupContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/photo_pass_popup/HawkeyePhotoPassPopupContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class b implements ModelMapper<HawkeyeRawPhotoPassPopupContent, HawkeyePhotoPassPopupContent> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    public b(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    private final HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupOption b(HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupOption hawkeyeRawPhotoPassPopupOption, boolean z) {
        if (hawkeyeRawPhotoPassPopupOption == null) {
            return null;
        }
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(hawkeyeRawPhotoPassPopupOption.getText(), hawkeyeRawPhotoPassPopupOption.getTextAccessibility());
        String boldText = hawkeyeRawPhotoPassPopupOption.getBoldText();
        if (boldText == null) {
            boldText = StringUtils.EMPTY;
        }
        return new HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupOption(accessibilityText, boldText, z);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyePhotoPassPopupContent map(@NotNull HawkeyeRawPhotoPassPopupContent input) {
        MAAssetType mAAssetTypeC;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupUnlinkErrorBanner unlinkErrorBanner;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupUnlinkErrorBanner unlinkErrorBanner2;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupUnlinkErrorBanner unlinkErrorBanner3;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupUnlinkErrorBanner unlinkErrorBanner4;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText secondaryCTA;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText secondaryCTA2;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText primaryCTA;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText primaryCTA2;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText unlink;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText unlink2;
        Intrinsics.checkNotNullParameter(input, "input");
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupListOptions listOptions = input.getListOptions();
        String messageAccessibility = null;
        HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupOption hawkeyePhotoPassPopupOptionB = b(listOptions != null ? listOptions.getReject() : null, false);
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupListOptions listOptions2 = input.getListOptions();
        List listListOfNotNull = CollectionsKt.listOfNotNull(new HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupOption[]{hawkeyePhotoPassPopupOptionB, b(listOptions2 != null ? listOptions2.getAccept() : null, true)});
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText screenTitle = input.getScreenTitle();
        String text = screenTitle != null ? screenTitle.getText() : null;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText screenTitle2 = input.getScreenTitle();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, screenTitle2 != null ? screenTitle2.getTextAccessibility() : null);
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText headerTitle = input.getHeaderTitle();
        String text2 = headerTitle != null ? headerTitle.getText() : null;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText headerTitle2 = input.getHeaderTitle();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text2, headerTitle2 != null ? headerTitle2.getTextAccessibility() : null);
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText headerSubtitle = input.getHeaderSubtitle();
        String text3 = headerSubtitle != null ? headerSubtitle.getText() : null;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupText headerSubtitle2 = input.getHeaderSubtitle();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text3, headerSubtitle2 != null ? headerSubtitle2.getTextAccessibility() : null);
        String headerAssetId = input.getHeaderAssetId();
        if (headerAssetId == null || (mAAssetTypeC = this.assetCache.get(headerAssetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        MAAssetType mAAssetType = mAAssetTypeC;
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupLoaders loaders = input.getLoaders();
        String text4 = (loaders == null || (unlink2 = loaders.getUnlink()) == null) ? null : unlink2.getText();
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupLoaders loaders2 = input.getLoaders();
        HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupLoaders hawkeyePhotoPassPopupLoaders = new HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupLoaders(companion.toAccessibilityText(text4, (loaders2 == null || (unlink = loaders2.getUnlink()) == null) ? null : unlink.getTextAccessibility()));
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupCallToActions callToActions = input.getCallToActions();
        String text5 = (callToActions == null || (primaryCTA2 = callToActions.getPrimaryCTA()) == null) ? null : primaryCTA2.getText();
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupCallToActions callToActions2 = input.getCallToActions();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text5, (callToActions2 == null || (primaryCTA = callToActions2.getPrimaryCTA()) == null) ? null : primaryCTA.getTextAccessibility());
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupCallToActions callToActions3 = input.getCallToActions();
        String text6 = (callToActions3 == null || (secondaryCTA2 = callToActions3.getSecondaryCTA()) == null) ? null : secondaryCTA2.getText();
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupCallToActions callToActions4 = input.getCallToActions();
        HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupCallToActions hawkeyePhotoPassPopupCallToActions = new HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupCallToActions(accessibilityText4, companion.toAccessibilityText(text6, (callToActions4 == null || (secondaryCTA = callToActions4.getSecondaryCTA()) == null) ? null : secondaryCTA.getTextAccessibility()));
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupErrorStates errorStates = input.getErrorStates();
        String title = (errorStates == null || (unlinkErrorBanner4 = errorStates.getUnlinkErrorBanner()) == null) ? null : unlinkErrorBanner4.getTitle();
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupErrorStates errorStates2 = input.getErrorStates();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(title, (errorStates2 == null || (unlinkErrorBanner3 = errorStates2.getUnlinkErrorBanner()) == null) ? null : unlinkErrorBanner3.getTitleAccessibility());
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupErrorStates errorStates3 = input.getErrorStates();
        String message = (errorStates3 == null || (unlinkErrorBanner2 = errorStates3.getUnlinkErrorBanner()) == null) ? null : unlinkErrorBanner2.getMessage();
        HawkeyeRawPhotoPassPopupContent.HawkeyeRawPhotoPassPopupErrorStates errorStates4 = input.getErrorStates();
        if (errorStates4 != null && (unlinkErrorBanner = errorStates4.getUnlinkErrorBanner()) != null) {
            messageAccessibility = unlinkErrorBanner.getMessageAccessibility();
        }
        return new HawkeyePhotoPassPopupContent(accessibilityText, accessibilityText2, accessibilityText3, mAAssetType, hawkeyePhotoPassPopupLoaders, hawkeyePhotoPassPopupCallToActions, new HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupErrorStates(new HawkeyePhotoPassPopupContent.HawkeyeRawPhotoPassPopupUnlinkErrorBanner(accessibilityText5, companion.toAccessibilityText(message, messageAccessibility))), (HawkeyePhotoPassPopupContent.HawkeyePhotoPassPopupOption) CollectionsKt.firstOrNull(listListOfNotNull), listListOfNotNull);
    }
}
