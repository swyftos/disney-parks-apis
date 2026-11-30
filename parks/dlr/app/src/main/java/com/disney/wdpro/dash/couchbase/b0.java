package com.disney.wdpro.dash.couchbase;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface b0<T> extends Serializable {
    List<T> deserialize(ObjectMapper objectMapper, Map<String, Object> map);
}
