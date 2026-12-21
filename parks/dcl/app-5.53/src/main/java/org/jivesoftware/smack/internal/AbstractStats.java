package org.jivesoftware.smack.internal;

import java.io.IOException;
import org.jivesoftware.smack.util.ExtendedAppendable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class AbstractStats {
    private transient String toStringCache;

    public abstract void appendStatsTo(ExtendedAppendable extendedAppendable) throws IOException;

    public final void appendStatsTo(Appendable appendable) throws IOException {
        appendStatsTo(new ExtendedAppendable(appendable));
    }

    public final String toString() {
        String str = this.toStringCache;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        try {
            appendStatsTo(sb);
            String string = sb.toString();
            this.toStringCache = string;
            return string;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
