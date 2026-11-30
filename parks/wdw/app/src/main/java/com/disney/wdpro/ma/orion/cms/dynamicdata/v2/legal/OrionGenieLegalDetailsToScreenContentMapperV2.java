package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieLegalDetailsV2RawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.DetailContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.Disclaimer;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.HalfStackRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.Item;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierBannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierDetailContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierItem;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PremierLegalDetailsRawData;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.PrimerDisclaimer;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.i18n.ErrorBundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J6\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0016\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000fH\u0002J6\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00122\u0016\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000fH\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001cH\u0002J,\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001e2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010!0 H\u0002JU\u0010\"\u001a\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H$0\t\"\u0004\b\u0000\u0010#\"\u0004\b\u0001\u0010$2.\u0010%\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u0002H#\u0012\u0006\u0012\u0004\u0018\u0001H$0\u001e0&\"\u0010\u0012\u0004\u0012\u0002H#\u0012\u0006\u0012\u0004\u0018\u0001H$0\u001eH\u0002¢\u0006\u0002\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsToScreenContentMapperV2;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentRepositoryV2$LegalDetail;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsScreenContentV2;", "<init>", "()V", "map", "input", "mapLegalDetails", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionLegalPolicyContentV2;", ErrorBundle.DETAIL_ENTRY, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;", "mapper", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/DetailContent;", "mapPremierLegalDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierLegalDetailsRawData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierDetailContent;", "mapDetailContent", "detailContent", "mapPremierDetailContent", "mapTextWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/BannerTextWithAccessibility;", "mapPremierTextWithAccessibility", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierBannerTextWithAccessibility;", "mapLegalDetail", "Lkotlin/Pair;", "entry", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent;", "mapOfNotNull", "K", "V", "pairs", "", "([Lkotlin/Pair;)Ljava/util/Map;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGenieLegalDetailsToScreenContentMapperV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGenieLegalDetailsToScreenContentMapperV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsToScreenContentMapperV2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,126:1\n136#2,9:127\n216#2:136\n217#2:138\n145#2:139\n1#3:137\n1#3:162\n1#3:163\n1563#4:140\n1634#4,3:141\n1563#4:144\n1634#4,3:145\n1563#4:148\n1634#4,3:149\n11879#5,9:152\n13805#5:161\n13806#5:164\n11888#5:165\n*S KotlinDebug\n*F\n+ 1 OrionGenieLegalDetailsToScreenContentMapperV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionGenieLegalDetailsToScreenContentMapperV2\n*L\n22#1:127,9\n22#1:136\n22#1:138\n22#1:139\n22#1:137\n123#1:163\n68#1:140\n68#1:141,3\n82#1:144\n82#1:145,3\n108#1:148\n108#1:149,3\n123#1:152,9\n123#1:161\n123#1:164\n123#1:165\n*E\n"})
public final class OrionGenieLegalDetailsToScreenContentMapperV2 implements ModelMapper<OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail, OrionGenieLegalDetailsScreenContentV2> {

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsToScreenContentMapperV2$map$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<PremierDetailContent, OrionLegalPolicyContentV2> {
        AnonymousClass2(Object obj) {
            super(1, obj, OrionGenieLegalDetailsToScreenContentMapperV2.class, "mapPremierDetailContent", "mapPremierDetailContent(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/PremierDetailContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionLegalPolicyContentV2;", 0);
        }

        public final OrionLegalPolicyContentV2 invoke(PremierDetailContent premierDetailContent) {
            return ((OrionGenieLegalDetailsToScreenContentMapperV2) ((CallableReference) this).receiver).mapPremierDetailContent(premierDetailContent);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsToScreenContentMapperV2$map$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<DetailContent, OrionLegalPolicyContentV2> {
        AnonymousClass3(Object obj) {
            super(1, obj, OrionGenieLegalDetailsToScreenContentMapperV2.class, "mapDetailContent", "mapDetailContent(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/DetailContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/legal/OrionLegalPolicyContentV2;", 0);
        }

        public final OrionLegalPolicyContentV2 invoke(DetailContent detailContent) {
            return ((OrionGenieLegalDetailsToScreenContentMapperV2) ((CallableReference) this).receiver).mapDetailContent(detailContent);
        }
    }

    @Inject
    public OrionGenieLegalDetailsToScreenContentMapperV2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionLegalPolicyContentV2 mapDetailContent(DetailContent detailContent) {
        if (detailContent == null) {
            return null;
        }
        TextWithAccessibility textWithAccessibilityMapTextWithAccessibility = mapTextWithAccessibility(detailContent.getName());
        List<Item> items = detailContent.getItems();
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        List<Item> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Item item : list) {
            arrayList.add(new OrionGenieLegalItemContentV2(mapTextWithAccessibility(item != null ? item.getTitle() : null), mapTextWithAccessibility(item != null ? item.getSubtitle() : null)));
        }
        return new OrionLegalPolicyContentV2(textWithAccessibilityMapTextWithAccessibility, arrayList);
    }

    private final Pair<String, OrionLegalPolicyContentV2> mapLegalDetail(Map.Entry<String, OrionGenieLegalDetailsV2RawContent> entry) {
        List<OrionGenieLegalDetailsV2RawContent.LegalParagraph> legalCopy;
        OrionGenieLegalDetailsV2RawContent value = entry.getValue();
        if (value == null || (legalCopy = value.getLegalCopy()) == null) {
            return null;
        }
        List<OrionGenieLegalDetailsV2RawContent.LegalParagraph> list = legalCopy;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OrionGenieLegalDetailsV2RawContent.LegalParagraph legalParagraph : list) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            arrayList.add(new OrionGenieLegalItemContentV2(companion.toAccessibilityText(legalParagraph.getHeading(), legalParagraph.getHeadingAccessibility()), companion.toAccessibilityText(legalParagraph.getParagraph(), legalParagraph.getParagraphAccessibility())));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return TuplesKt.to(entry.getKey(), new OrionLegalPolicyContentV2(TextWithAccessibility.Companion.toAccessibilityText(value.getTitle(), value.getTitleAccessibility()), arrayList));
    }

    private final Map<String, OrionLegalPolicyContentV2> mapLegalDetails(LegalDetailsRawData details, Function1<? super DetailContent, OrionLegalPolicyContentV2> mapper) {
        Map<String, OrionLegalPolicyContentV2> mapMapOfNotNull;
        return (details == null || (mapMapOfNotNull = mapOfNotNull(TuplesKt.to("ANIMAL_KINGDOM", mapper.invoke(details.getAnimalKingdom())), TuplesKt.to("HOLLYWOOD_STUDIOS", mapper.invoke(details.getHollywoodStudios())), TuplesKt.to("MAGIC_KINGDOM", mapper.invoke(details.getMagicKingdom())), TuplesKt.to("EPCOT", mapper.invoke(details.getEpcot())), TuplesKt.to("singlePass", mapper.invoke(details.getSinglePass())))) == null) ? MapsKt.emptyMap() : mapMapOfNotNull;
    }

    private final <K, V> Map<K, V> mapOfNotNull(Pair<? extends K, ? extends V>... pairs) {
        ArrayList arrayList = new ArrayList();
        for (Pair<? extends K, ? extends V> pair : pairs) {
            Object objComponent1 = pair.component1();
            Object objComponent2 = pair.component2();
            Pair pair2 = objComponent2 != null ? TuplesKt.to(objComponent1, objComponent2) : null;
            if (pair2 != null) {
                arrayList.add(pair2);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionLegalPolicyContentV2 mapPremierDetailContent(PremierDetailContent detailContent) {
        if (detailContent == null) {
            return null;
        }
        TextWithAccessibility textWithAccessibilityMapPremierTextWithAccessibility = mapPremierTextWithAccessibility(detailContent.getName());
        List<PremierItem> items = detailContent.getItems();
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        List<PremierItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PremierItem premierItem : list) {
            arrayList.add(new OrionGenieLegalItemContentV2(mapPremierTextWithAccessibility(premierItem != null ? premierItem.getTitle() : null), mapPremierTextWithAccessibility(premierItem != null ? premierItem.getSubtitle() : null)));
        }
        return new OrionLegalPolicyContentV2(textWithAccessibilityMapPremierTextWithAccessibility, arrayList);
    }

    private final Map<String, OrionLegalPolicyContentV2> mapPremierLegalDetails(PremierLegalDetailsRawData details, Function1<? super PremierDetailContent, OrionLegalPolicyContentV2> mapper) {
        Map<String, OrionLegalPolicyContentV2> mapMapOfNotNull;
        return (details == null || (mapMapOfNotNull = mapOfNotNull(TuplesKt.to("ANIMAL_KINGDOM", mapper.invoke(details.getAnimalKingdom())), TuplesKt.to("HOLLYWOOD_STUDIOS", mapper.invoke(details.getHollywoodStudios())), TuplesKt.to("MAGIC_KINGDOM", mapper.invoke(details.getMagicKingdom())), TuplesKt.to("EPCOT", mapper.invoke(details.getEpcot())), TuplesKt.to(OrionGenieLegalDetailsScreenContentV2.MULTIPLE_PARKS, mapper.invoke(details.getMultipleParks())))) == null) ? MapsKt.emptyMap() : mapMapOfNotNull;
    }

    private final TextWithAccessibility mapPremierTextWithAccessibility(PremierBannerTextWithAccessibility textWithAccessibility) {
        String text;
        String accessibility;
        String str = "";
        if (textWithAccessibility == null || (text = textWithAccessibility.getText()) == null) {
            text = "";
        }
        if (textWithAccessibility != null && (accessibility = textWithAccessibility.getAccessibility()) != null) {
            str = accessibility;
        }
        return new TextWithAccessibility(text, str);
    }

    private final TextWithAccessibility mapTextWithAccessibility(BannerTextWithAccessibility textWithAccessibility) {
        String text;
        String accessibility;
        String str = "";
        if (textWithAccessibility == null || (text = textWithAccessibility.getText()) == null) {
            text = "";
        }
        if (textWithAccessibility != null && (accessibility = textWithAccessibility.getAccessibility()) != null) {
            str = accessibility;
        }
        return new TextWithAccessibility(text, str);
    }

    @NotNull
    public OrionGenieLegalDetailsScreenContentV2 map(@NotNull OrionGenieLegalDetailsScreenContentRepositoryV2.LegalDetail input) {
        PrimerDisclaimer pricingPrimerDisclaimer;
        PrimerDisclaimer primerDisclaimer;
        Disclaimer disclaimer;
        Intrinsics.checkNotNullParameter(input, "input");
        LegalDetailsRawData pamLegalDetails = input.getPamLegalDetails();
        PremierLegalDetailsRawData pamPremierLegalDetails = input.getPamPremierLegalDetails();
        Map<String, OrionGenieLegalDetailsV2RawContent> legalDetails = input.getLegalDetails();
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, OrionGenieLegalDetailsV2RawContent>> it = legalDetails.entrySet().iterator();
        while (it.hasNext()) {
            Pair<String, OrionLegalPolicyContentV2> pairMapLegalDetail = mapLegalDetail(it.next());
            if (pairMapLegalDetail != null) {
                arrayList.add(pairMapLegalDetail);
            }
        }
        Map map = MapsKt.toMap(arrayList);
        Map<String, OrionLegalPolicyContentV2> mapMapPremierLegalDetails = mapPremierLegalDetails(pamPremierLegalDetails, new AnonymousClass2(this));
        Map<String, OrionLegalPolicyContentV2> mapMapLegalDetails = mapLegalDetails(pamLegalDetails, new AnonymousClass3(this));
        HalfStackRawData pamHalfStackData = input.getPamHalfStackData();
        PremierBannerTextWithAccessibility title = null;
        OrionLegalPolicyContentV2 orionLegalPolicyContentV2MapDetailContent = mapDetailContent(pamHalfStackData != null ? pamHalfStackData.getTermsConditions() : null);
        HalfStackRawData pamHalfStackData2 = input.getPamHalfStackData();
        OrionLegalPolicyContentV2 orionLegalPolicyContentV2MapDetailContent2 = mapDetailContent(pamHalfStackData2 != null ? pamHalfStackData2.getTermsConditionsForOntarioResidence() : null);
        OrionLegalPolicyContentV2 orionLegalPolicyContentV2MapDetailContent3 = mapDetailContent(pamLegalDetails != null ? pamLegalDetails.getSinglePass() : null);
        TextWithAccessibility textWithAccessibilityMapTextWithAccessibility = mapTextWithAccessibility((pamLegalDetails == null || (disclaimer = pamLegalDetails.getDisclaimer()) == null) ? null : disclaimer.getTitle());
        TextWithAccessibility textWithAccessibilityMapPremierTextWithAccessibility = mapPremierTextWithAccessibility((pamPremierLegalDetails == null || (primerDisclaimer = pamPremierLegalDetails.getPrimerDisclaimer()) == null) ? null : primerDisclaimer.getTitle());
        if (pamPremierLegalDetails != null && (pricingPrimerDisclaimer = pamPremierLegalDetails.getPricingPrimerDisclaimer()) != null) {
            title = pricingPrimerDisclaimer.getTitle();
        }
        return new OrionGenieLegalDetailsScreenContentV2(map, mapMapPremierLegalDetails, mapMapLegalDetails, orionLegalPolicyContentV2MapDetailContent, orionLegalPolicyContentV2MapDetailContent2, orionLegalPolicyContentV2MapDetailContent3, textWithAccessibilityMapTextWithAccessibility, textWithAccessibilityMapPremierTextWithAccessibility, mapPremierTextWithAccessibility(title));
    }
}
