package com.allegion.accesssdk;

import com.allegion.accesssdk.enums.AlSdkEnvironment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class BuildConfig {
    public static final String ACCESS_TOKEN = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_FOR_INVALID_CRED = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC_40X = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC_EXT = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NFC_ONLY = "REDACTED_ALLEGION_JWT";
    public static final String ACCESS_TOKEN_NoTour = "REDACTED_ALLEGION_JWT";
    public static final String BUILD_TYPE = "release";
    public static final String CONTROL_DEVICE_SERIAL_NUMBER = "0000000000000000E20000000004D7FC";
    public static final String CTE_DEVICE_SERIAL_NUMBER = "0000000000000000A20000000F15158D";
    public static final boolean DEBUG = false;
    public static final String DEVICE_KEY = "LE/NoTour";
    public static final String DEVICE_KEY_REFERENCE = "device";
    public static final String DEVICE_SIGNATURE = "3044022004bc27bce57dacfd0ee6abf036679d737c34f9ad5dcaf1182328d63be50990c002204c56def805cb2cdac37bf9dc966cf509f1f972257132cd825271d4be1e966204";
    public static final String DIVERSIFIED_KEY_INPUT_REFERENCE = "diversified_key";
    public static final String DIVERSIFIED_KEY_REFERENCE = "diversified";
    public static final String FLAVOR = "qa";
    public static final String ID_TOKEN = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_FOR_INVALID_CRED = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC_40X = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC_EXT = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NFC_ONLY = "REDACTED_ALLEGION_JWT";
    public static final String ID_TOKEN_NoTour = "REDACTED_ALLEGION_JWT";
    public static final String INTEGRATION_ID = "9595819f-c655-e911-b49e-000d3a1027a1";
    public static final String INTEGRATION_ID_NFC = "2dd14b28-dc68-ea11-a94c-281878b96465";
    public static final String INTEGRATION_ID_NFC_40X = "87683abc-dd68-ea11-a94c-2818783a6c90";
    public static final String INTEGRATION_ID_NFC_EXT = "ae201c10-dc68-ea11-a94c-281878b96465";
    public static final String INTEGRATION_ID_NFC_ONLY = "d07c4022-dc68-ea11-a94c-281878b96465";
    public static final String INTEGRATION_ID_NoTour = "8cce7c31-5c42-ea11-a1cc-281878b96465";
    public static final String LE_DEVICE_SERIAL_NUMBER = "0000000000000000F20000000F15160D";
    public static final String LIBRARY_PACKAGE_NAME = "com.allegion.accesssdk";
    public static final String MAA_TOKEN = "Maa ZTBhYjA5ZTQtOTM0Zi1lYjExLTk4ODktMDA1MGYyZTY4Zjc1XzIwMjEtMDEtNVQyMToyMzo0MS45MzRaOjMwNDUwMjIwNzEyNzdjNmUzYWMzMWIwZmNjODFlNjMyNjJhMTAwMDYyNGFhNzRhMzkxMWRkOGExMTY4ZDJhN2Y2MzMxMWI0ODAyMjEwMGRmNzcwMWEyY2M3NDE1YmI4OTk3Mjc0NWM5NmM1NGFmNGIyYzhmNGUwOTgwZWZlNWNkNWQ3NmFjM2QyY2Q1ZTc=";
    public static final String MAH_BASE_URL = "https://api.securewebserv.com/test/mobileaccess/provider";
    public static final String NDE_DEVICE_SERIAL_NUMBER = "0000000000000000A20000000F15158D";
    public static final String PINSET = "sha256/3dmwy492PJdvEXGyeg0t+FIXTP9NESboDD6KnS4pquo=";
    public static final String PINSETKEY = "api.securewebserv.com";
    public static final String RIGHT_ID_FOR_INVALID_CRED = "698a3358-15c5-e911-bcd0-000d3a12a1c2";
    public static final String SESSION_KEY_REFERENCE = "session";
    public static final String SUBSCRIPTION_KEY = "356776b0-c005-4a5e-901a-b3d4d4a4c181";
    public static final String SUB_KEY_INVITEAPI = "0B393C7C4A1D449DBCAE1C125CB1C9BC";
    public static final Map<String, String> DEVICE_SERIAL_NUMBERS = new HashMap<String, String>() { // from class: com.allegion.accesssdk.BuildConfig.1
        {
            put("Control/Dev", "0000000000000000A0E200000004D827");
            put("Control/Prod", "");
            put("NDE", "0000000000000000A20000000F15158D");
            put("CTE", "");
            put("LE", "0000000000000000A0F2000000000357");
            put(BuildConfig.DEVICE_KEY, BuildConfig.LE_DEVICE_SERIAL_NUMBER);
            put("NDE/NoTour", "");
            put("Control/NoTour", "");
            put("CTE/NoTour", "0000000000000000A20000000F15158D");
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
        public static final String FEATURE = "AUTO-ENROLL";
        public static final String NAME = "Library";
        public static final String VERSIONCODE = "4000045";
        public static final String VERSIONNAME = "4.0.45-auto-enroll";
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

    /* JADX INFO: renamed from: com.allegion.accesssdk.BuildConfig$Qa */
    public static final class C1848Qa {
        public static final String APPCENTERAPPID = "0c794fd5-412e-432a-8353-1f5c1bb0e692";
        public static final String BASEACCESSHUBURL = "https://api.securewebserv.com/test/mobileaccess/";
        public static final String BASEAPIMANAGEMENTURL = "https://api.securewebserv.com";
        public static final String NAME = "Qa";
        public static final Boolean TRACKCRASHES = Boolean.TRUE;
    }
}
