package com.disney.wdpro.dash.dao;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final /* synthetic */ class o implements com.disney.wdpro.dash.couchbase.b0, Serializable {
    public final /* synthetic */ p a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o(p pVar, boolean z, boolean z2) {
        this.a = pVar;
        this.b = z;
        this.c = z2;
    }

    @Override // com.disney.wdpro.dash.couchbase.b0
    public final List deserialize(ObjectMapper objectMapper, Map map) {
        return p.k(this.a, this.b, this.c, objectMapper, map);
    }
}
