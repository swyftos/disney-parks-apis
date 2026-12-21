package com.allegion.accesssdk;

import com.allegion.accesssdk.enums.AlSdkEnvironment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class BuildConfig {
    public static final String ACCESS_TOKEN = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_FOR_INVALID_CRED = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC_40X = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC_EXT = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC_ONLY = "REDACTED_ALLEGION_JWT";
    public static final String BUILD_TYPE = "release";
    public static final String CONTROL_DEVICE_SERIAL_NUMBER = "0000000000000000E20000000004D7E8";
    public static final String CTE_DEVICE_SERIAL_NUMBER = "00000000000000005000000000004D85";
    public static final boolean DEBUG = false;
    public static final String DEVICE_KEY = "Control/NoTour";
    public static final String DEVICE_KEY_REFERENCE = "device";
    public static final String DEVICE_SIGNATURE = "REDACTED_ALLEGION_VALUE";
    public static final String DIVERSIFIED_KEY_INPUT_REFERENCE = "diversified_key";
    public static final String DIVERSIFIED_KEY_REFERENCE = "diversified";
    public static final String FIRST_SERIAL_NUMBER = "0000000000000000E20000000004D7E8";
    public static final String FLAVOR = "prod";
    public static final String ID_TOKEN = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_FOR_INVALID_CRED = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC_40X = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC_EXT = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC_ONLY = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_WITH_INTEGRATION_ID = "REDACTED_ALLEGION_JWT";
    public static final String INTEGRATION_ID = "8B0EF729-DF9D-E911-ABC4-0003FFFF52B8";
    public static final String INTEGRATION_ID_NFC = "7637d482-dd68-ea11-a94c-501ac53c65f1";
    public static final String INTEGRATION_ID_NFC_40X = "87683abc-dd68-ea11-a94c-2818783a6c90";
    public static final String INTEGRATION_ID_NFC_EXT = "1f403687-dc68-ea11-a94c-501ac53c65f1";
    public static final String INTEGRATION_ID_NFC_ONLY = "c81ce1a0-dc68-ea11-a94c-501ac53c65f1";
    public static final String LE_DEVICE_SERIAL_NUMBER = "0000000000000000F20000000F1541CD";
    public static final String LIBRARY_PACKAGE_NAME = "com.allegion.accesssdk";
    public static final String MAA_TOKEN = "Maa RDlEQzI3NjctODJEMy1FQjExLUE3QUQtMDAxNTVENDNCODc3XzIwMjEtMDYtMjJUMTg6NTE6MDVaOjMwNDUwMjIxMDA4MmJkODU2ODAwNTNmODA1MTJhOWY0ZjdjMjBjY2IwNTkxOGU3MTM3NGRlYTQ2YThlZDZjYWZkNmM3ZDk4ZmIyMDIyMDVhMmQwOTY0OWMzMWIwYTVlNDI5NmQ5ZTMzNTNhNzdjNzUwN2JkN2JlZGNkZTVmMzdmZTY2N2EyOTkzY2ZlOTc=";
    public static final String MAH_BASE_URL = "https://api.allegion.com/mobileaccess/provider";
    public static final String NDE_DEVICE_SERIAL_NUMBER = "0000000000000000A20000000F170996";
    public static final String PINSET = "REDACTED_ALLEGION_VALUE";
    public static final String PINSETKEY = "api.allegion.com";
    public static final String RESTRICTIVE_PAYLOAD_ACCESS_TOKEN = "REDACTED_ALLEGION_JWT";
    public static final String RESTRICTIVE_PAYLOAD_DEVICE_KEY_FAILURE = "0000000000000000E20000000004D7E8";
    public static final String RESTRICTIVE_PAYLOAD_DEVICE_KEY_SUCCESS = "0000000000000000A20000000F170996";
    public static final String RESTRICTIVE_PAYLOAD_ID_TOKEN = "REDACTED_ALLEGION_JWT";
    public static final String RESTRICTIVE_RIGHT_ID = "149f5542-2767-ee11-9937-000d3a544ae2";
    public static final String RIGHT_ID = "f5a543af-8c5e-ee11-9937-000d3a544ae2";
    public static final String RIGHT_ID_FOR_INVALID_CRED = "823baf02-9747-ea11-a1cc-501ac53c87b4";
    public static final String SECONDARY_ID_TOKEN = "REDACTED_ALLEGION_JWT";
    public static final String SECONDARY_INTEGRATION_ID = "8B0EF729-DF9D-E911-ABC4-0003FFFF52B8";
    public static final String SECOND_SERIAL_NUMBER = "0000000000000000A20000000F170996";
    public static final String SESSION_KEY_REFERENCE = "session";
    public static final String SUBSCRIPTION_KEY = "da0f6527-3957-49d6-a000-f008ec1233bb";
    public static final String SUB_KEY_INVITEAPI = "9b1a9d918cb1478886d3112782e0e82f";
    public static final Map<String, String> DEVICE_SERIAL_NUMBERS = new HashMap<String, String>() { // from class: com.allegion.accesssdk.BuildConfig.1
        {
            put("Control/Dev", "");
            put("Control/Prod", "");
            put("NDE", "");
            put("CTE", "");
            put("LE", "");
            put("LE/NoTour", "0000000000000000f20000000f1541cd");
            put("NDE/NoTour", "0000000000000000a20000000f154cd3");
            put(BuildConfig.DEVICE_KEY, "0000000000000000e200000000089763");
            put("CTE/NoTour", "");
        }
    };
    public static final AlSdkEnvironment ENV = AlSdkEnvironment.PRODUCTION;

    public static final class Beta {
        public static final String APPCENTERAPPID = "fceae2c7-ff7c-46f3-926d-8c569eefd023";
        public static final String BASEACCESSHUBURL = "https://api.securewebserv.com/mobileaccess/";
        public static final String BASEAPIMANAGEMENTURL = "https://api.securewebserv.com";
        public static final String NAME = "Beta";
        public static final Boolean TRACKCRASHES = Boolean.TRUE;
    }

    public static final class Dev {
        public static final String APPCENTERAPPID = "2c3cc2c1-f595-47fc-a9c9-b363ecce2277";
        public static final String BASEACCESSHUBURL = "https://api.securewebserv.com/dev/mobileaccess/";
        public static final String BASEAPIMANAGEMENTURL = "https://api.securewebserv.com";
        public static final String NAME = "Dev";
        public static final Boolean TRACKCRASHES = Boolean.TRUE;
    }

    public static final class Library {
        public static final String CONNECTEDTESTSUITE = "medium";
        public static final String FEATURE = null;
        public static final String NAME = "Library";
        public static final String VERSIONCODE = "5000001";
        public static final String VERSIONNAME = "5.0.7.1";
    }

    public static final class Pilot {
        public static final String APPCENTERAPPID = "57cbd1b5-a29d-47fb-b2ca-32e403bc0158";
        public static final String BASEACCESSHUBURL = "https://api.allegion.com/pilot/mobileaccess/";
        public static final String BASEAPIMANAGEMENTURL = "https://api.allegion.com/";
        public static final String NAME = "Pilot";
        public static final Boolean TRACKCRASHES = Boolean.TRUE;
    }

    public static final class Production {
        public static final String APPCENTERAPPID = "950dca8e-074c-422e-9803-c23054b336e6";
        public static final String BASEACCESSHUBURL = "https://api.allegion.com/mobileaccess/";
        public static final String BASEAPIMANAGEMENTURL = "https://api.allegion.com/";
        public static final String NAME = "Production";
        public static final Boolean TRACKCRASHES = Boolean.FALSE;
    }

    public static final class Qa {
        public static final String APPCENTERAPPID = "0c794fd5-412e-432a-8353-1f5c1bb0e692";
        public static final String BASEACCESSHUBURL = "https://api.securewebserv.com/test/mobileaccess/";
        public static final String BASEAPIMANAGEMENTURL = "https://api.securewebserv.com";
        public static final String NAME = "Qa";
        public static final Boolean TRACKCRASHES = Boolean.TRUE;
    }
}
