package com.disney.wdpro.ma.orion.ui.pam.confirmation.content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BundleHeadingRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Confirm;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Container;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Cta;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.ProductTitle;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.ConfirmRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductTitleRaw;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J \u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedToContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedCmsInfo;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedScreenContent;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "pamFlowTypeRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;", "<init>", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamFlowTypeRepository;)V", "map", "input", "getConfirmed", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Confirm;", "getGuest", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Container;", "getImportantDetailsText", "getViewMyDayButton", "getConfirmImageAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/AssetsRawData;", "getSinglePassTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMultiPassTitles", "", "", "getPremierPassTitles", "getPaymentCardAssets", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentConfirmedToContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentConfirmedToContentMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedToContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n463#2:255\n413#2:256\n1252#3,4:257\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentConfirmedToContentMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/confirmation/content/OrionPamPaymentConfirmedToContentMapper\n*L\n196#1:255\n196#1:256\n196#1:257,4\n*E\n"})
public final class OrionPamPaymentConfirmedToContentMapper implements ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent> {
    public static final int $stable = 8;

    @NotNull
    private final PamFlowTypeRepository pamFlowTypeRepository;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public OrionPamPaymentConfirmedToContentMapper(@NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull PamFlowTypeRepository pamFlowTypeRepository) {
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(pamFlowTypeRepository, "pamFlowTypeRepository");
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.pamFlowTypeRepository = pamFlowTypeRepository;
    }

    private final AssetsRawData getConfirmImageAsset(OrionPamPaymentConfirmedCmsInfo input) {
        ConfirmRawData confirm;
        if (!this.parkAppConfiguration.isWDW()) {
            ConfirmRawData confirm2 = input.getPremierMediaDoc().getConfirm();
            if (confirm2 != null) {
                return confirm2.getImage();
            }
            return null;
        }
        if (this.pamFlowTypeRepository.getFlowType().isPremierFlow()) {
            ConfirmRawData confirm3 = input.getPremierMediaDoc().getConfirm();
            if (confirm3 != null) {
                return confirm3.getImage();
            }
            return null;
        }
        OrionCMSPreArrivalMediaDocument preArrivalMediaDoc = input.getPreArrivalMediaDoc();
        if (preArrivalMediaDoc == null || (confirm = preArrivalMediaDoc.getConfirm()) == null) {
            return null;
        }
        return confirm.getImage();
    }

    private final Confirm getConfirmed(OrionPamPaymentConfirmedCmsInfo input) {
        if (this.parkAppConfiguration.isWDW() && !this.pamFlowTypeRepository.getFlowType().isPremierFlow()) {
            OrionCMSPreArrivalCommonDocument preArrivalDoc = input.getPreArrivalDoc();
            if (preArrivalDoc != null) {
                return preArrivalDoc.getConfirm();
            }
            return null;
        }
        return input.getPremierDoc().getConfirm();
    }

    private final Container getGuest(OrionPamPaymentConfirmedCmsInfo input) {
        if (this.parkAppConfiguration.isWDW() && !this.pamFlowTypeRepository.getFlowType().isPremierFlow()) {
            OrionCMSPreArrivalCommonDocument preArrivalDoc = input.getPreArrivalDoc();
            if (preArrivalDoc != null) {
                return preArrivalDoc.getGuest();
            }
            return null;
        }
        return input.getPremierDoc().getGuest();
    }

    private final Container getImportantDetailsText(OrionPamPaymentConfirmedCmsInfo input) {
        if (this.parkAppConfiguration.isWDW() && !this.pamFlowTypeRepository.getFlowType().isPremierFlow()) {
            OrionCMSPreArrivalCommonDocument preArrivalDoc = input.getPreArrivalDoc();
            if (preArrivalDoc != null) {
                return preArrivalDoc.getImportantDetailsText();
            }
            return null;
        }
        return input.getPremierDoc().getImportantDetailsText();
    }

    private final Map<String, TextWithAccessibility> getMultiPassTitles(OrionPamPaymentConfirmedCmsInfo input) {
        Map mapEmptyMap;
        ProductRawData multiPass;
        ProductTitle productTitle;
        Map multiPass2;
        BannerTextWithAccessibility title;
        BannerTextWithAccessibility title2;
        OrionCMSPreArrivalCommonDocument preArrivalDoc = input.getPreArrivalDoc();
        if (preArrivalDoc == null || (productTitle = preArrivalDoc.getProductTitle()) == null || (multiPass2 = productTitle.getMultiPass()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(multiPass2.size()));
            for (Map.Entry entry : multiPass2.entrySet()) {
                Object key = entry.getKey();
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                BundleHeadingRawContent bundleHeadingRawContent = (BundleHeadingRawContent) entry.getValue();
                String text = (bundleHeadingRawContent == null || (title2 = bundleHeadingRawContent.getTitle()) == null) ? null : title2.getText();
                BundleHeadingRawContent bundleHeadingRawContent2 = (BundleHeadingRawContent) entry.getValue();
                mapEmptyMap.put(key, companion.toAccessibilityText(text, (bundleHeadingRawContent2 == null || (title = bundleHeadingRawContent2.getTitle()) == null) ? null : title.getAccessibility()));
            }
        }
        ProductTitleRaw productTitle2 = input.getPremierDoc().getProductTitle();
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title3 = (productTitle2 == null || (multiPass = productTitle2.getMultiPass()) == null) ? null : multiPass.getTitle();
        return MapsKt.plus(mapEmptyMap, MapsKt.mapOf(new Pair(OrionDeepLinkConstants.PAM_DEFAULT, TextWithAccessibility.Companion.toAccessibilityText(title3 != null ? title3.getText() : null, title3 != null ? title3.getAccessibility() : null))));
    }

    private final Map<String, AssetsRawData> getPaymentCardAssets(OrionPamPaymentConfirmedCmsInfo input) {
        if (this.parkAppConfiguration.isWDW() && !this.pamFlowTypeRepository.getFlowType().isPremierFlow()) {
            OrionCMSPreArrivalMediaDocument preArrivalMediaDoc = input.getPreArrivalMediaDoc();
            if (preArrivalMediaDoc != null) {
                return preArrivalMediaDoc.getPaymentCardAssets();
            }
            return null;
        }
        return input.getPremierMediaDoc().getPaymentCardAssets();
    }

    private final Map<String, TextWithAccessibility> getPremierPassTitles(OrionPamPaymentConfirmedCmsInfo input) {
        ProductRawData premier;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title;
        ProductRawData premier2;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title2;
        ProductRawData magicKingdom;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title3;
        ProductRawData magicKingdom2;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title4;
        ProductRawData hollywoodStudios;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title5;
        ProductRawData hollywoodStudios2;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title6;
        ProductRawData epcot;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title7;
        ProductRawData epcot2;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title8;
        ProductRawData animalKingdom;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title9;
        ProductRawData animalKingdom2;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        ProductTitleRaw productTitle = input.getPremierDoc().getProductTitle();
        String accessibility = null;
        String text = (productTitle == null || (animalKingdom2 = productTitle.getAnimalKingdom()) == null || (title10 = animalKingdom2.getTitle()) == null) ? null : title10.getText();
        ProductTitleRaw productTitle2 = input.getPremierDoc().getProductTitle();
        linkedHashMap.put("ANIMAL_KINGDOM", companion.toAccessibilityText(text, (productTitle2 == null || (animalKingdom = productTitle2.getAnimalKingdom()) == null || (title9 = animalKingdom.getTitle()) == null) ? null : title9.getAccessibility()));
        ProductTitleRaw productTitle3 = input.getPremierDoc().getProductTitle();
        String text2 = (productTitle3 == null || (epcot2 = productTitle3.getEpcot()) == null || (title8 = epcot2.getTitle()) == null) ? null : title8.getText();
        ProductTitleRaw productTitle4 = input.getPremierDoc().getProductTitle();
        linkedHashMap.put("EPCOT", companion.toAccessibilityText(text2, (productTitle4 == null || (epcot = productTitle4.getEpcot()) == null || (title7 = epcot.getTitle()) == null) ? null : title7.getAccessibility()));
        ProductTitleRaw productTitle5 = input.getPremierDoc().getProductTitle();
        String text3 = (productTitle5 == null || (hollywoodStudios2 = productTitle5.getHollywoodStudios()) == null || (title6 = hollywoodStudios2.getTitle()) == null) ? null : title6.getText();
        ProductTitleRaw productTitle6 = input.getPremierDoc().getProductTitle();
        linkedHashMap.put("HOLLYWOOD_STUDIOS", companion.toAccessibilityText(text3, (productTitle6 == null || (hollywoodStudios = productTitle6.getHollywoodStudios()) == null || (title5 = hollywoodStudios.getTitle()) == null) ? null : title5.getAccessibility()));
        ProductTitleRaw productTitle7 = input.getPremierDoc().getProductTitle();
        String text4 = (productTitle7 == null || (magicKingdom2 = productTitle7.getMagicKingdom()) == null || (title4 = magicKingdom2.getTitle()) == null) ? null : title4.getText();
        ProductTitleRaw productTitle8 = input.getPremierDoc().getProductTitle();
        linkedHashMap.put("MAGIC_KINGDOM", companion.toAccessibilityText(text4, (productTitle8 == null || (magicKingdom = productTitle8.getMagicKingdom()) == null || (title3 = magicKingdom.getTitle()) == null) ? null : title3.getAccessibility()));
        ProductTitleRaw productTitle9 = input.getPremierDoc().getProductTitle();
        String text5 = (productTitle9 == null || (premier2 = productTitle9.getPremier()) == null || (title2 = premier2.getTitle()) == null) ? null : title2.getText();
        ProductTitleRaw productTitle10 = input.getPremierDoc().getProductTitle();
        if (productTitle10 != null && (premier = productTitle10.getPremier()) != null && (title = premier.getTitle()) != null) {
            accessibility = title.getAccessibility();
        }
        linkedHashMap.put(OrionDeepLinkConstants.PAM_DEFAULT, companion.toAccessibilityText(text5, accessibility));
        return linkedHashMap;
    }

    private final TextWithAccessibility getSinglePassTitle(OrionPamPaymentConfirmedCmsInfo input) {
        ProductRawData singlePass;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title;
        ProductRawData singlePass2;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility title2;
        ProductTitle productTitle;
        BundleHeadingRawContent singlePass3;
        BannerTextWithAccessibility title3;
        ProductTitle productTitle2;
        BundleHeadingRawContent singlePass4;
        BannerTextWithAccessibility title4;
        OrionCMSPreArrivalCommonDocument preArrivalDoc = input.getPreArrivalDoc();
        String accessibility = null;
        String text = (preArrivalDoc == null || (productTitle2 = preArrivalDoc.getProductTitle()) == null || (singlePass4 = productTitle2.getSinglePass()) == null || (title4 = singlePass4.getTitle()) == null) ? null : title4.getText();
        OrionCMSPreArrivalCommonDocument preArrivalDoc2 = input.getPreArrivalDoc();
        String accessibility2 = (preArrivalDoc2 == null || (productTitle = preArrivalDoc2.getProductTitle()) == null || (singlePass3 = productTitle.getSinglePass()) == null || (title3 = singlePass3.getTitle()) == null) ? null : title3.getAccessibility();
        ProductTitleRaw productTitle3 = input.getPremierDoc().getProductTitle();
        String text2 = (productTitle3 == null || (singlePass2 = productTitle3.getSinglePass()) == null || (title2 = singlePass2.getTitle()) == null) ? null : title2.getText();
        ProductTitleRaw productTitle4 = input.getPremierDoc().getProductTitle();
        if (productTitle4 != null && (singlePass = productTitle4.getSinglePass()) != null && (title = singlePass.getTitle()) != null) {
            accessibility = title.getAccessibility();
        }
        return this.parkAppConfiguration.isWDW() ? TextWithAccessibility.Companion.toAccessibilityText(text, accessibility2) : TextWithAccessibility.Companion.toAccessibilityText(text2, accessibility);
    }

    private final Container getViewMyDayButton(OrionPamPaymentConfirmedCmsInfo input) {
        if (this.parkAppConfiguration.isWDW() && !this.pamFlowTypeRepository.getFlowType().isPremierFlow()) {
            OrionCMSPreArrivalCommonDocument preArrivalDoc = input.getPreArrivalDoc();
            if (preArrivalDoc != null) {
                return preArrivalDoc.getViewMyDayButton();
            }
            return null;
        }
        return input.getPremierDoc().getViewMyDayButton();
    }

    @NotNull
    public OrionPamPaymentConfirmedScreenContent map(@NotNull OrionPamPaymentConfirmedCmsInfo input) {
        String src;
        String lowerCase;
        Container anotherDayButton;
        Cta cta;
        Container anotherDayButton2;
        BannerTextWithAccessibility title;
        Container anotherDayButton3;
        BannerTextWithAccessibility title2;
        Cta cta2;
        BannerTextWithAccessibility title3;
        BannerTextWithAccessibility title4;
        Container contactUs;
        BannerTextWithAccessibility subtitle;
        Container contactUs2;
        BannerTextWithAccessibility title5;
        String accessibility;
        Container contactUs3;
        BannerTextWithAccessibility title6;
        Container rrn;
        BannerTextWithAccessibility title7;
        Container rrn2;
        BannerTextWithAccessibility title8;
        Container auth;
        BannerTextWithAccessibility title9;
        Container auth2;
        BannerTextWithAccessibility title10;
        Container paidWith;
        BannerTextWithAccessibility title11;
        Container paidWith2;
        BannerTextWithAccessibility title12;
        Container totalPrice;
        BannerTextWithAccessibility title13;
        Container totalPrice2;
        BannerTextWithAccessibility title14;
        Container tax;
        BannerTextWithAccessibility title15;
        Container tax2;
        BannerTextWithAccessibility title16;
        BannerTextWithAccessibility title17;
        BannerTextWithAccessibility title18;
        Container subtotal;
        BannerTextWithAccessibility title19;
        Container subtotal2;
        BannerTextWithAccessibility title20;
        Container phoneTitle;
        BannerTextWithAccessibility title21;
        Container phoneTitle2;
        BannerTextWithAccessibility title22;
        Container emailTitle;
        BannerTextWithAccessibility title23;
        Container emailTitle2;
        BannerTextWithAccessibility title24;
        Container validOn;
        BannerTextWithAccessibility title25;
        Container validOn2;
        BannerTextWithAccessibility title26;
        Container orderDate;
        BannerTextWithAccessibility title27;
        Container orderDate2;
        BannerTextWithAccessibility title28;
        Container confirmationNumber;
        BannerTextWithAccessibility title29;
        Container confirmationNumber2;
        BannerTextWithAccessibility title30;
        Container emailConfirmation;
        BannerTextWithAccessibility title31;
        Container emailConfirmation2;
        BannerTextWithAccessibility title32;
        String accessibility2;
        Container heading;
        BannerTextWithAccessibility name;
        Container heading2;
        BannerTextWithAccessibility name2;
        BannerTextWithAccessibility title33;
        Intrinsics.checkNotNullParameter(input, "input");
        Container importantDetailsText = getImportantDetailsText(input);
        String str = "";
        OrionImportantDetailsLink orionImportantDetailsLink = (importantDetailsText == null || (title33 = importantDetailsText.getTitle()) == null) ? new OrionImportantDetailsLink(TextWithAccessibility.Companion.empty(), "") : new OrionImportantDetailsLink(TextWithAccessibility.Companion.toAccessibilityText(title33.getText(), title33.getAccessibility()), "");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        Confirm confirmed = getConfirmed(input);
        String text = (confirmed == null || (heading2 = confirmed.getHeading()) == null || (name2 = heading2.getName()) == null) ? null : name2.getText();
        Confirm confirmed2 = getConfirmed(input);
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, (confirmed2 == null || (heading = confirmed2.getHeading()) == null || (name = heading.getName()) == null) ? null : name.getAccessibility());
        AssetsRawData confirmImageAsset = getConfirmImageAsset(input);
        if (confirmImageAsset == null || (src = confirmImageAsset.getSrc()) == null) {
            src = "";
        }
        MAAssetType.MALottieAsset.MANetworkLottieAsset mANetworkLottieAsset = new MAAssetType.MALottieAsset.MANetworkLottieAsset(src, MAAssetType.MAVideoLoopMode.LOOP);
        AssetsRawData confirmImageAsset2 = getConfirmImageAsset(input);
        if (confirmImageAsset2 != null && (accessibility2 = confirmImageAsset2.getAccessibility()) != null) {
            str = accessibility2;
        }
        OrionPamPaymentConfirmedScreenContent.PamHeroAsset pamHeroAsset = new OrionPamPaymentConfirmedScreenContent.PamHeroAsset(mANetworkLottieAsset, str);
        Confirm confirmed3 = getConfirmed(input);
        String text2 = (confirmed3 == null || (emailConfirmation2 = confirmed3.getEmailConfirmation()) == null || (title32 = emailConfirmation2.getTitle()) == null) ? null : title32.getText();
        Confirm confirmed4 = getConfirmed(input);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text2, (confirmed4 == null || (emailConfirmation = confirmed4.getEmailConfirmation()) == null || (title31 = emailConfirmation.getTitle()) == null) ? null : title31.getAccessibility());
        Confirm confirmed5 = getConfirmed(input);
        String text3 = (confirmed5 == null || (confirmationNumber2 = confirmed5.getConfirmationNumber()) == null || (title30 = confirmationNumber2.getTitle()) == null) ? null : title30.getText();
        Confirm confirmed6 = getConfirmed(input);
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text3, (confirmed6 == null || (confirmationNumber = confirmed6.getConfirmationNumber()) == null || (title29 = confirmationNumber.getTitle()) == null) ? null : title29.getAccessibility());
        Confirm confirmed7 = getConfirmed(input);
        String text4 = (confirmed7 == null || (orderDate2 = confirmed7.getOrderDate()) == null || (title28 = orderDate2.getTitle()) == null) ? null : title28.getText();
        Confirm confirmed8 = getConfirmed(input);
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text4, (confirmed8 == null || (orderDate = confirmed8.getOrderDate()) == null || (title27 = orderDate.getTitle()) == null) ? null : title27.getAccessibility());
        Confirm confirmed9 = getConfirmed(input);
        String text5 = (confirmed9 == null || (validOn2 = confirmed9.getValidOn()) == null || (title26 = validOn2.getTitle()) == null) ? null : title26.getText();
        Confirm confirmed10 = getConfirmed(input);
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text5, (confirmed10 == null || (validOn = confirmed10.getValidOn()) == null || (title25 = validOn.getTitle()) == null) ? null : title25.getAccessibility());
        Confirm confirmed11 = getConfirmed(input);
        String text6 = (confirmed11 == null || (emailTitle2 = confirmed11.getEmailTitle()) == null || (title24 = emailTitle2.getTitle()) == null) ? null : title24.getText();
        Confirm confirmed12 = getConfirmed(input);
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(text6, (confirmed12 == null || (emailTitle = confirmed12.getEmailTitle()) == null || (title23 = emailTitle.getTitle()) == null) ? null : title23.getAccessibility());
        Confirm confirmed13 = getConfirmed(input);
        String text7 = (confirmed13 == null || (phoneTitle2 = confirmed13.getPhoneTitle()) == null || (title22 = phoneTitle2.getTitle()) == null) ? null : title22.getText();
        Confirm confirmed14 = getConfirmed(input);
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(text7, (confirmed14 == null || (phoneTitle = confirmed14.getPhoneTitle()) == null || (title21 = phoneTitle.getTitle()) == null) ? null : title21.getAccessibility());
        Confirm confirmed15 = getConfirmed(input);
        String text8 = (confirmed15 == null || (subtotal2 = confirmed15.getSubtotal()) == null || (title20 = subtotal2.getTitle()) == null) ? null : title20.getText();
        Confirm confirmed16 = getConfirmed(input);
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(text8, (confirmed16 == null || (subtotal = confirmed16.getSubtotal()) == null || (title19 = subtotal.getTitle()) == null) ? null : title19.getAccessibility());
        Container guest = getGuest(input);
        String text9 = (guest == null || (title18 = guest.getTitle()) == null) ? null : title18.getText();
        Container guest2 = getGuest(input);
        TextWithAccessibility accessibilityText9 = companion.toAccessibilityText(text9, (guest2 == null || (title17 = guest2.getTitle()) == null) ? null : title17.getAccessibility());
        Confirm confirmed17 = getConfirmed(input);
        String text10 = (confirmed17 == null || (tax2 = confirmed17.getTax()) == null || (title16 = tax2.getTitle()) == null) ? null : title16.getText();
        Confirm confirmed18 = getConfirmed(input);
        TextWithAccessibility accessibilityText10 = companion.toAccessibilityText(text10, (confirmed18 == null || (tax = confirmed18.getTax()) == null || (title15 = tax.getTitle()) == null) ? null : title15.getAccessibility());
        Confirm confirmed19 = getConfirmed(input);
        String text11 = (confirmed19 == null || (totalPrice2 = confirmed19.getTotalPrice()) == null || (title14 = totalPrice2.getTitle()) == null) ? null : title14.getText();
        Confirm confirmed20 = getConfirmed(input);
        TextWithAccessibility accessibilityText11 = companion.toAccessibilityText(text11, (confirmed20 == null || (totalPrice = confirmed20.getTotalPrice()) == null || (title13 = totalPrice.getTitle()) == null) ? null : title13.getAccessibility());
        Confirm confirmed21 = getConfirmed(input);
        String text12 = (confirmed21 == null || (paidWith2 = confirmed21.getPaidWith()) == null || (title12 = paidWith2.getTitle()) == null) ? null : title12.getText();
        Confirm confirmed22 = getConfirmed(input);
        TextWithAccessibility accessibilityText12 = companion.toAccessibilityText(text12, (confirmed22 == null || (paidWith = confirmed22.getPaidWith()) == null || (title11 = paidWith.getTitle()) == null) ? null : title11.getAccessibility());
        Confirm confirmed23 = getConfirmed(input);
        String text13 = (confirmed23 == null || (auth2 = confirmed23.getAuth()) == null || (title10 = auth2.getTitle()) == null) ? null : title10.getText();
        Confirm confirmed24 = getConfirmed(input);
        TextWithAccessibility accessibilityText13 = companion.toAccessibilityText(text13, (confirmed24 == null || (auth = confirmed24.getAuth()) == null || (title9 = auth.getTitle()) == null) ? null : title9.getAccessibility());
        Confirm confirmed25 = getConfirmed(input);
        String text14 = (confirmed25 == null || (rrn2 = confirmed25.getRrn()) == null || (title8 = rrn2.getTitle()) == null) ? null : title8.getText();
        Confirm confirmed26 = getConfirmed(input);
        TextWithAccessibility accessibilityText14 = companion.toAccessibilityText(text14, (confirmed26 == null || (rrn = confirmed26.getRrn()) == null || (title7 = rrn.getTitle()) == null) ? null : title7.getAccessibility());
        Confirm confirmed27 = getConfirmed(input);
        String text15 = (confirmed27 == null || (contactUs3 = confirmed27.getContactUs()) == null || (title6 = contactUs3.getTitle()) == null) ? null : title6.getText();
        Confirm confirmed28 = getConfirmed(input);
        if (confirmed28 == null || (contactUs2 = confirmed28.getContactUs()) == null || (title5 = contactUs2.getTitle()) == null || (accessibility = title5.getAccessibility()) == null) {
            lowerCase = null;
        } else {
            lowerCase = accessibility.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        TextWithAccessibility accessibilityText15 = companion.toAccessibilityText(text15, lowerCase);
        Confirm confirmed29 = getConfirmed(input);
        String accessibility3 = null;
        TextWithAccessibility accessibilityText16 = companion.toAccessibilityText((confirmed29 == null || (contactUs = confirmed29.getContactUs()) == null || (subtitle = contactUs.getSubtitle()) == null) ? null : subtitle.getText(), (String) null);
        Container viewMyDayButton = getViewMyDayButton(input);
        String text16 = (viewMyDayButton == null || (title4 = viewMyDayButton.getTitle()) == null) ? null : title4.getText();
        Container viewMyDayButton2 = getViewMyDayButton(input);
        if (viewMyDayButton2 != null && (title3 = viewMyDayButton2.getTitle()) != null) {
            accessibility3 = title3.getAccessibility();
        }
        TextWithAccessibility accessibilityText17 = companion.toAccessibilityText(text16, accessibility3);
        Container viewMyDayButton3 = getViewMyDayButton(input);
        String deepLink = (viewMyDayButton3 == null || (cta2 = viewMyDayButton3.getCta()) == null) ? null : cta2.getDeepLink();
        Confirm confirmed30 = getConfirmed(input);
        String text17 = (confirmed30 == null || (anotherDayButton3 = confirmed30.getAnotherDayButton()) == null || (title2 = anotherDayButton3.getTitle()) == null) ? null : title2.getText();
        Confirm confirmed31 = getConfirmed(input);
        TextWithAccessibility accessibilityText18 = companion.toAccessibilityText(text17, (confirmed31 == null || (anotherDayButton2 = confirmed31.getAnotherDayButton()) == null || (title = anotherDayButton2.getTitle()) == null) ? null : title.getAccessibility());
        Confirm confirmed32 = getConfirmed(input);
        return new OrionPamPaymentConfirmedScreenContent(accessibilityText, pamHeroAsset, accessibilityText2, accessibilityText3, accessibilityText4, accessibilityText5, orionImportantDetailsLink, accessibilityText6, accessibilityText7, accessibilityText8, accessibilityText9, accessibilityText10, accessibilityText11, accessibilityText12, accessibilityText13, accessibilityText14, accessibilityText15, accessibilityText16, null, accessibilityText17, deepLink, accessibilityText18, (confirmed32 == null || (anotherDayButton = confirmed32.getAnotherDayButton()) == null || (cta = anotherDayButton.getCta()) == null) ? null : cta.getDeepLink(), getSinglePassTitle(input), getMultiPassTitles(input), getPremierPassTitles(input), getPaymentCardAssets(input), null, null, null, 939786240, null);
    }
}
