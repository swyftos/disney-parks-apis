package com.disney.wdpro.dlog;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableBiMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AndroidPrinter implements LogPrinter {
    private static final BiMap<Integer, String> LEVELS;
    private int minimumLogLevel = 2;

    static {
        HashBiMap hashBiMapCreate = HashBiMap.create();
        hashBiMapCreate.put(7, "ASSERT");
        hashBiMapCreate.put(3, "DEBUG");
        hashBiMapCreate.put(6, "ERROR");
        hashBiMapCreate.put(4, "INFO");
        hashBiMapCreate.put(2, "VERBOSE");
        hashBiMapCreate.put(5, "WARN");
        LEVELS = ImmutableBiMap.copyOf((Map) hashBiMapCreate);
    }

    AndroidPrinter() {
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int getLoggingLevel() {
        return this.minimumLogLevel;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public boolean isDebugEnabled() {
        return getLoggingLevel() <= 3;
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public void setLoggingLevel(int i) {
        this.minimumLogLevel = i;
    }
}
