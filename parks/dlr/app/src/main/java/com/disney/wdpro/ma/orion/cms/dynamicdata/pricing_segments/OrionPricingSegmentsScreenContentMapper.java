package com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments;

import com.disney.wdpro.ma.orion.cms.dynamicdata.PricingSegmentContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PricingSegments;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PricingSegments;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContent;", "<init>", "()V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPricingSegmentsScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPricingSegmentsScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1869#2,2:34\n*S KotlinDebug\n*F\n+ 1 OrionPricingSegmentsScreenContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentsScreenContentMapper\n*L\n16#1:34,2\n*E\n"})
public final class OrionPricingSegmentsScreenContentMapper implements ModelMapper<PricingSegments, OrionPricingSegmentsScreenContent> {
    @Inject
    public OrionPricingSegmentsScreenContentMapper() {
    }

    @NotNull
    public OrionPricingSegmentsScreenContent map(@NotNull PricingSegments input) {
        Intrinsics.checkNotNullParameter(input, "input");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<OrionPricingSegmentProductType, PricingSegmentContent> product = input.getProduct();
        if (product == null) {
            product = MapsKt.emptyMap();
        }
        Iterator<T> it = product.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            PricingSegmentContent pricingSegmentContent = (PricingSegmentContent) entry.getValue();
            if (pricingSegmentContent != null) {
                Object key = entry.getKey();
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                TextWithAccessibility accessibilityText = companion.toAccessibilityText(pricingSegmentContent.getPageTitle(), pricingSegmentContent.getPageTitleAccessibility());
                TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(pricingSegmentContent.getHeading(), pricingSegmentContent.getHeadingAccessibility());
                TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(pricingSegmentContent.getParagraph(), pricingSegmentContent.getParagraphAccessibility());
                TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(pricingSegmentContent.getSegmentHeading(), pricingSegmentContent.getSegmentHeadingAccessibility());
                TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(pricingSegmentContent.getSegmentCTACopy(), pricingSegmentContent.getSegmentCTACopyAccessibility());
                String segmentCTAStyle = pricingSegmentContent.getSegmentCTAStyle();
                if (segmentCTAStyle == null) {
                    segmentCTAStyle = "secondary";
                }
                linkedHashMap.put(key, new OrionPricingSegmentScreenContent(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, accessibilityText5, segmentCTAStyle));
            }
        }
        return new OrionPricingSegmentsScreenContent(linkedHashMap);
    }
}
