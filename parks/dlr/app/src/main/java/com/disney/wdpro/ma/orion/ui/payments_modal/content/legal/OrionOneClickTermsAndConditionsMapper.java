package com.disney.wdpro.ma.orion.ui.payments_modal.content.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchaseTermsAndConditionsRaw;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditions;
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
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\fH\u0002¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/legal/OrionOneClickTermsAndConditionsMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions;", "<init>", "()V", "map", "input", "mapRawLegalItemList", "", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickTermsAndConditions$LegalItem;", "rawLegalItemList", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw$LegalItemRaw;", "mapLegalItem", "rawItem", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOneClickTermsAndConditionsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickTermsAndConditionsMapper.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/content/legal/OrionOneClickTermsAndConditionsMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n136#2,9:44\n216#2:53\n217#2:55\n145#2:56\n1#3:54\n1#3:57\n1#3:68\n1#3:71\n1617#4,9:58\n1869#4:67\n1870#4:69\n1626#4:70\n*S KotlinDebug\n*F\n+ 1 OrionOneClickTermsAndConditionsMapper.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/content/legal/OrionOneClickTermsAndConditionsMapper\n*L\n15#1:44,9\n15#1:53\n15#1:55\n15#1:56\n15#1:54\n29#1:68\n29#1:58,9\n29#1:67\n29#1:69\n29#1:70\n*E\n"})
public final class OrionOneClickTermsAndConditionsMapper implements ModelMapper<OneClickPurchaseTermsAndConditionsRaw, OrionOneClickTermsAndConditions> {
    public static final int $stable = 0;

    @Inject
    public OrionOneClickTermsAndConditionsMapper() {
    }

    private final OrionOneClickTermsAndConditions.LegalItem mapLegalItem(OneClickPurchaseTermsAndConditionsRaw.LegalItemRaw rawItem) {
        TextWithAccessibility accessibilityText;
        String heading = rawItem.getHeading();
        TextWithAccessibility accessibilityText2 = heading != null ? TextWithAccessibility.Companion.toAccessibilityText(heading, rawItem.getHeadingAccessibility()) : null;
        String paragraph = rawItem.getParagraph();
        if (paragraph == null || (accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(paragraph, rawItem.getParagraphAccessibility())) == null) {
            return null;
        }
        return new OrionOneClickTermsAndConditions.LegalItem(accessibilityText2, accessibilityText);
    }

    private final List<OrionOneClickTermsAndConditions.LegalItem> mapRawLegalItemList(List<OneClickPurchaseTermsAndConditionsRaw.LegalItemRaw> rawLegalItemList) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = rawLegalItemList.iterator();
        while (it.hasNext()) {
            OrionOneClickTermsAndConditions.LegalItem legalItemMapLegalItem = mapLegalItem((OneClickPurchaseTermsAndConditionsRaw.LegalItemRaw) it.next());
            if (legalItemMapLegalItem != null) {
                arrayList.add(legalItemMapLegalItem);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Nullable
    public OrionOneClickTermsAndConditions map(@NotNull OneClickPurchaseTermsAndConditionsRaw input) {
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getScreenTitle(), input.getScreenTitleAccessibility());
        Map legalItems = input.getLegalItems();
        if (legalItems != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : legalItems.entrySet()) {
                List<OrionOneClickTermsAndConditions.LegalItem> listMapRawLegalItemList = mapRawLegalItemList((List) entry.getValue());
                Pair pair = listMapRawLegalItemList == null ? null : TuplesKt.to(entry.getKey(), listMapRawLegalItemList);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map map = MapsKt.toMap(arrayList);
            if (map != null) {
                if (map.isEmpty()) {
                    map = null;
                }
                if (map != null) {
                    TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                    String agreeCta = input.getAgreeCta();
                    if (agreeCta == null) {
                        return null;
                    }
                    return new OrionOneClickTermsAndConditions(accessibilityText, map, companion.toAccessibilityText(agreeCta, input.getAgreeCtaAccessibility()));
                }
            }
        }
        return null;
    }
}
