package com.disney.wdpro.service.utils;

import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class Utility {
    private static final String XID_TYPE = ";type=xid";

    private Utility() {
    }

    public static String cleanXid(String str) {
        return y.b(str) ? "" : str.replace(XID_TYPE, "");
    }
}
