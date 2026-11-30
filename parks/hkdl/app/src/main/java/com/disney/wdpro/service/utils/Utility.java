package com.disney.wdpro.service.utils;

import com.google.common.base.v;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class Utility {
    private static final String XID_TYPE = ";type=xid";

    private Utility() {
    }

    public static String cleanXid(String str) {
        return v.b(str) ? "" : str.replace(XID_TYPE, "");
    }
}
