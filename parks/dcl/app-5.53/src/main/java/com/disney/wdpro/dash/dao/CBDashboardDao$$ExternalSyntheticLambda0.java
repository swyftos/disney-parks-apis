package com.disney.wdpro.dash.dao;

import com.disney.wdpro.dash.couchbase.DocumentDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
