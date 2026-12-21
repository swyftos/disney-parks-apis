package org.minidns.dnslabel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class ReservedLdhLabel extends LdhLabel {
    protected ReservedLdhLabel(String str) {
        super(str);
    }

    public static boolean isReservedLdhLabel(String str) {
        if (LdhLabel.isLdhLabel(str)) {
            return isReservedLdhLabelInternal(str);
        }
        return false;
    }

    static boolean isReservedLdhLabelInternal(String str) {
        return str.length() >= 4 && str.charAt(2) == '-' && str.charAt(3) == '-';
    }
}
