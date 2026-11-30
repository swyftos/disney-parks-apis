package com.disney.wdpro.ma.orion.ui.pricing_segments.adapter;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pricing_segments.OrionPricingSegmentScreenContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.pricing_segments.MAPricingSegmentsNavData;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionViewType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/MAPricingSegmentsViewTypesFactory;", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "displayMessageViewTypeFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/analytics/o;)V", "", "style", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "getButtonStyleFromString", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentScreenContent;", "content", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsNavData;", "navData", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionViewType;", "getItems", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pricing_segments/OrionPricingSegmentScreenContent;Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsNavData;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "header", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "getHeaderViewType", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "paragraph", "getParagraphViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getHorizontalLineViewType", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPricingSegmentsViewTypesFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPricingSegmentsViewTypesFactory.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/MAPricingSegmentsViewTypesFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n1563#2:78\n1634#2,3:79\n*S KotlinDebug\n*F\n+ 1 MAPricingSegmentsViewTypesFactory.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/MAPricingSegmentsViewTypesFactory\n*L\n24#1:78\n24#1:79,3\n*E\n"})
public final class MAPricingSegmentsViewTypesFactory {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MADisplayMessageViewTypeFactory displayMessageViewTypeFactory;

    @Inject
    public MAPricingSegmentsViewTypesFactory(@NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "displayMessageViewTypeFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.displayMessageViewTypeFactory = mADisplayMessageViewTypeFactory;
        this.crashHelper = oVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final MAHyperionButton.Style getButtonStyleFromString(String style) {
        String lowerCase = style.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1174796206:
                if (lowerCase.equals("tertiary")) {
                    return MAHyperionButton.Style.TERTIARY;
                }
                break;
            case -817598092:
                if (lowerCase.equals("secondary")) {
                    return MAHyperionButton.Style.SECONDARY;
                }
                break;
            case -314765822:
                if (lowerCase.equals("primary")) {
                    return MAHyperionButton.Style.PRIMARY;
                }
                break;
            case 448241545:
                if (lowerCase.equals("transactional")) {
                    return MAHyperionButton.Style.TRANSACTIONAL;
                }
                break;
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Button style not recognized: " + style));
        return MAHyperionButton.Style.SECONDARY;
    }

    @NotNull
    public final MADisplayMessageDelegateAdapter.DisplayMessageViewType getHeaderViewType(@NotNull TextWithAccessibility header) {
        Intrinsics.checkNotNullParameter(header, "header");
        return MADisplayMessageViewTypeFactory.getPlainTextViewType$default(this.displayMessageViewTypeFactory, header, 0.0f, R.style.OrionPricingSegmentsHeaderStyle, (ViewMargins) null, 0, 26, (Object) null);
    }

    @NotNull
    public final MAHorzLineDelegateAdapter.MAHorzLineViewType getHorizontalLineViewType() {
        int i = R.dimen.padding_normal;
        int i2 = R.dimen.zero_dimen;
        return new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, i2, i, i2), (Integer) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final List<MAPricingSegmentsSectionViewType> getItems(@NotNull OrionPricingSegmentScreenContent content, @NotNull MAPricingSegmentsNavData navData) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(navData, "navData");
        List<MAPricingSegmentsSectionData> segments = navData.getSegments();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(segments, 10));
        for (MAPricingSegmentsSectionData mAPricingSegmentsSectionData : segments) {
            arrayList.add(new MAPricingSegmentsSectionViewType(mAPricingSegmentsSectionData.getKey(), mAPricingSegmentsSectionData.getGuests(), content.getSegmentHeading(), content.getSegmentCTACopy(), getButtonStyleFromString(content.getSegmentCTAStyle())));
        }
        return arrayList;
    }

    @NotNull
    public final MADisplayMessageDelegateAdapter.DisplayMessageViewType getParagraphViewType(@NotNull TextWithAccessibility paragraph) {
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        return MADisplayMessageViewTypeFactory.getPlainTextViewType$default(this.displayMessageViewTypeFactory, paragraph, 0.0f, R.style.OrionPricingSegmentsParagraphStyle, (ViewMargins) null, 0, 26, (Object) null);
    }
}
