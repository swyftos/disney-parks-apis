package com.disney.wdpro.facilityui.activities.dcs.manager;

import com.disney.wdpro.facilityui.activities.FinderDetailMapActivity;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H'J\u001c\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005H'¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManager;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "fetchDCSFacilityInfo", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityResponseEvent;", FinderDetailMapActivity.EXTRA_KEY_PRODUCT_TYPE_ID, "", FinderDetailMapActivity.EXTRA_KEY_PACKAGE_ID, "fetchDCSAccessFacility", "Lcom/disney/wdpro/facilityui/activities/dcs/manager/DCSServiceManagerImpl$DCSFacilityAccessResponseEvent;", "type", UIProperty.action_value, "fetchDCSAccessFacilityNew", "skuValue", RtspHeaders.DATE, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DCSServiceManager extends CacheContextModifier<DCSServiceManager> {
    @UIEvent
    DCSServiceManagerImpl.DCSFacilityAccessResponseEvent fetchDCSAccessFacility(String type, String value);

    @UIEvent
    DCSServiceManagerImpl.DCSFacilityAccessResponseEvent fetchDCSAccessFacilityNew(String skuValue, String date);

    @UIEvent
    DCSServiceManagerImpl.DCSFacilityResponseEvent fetchDCSFacilityInfo(String productTypeID, String packageID);
}
