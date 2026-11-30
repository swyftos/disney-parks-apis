package com.disney.wdpro.ma.orion.cms.dynamicdata.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\t\b\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsToScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsScreenContent;", "<init>", "()V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLegalDetailsToScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLegalDetailsToScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsToScreenContentMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n136#2,9:35\n216#2:44\n217#2:50\n145#2:51\n1563#3:45\n1634#3,3:46\n1#4:49\n*S KotlinDebug\n*F\n+ 1 OrionLegalDetailsToScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalDetailsToScreenContentMapper\n*L\n11#1:35,9\n11#1:44\n11#1:50\n11#1:51\n13#1:45\n13#1:46,3\n11#1:49\n*E\n"})
public final class OrionLegalDetailsToScreenContentMapper implements ModelMapper<Map<String, ? extends ReviewOrder.LegalDetails>, OrionLegalDetailsScreenContent> {
    @Inject
    public OrionLegalDetailsToScreenContentMapper() {
    }

    @NotNull
    public OrionLegalDetailsScreenContent map(@NotNull Map<String, ReviewOrder.LegalDetails> input) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(input, "input");
        ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<String, ReviewOrder.LegalDetails>> it = input.entrySet().iterator();
        while (true) {
            Pair pair = null;
            if (!it.hasNext()) {
                return new OrionLegalDetailsScreenContent(null, MapsKt.toMap(arrayList2));
            }
            Map.Entry<String, ReviewOrder.LegalDetails> next = it.next();
            ReviewOrder.LegalDetails value = next.getValue();
            if (value != null) {
                List<ReviewOrder.LegalDetails.LegalParagraph> legalCopy = value.getLegalCopy();
                if (legalCopy != null) {
                    List<ReviewOrder.LegalDetails.LegalParagraph> list = legalCopy;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (ReviewOrder.LegalDetails.LegalParagraph legalParagraph : list) {
                        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                        arrayList.add(new OrionLegalItemContent(companion.toAccessibilityText(legalParagraph.getHeading(), legalParagraph.getHeadingAccessibility()), companion.toAccessibilityText(legalParagraph.getParagraph(), legalParagraph.getParagraphAccessibility())));
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    pair = new Pair(next.getKey(), new OrionLegalPolicyContent(TextWithAccessibility.Companion.toAccessibilityText(value.getTitle(), value.getTitleAccessibility()), arrayList));
                }
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
    }
}
