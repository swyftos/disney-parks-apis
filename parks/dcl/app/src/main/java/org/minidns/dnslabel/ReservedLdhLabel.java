package org.minidns.dnslabel;

/* JADX INFO: loaded from: classes.dex */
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
