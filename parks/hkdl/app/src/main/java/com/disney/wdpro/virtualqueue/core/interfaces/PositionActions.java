package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Position;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J&\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/PositionActions;", "", "showLeaveQueue", "", "position", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "showRedeem", APIConstants.JsonKeys.GUESTS, "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "showDirections", NewRelicUtils.ATTRIBUTE_FACILITY_ID, "", "startJoinFlow", "fromMainButton", "", "requestEnableBluetooth", "requestEnableLocation", "requestEnablePushNotifications", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PositionActions {
    void requestEnableBluetooth();

    void requestEnableLocation();

    void requestEnablePushNotifications();

    void showDirections(String facilityId);

    void showLeaveQueue(Position position);

    void showRedeem(Position position, List<LinkedGuest> guests, Queue queue);

    void startJoinFlow(boolean fromMainButton);
}
