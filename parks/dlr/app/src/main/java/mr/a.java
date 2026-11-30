package mr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeRawBannerError;
import yr.HawkeyeRawThemeSelectionContent;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lmr/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/a0;", "Lmr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "a", "(Lyr/a0;)Lmr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeChangeThemeContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeChangeThemeContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/change_theme/HawkeyeChangeThemeContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class a implements ModelMapper<HawkeyeRawThemeSelectionContent, b> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    public a(@NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b map(@NotNull HawkeyeRawThemeSelectionContent input) {
        MAAssetType mAAssetTypeA;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getTitle(), input.getTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getSubtitle(), input.getSubtitleAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getCtaText(), input.getCtaTextAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getUpdatingText(), input.getUpdatingTextAccessibility());
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(input.getUpdateSuccessText(), input.getUpdateSuccessTextAccessibility());
        String updateSuccessAssetId = input.getUpdateSuccessAssetId();
        if (updateSuccessAssetId == null || (mAAssetTypeA = this.assetCache.get(updateSuccessAssetId)) == null) {
            mAAssetTypeA = vq.c.INSTANCE.a();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText5, mAAssetTypeA);
        HawkeyeRawBannerError fetchingError = input.getFetchingError();
        String title = fetchingError != null ? fetchingError.getTitle() : null;
        HawkeyeRawBannerError fetchingError2 = input.getFetchingError();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(title, fetchingError2 != null ? fetchingError2.getTitleAccessibility() : null);
        HawkeyeRawBannerError fetchingError3 = input.getFetchingError();
        String message = fetchingError3 != null ? fetchingError3.getMessage() : null;
        HawkeyeRawBannerError fetchingError4 = input.getFetchingError();
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent = new HawkeyeErrorBannerScreenContent(accessibilityText6, companion.toAccessibilityText(message, fetchingError4 != null ? fetchingError4.getMessageAccessibility() : null));
        HawkeyeRawBannerError bandUpdateError = input.getBandUpdateError();
        String title2 = bandUpdateError != null ? bandUpdateError.getTitle() : null;
        HawkeyeRawBannerError bandUpdateError2 = input.getBandUpdateError();
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(title2, bandUpdateError2 != null ? bandUpdateError2.getTitleAccessibility() : null);
        HawkeyeRawBannerError bandUpdateError3 = input.getBandUpdateError();
        String message2 = bandUpdateError3 != null ? bandUpdateError3.getMessage() : null;
        HawkeyeRawBannerError bandUpdateError4 = input.getBandUpdateError();
        return new b(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, hawkeyeTextWithIcon, hawkeyeErrorBannerScreenContent, new HawkeyeErrorBannerScreenContent(accessibilityText7, companion.toAccessibilityText(message2, bandUpdateError4 != null ? bandUpdateError4.getMessageAccessibility() : null)));
    }
}
