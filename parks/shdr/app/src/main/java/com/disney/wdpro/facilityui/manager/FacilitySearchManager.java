package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.facilityui.model.FacilitySearchHotWordResponse;
import com.disney.wdpro.facilityui.model.FacilitySearchListResponse;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\n\u000bJ\b\u0010\u0002\u001a\u00020\u0003H'J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H'J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H'¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager;", "", "getSearchHotWord", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchHotWordResponseEvent;", "businessType", "", "getSearchList", "Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchListResponseEvent;", "query", "planDate", "FacilitySearchHotWordResponseEvent", "FacilitySearchListResponseEvent", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FacilitySearchManager {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchHotWordResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/facilityui/model/FacilitySearchHotWordResponse;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class FacilitySearchHotWordResponseEvent extends ResponseEvent<FacilitySearchHotWordResponse> {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FacilitySearchManager$FacilitySearchListResponseEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "Lcom/disney/wdpro/facilityui/model/FacilitySearchListResponse;", "<init>", "()V", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class FacilitySearchListResponseEvent extends ResponseEvent<FacilitySearchListResponse> {
    }

    @UIEvent
    FacilitySearchHotWordResponseEvent getSearchHotWord();

    @UIEvent
    FacilitySearchHotWordResponseEvent getSearchHotWord(String businessType);

    @UIEvent
    FacilitySearchListResponseEvent getSearchList(String query);

    @UIEvent
    FacilitySearchListResponseEvent getSearchList(String businessType, String query, String planDate);
}
