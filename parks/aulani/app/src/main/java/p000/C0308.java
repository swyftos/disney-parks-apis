package p000;

import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϏκϏϏϏϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0308 {

    /* JADX INFO: renamed from: Я042F042FЯ042F042F042F, reason: contains not printable characters */
    private static final String f969042F042F042F042F042F = C0441.m1559040F040F040F("\\enf\\pbb", (char) (C0419.m1520046D046D046D() ^ 402053520), (char) (C0419.m1520046D046D046D() ^ 402053597));

    /* JADX INFO: renamed from: Я042FЯ042F042F042F042F, reason: contains not printable characters */
    private static final String f970042F042F042F042F042F = C0441.m1557040F040F040F040F("\u001cPJ91>\u0015\r*&a", (char) (C0421.m1523046D046D046D046D() ^ (-2116079617)), (char) (C0419.m1520046D046D046D() ^ 402053550), (char) (C0419.m1520046D046D046D() ^ 402053598));

    /* JADX INFO: renamed from: ЯЯЯ042F042F042F042F, reason: contains not printable characters */
    private static final String f971042F042F042F042F = null;

    private C0308() {
    }

    /* JADX INFO: renamed from: ѕ0455045504550455ѕ0455, reason: contains not printable characters */
    private static void m120704550455045504550455(InterfaceC0583 interfaceC0583, Map<EndpointApiProperty, String> map) {
        if (interfaceC0583 != null) {
            map.put(EndpointApiProperty.OS_VERSION, interfaceC0583.mo2230044504450445());
            map.put(EndpointApiProperty.PUSH_PROVIDER, interfaceC0583.mo220904450445044504450445());
            map.put(EndpointApiProperty.BLE_CAPABILITY, Boolean.toString(interfaceC0583.mo2229044504450445()));
            map.put(EndpointApiProperty.HCE_CAPABILITY, Boolean.toString(interfaceC0583.mo2219044504450445()));
            map.put(EndpointApiProperty.NFC_CAPABILITY, Boolean.toString(Boolean.FALSE.booleanValue()));
            map.put(EndpointApiProperty.OPEN_MOBILE_API, interfaceC0583.mo22230445044504450445());
            map.put(EndpointApiProperty.DEVICE_MANUFACTURER, interfaceC0583.mo222004450445());
            map.put(EndpointApiProperty.DEVICE_MODEL, interfaceC0583.mo222704450445());
            map.put(EndpointApiProperty.SIM_OPERATOR, interfaceC0583.mo223404450445());
            map.put(EndpointApiProperty.ROOT_DETECTED, Boolean.toString(interfaceC0583.mo22170445044504450445()));
            map.put(EndpointApiProperty.MOBILE_SDK_VERSION, interfaceC0583.mo22140445044504450445());
            map.put(EndpointApiProperty.ACCESS_TOKEN, interfaceC0583.mo2224044504450445());
        }
    }

    /* JADX INFO: renamed from: ѕ0455ѕ04550455ѕ0455, reason: contains not printable characters */
    private static void m12080455045504550455(ApiConfiguration apiConfiguration, Map<EndpointApiProperty, String> map) {
        map.put(EndpointApiProperty.APPLICATION_VERSION, apiConfiguration.applicationDescription());
        map.put(EndpointApiProperty.APPLICATION_ID, apiConfiguration.applicationId());
        map.put(EndpointApiProperty.APP_ID_FOR_NOTIFICATION, apiConfiguration.appIdForNotification());
    }

    /* JADX INFO: renamed from: ѕ0455ѕѕѕ04550455, reason: contains not printable characters */
    public static Map<EndpointApiProperty, String> m1209045504550455(EndpointInfo endpointInfo, InterfaceC0583 interfaceC0583, ApiConfiguration apiConfiguration, ApplicationProperty[] applicationPropertyArr) {
        TreeMap treeMap = new TreeMap();
        m12080455045504550455(apiConfiguration, treeMap);
        m12100455045504550455(applicationPropertyArr, treeMap);
        m120704550455045504550455(interfaceC0583, treeMap);
        m1212045504550455(endpointInfo, treeMap);
        m121304550455(treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: ѕѕ045504550455ѕ0455, reason: contains not printable characters */
    private static void m12100455045504550455(ApplicationProperty[] applicationPropertyArr, Map<EndpointApiProperty, String> map) {
        if (applicationPropertyArr != null) {
            for (ApplicationProperty applicationProperty : applicationPropertyArr) {
                if (applicationProperty.key() == ApplicationProperty.Key.PUSH_ID) {
                    map.put(EndpointApiProperty.PUSH_ID, applicationProperty.value());
                }
            }
        }
    }

    /* JADX INFO: renamed from: ѕѕ0455ѕѕ04550455, reason: contains not printable characters */
    public static Map<EndpointApiProperty, String> m1211045504550455(C0074 c0074, ApplicationProperty... applicationPropertyArr) {
        return m1209045504550455(c0074.m5810401(), c0074.m58304550455045504550455(), c0074.m5840455045504550455(), applicationPropertyArr);
    }

    /* JADX INFO: renamed from: ѕѕѕ04550455ѕ0455, reason: contains not printable characters */
    private static void m1212045504550455(EndpointInfo endpointInfo, Map<EndpointApiProperty, String> map) {
        if (endpointInfo != null) {
            map.put(EndpointApiProperty.HASH_ALG, String.valueOf((int) endpointInfo.getHashAlgorithm().algorithmId()));
            map.put(EndpointApiProperty.ENC_ALG, String.valueOf((int) endpointInfo.getEncryptionAlgorithm().algorithmId()));
            map.put(EndpointApiProperty.FILE_SYSTEM_SIZE, endpointInfo.getAllocatedFileSystemSize());
            map.put(EndpointApiProperty.SEOS_VERSION, endpointInfo.getEndpointAppVersion());
            map.put(EndpointApiProperty.TOOLS_VERSION, endpointInfo.getToolsVersion());
            map.put(EndpointApiProperty.FILE_SYSTEM_VERSION, endpointInfo.getFileSystemVersion());
            if (!endpointInfo.isPersonalized()) {
                map.put(EndpointApiProperty.SNMP_USERNAME, endpointInfo.getUsername());
            }
            if (endpointInfo.getSeosId() == null || endpointInfo.getSeosId().equals(C0441.m1557040F040F040F040F("o", (char) (C0420.m1522046D046D() ^ 831682879), (char) (C0418.m1516046D046D046D() ^ 1672317667), (char) (C0420.m1522046D046D() ^ 831682823)))) {
                return;
            }
            map.put(EndpointApiProperty.ENDPOINT_ID, endpointInfo.getSeosId());
        }
    }

    /* JADX INFO: renamed from: ѕѕѕѕѕ04550455, reason: contains not printable characters */
    private static void m121304550455(Map<EndpointApiProperty, String> map) {
        map.put(EndpointApiProperty.SECURE_ELEMENT_TYPE, C0441.m1557040F040F040F040F("CLUMCWII", (char) (C0421.m1523046D046D046D046D() ^ (-2116079711)), (char) (C0418.m1516046D046D046D() ^ 1672317516), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        map.put(EndpointApiProperty.SSD_DIVERSIFICATION_DATA, f971042F042F042F042F);
        map.put(EndpointApiProperty.SECURE_ELEMENT_ISSUER_ID, C0441.m1557040F040F040F040F("'q.}ec\u000b\u0007F=E", (char) (C0420.m1522046D046D() ^ 831682965), (char) (C0420.m1522046D046D() ^ 831683044), (char) (C0420.m1522046D046D() ^ 831682821)));
    }
}
