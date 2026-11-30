package com.disney.wdpro.media_player_lib.cache.headers;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class EmptyHeadersInjector implements HeaderInjector {
    @Override // com.disney.wdpro.media_player_lib.cache.headers.HeaderInjector
    public Map addHeaders(String str) {
        return new HashMap();
    }
}
