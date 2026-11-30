package org.chromium.net.impl;

import org.chromium.net.impl.proto.RequestContextConfigOptions;

/* JADX INFO: loaded from: classes10.dex */
public class v1 {
    public static int a(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
            default:
                throw new IllegalArgumentException("No request status found.");
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                return 10;
            case 12:
                return 11;
            case 13:
                return 12;
            case RequestContextConfigOptions.NETWORK_THREAD_PRIORITY_FIELD_NUMBER /* 14 */:
                return 13;
            case RequestContextConfigOptions.PROXY_OPTIONS_FIELD_NUMBER /* 15 */:
                return 14;
        }
    }
}
