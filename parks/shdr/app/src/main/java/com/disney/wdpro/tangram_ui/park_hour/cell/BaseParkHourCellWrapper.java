package com.disney.wdpro.tangram_ui.park_hour.cell;

import android.view.View;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram_ui.basicCell.BaseCompositeCellWrapper;
import com.disney.wdpro.tangram_ui.park_hour.view.ParkHourView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H&¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram_ui/park_hour/cell/BaseParkHourCellWrapper;", "Lcom/disney/wdpro/tangram_ui/basicCell/BaseCompositeCellWrapper;", "Lcom/disney/wdpro/tangram_ui/park_hour/view/ParkHourView;", "<init>", "()V", "initWrapperView", "", "wrapperView", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "initParkHour", "view", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseParkHourCellWrapper extends BaseCompositeCellWrapper<ParkHourView> {
    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initWrapperView$lambda$2$lambda$1$lambda$0(BaseData baseData, Ref$ObjectRef ref$ObjectRef, BaseParkHourCellWrapper baseParkHourCellWrapper, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (baseData.getRouter() != null) {
            ref$ObjectRef.element = baseData;
        }
        Intrinsics.checkNotNull(view);
        BaseCell.handleClickAndTrackEvents$default(baseParkHourCellWrapper, view, (BaseData) ref$ObjectRef.element, 0, 4, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public abstract void initParkHour(ParkHourView view);

    @Override // com.disney.wdpro.tangram.structure.cell.BaseCompositeCell
    public void initWrapperView(ParkHourView wrapperView, SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(wrapperView, "wrapperView");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        initParkHour(wrapperView);
        List<BaseData> items = cardData.getItems();
        if (items != null && items.size() > 0) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = cardData;
            final BaseData baseData = items.get(0);
            wrapperView.setCalendarData(baseData);
            wrapperView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.tangram_ui.park_hour.cell.BaseParkHourCellWrapper$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseParkHourCellWrapper.initWrapperView$lambda$2$lambda$1$lambda$0(baseData, ref$ObjectRef, this, view);
                }
            });
        }
        handleTrackEvents(wrapperView, cardData, TrackEventsSupport.TrackType.STATE);
    }
}
