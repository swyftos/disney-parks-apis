package com.disney.wdpro.dash.dao;

import com.disney.wdpro.dash.couchbase.DocumentDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final /* synthetic */ class CBDashboardDao$$ExternalSyntheticLambda0 implements DocumentDeserializer, Serializable {
    public final /* synthetic */ CBDashboardDao f$0;

    public /* synthetic */ CBDashboardDao$$ExternalSyntheticLambda0(CBDashboardDao cBDashboardDao) {
        this.f$0 = cBDashboardDao;
    }

    @Override // com.disney.wdpro.dash.couchbase.DocumentDeserializer
    public final List deserialize(ObjectMapper objectMapper, Map map) {
        return CBDashboardDao.isOnPropertyByDefault$lambda$2(this.f$0, objectMapper, map);
    }
}
