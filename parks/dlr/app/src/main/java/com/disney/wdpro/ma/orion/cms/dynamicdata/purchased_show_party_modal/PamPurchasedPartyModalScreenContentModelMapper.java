package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BundleHeadingRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.ProductTitle;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.ProductTitleRaw;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentRepositoryImpl$PamPurchasedPartyDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "<init>", "()V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedPartyModalScreenContentModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedPartyModalScreenContentModelMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentModelMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n136#2,9:79\n216#2:88\n217#2:90\n145#2:91\n1#3:89\n*S KotlinDebug\n*F\n+ 1 PamPurchasedPartyModalScreenContentModelMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContentModelMapper\n*L\n20#1:79,9\n20#1:88\n20#1:90\n20#1:91\n20#1:89\n*E\n"})
public final class PamPurchasedPartyModalScreenContentModelMapper implements ModelMapper<PamPurchasedPartyModalScreenContentRepositoryImpl.PamPurchasedPartyDocument, PamPurchasedPartyModalScreenContent> {
    @Inject
    public PamPurchasedPartyModalScreenContentModelMapper() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    @NotNull
    public PamPurchasedPartyModalScreenContent map(@NotNull PamPurchasedPartyModalScreenContentRepositoryImpl.PamPurchasedPartyDocument input) {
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
        String accessibility6;
        String text7;
        String accessibility7;
        String text8;
        String accessibility8;
        String text9;
        ProductRawData magicKingdom;
        BannerTextWithAccessibility title;
        String accessibility9;
        ProductRawData magicKingdom2;
        BannerTextWithAccessibility title2;
        ProductRawData hollywoodStudios;
        BannerTextWithAccessibility title3;
        ProductRawData hollywoodStudios2;
        BannerTextWithAccessibility title4;
        ProductRawData epcot;
        BannerTextWithAccessibility title5;
        ProductRawData epcot2;
        BannerTextWithAccessibility title6;
        ProductRawData animalKingdom;
        BannerTextWithAccessibility title7;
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
        String text10;
        String accessibility10;
        Intrinsics.checkNotNullParameter(input, "input");
        ProductTitleRaw productTitleRaw = input.getProductTitleRaw();
        ProductTitle productTitle = input.getProductTitle();
        String str = "";
        if (productTitle == null || (multiPass3 = productTitle.getMultiPass()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, BundleHeadingRawContent> entry : multiPass3.entrySet()) {
                String key = entry.getKey();
                BundleHeadingRawContent value = entry.getValue();
                if (value != null) {
                    String backgroundColor2 = value.getBackgroundColor();
                    if (backgroundColor2 == null) {
                        backgroundColor2 = "";
                    }
                    com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility title19 = value.getTitle();
                    if (title19 == null || (text10 = title19.getText()) == null) {
                        text10 = "";
                    }
                    com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility title20 = value.getTitle();
                    if (title20 == null || (accessibility10 = title20.getAccessibility()) == null) {
                        accessibility10 = "";
                    }
                    pair = TuplesKt.to(key, new PamPurchasedPartyModalScreenContent.HeadingContentData(backgroundColor2, new TextWithAccessibility(text10, accessibility10)));
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
        }
        if (productTitle == null || (singlePass5 = productTitle.getSinglePass()) == null || (backgroundColor = singlePass5.getBackgroundColor()) == null) {
            backgroundColor = "";
        }
        if (productTitle == null || (singlePass4 = productTitle.getSinglePass()) == null || (title18 = singlePass4.getTitle()) == null || (text = title18.getText()) == null) {
            text = "";
        }
        if (productTitle == null || (singlePass3 = productTitle.getSinglePass()) == null || (title17 = singlePass3.getTitle()) == null || (accessibility = title17.getAccessibility()) == null) {
            accessibility = "";
        }
        PamPurchasedPartyModalScreenContent.PreArrivalProductTitleData preArrivalProductTitleData = new PamPurchasedPartyModalScreenContent.PreArrivalProductTitleData(mapEmptyMap, new PamPurchasedPartyModalScreenContent.HeadingContentData(backgroundColor, new TextWithAccessibility(text, accessibility)));
        if (productTitleRaw == null || (multiPass2 = productTitleRaw.getMultiPass()) == null || (title16 = multiPass2.getTitle()) == null || (text2 = title16.getText()) == null) {
            text2 = "";
        }
        if (productTitleRaw == null || (multiPass = productTitleRaw.getMultiPass()) == null || (title15 = multiPass.getTitle()) == null || (accessibility2 = title15.getAccessibility()) == null) {
            accessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(text2, accessibility2);
        if (productTitleRaw == null || (singlePass2 = productTitleRaw.getSinglePass()) == null || (title14 = singlePass2.getTitle()) == null || (text3 = title14.getText()) == null) {
            text3 = "";
        }
        if (productTitleRaw == null || (singlePass = productTitleRaw.getSinglePass()) == null || (title13 = singlePass.getTitle()) == null || (accessibility3 = title13.getAccessibility()) == null) {
            accessibility3 = "";
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(text3, accessibility3);
        if (productTitleRaw == null || (lightningLane2 = productTitleRaw.getLightningLane()) == null || (title12 = lightningLane2.getTitle()) == null || (text4 = title12.getText()) == null) {
            text4 = "";
        }
        if (productTitleRaw == null || (lightningLane = productTitleRaw.getLightningLane()) == null || (title11 = lightningLane.getTitle()) == null || (accessibility4 = title11.getAccessibility()) == null) {
            accessibility4 = "";
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(text4, accessibility4);
        if (productTitleRaw == null || (premier2 = productTitleRaw.getPremier()) == null || (title10 = premier2.getTitle()) == null || (text5 = title10.getText()) == null) {
            text5 = "";
        }
        if (productTitleRaw == null || (premier = productTitleRaw.getPremier()) == null || (title9 = premier.getTitle()) == null || (accessibility5 = title9.getAccessibility()) == null) {
            accessibility5 = "";
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(text5, accessibility5);
        if (productTitleRaw == null || (animalKingdom2 = productTitleRaw.getAnimalKingdom()) == null || (title8 = animalKingdom2.getTitle()) == null || (text6 = title8.getText()) == null) {
            text6 = "";
        }
        if (productTitleRaw == null || (animalKingdom = productTitleRaw.getAnimalKingdom()) == null || (title7 = animalKingdom.getTitle()) == null || (accessibility6 = title7.getAccessibility()) == null) {
            accessibility6 = "";
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(text6, accessibility6);
        if (productTitleRaw == null || (epcot2 = productTitleRaw.getEpcot()) == null || (title6 = epcot2.getTitle()) == null || (text7 = title6.getText()) == null) {
            text7 = "";
        }
        if (productTitleRaw == null || (epcot = productTitleRaw.getEpcot()) == null || (title5 = epcot.getTitle()) == null || (accessibility7 = title5.getAccessibility()) == null) {
            accessibility7 = "";
        }
        TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(text7, accessibility7);
        if (productTitleRaw == null || (hollywoodStudios2 = productTitleRaw.getHollywoodStudios()) == null || (title4 = hollywoodStudios2.getTitle()) == null || (text8 = title4.getText()) == null) {
            text8 = "";
        }
        if (productTitleRaw == null || (hollywoodStudios = productTitleRaw.getHollywoodStudios()) == null || (title3 = hollywoodStudios.getTitle()) == null || (accessibility8 = title3.getAccessibility()) == null) {
            accessibility8 = "";
        }
        TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility(text8, accessibility8);
        if (productTitleRaw == null || (magicKingdom2 = productTitleRaw.getMagicKingdom()) == null || (title2 = magicKingdom2.getTitle()) == null || (text9 = title2.getText()) == null) {
            text9 = "";
        }
        if (productTitleRaw != null && (magicKingdom = productTitleRaw.getMagicKingdom()) != null && (title = magicKingdom.getTitle()) != null && (accessibility9 = title.getAccessibility()) != null) {
            str = accessibility9;
        }
        return new PamPurchasedPartyModalScreenContent(preArrivalProductTitleData, new PamPurchasedPartyModalScreenContent.PremierCommonProductTitleData(textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, new TextWithAccessibility(text9, str), textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4));
    }
}
