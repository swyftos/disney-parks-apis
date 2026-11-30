package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.GetFacilitySettingsResponse;
import com.disney.wdpro.opp.dine.service.model.OppOrderWrapper;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface OppDataStorageManager {

    public static class DeleteDataEvent extends t {
    }

    public static class ReadOrderEvent extends t<OppOrderWrapper> {
    }

    public static class WriteOrderEvent extends t {
    }

    void clearFacilitySettingsCache();

    boolean containsKeyInSharedPreferences(String str);

    @UIEvent
    DeleteDataEvent deleteData();

    GetFacilitySettingsResponse loadFacilitySettings(String str);

    @UIEvent
    ReadOrderEvent readLatestOrder();

    OppOrderWrapper readLatestOrderSynchronously();

    void saveFacilitySettings(String str, GetFacilitySettingsResponse getFacilitySettingsResponse);

    void storeInSharedPreferences(String str);

    WriteOrderEvent writeLatestOrder(OppOrderWrapper oppOrderWrapper);
}
