package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.BannerIconWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.BundleBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.CtaBundleRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.MultiPassRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.PremierRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BundleHeadingRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.ProductTitle;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductTitleRaw;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J2\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0002¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentRepositoryImpl$PamPurchasedEntitlementDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "<init>", "()V", "map", "input", "createCommonCtaBundleContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CommonCtaBundleContent;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;", "createMultiPassCtaBundleContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaMultiPassBundleContent;", "createPremiumCtaBundleContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$CtaPremiumBundleContent;", "createCtaBundleData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$TipBoardBundleBannerData;", "iconHexCharacter", "", MessageBundle.TITLE_ENTRY, "titleAccessibility", "deepLink", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedEntitlementModalScreenContentModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementModalScreenContentModelMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentModelMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,265:1\n136#2,9:266\n216#2:275\n217#2:277\n145#2:278\n1#3:276\n434#4:279\n507#4,5:280\n*S KotlinDebug\n*F\n+ 1 PamPurchasedEntitlementModalScreenContentModelMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContentModelMapper\n*L\n106#1:266,9\n106#1:275\n106#1:277\n106#1:278\n106#1:276\n250#1:279\n250#1:280,5\n*E\n"})
public final class PamPurchasedEntitlementModalScreenContentModelMapper implements ModelMapper<PamPurchasedEntitlementModalScreenContentRepositoryImpl.PamPurchasedEntitlementDocument, PamPurchasedEntitlementModalScreenContent> {
    @Inject
    public PamPurchasedEntitlementModalScreenContentModelMapper() {
    }

    private final OrionTipBoardScreenContent.CommonCtaBundleContent createCommonCtaBundleContent(CtaBundleRaw cta) throws IOException {
        BundleBannerRawContent redeem;
        BundleBannerRawContent.BannerCtaDeepLink cta2;
        BundleBannerRawContent redeem2;
        BundleBannerRawContent.BannerTextWithAccessibility title;
        BundleBannerRawContent redeem3;
        BundleBannerRawContent.BannerTextWithAccessibility title2;
        BundleBannerRawContent redeem4;
        BannerIconWithAccessibility icon;
        BundleBannerRawContent photoPassPhotos;
        BundleBannerRawContent.BannerCtaDeepLink cta3;
        BundleBannerRawContent photoPassPhotos2;
        BundleBannerRawContent.BannerTextWithAccessibility title3;
        BundleBannerRawContent photoPassPhotos3;
        BundleBannerRawContent.BannerTextWithAccessibility title4;
        BundleBannerRawContent photoPassPhotos4;
        BannerIconWithAccessibility icon2;
        BundleBannerRawContent photoPassLenses;
        BundleBannerRawContent.BannerCtaDeepLink cta4;
        BundleBannerRawContent photoPassLenses2;
        BundleBannerRawContent.BannerTextWithAccessibility title5;
        BundleBannerRawContent photoPassLenses3;
        BundleBannerRawContent.BannerTextWithAccessibility title6;
        BundleBannerRawContent photoPassLenses4;
        BannerIconWithAccessibility icon3;
        BundleBannerRawContent audioTales;
        BundleBannerRawContent.BannerCtaDeepLink cta5;
        BundleBannerRawContent audioTales2;
        BundleBannerRawContent.BannerTextWithAccessibility title7;
        BundleBannerRawContent audioTales3;
        BundleBannerRawContent.BannerTextWithAccessibility title8;
        BundleBannerRawContent audioTales4;
        BannerIconWithAccessibility icon4;
        String deepLink = null;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateCtaBundleData = createCtaBundleData((cta == null || (audioTales4 = cta.getAudioTales()) == null || (icon4 = audioTales4.getIcon()) == null) ? null : icon4.getHexCharacter(), (cta == null || (audioTales3 = cta.getAudioTales()) == null || (title8 = audioTales3.getTitle()) == null) ? null : title8.getText(), (cta == null || (audioTales2 = cta.getAudioTales()) == null || (title7 = audioTales2.getTitle()) == null) ? null : title7.getAccessibility(), (cta == null || (audioTales = cta.getAudioTales()) == null || (cta5 = audioTales.getCta()) == null) ? null : cta5.getDeepLink());
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateCtaBundleData2 = createCtaBundleData((cta == null || (photoPassLenses4 = cta.getPhotoPassLenses()) == null || (icon3 = photoPassLenses4.getIcon()) == null) ? null : icon3.getHexCharacter(), (cta == null || (photoPassLenses3 = cta.getPhotoPassLenses()) == null || (title6 = photoPassLenses3.getTitle()) == null) ? null : title6.getText(), (cta == null || (photoPassLenses2 = cta.getPhotoPassLenses()) == null || (title5 = photoPassLenses2.getTitle()) == null) ? null : title5.getAccessibility(), (cta == null || (photoPassLenses = cta.getPhotoPassLenses()) == null || (cta4 = photoPassLenses.getCta()) == null) ? null : cta4.getDeepLink());
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateCtaBundleData3 = createCtaBundleData((cta == null || (photoPassPhotos4 = cta.getPhotoPassPhotos()) == null || (icon2 = photoPassPhotos4.getIcon()) == null) ? null : icon2.getHexCharacter(), (cta == null || (photoPassPhotos3 = cta.getPhotoPassPhotos()) == null || (title4 = photoPassPhotos3.getTitle()) == null) ? null : title4.getText(), (cta == null || (photoPassPhotos2 = cta.getPhotoPassPhotos()) == null || (title3 = photoPassPhotos2.getTitle()) == null) ? null : title3.getAccessibility(), (cta == null || (photoPassPhotos = cta.getPhotoPassPhotos()) == null || (cta3 = photoPassPhotos.getCta()) == null) ? null : cta3.getDeepLink());
        String hexCharacter = (cta == null || (redeem4 = cta.getRedeem()) == null || (icon = redeem4.getIcon()) == null) ? null : icon.getHexCharacter();
        String text = (cta == null || (redeem3 = cta.getRedeem()) == null || (title2 = redeem3.getTitle()) == null) ? null : title2.getText();
        String accessibility = (cta == null || (redeem2 = cta.getRedeem()) == null || (title = redeem2.getTitle()) == null) ? null : title.getAccessibility();
        if (cta != null && (redeem = cta.getRedeem()) != null && (cta2 = redeem.getCta()) != null) {
            deepLink = cta2.getDeepLink();
        }
        return new OrionTipBoardScreenContent.CommonCtaBundleContent(tipBoardBundleBannerDataCreateCtaBundleData, tipBoardBundleBannerDataCreateCtaBundleData2, tipBoardBundleBannerDataCreateCtaBundleData3, createCtaBundleData(hexCharacter, text, accessibility, deepLink));
    }

    private final OrionTipBoardScreenContent.TipBoardBundleBannerData createCtaBundleData(String iconHexCharacter, String title, String titleAccessibility, String deepLink) throws IOException {
        Integer intOrNull = iconHexCharacter != null ? StringsKt.toIntOrNull(iconHexCharacter, 16) : null;
        Object objValueOf = intOrNull != null ? Character.valueOf((char) intOrNull.intValue()) : "";
        if (title != null) {
            StringBuilder sb = new StringBuilder();
            int length = title.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = title.charAt(i);
                if (String.valueOf(cCharAt).length() > 0) {
                    sb.append(cCharAt);
                }
            }
            if (sb.toString() != null) {
                return new OrionTipBoardScreenContent.TipBoardBundleBannerData(null, new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(objValueOf.toString(), 0.0f, new MAColorType.MAHexColor("#0079BC"), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), TextWithAccessibility.Companion.toAccessibilityText(title, titleAccessibility), deepLink);
            }
        }
        return null;
    }

    private final OrionTipBoardScreenContent.CtaMultiPassBundleContent createMultiPassCtaBundleContent(CtaBundleRaw cta) throws IOException {
        BundleBannerRawContent modify;
        BundleBannerRawContent.BannerCtaDeepLink cta2;
        BundleBannerRawContent modify2;
        BundleBannerRawContent.BannerTextWithAccessibility title;
        BundleBannerRawContent modify3;
        BundleBannerRawContent.BannerTextWithAccessibility title2;
        BundleBannerRawContent modify4;
        BannerIconWithAccessibility icon;
        BundleBannerRawContent purchaseAnother;
        BundleBannerRawContent.BannerCtaDeepLink cta3;
        BundleBannerRawContent purchaseAnother2;
        BundleBannerRawContent.BannerTextWithAccessibility title3;
        BundleBannerRawContent purchaseAnother3;
        BundleBannerRawContent.BannerTextWithAccessibility title4;
        BundleBannerRawContent purchaseAnother4;
        BannerIconWithAccessibility icon2;
        String deepLink = null;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateCtaBundleData = createCtaBundleData((cta == null || (purchaseAnother4 = cta.getPurchaseAnother()) == null || (icon2 = purchaseAnother4.getIcon()) == null) ? null : icon2.getHexCharacter(), (cta == null || (purchaseAnother3 = cta.getPurchaseAnother()) == null || (title4 = purchaseAnother3.getTitle()) == null) ? null : title4.getText(), (cta == null || (purchaseAnother2 = cta.getPurchaseAnother()) == null || (title3 = purchaseAnother2.getTitle()) == null) ? null : title3.getAccessibility(), (cta == null || (purchaseAnother = cta.getPurchaseAnother()) == null || (cta3 = purchaseAnother.getCta()) == null) ? null : cta3.getDeepLink());
        String hexCharacter = (cta == null || (modify4 = cta.getModify()) == null || (icon = modify4.getIcon()) == null) ? null : icon.getHexCharacter();
        String text = (cta == null || (modify3 = cta.getModify()) == null || (title2 = modify3.getTitle()) == null) ? null : title2.getText();
        String accessibility = (cta == null || (modify2 = cta.getModify()) == null || (title = modify2.getTitle()) == null) ? null : title.getAccessibility();
        if (cta != null && (modify = cta.getModify()) != null && (cta2 = modify.getCta()) != null) {
            deepLink = cta2.getDeepLink();
        }
        return new OrionTipBoardScreenContent.CtaMultiPassBundleContent(tipBoardBundleBannerDataCreateCtaBundleData, createCtaBundleData(hexCharacter, text, accessibility, deepLink));
    }

    private final OrionTipBoardScreenContent.CtaPremiumBundleContent createPremiumCtaBundleContent(CtaBundleRaw cta) throws IOException {
        BundleBannerRawContent modify;
        BundleBannerRawContent.BannerCtaDeepLink cta2;
        BundleBannerRawContent modify2;
        BundleBannerRawContent.BannerTextWithAccessibility title;
        BundleBannerRawContent modify3;
        BundleBannerRawContent.BannerTextWithAccessibility title2;
        BundleBannerRawContent modify4;
        BannerIconWithAccessibility icon;
        BundleBannerRawContent showExperience;
        BundleBannerRawContent.BannerCtaDeepLink cta3;
        BundleBannerRawContent showExperience2;
        BundleBannerRawContent.BannerTextWithAccessibility title3;
        BundleBannerRawContent showExperience3;
        BundleBannerRawContent.BannerTextWithAccessibility title4;
        BundleBannerRawContent showExperience4;
        BannerIconWithAccessibility icon2;
        BundleBannerRawContent showParty;
        BundleBannerRawContent.BannerCtaDeepLink cta4;
        BundleBannerRawContent showParty2;
        BundleBannerRawContent.BannerTextWithAccessibility title5;
        BundleBannerRawContent showParty3;
        BundleBannerRawContent.BannerTextWithAccessibility title6;
        BundleBannerRawContent showParty4;
        BannerIconWithAccessibility icon3;
        String deepLink = null;
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateCtaBundleData = createCtaBundleData((cta == null || (showParty4 = cta.getShowParty()) == null || (icon3 = showParty4.getIcon()) == null) ? null : icon3.getHexCharacter(), (cta == null || (showParty3 = cta.getShowParty()) == null || (title6 = showParty3.getTitle()) == null) ? null : title6.getText(), (cta == null || (showParty2 = cta.getShowParty()) == null || (title5 = showParty2.getTitle()) == null) ? null : title5.getAccessibility(), (cta == null || (showParty = cta.getShowParty()) == null || (cta4 = showParty.getCta()) == null) ? null : cta4.getDeepLink());
        OrionTipBoardScreenContent.TipBoardBundleBannerData tipBoardBundleBannerDataCreateCtaBundleData2 = createCtaBundleData((cta == null || (showExperience4 = cta.getShowExperience()) == null || (icon2 = showExperience4.getIcon()) == null) ? null : icon2.getHexCharacter(), (cta == null || (showExperience3 = cta.getShowExperience()) == null || (title4 = showExperience3.getTitle()) == null) ? null : title4.getText(), (cta == null || (showExperience2 = cta.getShowExperience()) == null || (title3 = showExperience2.getTitle()) == null) ? null : title3.getAccessibility(), (cta == null || (showExperience = cta.getShowExperience()) == null || (cta3 = showExperience.getCta()) == null) ? null : cta3.getDeepLink());
        String hexCharacter = (cta == null || (modify4 = cta.getModify()) == null || (icon = modify4.getIcon()) == null) ? null : icon.getHexCharacter();
        String text = (cta == null || (modify3 = cta.getModify()) == null || (title2 = modify3.getTitle()) == null) ? null : title2.getText();
        String accessibility = (cta == null || (modify2 = cta.getModify()) == null || (title = modify2.getTitle()) == null) ? null : title.getAccessibility();
        if (cta != null && (modify = cta.getModify()) != null && (cta2 = modify.getCta()) != null) {
            deepLink = cta2.getDeepLink();
        }
        return new OrionTipBoardScreenContent.CtaPremiumBundleContent(tipBoardBundleBannerDataCreateCtaBundleData, tipBoardBundleBannerDataCreateCtaBundleData2, createCtaBundleData(hexCharacter, text, accessibility, deepLink));
    }

    /* JADX WARN: Code duplicated, block: B:258:0x039f  */
    /* JADX WARN: Code duplicated, block: B:267:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:275:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:284:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:292:0x0402  */
    /* JADX WARN: Code duplicated, block: B:301:0x041c  */
    /* JADX WARN: Code duplicated, block: B:309:0x0431  */
    /* JADX WARN: Code duplicated, block: B:318:0x044b  */
    /* JADX WARN: Code duplicated, block: B:326:0x0460  */
    /* JADX WARN: Code duplicated, block: B:335:0x047a  */
    /* JADX WARN: Code duplicated, block: B:343:0x048f  */
    /* JADX WARN: Code duplicated, block: B:352:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:362:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:371:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:381:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:390:0x0517  */
    /* JADX WARN: Code duplicated, block: B:400:0x0532  */
    /* JADX WARN: Code duplicated, block: B:409:0x054e  */
    @NotNull
    public PamPurchasedEntitlementModalScreenContent map(@NotNull PamPurchasedEntitlementModalScreenContentRepositoryImpl.PamPurchasedEntitlementDocument input) throws IOException {
        MAAssetType halfStackDetails;
        String deepLink;
        MAAssetType halfStackDetails2;
        String deepLink2;
        MAAssetType halfStackDetails3;
        String deepLink3;
        MAAssetType halfStackDetails4;
        String deepLink4;
        MAAssetType halfStackDetails5;
        String deepLink5;
        MAAssetType halfStackDetails6;
        String deepLink6;
        MAAssetType halfStackDetails7;
        String deepLink7;
        MAAssetType halfStackDetails8;
        String deepLink8;
        MAAssetType halfStackDetails9;
        String deepLink9;
        ProductTitle productTitle;
        ProductTitleRaw productTitleRaw;
        Map mapEmptyMap;
        String backgroundColor;
        String text;
        String accessibility;
        String text2;
        String accessibility2;
        String text3;
        String accessibility3;
        String text4;
        String accessibility4;
        String text5;
        String accessibility5;
        String text6;
        String str;
        String text7;
        String str2;
        String text8;
        String str3;
        String text9;
        ProductRawData magicKingdom;
        BannerTextWithAccessibility title;
        String accessibility6;
        ProductRawData magicKingdom2;
        BannerTextWithAccessibility title2;
        ProductRawData hollywoodStudios;
        BannerTextWithAccessibility title3;
        String accessibility7;
        ProductRawData hollywoodStudios2;
        BannerTextWithAccessibility title4;
        ProductRawData epcot;
        BannerTextWithAccessibility title5;
        String accessibility8;
        ProductRawData epcot2;
        BannerTextWithAccessibility title6;
        ProductRawData animalKingdom;
        BannerTextWithAccessibility title7;
        String accessibility9;
        ProductRawData animalKingdom2;
        BannerTextWithAccessibility title8;
        ProductRawData premier;
        BannerTextWithAccessibility title9;
        ProductRawData premier2;
        BannerTextWithAccessibility title10;
        ProductRawData lightningLane;
        BannerTextWithAccessibility title11;
        ProductRawData lightningLane2;
        BannerTextWithAccessibility title12;
        ProductRawData singlePass;
        BannerTextWithAccessibility title13;
        ProductRawData singlePass2;
        BannerTextWithAccessibility title14;
        ProductRawData multiPass;
        BannerTextWithAccessibility title15;
        ProductRawData multiPass2;
        BannerTextWithAccessibility title16;
        BundleHeadingRawContent singlePass3;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility title17;
        BundleHeadingRawContent singlePass4;
        com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility title18;
        BundleHeadingRawContent singlePass5;
        Map<String, BundleHeadingRawContent> multiPass3;
        Pair pair;
        String accessibility10;
        String text10;
        TextWithAccessibility title19;
        TextWithAccessibility title20;
        TextWithAccessibility title21;
        TextWithAccessibility title22;
        TextWithAccessibility title23;
        TextWithAccessibility title24;
        TextWithAccessibility title25;
        TextWithAccessibility title26;
        TextWithAccessibility title27;
        TextWithAccessibility title28;
        TextWithAccessibility title29;
        TextWithAccessibility title30;
        TextWithAccessibility title31;
        TextWithAccessibility title32;
        TextWithAccessibility title33;
        TextWithAccessibility title34;
        TextWithAccessibility title35;
        TextWithAccessibility title36;
        PremierRawContent premier3;
        MultiPassRawContent multiPass4;
        Intrinsics.checkNotNullParameter(input, "input");
        OrionCMSBundleBannerDocument bundleBannerContent = input.getBundleBannerContent();
        ProductTitleRaw productTitleRaw2 = input.getProductTitleRaw();
        ProductTitle productTitle2 = input.getProductTitle();
        OrionTipBoardScreenContent.CommonCtaBundleContent commonCtaBundleContentCreateCommonCtaBundleContent = createCommonCtaBundleContent(bundleBannerContent != null ? bundleBannerContent.getCta() : null);
        OrionTipBoardScreenContent.CtaMultiPassBundleContent ctaMultiPassBundleContentCreateMultiPassCtaBundleContent = createMultiPassCtaBundleContent((bundleBannerContent == null || (multiPass4 = bundleBannerContent.getMultiPass()) == null) ? null : multiPass4.getCta());
        OrionTipBoardScreenContent.CtaPremiumBundleContent ctaPremiumBundleContentCreatePremiumCtaBundleContent = createPremiumCtaBundleContent((bundleBannerContent == null || (premier3 = bundleBannerContent.getPremier()) == null) ? null : premier3.getCta());
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OrionTipBoardScreenContent.TipBoardBundleBannerData modify = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getModify();
        String text11 = (modify == null || (title36 = modify.getTitle()) == null) ? null : title36.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData modify2 = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getModify();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text11, (modify2 == null || (title35 = modify2.getTitle()) == null) ? null : title35.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData modify3 = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getModify();
        if (modify3 == null || (halfStackDetails = modify3.getAssetId()) == null) {
            halfStackDetails = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData modify4 = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getModify();
        if (modify4 == null || (deepLink = modify4.getDeepLink()) == null) {
            deepLink = "";
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText, halfStackDetails, deepLink);
        OrionTipBoardScreenContent.TipBoardBundleBannerData audioTales = commonCtaBundleContentCreateCommonCtaBundleContent.getAudioTales();
        String text12 = (audioTales == null || (title34 = audioTales.getTitle()) == null) ? null : title34.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData audioTales2 = commonCtaBundleContentCreateCommonCtaBundleContent.getAudioTales();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text12, (audioTales2 == null || (title33 = audioTales2.getTitle()) == null) ? null : title33.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData audioTales3 = commonCtaBundleContentCreateCommonCtaBundleContent.getAudioTales();
        if (audioTales3 == null || (halfStackDetails2 = audioTales3.getAssetId()) == null) {
            halfStackDetails2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData audioTales4 = commonCtaBundleContentCreateCommonCtaBundleContent.getAudioTales();
        if (audioTales4 == null || (deepLink2 = audioTales4.getDeepLink()) == null) {
            deepLink2 = "";
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption2 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText2, halfStackDetails2, deepLink2);
        String str4 = "";
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassLenses = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassLenses();
        String text13 = (photoPassLenses == null || (title32 = photoPassLenses.getTitle()) == null) ? null : title32.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassLenses2 = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassLenses();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text13, (photoPassLenses2 == null || (title31 = photoPassLenses2.getTitle()) == null) ? null : title31.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassLenses3 = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassLenses();
        if (photoPassLenses3 == null || (halfStackDetails3 = photoPassLenses3.getAssetId()) == null) {
            halfStackDetails3 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassLenses4 = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassLenses();
        if (photoPassLenses4 == null || (deepLink3 = photoPassLenses4.getDeepLink()) == null) {
            deepLink3 = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption3 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText3, halfStackDetails3, deepLink3);
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassPhotos = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassPhotos();
        String text14 = (photoPassPhotos == null || (title30 = photoPassPhotos.getTitle()) == null) ? null : title30.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassPhotos2 = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassPhotos();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text14, (photoPassPhotos2 == null || (title29 = photoPassPhotos2.getTitle()) == null) ? null : title29.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassPhotos3 = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassPhotos();
        if (photoPassPhotos3 == null || (halfStackDetails4 = photoPassPhotos3.getAssetId()) == null) {
            halfStackDetails4 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData photoPassPhotos4 = commonCtaBundleContentCreateCommonCtaBundleContent.getPhotoPassPhotos();
        if (photoPassPhotos4 == null || (deepLink4 = photoPassPhotos4.getDeepLink()) == null) {
            deepLink4 = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption4 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText4, halfStackDetails4, deepLink4);
        OrionTipBoardScreenContent.TipBoardBundleBannerData purchaseAnother = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getPurchaseAnother();
        String text15 = (purchaseAnother == null || (title28 = purchaseAnother.getTitle()) == null) ? null : title28.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData purchaseAnother2 = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getPurchaseAnother();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text15, (purchaseAnother2 == null || (title27 = purchaseAnother2.getTitle()) == null) ? null : title27.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData purchaseAnother3 = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getPurchaseAnother();
        if (purchaseAnother3 == null || (halfStackDetails5 = purchaseAnother3.getAssetId()) == null) {
            halfStackDetails5 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData purchaseAnother4 = ctaMultiPassBundleContentCreateMultiPassCtaBundleContent.getPurchaseAnother();
        if (purchaseAnother4 == null || (deepLink5 = purchaseAnother4.getDeepLink()) == null) {
            deepLink5 = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption5 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText5, halfStackDetails5, deepLink5);
        OrionTipBoardScreenContent.TipBoardBundleBannerData showParty = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowParty();
        String text16 = (showParty == null || (title26 = showParty.getTitle()) == null) ? null : title26.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData showParty2 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowParty();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(text16, (showParty2 == null || (title25 = showParty2.getTitle()) == null) ? null : title25.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData showParty3 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowParty();
        if (showParty3 == null || (halfStackDetails6 = showParty3.getAssetId()) == null) {
            halfStackDetails6 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData showParty4 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowParty();
        if (showParty4 == null || (deepLink6 = showParty4.getDeepLink()) == null) {
            deepLink6 = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption6 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText6, halfStackDetails6, deepLink6);
        OrionTipBoardScreenContent.TipBoardBundleBannerData showExperience = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowExperience();
        String text17 = (showExperience == null || (title24 = showExperience.getTitle()) == null) ? null : title24.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData showExperience2 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowExperience();
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(text17, (showExperience2 == null || (title23 = showExperience2.getTitle()) == null) ? null : title23.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData showExperience3 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowExperience();
        if (showExperience3 == null || (halfStackDetails7 = showExperience3.getAssetId()) == null) {
            halfStackDetails7 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData showExperience4 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getShowExperience();
        if (showExperience4 == null || (deepLink7 = showExperience4.getDeepLink()) == null) {
            deepLink7 = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption7 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText7, halfStackDetails7, deepLink7);
        OrionTipBoardScreenContent.TipBoardBundleBannerData changeDatePark = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getChangeDatePark();
        String text18 = (changeDatePark == null || (title22 = changeDatePark.getTitle()) == null) ? null : title22.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData changeDatePark2 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getChangeDatePark();
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(text18, (changeDatePark2 == null || (title21 = changeDatePark2.getTitle()) == null) ? null : title21.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData changeDatePark3 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getChangeDatePark();
        if (changeDatePark3 == null || (halfStackDetails8 = changeDatePark3.getAssetId()) == null) {
            halfStackDetails8 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData changeDatePark4 = ctaPremiumBundleContentCreatePremiumCtaBundleContent.getChangeDatePark();
        if (changeDatePark4 == null || (deepLink8 = changeDatePark4.getDeepLink()) == null) {
            deepLink8 = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption8 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText8, halfStackDetails8, deepLink8);
        OrionTipBoardScreenContent.TipBoardBundleBannerData redeem = commonCtaBundleContentCreateCommonCtaBundleContent.getRedeem();
        String text19 = (redeem == null || (title20 = redeem.getTitle()) == null) ? null : title20.getText();
        OrionTipBoardScreenContent.TipBoardBundleBannerData redeem2 = commonCtaBundleContentCreateCommonCtaBundleContent.getRedeem();
        TextWithAccessibility accessibilityText9 = companion.toAccessibilityText(text19, (redeem2 == null || (title19 = redeem2.getTitle()) == null) ? null : title19.getAccessibilityText());
        OrionTipBoardScreenContent.TipBoardBundleBannerData redeem3 = commonCtaBundleContentCreateCommonCtaBundleContent.getRedeem();
        if (redeem3 == null || (halfStackDetails9 = redeem3.getAssetId()) == null) {
            halfStackDetails9 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getHalfStackDetails();
        }
        OrionTipBoardScreenContent.TipBoardBundleBannerData redeem4 = commonCtaBundleContentCreateCommonCtaBundleContent.getRedeem();
        if (redeem4 == null || (deepLink9 = redeem4.getDeepLink()) == null) {
            deepLink9 = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption9 = new PamPurchasedEntitlementModalScreenContent.PamPurchasedEntitlementModalOption(accessibilityText9, halfStackDetails9, deepLink9);
        if (productTitle2 != null && (multiPass3 = productTitle2.getMultiPass()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Map.Entry<String, BundleHeadingRawContent>> it = multiPass3.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, BundleHeadingRawContent> next = it.next();
                String key = next.getKey();
                BundleHeadingRawContent value = next.getValue();
                if (value != null) {
                    String backgroundColor2 = value.getBackgroundColor();
                    String str5 = backgroundColor2 == null ? str4 : backgroundColor2;
                    com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility title37 = value.getTitle();
                    String str6 = (title37 == null || (text10 = title37.getText()) == null) ? str4 : text10;
                    com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility title38 = value.getTitle();
                    if (title38 == null || (accessibility10 = title38.getAccessibility()) == null) {
                        accessibility10 = str4;
                    }
                    pair = TuplesKt.to(key, new PamPurchasedEntitlementModalScreenContent.HeadingContentData(str5, new TextWithAccessibility(str6, accessibility10)));
                } else {
                    productTitleRaw2 = productTitleRaw2;
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
                it = it;
                productTitle2 = productTitle2;
                productTitleRaw2 = productTitleRaw2;
            }
            productTitle = productTitle2;
            productTitleRaw = productTitleRaw2;
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
            }
            if (productTitle != null || (singlePass5 = productTitle.getSinglePass()) == null || (backgroundColor = singlePass5.getBackgroundColor()) == null) {
                backgroundColor = str4;
            }
            if (productTitle != null || (singlePass4 = productTitle.getSinglePass()) == null || (title18 = singlePass4.getTitle()) == null || (text = title18.getText()) == null) {
                text = str4;
            }
            if (productTitle != null || (singlePass3 = productTitle.getSinglePass()) == null || (title17 = singlePass3.getTitle()) == null || (accessibility = title17.getAccessibility()) == null) {
                accessibility = str4;
            }
            PamPurchasedEntitlementModalScreenContent.PreArrivalProductTitleData preArrivalProductTitleData = new PamPurchasedEntitlementModalScreenContent.PreArrivalProductTitleData(mapEmptyMap, new PamPurchasedEntitlementModalScreenContent.HeadingContentData(backgroundColor, new TextWithAccessibility(text, accessibility)));
            if (productTitleRaw != null || (multiPass2 = productTitleRaw.getMultiPass()) == null || (title16 = multiPass2.getTitle()) == null || (text2 = title16.getText()) == null) {
                text2 = str4;
            }
            if (productTitleRaw != null || (multiPass = productTitleRaw.getMultiPass()) == null || (title15 = multiPass.getTitle()) == null || (accessibility2 = title15.getAccessibility()) == null) {
                accessibility2 = str4;
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(text2, accessibility2);
            if (productTitleRaw != null || (singlePass2 = productTitleRaw.getSinglePass()) == null || (title14 = singlePass2.getTitle()) == null || (text3 = title14.getText()) == null) {
                text3 = str4;
            }
            if (productTitleRaw != null || (singlePass = productTitleRaw.getSinglePass()) == null || (title13 = singlePass.getTitle()) == null || (accessibility3 = title13.getAccessibility()) == null) {
                accessibility3 = str4;
            }
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(text3, accessibility3);
            if (productTitleRaw != null || (lightningLane2 = productTitleRaw.getLightningLane()) == null || (title12 = lightningLane2.getTitle()) == null || (text4 = title12.getText()) == null) {
                text4 = str4;
            }
            if (productTitleRaw != null || (lightningLane = productTitleRaw.getLightningLane()) == null || (title11 = lightningLane.getTitle()) == null || (accessibility4 = title11.getAccessibility()) == null) {
                accessibility4 = str4;
            }
            TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(text4, accessibility4);
            if (productTitleRaw != null || (premier2 = productTitleRaw.getPremier()) == null || (title10 = premier2.getTitle()) == null || (text5 = title10.getText()) == null) {
                text5 = str4;
            }
            if (productTitleRaw != null || (premier = productTitleRaw.getPremier()) == null || (title9 = premier.getTitle()) == null || (accessibility5 = title9.getAccessibility()) == null) {
                accessibility5 = str4;
            }
            TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(text5, accessibility5);
            if (productTitleRaw != null || (animalKingdom2 = productTitleRaw.getAnimalKingdom()) == null || (title8 = animalKingdom2.getTitle()) == null || (text6 = title8.getText()) == null) {
                text6 = str4;
            }
            if (productTitleRaw != null || (animalKingdom = productTitleRaw.getAnimalKingdom()) == null || (title7 = animalKingdom.getTitle()) == null || (accessibility9 = title7.getAccessibility()) == null) {
                str = str4;
            } else {
                str = accessibility9;
            }
            TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(text6, str);
            if (productTitleRaw != null || (epcot2 = productTitleRaw.getEpcot()) == null || (title6 = epcot2.getTitle()) == null || (text7 = title6.getText()) == null) {
                text7 = str4;
            }
            if (productTitleRaw != null || (epcot = productTitleRaw.getEpcot()) == null || (title5 = epcot.getTitle()) == null || (accessibility8 = title5.getAccessibility()) == null) {
                str2 = str4;
            } else {
                str2 = accessibility8;
            }
            TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(text7, str2);
            if (productTitleRaw != null || (hollywoodStudios2 = productTitleRaw.getHollywoodStudios()) == null || (title4 = hollywoodStudios2.getTitle()) == null || (text8 = title4.getText()) == null) {
                text8 = str4;
            }
            if (productTitleRaw != null || (hollywoodStudios = productTitleRaw.getHollywoodStudios()) == null || (title3 = hollywoodStudios.getTitle()) == null || (accessibility7 = title3.getAccessibility()) == null) {
                str3 = str4;
            } else {
                str3 = accessibility7;
            }
            TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility(text8, str3);
            if (productTitleRaw != null || (magicKingdom2 = productTitleRaw.getMagicKingdom()) == null || (title2 = magicKingdom2.getTitle()) == null || (text9 = title2.getText()) == null) {
                text9 = str4;
            }
            if (productTitleRaw != null && (magicKingdom = productTitleRaw.getMagicKingdom()) != null && (title = magicKingdom.getTitle()) != null && (accessibility6 = title.getAccessibility()) != null) {
                str4 = accessibility6;
            }
            return new PamPurchasedEntitlementModalScreenContent(pamPurchasedEntitlementModalOption, pamPurchasedEntitlementModalOption5, pamPurchasedEntitlementModalOption2, pamPurchasedEntitlementModalOption3, pamPurchasedEntitlementModalOption6, pamPurchasedEntitlementModalOption7, pamPurchasedEntitlementModalOption8, pamPurchasedEntitlementModalOption9, pamPurchasedEntitlementModalOption4, preArrivalProductTitleData, new PamPurchasedEntitlementModalScreenContent.PremierCommonProductTitleData(textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, new TextWithAccessibility(text9, str4), textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4));
        }
        productTitle = productTitle2;
        productTitleRaw = productTitleRaw2;
        mapEmptyMap = MapsKt.emptyMap();
        if (productTitle != null) {
            backgroundColor = str4;
        } else {
            backgroundColor = str4;
        }
        if (productTitle != null) {
            text = str4;
        } else {
            text = str4;
        }
        if (productTitle != null) {
            accessibility = str4;
        } else {
            accessibility = str4;
        }
        PamPurchasedEntitlementModalScreenContent.PreArrivalProductTitleData preArrivalProductTitleData2 = new PamPurchasedEntitlementModalScreenContent.PreArrivalProductTitleData(mapEmptyMap, new PamPurchasedEntitlementModalScreenContent.HeadingContentData(backgroundColor, new TextWithAccessibility(text, accessibility)));
        if (productTitleRaw != null) {
            text2 = str4;
        } else {
            text2 = str4;
        }
        if (productTitleRaw != null) {
            accessibility2 = str4;
        } else {
            accessibility2 = str4;
        }
        TextWithAccessibility textWithAccessibility8 = new TextWithAccessibility(text2, accessibility2);
        if (productTitleRaw != null) {
            text3 = str4;
        } else {
            text3 = str4;
        }
        if (productTitleRaw != null) {
            accessibility3 = str4;
        } else {
            accessibility3 = str4;
        }
        TextWithAccessibility textWithAccessibility9 = new TextWithAccessibility(text3, accessibility3);
        if (productTitleRaw != null) {
            text4 = str4;
        } else {
            text4 = str4;
        }
        if (productTitleRaw != null) {
            accessibility4 = str4;
        } else {
            accessibility4 = str4;
        }
        TextWithAccessibility textWithAccessibility10 = new TextWithAccessibility(text4, accessibility4);
        if (productTitleRaw != null) {
            text5 = str4;
        } else {
            text5 = str4;
        }
        if (productTitleRaw != null) {
            accessibility5 = str4;
        } else {
            accessibility5 = str4;
        }
        TextWithAccessibility textWithAccessibility11 = new TextWithAccessibility(text5, accessibility5);
        if (productTitleRaw != null) {
            text6 = str4;
        } else {
            text6 = str4;
        }
        if (productTitleRaw != null) {
            str = str4;
        } else {
            str = str4;
        }
        TextWithAccessibility textWithAccessibility12 = new TextWithAccessibility(text6, str);
        if (productTitleRaw != null) {
            text7 = str4;
        } else {
            text7 = str4;
        }
        if (productTitleRaw != null) {
            str2 = str4;
        } else {
            str2 = str4;
        }
        TextWithAccessibility textWithAccessibility13 = new TextWithAccessibility(text7, str2);
        if (productTitleRaw != null) {
            text8 = str4;
        } else {
            text8 = str4;
        }
        if (productTitleRaw != null) {
            str3 = str4;
        } else {
            str3 = str4;
        }
        TextWithAccessibility textWithAccessibility14 = new TextWithAccessibility(text8, str3);
        if (productTitleRaw != null) {
            text9 = str4;
        } else {
            text9 = str4;
        }
        if (productTitleRaw != null) {
            str4 = accessibility6;
        }
        return new PamPurchasedEntitlementModalScreenContent(pamPurchasedEntitlementModalOption, pamPurchasedEntitlementModalOption5, pamPurchasedEntitlementModalOption2, pamPurchasedEntitlementModalOption3, pamPurchasedEntitlementModalOption6, pamPurchasedEntitlementModalOption7, pamPurchasedEntitlementModalOption8, pamPurchasedEntitlementModalOption9, pamPurchasedEntitlementModalOption4, preArrivalProductTitleData2, new PamPurchasedEntitlementModalScreenContent.PremierCommonProductTitleData(textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, new TextWithAccessibility(text9, str4), textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, textWithAccessibility11));
    }
}
