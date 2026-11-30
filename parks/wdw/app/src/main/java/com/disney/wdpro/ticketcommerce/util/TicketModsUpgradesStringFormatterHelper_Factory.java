package com.disney.wdpro.ticketcommerce.util;

import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketModsUpgradesStringFormatterHelper_Factory implements e<TicketModsUpgradesStringFormatterHelper> {
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<TicketModsUpgradesDataManager> ticketModsUpgradesDataManagerProvider;

    private TicketModsUpgradesStringFormatterHelper_Factory(j<CouchbaseResourceManager> jVar, j<TicketModsUpgradesDataManager> jVar2) {
        this.couchbaseResourceManagerProvider = jVar;
        this.ticketModsUpgradesDataManagerProvider = jVar2;
    }

    public static TicketModsUpgradesStringFormatterHelper_Factory create(j<CouchbaseResourceManager> jVar, j<TicketModsUpgradesDataManager> jVar2) {
        return new TicketModsUpgradesStringFormatterHelper_Factory(jVar, jVar2);
    }

    public static TicketModsUpgradesStringFormatterHelper newInstance(CouchbaseResourceManager couchbaseResourceManager, TicketModsUpgradesDataManager ticketModsUpgradesDataManager) {
        return new TicketModsUpgradesStringFormatterHelper(couchbaseResourceManager, ticketModsUpgradesDataManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketModsUpgradesStringFormatterHelper m138get() {
        return newInstance((CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (TicketModsUpgradesDataManager) this.ticketModsUpgradesDataManagerProvider.get());
    }
}
