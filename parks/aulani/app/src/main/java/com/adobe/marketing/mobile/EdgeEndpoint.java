package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.launch.rulesengine.LaunchRulesEngineConstants;
import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class EdgeEndpoint {
    private final String endpoint;

    enum EdgeEnvironmentType {
        PROD("prod"),
        PRE_PROD("pre-prod"),
        INT(LaunchRulesEngineConstants.Transform.TRANSFORM_TO_INT);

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
            if (str == null) {
                return PROD;
            }
            EdgeEnvironmentType edgeEnvironmentType = lookup.get(str.toLowerCase(Locale.ROOT));
            return edgeEnvironmentType == null ? PROD : edgeEnvironmentType;
        }
    }

    EdgeEndpoint(EdgeNetworkService.RequestType requestType, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        EdgeEnvironmentType edgeEnvironmentType = EdgeEnvironmentType.get(str);
        str2 = StringUtils.isNullOrEmpty(str2) ? "edge.adobedc.net" : str2;
        String str5 = !StringUtils.isNullOrEmpty(str4) ? "/" + str4 : "";
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$EdgeEndpoint$EdgeEnvironmentType[edgeEnvironmentType.ordinal()];
        if (i == 1) {
            sb.append("https://").append(str2).append("/ee-pre-prd");
        } else if (i == 2) {
            sb.append("https://edge-int.adobedc.net/ee");
        } else {
            sb.append("https://").append(str2).append("/ee");
        }
        sb.append(str5);
        if (!StringUtils.isNullOrEmpty(str3)) {
            sb.append(str3);
        } else {
            sb.append("/v1/");
            sb.append(requestType.type);
        }
        this.endpoint = sb.toString();
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.EdgeEndpoint$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$EdgeEndpoint$EdgeEnvironmentType;

        static {
            int[] iArr = new int[EdgeEnvironmentType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$EdgeEndpoint$EdgeEnvironmentType = iArr;
            try {
                iArr[EdgeEnvironmentType.PRE_PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$EdgeEndpoint$EdgeEnvironmentType[EdgeEnvironmentType.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    String getEndpoint() {
        return this.endpoint;
    }
}
