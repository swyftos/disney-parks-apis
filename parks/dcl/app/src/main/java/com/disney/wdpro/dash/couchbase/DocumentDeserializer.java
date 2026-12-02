package com.disney.wdpro.dash.couchbase;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface DocumentDeserializer<T> extends Serializable {
    List<T> deserialize(ObjectMapper objectMapper, Map<String, Object> map);
}
