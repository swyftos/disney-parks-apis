package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.facilityui.model.TodayPlanResponse;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H'¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/MyPlanManager;", "", "cellTodayPlanService", "Lcom/disney/wdpro/facilityui/manager/MyPlanManager$ToDayPlanEvent;", "ToDayPlanEvent", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MyPlanManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/MyPlanManager$ToDayPlanEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/facilityui/model/TodayPlanResponse;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ToDayPlanEvent extends ResponseEvent<TodayPlanResponse> {
    }

    @UIEvent
    ToDayPlanEvent cellTodayPlanService();
}
