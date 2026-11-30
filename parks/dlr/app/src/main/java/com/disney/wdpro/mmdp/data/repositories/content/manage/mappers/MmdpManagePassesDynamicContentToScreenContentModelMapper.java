package com.disney.wdpro.mmdp.data.repositories.content.manage.mappers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentCommon;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentManagePassesScreen;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpDocumentMediaAsset;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.content.MmdpLearnMoreCard;
import com.disney.wdpro.mmdp.data.model.content.MmdpManagePassesScreenContent;
import com.disney.wdpro.mmdp.data.model.content.MmdpNfcDisabledDialogContent;
import com.disney.wdpro.mmdp.data.model.content.MmdpViewGooglePassesCtaContent;
import com.disney.wdpro.mmdp.data.repositories.content.deeplink.MmdpDeeplinkRepository;
import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesDynamicContent;
import com.disney.wdpro.mmdp.data.utils.AssetUrlHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/manage/mappers/MmdpManagePassesDynamicContentToScreenContentModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesDynamicContent;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpDeeplinkRepository;", "deeplinkRepository", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;", "assetUrlHelper", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpDeeplinkRepository;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;)V", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawLearMoreCard;", "learnMoreBanner", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard;", "getLearnMoreCard", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawLearMoreCard;)Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpViewGooglePassesCta;", "viewGooglePassesCTA", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;", "getViewGooglePassesCta", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpViewGooglePassesCta;)Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;", "input", "map", "(Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesDynamicContent;)Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "Lcom/disney/wdpro/mmdp/data/repositories/content/deeplink/MmdpDeeplinkRepository;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpManagePassesDynamicContentToScreenContentModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpManagePassesDynamicContentToScreenContentModelMapper.kt\ncom/disney/wdpro/mmdp/data/repositories/content/manage/mappers/MmdpManagePassesDynamicContentToScreenContentModelMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class MmdpManagePassesDynamicContentToScreenContentModelMapper implements ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent> {
    public static final float CALLOUT_ICON_SIZE = 24.0f;

    @NotNull
    private final AssetUrlHelper assetUrlHelper;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MmdpDeeplinkRepository deeplinkRepository;

    @Inject
    public MmdpManagePassesDynamicContentToScreenContentModelMapper(@NotNull MmdpDeeplinkRepository mmdpDeeplinkRepository, @NotNull o oVar, @NotNull AssetUrlHelper assetUrlHelper) {
        Intrinsics.checkNotNullParameter(mmdpDeeplinkRepository, "deeplinkRepository");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(assetUrlHelper, "assetUrlHelper");
        this.deeplinkRepository = mmdpDeeplinkRepository;
        this.crashHelper = oVar;
        this.assetUrlHelper = assetUrlHelper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    private final MmdpLearnMoreCard getLearnMoreCard(MmdpDocumentManagePassesScreen.MmdpCopy.MmdpRawLearMoreCard learnMoreBanner) throws NoWhenBranchMatchedException {
        MmdpLearnMoreCard.LearnMoreCardDestination.InternalLearnMore internalLearnMore;
        MmdpLearnMoreCard.LearnMoreCardDestination deeplink;
        String str;
        String str2;
        String str3;
        MAAssetType.MAImageAsset mAImageAsset;
        String str4;
        String ctaText;
        MmdpDocumentMediaAsset media;
        String accessibility;
        String message;
        String title;
        String deeplinkId;
        Result<String> deeplink2 = (learnMoreBanner == null || (deeplinkId = learnMoreBanner.getDeeplinkId()) == null) ? null : this.deeplinkRepository.getDeeplink(deeplinkId);
        if (!(deeplink2 instanceof Result.Failure)) {
            if (deeplink2 instanceof Result.Success) {
                deeplink = new MmdpLearnMoreCard.LearnMoreCardDestination.Deeplink((String) ((Result.Success) deeplink2).getData());
            } else {
                if (deeplink2 != null) {
                    throw new NoWhenBranchMatchedException();
                }
                internalLearnMore = MmdpLearnMoreCard.LearnMoreCardDestination.InternalLearnMore.INSTANCE;
            }
            if (learnMoreBanner != null || (title = learnMoreBanner.getTitle()) == null) {
                str = "";
            } else {
                str = title;
            }
            if (learnMoreBanner != null || (message = learnMoreBanner.getMessage()) == null) {
                str2 = "";
            } else {
                str2 = message;
            }
            if (learnMoreBanner != null || (accessibility = learnMoreBanner.getAccessibility()) == null) {
                str3 = "";
            } else {
                str3 = accessibility;
            }
            if (learnMoreBanner != null || (media = learnMoreBanner.getMedia()) == null) {
                mAImageAsset = null;
            } else {
                String type = media.getType();
                if (type == null) {
                    type = "png";
                }
                String urlTemplate = media.getUrlTemplate();
                String strModifyUrlBasedOnDPIAndType = urlTemplate != null ? this.assetUrlHelper.modifyUrlBasedOnDPIAndType(StringsKt.trim(urlTemplate).toString(), type) : null;
                if (strModifyUrlBasedOnDPIAndType != null) {
                    mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(strModifyUrlBasedOnDPIAndType, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                } else {
                    mAImageAsset = null;
                }
            }
            if (learnMoreBanner != null || (ctaText = learnMoreBanner.getCtaText()) == null) {
                str4 = "";
            } else {
                str4 = ctaText;
            }
            return new MmdpLearnMoreCard(str, str2, str3, mAImageAsset, deeplink, str4);
        }
        this.crashHelper.recordHandledException(((Result.Failure) deeplink2).getException());
        internalLearnMore = MmdpLearnMoreCard.LearnMoreCardDestination.InternalLearnMore.INSTANCE;
        deeplink = internalLearnMore;
        if (learnMoreBanner != null) {
            str = "";
        } else {
            str = "";
        }
        if (learnMoreBanner != null) {
            str2 = "";
        } else {
            str2 = "";
        }
        if (learnMoreBanner != null) {
            str3 = "";
        } else {
            str3 = "";
        }
        if (learnMoreBanner != null) {
            mAImageAsset = null;
        } else {
            mAImageAsset = null;
        }
        if (learnMoreBanner != null) {
            str4 = "";
        } else {
            str4 = "";
        }
        return new MmdpLearnMoreCard(str, str2, str3, mAImageAsset, deeplink, str4);
    }

    private final MmdpViewGooglePassesCtaContent getViewGooglePassesCta(MmdpDocumentManagePassesScreen.MmdpCopy.MmdpViewGooglePassesCta viewGooglePassesCTA) {
        if (viewGooglePassesCTA == null) {
            return null;
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String text = viewGooglePassesCTA.getText();
        if (text == null) {
            return null;
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, viewGooglePassesCTA.getAccessibility());
        String linkUri = viewGooglePassesCTA.getLinkUri();
        if (linkUri == null) {
            return null;
        }
        return new MmdpViewGooglePassesCtaContent(accessibilityText, linkUri);
    }

    @NotNull
    public MmdpManagePassesScreenContent map(@NotNull MmdpManagePassesDynamicContent input) {
        String title;
        String message;
        String settingsCta;
        String closeCta;
        String addPassesToolbarButtonAccessibility;
        MmdpDocumentManagePassesScreen.MmdpCopy.MmdpRawNfcDisabledDialog nfcDisabledDialog;
        MmdpDocumentManagePassesScreen.MmdpCopy.MmdpRawNfcDisabledDialog nfcDisabledDialog2;
        MmdpDocumentManagePassesScreen.MmdpCopy.MmdpRawNfcDisabledDialog nfcDisabledDialog3;
        MmdpDocumentManagePassesScreen.MmdpCopy.MmdpRawNfcDisabledDialog nfcDisabledDialog4;
        Intrinsics.checkNotNullParameter(input, "input");
        MmdpDocumentCommon commonDocument = input.getCommonDocument();
        MmdpDocumentManagePassesScreen managePassesDocument = input.getManagePassesDocument();
        MmdpAccessibilityText.Companion companion = MmdpAccessibilityText.INSTANCE;
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy = managePassesDocument.getMmdpCopy();
        String title2 = mmdpCopy != null ? mmdpCopy.getTitle() : null;
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy2 = managePassesDocument.getMmdpCopy();
        MmdpAccessibilityText accessibilityText = companion.toAccessibilityText(title2, mmdpCopy2 != null ? mmdpCopy2.getTitleAccessibility() : null);
        MmdpDocumentCommon.MmdpCopy mmdpCopy3 = commonDocument.getMmdpCopy();
        String changeDesignButton = mmdpCopy3 != null ? mmdpCopy3.getChangeDesignButton() : null;
        MmdpDocumentCommon.MmdpCopy mmdpCopy4 = commonDocument.getMmdpCopy();
        MmdpAccessibilityText accessibilityText2 = companion.toAccessibilityText(changeDesignButton, mmdpCopy4 != null ? mmdpCopy4.getChangeDesignButtonTitleAccessibility() : null);
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy5 = managePassesDocument.getMmdpCopy();
        String noPassesTitle = mmdpCopy5 != null ? mmdpCopy5.getNoPassesTitle() : null;
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy6 = managePassesDocument.getMmdpCopy();
        MmdpAccessibilityText accessibilityText3 = companion.toAccessibilityText(noPassesTitle, mmdpCopy6 != null ? mmdpCopy6.getNoPassesTitleAccessibility() : null);
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy7 = managePassesDocument.getMmdpCopy();
        String noPassesMessage = mmdpCopy7 != null ? mmdpCopy7.getNoPassesMessage() : null;
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy8 = managePassesDocument.getMmdpCopy();
        MmdpAccessibilityText accessibilityText4 = companion.toAccessibilityText(noPassesMessage, mmdpCopy8 != null ? mmdpCopy8.getNoPassesMessageAccessibility() : null);
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy9 = managePassesDocument.getMmdpCopy();
        if (mmdpCopy9 == null || (nfcDisabledDialog4 = mmdpCopy9.getNfcDisabledDialog()) == null || (title = nfcDisabledDialog4.getTitle()) == null) {
            title = "";
        }
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy10 = managePassesDocument.getMmdpCopy();
        if (mmdpCopy10 == null || (nfcDisabledDialog3 = mmdpCopy10.getNfcDisabledDialog()) == null || (message = nfcDisabledDialog3.getMessage()) == null) {
            message = "";
        }
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy11 = managePassesDocument.getMmdpCopy();
        if (mmdpCopy11 == null || (nfcDisabledDialog2 = mmdpCopy11.getNfcDisabledDialog()) == null || (settingsCta = nfcDisabledDialog2.getSettingsCta()) == null) {
            settingsCta = "";
        }
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy12 = managePassesDocument.getMmdpCopy();
        if (mmdpCopy12 == null || (nfcDisabledDialog = mmdpCopy12.getNfcDisabledDialog()) == null || (closeCta = nfcDisabledDialog.getCloseCta()) == null) {
            closeCta = "";
        }
        MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent = new MmdpNfcDisabledDialogContent(title, message, settingsCta, closeCta);
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy13 = managePassesDocument.getMmdpCopy();
        String str = (mmdpCopy13 == null || (addPassesToolbarButtonAccessibility = mmdpCopy13.getAddPassesToolbarButtonAccessibility()) == null) ? "" : addPassesToolbarButtonAccessibility;
        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy14 = managePassesDocument.getMmdpCopy();
        String passesHeaderTitle = mmdpCopy14 != null ? mmdpCopy14.getPassesHeaderTitle() : null;
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy15 = managePassesDocument.getMmdpCopy();
        TextWithAccessibility accessibilityText5 = companion2.toAccessibilityText(passesHeaderTitle, mmdpCopy15 != null ? mmdpCopy15.getPassesHeaderTitle() : null);
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy16 = managePassesDocument.getMmdpCopy();
        MmdpViewGooglePassesCtaContent viewGooglePassesCta = getViewGooglePassesCta(mmdpCopy16 != null ? mmdpCopy16.getViewGooglePassesCTA() : null);
        MmdpDocumentManagePassesScreen.MmdpCopy mmdpCopy17 = managePassesDocument.getMmdpCopy();
        return new MmdpManagePassesScreenContent(accessibilityText, str, accessibilityText2, accessibilityText5, accessibilityText3, accessibilityText4, viewGooglePassesCta, mmdpNfcDisabledDialogContent, getLearnMoreCard(mmdpCopy17 != null ? mmdpCopy17.getLearnMoreBanner() : null));
    }
}
