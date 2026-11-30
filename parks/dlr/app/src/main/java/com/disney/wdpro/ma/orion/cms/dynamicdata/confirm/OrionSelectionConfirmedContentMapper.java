package com.disney.wdpro.ma.orion.cms.dynamicdata.confirm;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.BookingConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ImportantDetails;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmed;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmed;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectionConfirmedContentMapper implements ModelMapper<BookingConfirmed, OrionSelectionConfirmed> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionSelectionConfirmedContentMapper(@NotNull o oVar, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionSelectionConfirmed map(@NotNull BookingConfirmed input) {
        OrionImportantDetailsLink orionImportantDetailsLink;
        Intrinsics.checkNotNullParameter(input, "input");
        ImportantDetails importantDetails = input.getImportantDetails();
        if (importantDetails != null) {
            String text = importantDetails.getText();
            if (text == null) {
                text = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }
            String accessibilityText = importantDetails.getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibilityText");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(text, accessibilityText);
            String link = importantDetails.getLink();
            if (link == null) {
                link = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "link");
            }
            orionImportantDetailsLink = new OrionImportantDetailsLink(textWithAccessibility, link);
        } else {
            orionImportantDetailsLink = new OrionImportantDetailsLink(TextWithAccessibility.Companion.empty(), "");
        }
        OrionImportantDetailsLink orionImportantDetailsLink2 = orionImportantDetailsLink;
        String bookAnotherMessage = input.getBookAnotherMessage();
        if (bookAnotherMessage == null) {
            bookAnotherMessage = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "bookAnotherMessage");
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(bookAnotherMessage, (String) null, 2, (DefaultConstructorMarker) null);
        String confirmationMessage = input.getConfirmationMessage();
        if (confirmationMessage == null) {
            confirmationMessage = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "confirmationMessage");
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(confirmationMessage, (String) null, 2, (DefaultConstructorMarker) null);
        String continueBtnCta = input.getContinueBtnCta();
        if (continueBtnCta == null) {
            continueBtnCta = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "continueBtnCta");
        }
        String continueBtnCtaAccessibility = input.getContinueBtnCtaAccessibility();
        if (continueBtnCtaAccessibility == null) {
            continueBtnCtaAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "continueBtnCtaAccessibility");
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(continueBtnCta, continueBtnCtaAccessibility);
        String heightRequirementAccessibility = input.getHeightRequirementAccessibility();
        if (heightRequirementAccessibility == null) {
            heightRequirementAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "heightRequirementAccessibility");
        }
        MAAssetType.MAImageAsset mAImageAsset = this.assetCache.get("flexBookingHero");
        if (mAImageAsset == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("url", (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset = new OrionIntroScreenContent.OrionHeroAsset(mAImageAsset, "");
        String partySectionTitle = input.getPartySectionTitle();
        if (partySectionTitle == null) {
            partySectionTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitle");
        }
        String partySectionTitleAccessibility = input.getPartySectionTitleAccessibility();
        if (partySectionTitleAccessibility == null) {
            partySectionTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(partySectionTitle, partySectionTitleAccessibility);
        String screenTitle = input.getScreenTitle();
        if (screenTitle == null) {
            screenTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitle");
        }
        String screenTitleAccessibility = input.getScreenTitleAccessibility();
        if (screenTitleAccessibility == null) {
            screenTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitleAccessibility");
        }
        return new OrionSelectionConfirmed(textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, heightRequirementAccessibility, orionHeroAsset, textWithAccessibility5, orionImportantDetailsLink2, new TextWithAccessibility(screenTitle, screenTitleAccessibility), TextWithAccessibility.Companion.toAccessibilityText(input.getGeniePlusLightningLaneProductTitle(), input.getGeniePlusLightningLaneProductTitleAccessibility()));
    }
}
