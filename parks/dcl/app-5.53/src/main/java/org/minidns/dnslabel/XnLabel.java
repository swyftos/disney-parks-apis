package org.minidns.dnslabel;

import java.util.Locale;
import org.minidns.idna.MiniDnsIdna;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public abstract class XnLabel extends ReservedLdhLabel {
    protected XnLabel(String str) {
        super(str);
    }

    protected static LdhLabel fromInternal(String str) {
        if (str.equals(MiniDnsIdna.toUnicode(str))) {
            return new FakeALabel(str);
        }
        return new ALabel(str);
    }

    static boolean isXnLabelInternal(String str) {
        return str.substring(0, 2).toLowerCase(Locale.US).equals("xn");
    }
}
