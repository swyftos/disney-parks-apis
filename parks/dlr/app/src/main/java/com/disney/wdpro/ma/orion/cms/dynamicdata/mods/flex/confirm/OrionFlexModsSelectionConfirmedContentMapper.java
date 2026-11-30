package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ImportantDetails;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionLandingIntro;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionModifyFlexRawContent;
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
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;", "section", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent$OrionFlexModsSelectionConfirmedNewEntitlementSection;", "mapEntitlementSection", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsReviewDetailsRawContent$OrionFlexModsNewEntitlementSectionRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent$OrionFlexModsSelectionConfirmedNewEntitlementSection;", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyFlexRawContent$OrionFlexModsSelectionConfirmedRawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsSelectionConfirmedContentMapper implements ModelMapper<OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent, OrionFlexModsSelectionConfirmedScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionFlexModsSelectionConfirmedContentMapper(@NotNull o oVar, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.assetCache = mAAssetCache;
    }

    private final OrionFlexModsSelectionConfirmedScreenContent.OrionFlexModsSelectionConfirmedNewEntitlementSection mapEntitlementSection(OrionModifyFlexRawContent.OrionFlexModsReviewDetailsRawContent.OrionFlexModsNewEntitlementSectionRawContent section) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        String strRecordMissingFieldAndReturnString3;
        String strRecordMissingFieldAndReturnString4;
        String strRecordMissingFieldAndReturnString5;
        String strRecordMissingFieldAndReturnString6;
        OrionImportantDetailsLink orionImportantDetailsLink;
        ImportantDetails importantDetails;
        if (section == null || (strRecordMissingFieldAndReturnString = section.getHeader()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "header");
        }
        if (section == null || (strRecordMissingFieldAndReturnString2 = section.getHeaderAccessibility()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "headerAccessibility");
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2);
        if (section == null || (strRecordMissingFieldAndReturnString3 = section.getDescription()) == null) {
            strRecordMissingFieldAndReturnString3 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        }
        if (section == null || (strRecordMissingFieldAndReturnString4 = section.getDescriptionAccessibility()) == null) {
            strRecordMissingFieldAndReturnString4 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "descriptionAccessibility");
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(strRecordMissingFieldAndReturnString3, strRecordMissingFieldAndReturnString4);
        if (section == null || (strRecordMissingFieldAndReturnString5 = section.getValidDateLabel()) == null) {
            strRecordMissingFieldAndReturnString5 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validDateLabel");
        }
        if (section == null || (strRecordMissingFieldAndReturnString6 = section.getValidDateLabelAccessibility()) == null) {
            strRecordMissingFieldAndReturnString6 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validDateLabelAccessibility");
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(strRecordMissingFieldAndReturnString5, strRecordMissingFieldAndReturnString6);
        if (section == null || (importantDetails = section.getImportantDetails()) == null) {
            orionImportantDetailsLink = new OrionImportantDetailsLink(TextWithAccessibility.Companion.empty(), "");
        } else {
            String text = importantDetails.getText();
            if (text == null) {
                text = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }
            String accessibilityText = importantDetails.getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibilityText");
            }
            TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(text, accessibilityText);
            String link = importantDetails.getLink();
            if (link == null) {
                link = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "link");
            }
            orionImportantDetailsLink = new OrionImportantDetailsLink(textWithAccessibility4, link);
        }
        return new OrionFlexModsSelectionConfirmedScreenContent.OrionFlexModsSelectionConfirmedNewEntitlementSection(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, orionImportantDetailsLink);
    }

    @NotNull
    public OrionFlexModsSelectionConfirmedScreenContent map(@NotNull OrionModifyFlexRawContent.OrionFlexModsSelectionConfirmedRawContent input) {
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset;
        String accessibility;
        String assetId;
        Intrinsics.checkNotNullParameter(input, "input");
        MAAssetType mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://test", (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        String bookAnotherMessage = input.getBookAnotherMessage();
        if (bookAnotherMessage == null) {
            bookAnotherMessage = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "bookAnotherMessage");
        }
        String bookAnotherMessageAccessibility = input.getBookAnotherMessageAccessibility();
        if (bookAnotherMessageAccessibility == null) {
            bookAnotherMessageAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "bookAnotherMessageAccessibility");
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(bookAnotherMessage, bookAnotherMessageAccessibility);
        String confirmationMessage = input.getConfirmationMessage();
        if (confirmationMessage == null) {
            confirmationMessage = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "confirmationMessage");
        }
        String confirmationMessageAccessibility = input.getConfirmationMessageAccessibility();
        if (confirmationMessageAccessibility == null) {
            confirmationMessageAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "confirmationMessageAccessibility");
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(confirmationMessage, confirmationMessageAccessibility);
        String continueButtonCta = input.getContinueButtonCta();
        if (continueButtonCta == null) {
            continueButtonCta = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "continueButtonCta");
        }
        String continueButtonCtaAccessibility = input.getContinueButtonCtaAccessibility();
        if (continueButtonCtaAccessibility == null) {
            continueButtonCtaAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "continueButtonCtaAccessibility");
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(continueButtonCta, continueButtonCtaAccessibility);
        OrionLandingIntro.HeroImage heroImage = input.getHeroImage();
        String str = "";
        if (heroImage == null || (assetId = heroImage.getAssetId()) == null) {
            OrionLandingIntro.HeroImage heroImage2 = input.getHeroImage();
            if (heroImage2 != null && (accessibility = heroImage2.getAccessibility()) != null) {
                str = accessibility;
            }
            orionHeroAsset = new OrionIntroScreenContent.OrionHeroAsset(mAImageAsset, str);
        } else {
            MAAssetType mAAssetType = this.assetCache.get(assetId);
            if (mAAssetType != null) {
                mAImageAsset = mAAssetType;
            }
            String accessibility2 = input.getHeroImage().getAccessibility();
            orionHeroAsset = new OrionIntroScreenContent.OrionHeroAsset(mAImageAsset, accessibility2 != null ? accessibility2 : "");
        }
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset2 = orionHeroAsset;
        OrionFlexModsSelectionConfirmedScreenContent.OrionFlexModsSelectionConfirmedNewEntitlementSection orionFlexModsSelectionConfirmedNewEntitlementSectionMapEntitlementSection = mapEntitlementSection(input.getNewEntitlementSection());
        String partySectionTitle = input.getPartySectionTitle();
        if (partySectionTitle == null) {
            partySectionTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitle");
        }
        String partySectionTitleAccessibility = input.getPartySectionTitleAccessibility();
        if (partySectionTitleAccessibility == null) {
            partySectionTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(partySectionTitle, partySectionTitleAccessibility);
        String redeemWindow = input.getRedeemWindow();
        if (redeemWindow == null) {
            redeemWindow = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "redeemWindow");
        }
        String redeemWindowAccessibility = input.getRedeemWindowAccessibility();
        if (redeemWindowAccessibility == null) {
            redeemWindowAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "redeemWindowAccessibility");
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(redeemWindow, redeemWindowAccessibility);
        String screenTitle = input.getScreenTitle();
        if (screenTitle == null) {
            screenTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitle");
        }
        String screenTitleAccessibility = input.getScreenTitleAccessibility();
        if (screenTitleAccessibility == null) {
            screenTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitleAccessibility");
        }
        return new OrionFlexModsSelectionConfirmedScreenContent(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, "Guest must be: {height}", orionHeroAsset2, orionFlexModsSelectionConfirmedNewEntitlementSectionMapEntitlementSection, textWithAccessibility4, textWithAccessibility5, new TextWithAccessibility(screenTitle, screenTitleAccessibility));
    }
}
