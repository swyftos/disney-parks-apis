package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import com.disney.wdpro.dlr.settings.DLRCouchbaseDBName;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class q6 {
    @Singleton
    protected yn.n a(com.disney.wdpro.dash.couchbase.m mVar) {
        return new com.disney.wdpro.dash.dao.z(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.FEATURE_MENU);
    }

    @Singleton
    protected yn.y b(com.disney.wdpro.dash.couchbase.m mVar) {
        return new com.disney.wdpro.dash.dao.f0(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.LINK_TO_ACCOUNT_CHANNEL);
    }

    @Singleton
    public d40.a c(com.disney.wdpro.dlr.j jVar) {
        return jVar;
    }

    @Singleton
    com.disney.wdpro.park.morescreen.e d(com.disney.wdpro.park.morescreen.f fVar) {
        return fVar;
    }
}
