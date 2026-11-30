package com.snap.camerakit.internal;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tu extends Handler {
    public static final tu a = new tu();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i;
        int iMin;
        vc0.j(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = dk.a;
        String loggerName = logRecord.getLoggerName();
        vc0.i(loggerName, "record.loggerName");
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i = 5;
        } else {
            i = logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = logRecord.getMessage();
        vc0.i(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        String strSubstring = (String) dk.b.get(loggerName);
        if (strSubstring == null) {
            int length = loggerName.length();
            if (23 <= length) {
                length = 23;
            }
            strSubstring = loggerName.substring(0, length);
            vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        if (Log.isLoggable(strSubstring, i)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length2 = message.length();
            int i2 = 0;
            while (i2 < length2) {
                int iB = rn.b(message, '\n', i2, false, 4);
                if (iB == -1) {
                    iB = length2;
                }
                while (true) {
                    iMin = Math.min(iB, i2 + 4000);
                    String strSubstring2 = message.substring(i2, iMin);
                    vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i, strSubstring, strSubstring2);
                    if (iMin >= iB) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }
}
