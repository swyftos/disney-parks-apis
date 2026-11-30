package com.disney.wdpro.ma.orion.cms.dynamicdata.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.DetailContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.Item;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.LegalDetailsRawData;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionPreArrivalImportantDetailsToScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/LegalDetailsRawData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "<init>", "()V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPreArrivalImportantDetailsToScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPreArrivalImportantDetailsToScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionPreArrivalImportantDetailsToScreenContentMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n136#2,9:46\n216#2:55\n217#2:61\n145#2:62\n1563#3:56\n1634#3,3:57\n1#4:60\n*S KotlinDebug\n*F\n+ 1 OrionPreArrivalImportantDetailsToScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionPreArrivalImportantDetailsToScreenContentMapper\n*L\n18#1:46,9\n18#1:55\n18#1:61\n18#1:62\n21#1:56\n21#1:57,3\n18#1:60\n*E\n"})
public final class OrionPreArrivalImportantDetailsToScreenContentMapper implements ModelMapper<LegalDetailsRawData, OrionLegalDetailsScreenContent> {
    @Inject
    public OrionPreArrivalImportantDetailsToScreenContentMapper() {
    }

    @NotNull
    public OrionLegalDetailsScreenContent map(@NotNull LegalDetailsRawData input) {
        ArrayList arrayList;
        BannerTextWithAccessibility subtitle;
        BannerTextWithAccessibility subtitle2;
        BannerTextWithAccessibility title;
        BannerTextWithAccessibility title2;
        Intrinsics.checkNotNullParameter(input, "input");
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(OrionLegalDetailsScreenContent.SINGLE_PASS, input.getSinglePass()), TuplesKt.to("EPCOT", input.getEpcot()), TuplesKt.to("MAGIC_KINGDOM", input.getMagicKingdom()), TuplesKt.to("HOLLYWOOD_STUDIOS", input.getHollywoodStudios()), TuplesKt.to("ANIMAL_KINGDOM", input.getAnimalKingdom())});
        ArrayList arrayList2 = new ArrayList();
        Iterator it = mapMapOf.entrySet().iterator();
        while (true) {
            String pair = null;
            if (!it.hasNext()) {
                return new OrionLegalDetailsScreenContent(null, MapsKt.toMap(arrayList2));
            }
            Map.Entry entry = (Map.Entry) it.next();
            DetailContent detailContent = (DetailContent) entry.getValue();
            if (detailContent != null) {
                List<Item> items = detailContent.getItems();
                if (items != null) {
                    List<Item> list = items;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (Item item : list) {
                        if (item != null) {
                            item.getTitle();
                        }
                        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                        arrayList.add(new OrionLegalItemContent(companion.toAccessibilityText((item == null || (title2 = item.getTitle()) == null) ? null : title2.getText(), (item == null || (title = item.getTitle()) == null) ? null : title.getAccessibility()), companion.toAccessibilityText((item == null || (subtitle2 = item.getSubtitle()) == null) ? null : subtitle2.getText(), (item == null || (subtitle = item.getSubtitle()) == null) ? null : subtitle.getAccessibility())));
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    Object key = entry.getKey();
                    TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                    BannerTextWithAccessibility name = detailContent.getName();
                    String text = name != null ? name.getText() : null;
                    BannerTextWithAccessibility name2 = detailContent.getName();
                    pair = new Pair(key, new OrionLegalPolicyContent(companion2.toAccessibilityText(text, name2 != null ? name2.getAccessibility() : null), arrayList));
                }
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
    }
}
