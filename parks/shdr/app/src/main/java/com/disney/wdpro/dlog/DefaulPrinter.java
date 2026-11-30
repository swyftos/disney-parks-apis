package com.disney.wdpro.dlog;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DefaulPrinter implements LogPrinter {
    private static final Logger LOGGER = Logger.getLogger(DefaulPrinter.class.getName());

    @Override // com.disney.wdpro.dlog.LogPrinter
    public int getLoggingLevel() {
        throw new UnsupportedOperationException("getLoggingLevel is not supported in this implementation.");
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public boolean isDebugEnabled() {
        return LOGGER.isLoggable(Level.FINER);
    }

    @Override // com.disney.wdpro.dlog.LogPrinter
    public void setLoggingLevel(int i) {
        throw new UnsupportedOperationException("This implementation uses stabdard java Logger and should not be configured in runtime.");
    }
}
