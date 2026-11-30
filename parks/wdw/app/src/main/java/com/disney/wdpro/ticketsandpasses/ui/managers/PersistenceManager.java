package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.ticketsandpasses.data.EntitlementsDataEvent;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;

/* JADX INFO: loaded from: classes29.dex */
public interface PersistenceManager {
    EntitlementsDataEvent retrieveEntitlementsFromDisk(String str);

    ListOfEntitlementsResponse retrieveEntitlementsFromFlutterDisk(String str);

    void writeEntitlementsToDisk(String str, EntitlementsDataEvent entitlementsDataEvent);
}
