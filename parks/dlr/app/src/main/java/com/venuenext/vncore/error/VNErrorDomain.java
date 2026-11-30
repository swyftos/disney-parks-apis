package com.venuenext.vncore.error;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum VNErrorDomain {
    UnknownErrorDomain("unknown"),
    Cart2ValidationDomain("cart2.validation"),
    DisneyErrorDomain("disney"),
    ServerResponseErrorDomain("server.response");

    private String label;

    VNErrorDomain(String str) {
        this.label = str;
    }

    public static VNErrorDomain get(String str) {
        if (Utils.Str.isEmpty(str)) {
            return UnknownErrorDomain;
        }
        for (VNErrorDomain vNErrorDomain : values()) {
            if (vNErrorDomain.getLabel().equals(str)) {
                return vNErrorDomain;
            }
        }
        return UnknownErrorDomain;
    }

    public String getLabel() {
        return this.label;
    }
}
