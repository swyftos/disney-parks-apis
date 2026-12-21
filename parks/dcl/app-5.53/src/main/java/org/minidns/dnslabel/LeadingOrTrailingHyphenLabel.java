package org.minidns.dnslabel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public final class LeadingOrTrailingHyphenLabel extends NonLdhLabel {
    protected LeadingOrTrailingHyphenLabel(String str) {
        super(str);
    }

    protected static boolean isLeadingOrTrailingHypenLabelInternal(String str) {
        if (str.isEmpty()) {
            return false;
        }
        return str.charAt(0) == '-' || str.charAt(str.length() - 1) == '-';
    }
}
