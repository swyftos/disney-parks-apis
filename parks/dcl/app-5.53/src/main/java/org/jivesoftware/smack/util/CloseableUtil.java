package org.jivesoftware.smack.util;

import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class CloseableUtil {
    public static void maybeClose(Closeable closeable) {
        maybeClose(closeable, null);
    }

    public static void maybeClose(Closeable closeable, Logger logger) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            if (logger != null) {
                logger.log(Level.WARNING, "Could not close " + closeable, (Throwable) e);
            }
        }
    }
}
