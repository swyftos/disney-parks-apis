package com.disney.wdpro.tangram_ui.legalCard;

import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.dataparser.concrete.Style;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/tangram_ui/legalCard/LegalCardCompositeCell;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/legalCard/LegalCardCompositeCellView;", "<init>", "()V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "getCardStyle", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "LegalCardCellStyle", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LegalCardCompositeCell extends BaseCompositeCellWrapper<LegalCardCompositeCellView> {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/tangram_ui/legalCard/LegalCardCompositeCell$LegalCardCellStyle;", "Lcom/disney/wdpro/tangram/dataparser/concrete/Style;", "<init>", "()V", "defaultMarginTop", "", "getDefaultMarginTop", "()D", "defaultMarginLeft", "getDefaultMarginLeft", "defaultMarginRight", "getDefaultMarginRight", "defaultMarginBottom", "getDefaultMarginBottom", "parseWith", "", "simpleStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class LegalCardCellStyle extends Style {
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

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$2(LegalCardCompositeCell legalCardCompositeCell, TextView textView, LegalCardCompositeCellView legalCardCompositeCellView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        BaseData baseData = new BaseData();
        RouteData routeData = new RouteData(null, null, null, null, null, null, null, null, 255, null);
        routeData.setMethod("deeplink");
        routeData.setOriginalPath(legalCardCompositeCellView.getResources().getString(R.string.icp_record_url));
        baseData.setRouter(routeData);
        Intrinsics.checkNotNull(textView);
        BaseCell.handleClickAndTrackEvents$default(legalCardCompositeCell, textView, baseData, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$5(LegalCardCompositeCell legalCardCompositeCell, TextView textView, LegalCardCompositeCellView legalCardCompositeCellView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        BaseData baseData = new BaseData();
        RouteData routeData = new RouteData(null, null, null, null, null, null, null, null, 255, null);
        routeData.setMethod("deeplink");
        routeData.setOriginalPath(legalCardCompositeCellView.getResources().getString(R.string.public_internet_record_url));
        baseData.setRouter(routeData);
        Intrinsics.checkNotNull(textView);
        BaseCell.handleClickAndTrackEvents$default(legalCardCompositeCell, textView, baseData, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$8(LegalCardCompositeCell legalCardCompositeCell, TextView textView, LegalCardCompositeCellView legalCardCompositeCellView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        BaseData baseData = new BaseData();
        RouteData routeData = new RouteData(null, null, null, null, null, null, null, null, 255, null);
        routeData.setMethod("deeplink");
        routeData.setOriginalPath(legalCardCompositeCellView.getResources().getString(R.string.e_commerce_license_url));
        baseData.setRouter(routeData);
        Intrinsics.checkNotNull(textView);
        BaseCell.handleClickAndTrackEvents$default(legalCardCompositeCell, textView, baseData, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper, com.disney.wdpro.tangram.structure.cell.BaseCompositeCell, com.disney.wdpro.tangram.structure.cell.CardAgency
    public Style getCardStyle() {
        return new LegalCardCellStyle();
    }

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(final LegalCardCompositeCellView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        final TextView textView = (TextView) wrapperView.findViewById(R.id.licenseRecordTextView);
        final TextView textView2 = (TextView) wrapperView.findViewById(R.id.public_internet_record_text_view);
        final TextView textView3 = (TextView) wrapperView.findViewById(R.id.e_commerce_license_text_view);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.legalCard.LegalCardCompositeCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LegalCardCompositeCell.initWrapperView$lambda$2(this.f$0, textView, wrapperView, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.legalCard.LegalCardCompositeCell$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LegalCardCompositeCell.initWrapperView$lambda$5(this.f$0, textView2, wrapperView, view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.legalCard.LegalCardCompositeCell$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LegalCardCompositeCell.initWrapperView$lambda$8(this.f$0, textView3, wrapperView, view);
            }
        });
    }
}
