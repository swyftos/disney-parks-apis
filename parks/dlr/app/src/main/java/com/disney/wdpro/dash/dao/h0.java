package com.disney.wdpro.dash.dao;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final /* synthetic */ class h0 implements com.disney.wdpro.dash.couchbase.b0, Serializable {
    @Override // com.disney.wdpro.dash.couchbase.b0
    public final List deserialize(ObjectMapper objectMapper, Map map) {
        return i0.e(objectMapper, map);
    }
}
