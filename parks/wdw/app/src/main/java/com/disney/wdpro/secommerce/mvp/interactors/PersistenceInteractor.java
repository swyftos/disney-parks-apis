package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsResponseEvent;

/* JADX INFO: loaded from: classes27.dex */
public interface PersistenceInteractor {
    SpecialEventsResponseEvent retrieveSpecialEventsFromDisk(String str);

    void writeSpecialEventsToDisk(String str, SpecialEventsResponseEvent specialEventsResponseEvent);
}
