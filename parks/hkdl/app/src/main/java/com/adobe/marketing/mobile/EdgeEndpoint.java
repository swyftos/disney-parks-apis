package com.adobe.marketing.mobile;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class EdgeEndpoint {
    private final String a;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.EdgeEndpoint$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EdgeEnvironmentType.values().length];
            a = iArr;
            try {
                iArr[EdgeEnvironmentType.PRE_PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EdgeEnvironmentType.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    enum EdgeEnvironmentType {
        PROD("prod"),
        PRE_PROD("pre-prod"),
        INT("int");

        private static final Map<String, EdgeEnvironmentType> lookup = new HashMap();
        private final String typeName;

        static {
            for (EdgeEnvironmentType edgeEnvironmentType : values()) {
                lookup.put(edgeEnvironmentType.typeName, edgeEnvironmentType);
            }
        }

        EdgeEnvironmentType(String str) {
            this.typeName = str;
        }

        static EdgeEnvironmentType get(String str) {
            EdgeEnvironmentType edgeEnvironmentType;
            return (str == null || (edgeEnvironmentType = lookup.get(str.toLowerCase(Locale.ROOT))) == null) ? PROD : edgeEnvironmentType;
        }
    }

    EdgeEndpoint(EdgeNetworkService.RequestType requestType, String str, String str2, String str3, String str4) {
        String str5;
        StringBuilder sb2 = new StringBuilder();
        EdgeEnvironmentType edgeEnvironmentType = EdgeEnvironmentType.get(str);
        str2 = m.a(str2) ? "edge.adobedc.net" : str2;
        if (m.a(str4)) {
            str5 = "";
        } else {
            str5 = "/" + str4;
        }
        int i = AnonymousClass1.a[edgeEnvironmentType.ordinal()];
        if (i == 1) {
            sb2.append("https://");
            sb2.append(str2);
            sb2.append("/ee-pre-prd");
        } else if (i != 2) {
            sb2.append("https://");
            sb2.append(str2);
            sb2.append("/ee");
        } else {
            sb2.append("https://");
            sb2.append("edge-int.adobedc.net");
            sb2.append("/ee");
        }
        sb2.append(str5);
        if (m.a(str3)) {
            sb2.append("/v1");
            sb2.append("/");
            sb2.append(requestType.type);
        } else {
            sb2.append(str3);
        }
        this.a = sb2.toString();
    }

    String a() {
        return this.a;
    }
}
