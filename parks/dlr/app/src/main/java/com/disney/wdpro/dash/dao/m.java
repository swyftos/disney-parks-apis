package com.disney.wdpro.dash.dao;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final /* synthetic */ class m implements com.disney.wdpro.dash.couchbase.b0, Serializable {
    public final /* synthetic */ p a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;

    public /* synthetic */ m(p pVar, boolean z, boolean z2, String str) {
        this.a = pVar;
        this.b = z;
        this.c = z2;
        this.d = str;
    }

    @Override // com.disney.wdpro.dash.couchbase.b0
    public final List deserialize(ObjectMapper objectMapper, Map map) {
        return p.j(this.a, this.b, this.c, this.d, objectMapper, map);
    }
}
