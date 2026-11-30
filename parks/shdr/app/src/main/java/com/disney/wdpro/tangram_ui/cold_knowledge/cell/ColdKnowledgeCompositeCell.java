package com.disney.wdpro.tangram_ui.cold_knowledge.cell;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.cold_knowledge.ColdKnowledgeHelper;
import com.disney.wdpro.tangram_ui.cold_knowledge.data.ColdKnowledgeViewDate;
import com.disney.wdpro.tangram_ui.cold_knowledge.view.ColdKnowledgeCellView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016J$\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0014R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/cold_knowledge/cell/ColdKnowledgeCompositeCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/view/ColdKnowledgeCellView;", "<init>", "()V", "viewDate", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ColdKnowledgeViewDate;", "cacheSelectedIndex", "", "Ljava/lang/Integer;", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "handleAccessibilityEvents", "view", "Landroid/view/View;", "title", "", "haveQuestion", "", "unbindView", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "onRemoved", "ColdKnowledgeCellStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ColdKnowledgeCompositeCell extends BaseCompositeCellWrapper<ColdKnowledgeCellView> {
    private Integer cacheSelectedIndex;
    private ColdKnowledgeViewDate viewDate;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/cold_knowledge/cell/ColdKnowledgeCompositeCell$ColdKnowledgeCellStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginTop", "", "getDefaultMarginTop", "()D", "defaultMarginLeft", "getDefaultMarginLeft", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class ColdKnowledgeCellStyle extends Style {
        private final double defaultMarginBottom;
        private final double defaultMarginLeft;
        private final double defaultMarginRight;
        private final double defaultMarginTop;

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginBottom() {
            return this.defaultMarginBottom;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginLeft() {
            return this.defaultMarginLeft;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginRight() {
            return this.defaultMarginRight;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public double getDefaultMarginTop() {
            return this.defaultMarginTop;
        }

        @Override // com.disney.wdpro.tangram.dataparser.concrete.Style
        public void parseWith(SimpleStyle simpleStyle) {
            super.parseWith(simpleStyle);
        }
    }

    private final void handleAccessibilityEvents(View view, String title, boolean haveQuestion) {
        if (haveQuestion) {
            AccessibilityUtil.setAccessibilityDelegate(view, title, "");
        } else {
            AccessibilityUtil.setAccessibilityDelegate(view, title, Button.class.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$1(ColdKnowledgeCompositeCell coldKnowledgeCompositeCell, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Intrinsics.checkNotNull(view);
        BaseCell.handleTrackEvents$default(coldKnowledgeCompositeCell, view, baseData, null, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$2(ColdKnowledgeCellView coldKnowledgeCellView, ColdKnowledgeCompositeCell coldKnowledgeCompositeCell, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Intrinsics.checkNotNull(view);
        coldKnowledgeCellView.onClickOption(view);
        BaseCell.handleTrackEvents$default(coldKnowledgeCompositeCell, view, baseData, null, 4, null);
        List<BaseData> subItems = baseData.getSubItems();
        if (subItems == null || subItems.isEmpty()) {
            coldKnowledgeCompositeCell.handleAccessibilityEvents(coldKnowledgeCellView.getOptionViewA(), baseData.getTitle(), false);
        } else {
            FrameLayout optionViewB = coldKnowledgeCellView.getOptionViewB();
            List<BaseData> subItems2 = baseData.getSubItems();
            Intrinsics.checkNotNull(subItems2);
            String title = subItems2.get(0).getTitle();
            List<BaseData> subItems3 = baseData.getSubItems();
            Intrinsics.checkNotNull(subItems3);
            coldKnowledgeCompositeCell.handleAccessibilityEvents(optionViewB, title + subItems3.get(0).getSubTitle(), true);
            coldKnowledgeCompositeCell.handleAccessibilityEvents(coldKnowledgeCellView.getOptionViewA(), baseData.getTitle(), true);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$3(ColdKnowledgeCellView coldKnowledgeCellView, ColdKnowledgeCompositeCell coldKnowledgeCompositeCell, BaseData baseData, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        Intrinsics.checkNotNull(view);
        coldKnowledgeCellView.onClickOption(view);
        BaseCell.handleTrackEvents$default(coldKnowledgeCompositeCell, view, baseData, null, 4, null);
        List<BaseData> subItems = baseData.getSubItems();
        if (subItems == null || subItems.isEmpty()) {
            coldKnowledgeCompositeCell.handleAccessibilityEvents(coldKnowledgeCellView.getOptionViewB(), baseData.getTitle(), false);
        } else {
            FrameLayout optionViewA = coldKnowledgeCellView.getOptionViewA();
            List<BaseData> subItems2 = baseData.getSubItems();
            Intrinsics.checkNotNull(subItems2);
            String title = subItems2.get(0).getTitle();
            List<BaseData> subItems3 = baseData.getSubItems();
            Intrinsics.checkNotNull(subItems3);
            coldKnowledgeCompositeCell.handleAccessibilityEvents(optionViewA, title + subItems3.get(0).getSubTitle(), true);
            coldKnowledgeCompositeCell.handleAccessibilityEvents(coldKnowledgeCellView.getOptionViewB(), baseData.getTitle(), true);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new ColdKnowledgeCellStyle();
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(final ColdKnowledgeCellView wrapperView, SegmentBean cardData) {
        final BaseData baseData;
        List<BaseData> subItems;
        final BaseData baseData2;
        List<BaseData> subItems2;
        final BaseData baseData3;
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        ColdKnowledgeViewDate coldKnowledgeViewDateSegmentToViewData = ColdKnowledgeHelper.INSTANCE.segmentToViewData(cardData);
        if (coldKnowledgeViewDateSegmentToViewData != null) {
            coldKnowledgeViewDateSegmentToViewData.setSelectedIndex(this.cacheSelectedIndex);
        } else {
            coldKnowledgeViewDateSegmentToViewData = null;
        }
        this.viewDate = coldKnowledgeViewDateSegmentToViewData;
        if (coldKnowledgeViewDateSegmentToViewData == null) {
            return;
        }
        wrapperView.bindViewData(coldKnowledgeViewDateSegmentToViewData);
        List<BaseData> items = cardData.getItems();
        if (items == null || (baseData = (BaseData) CollectionsKt.getOrNull(items, 0)) == null || (subItems = baseData.getSubItems()) == null || (baseData2 = (BaseData) CollectionsKt.getOrNull(subItems, 0)) == null || (subItems2 = baseData.getSubItems()) == null || (baseData3 = (BaseData) CollectionsKt.getOrNull(subItems2, 1)) == null) {
            return;
        }
        wrapperView.getQuestionTextView().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.cold_knowledge.cell.ColdKnowledgeCompositeCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColdKnowledgeCompositeCell.initWrapperView$lambda$1(this.f$0, baseData, view);
            }
        });
        if (!wrapperView.haveQuestion()) {
            handleAccessibilityEvents(wrapperView.getOptionViewA(), baseData2.getTitle(), false);
            handleAccessibilityEvents(wrapperView.getOptionViewB(), baseData3.getTitle(), false);
        }
        wrapperView.getOptionViewA().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.cold_knowledge.cell.ColdKnowledgeCompositeCell$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColdKnowledgeCompositeCell.initWrapperView$lambda$2(wrapperView, this, baseData2, view);
            }
        });
        wrapperView.getOptionViewB().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.cold_knowledge.cell.ColdKnowledgeCompositeCell$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ColdKnowledgeCompositeCell.initWrapperView$lambda$3(wrapperView, this, baseData3, view);
            }
        });
    }

    @Override // com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.dataparser.concrete.ComponentLifecycle
    protected void onRemoved() {
        super.onRemoved();
        this.cacheSelectedIndex = null;
        this.viewDate = null;
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.StructuralCell, com.disney.wdpro.tangram.structure.BaseCell
    public void unbindView(ColdKnowledgeCellView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.unbindView(view);
        ColdKnowledgeViewDate coldKnowledgeViewDate = this.viewDate;
        this.cacheSelectedIndex = coldKnowledgeViewDate != null ? coldKnowledgeViewDate.getSelectedIndex() : null;
        this.viewDate = null;
    }
}
