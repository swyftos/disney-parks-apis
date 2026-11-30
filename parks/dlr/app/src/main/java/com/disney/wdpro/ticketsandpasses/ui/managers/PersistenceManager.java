package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public interface PersistenceManager {
    EntitlementsDataEvent retrieveEntitlementsFromDisk(String str);

    ListOfEntitlementsResponse retrieveEntitlementsFromFlutterDisk(String str);

    void writeEntitlementsToDisk(String str, EntitlementsDataEvent entitlementsDataEvent);
}
