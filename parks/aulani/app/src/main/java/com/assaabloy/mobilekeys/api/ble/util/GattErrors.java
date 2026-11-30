package com.assaabloy.mobilekeys.api.ble.util;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class GattErrors {
    public static final int GATT_CONN_L2C_FAILURE = 1;
    public static final int GATT_CONN_TERMINATE_PEER_USER = 19;
    public static final int GATT_CONN_TIMEOUT = 8;
    public static final int GATT_ERROR = 133;
    public static final int GATT_GENERAL_ERROR = 133;

    private GattErrors() {
    }

    public static String connectionPriorityToString(int i) {
        if (i == 0) {
            return "balanced";
        }
        if (i != 1) {
            return i != 2 ? AnalyticsConstants.ANALYTICS_REQUEST_PRIVACY_MODE_UNKNOWN : "low power";
        }
        return "high";
    }

    public static String connectionStateToString(int i) {
        if (i == 0) {
            return "Disconnected";
        }
        if (i == 1) {
            return "Connecting";
        }
        if (i != 2) {
            return i != 3 ? "Unknown" : "Disconnecting";
        }
        return "Connected";
    }

    public static String gattConnectionStatusToMessage(int i) {
        String str = String.format("Unknown connection status cause: %d / 0x%08X", Integer.valueOf(i), Integer.valueOf(i));
        if (i == 0) {
            return "GATT Success - The GATT connection completed successfully";
        }
        if (i == 1) {
            return String.format("%d / 0x%08X - Connection: L2CAP failure", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i == 8) {
            return String.format("%d / 0x%08X - Connection: timeout", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i == 19) {
            return String.format("%d / 0x%08X - Connection: terminate peer user", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i == 22) {
            return String.format("%d / 0x%08X - Connection: terminate local host", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i == 34) {
            return String.format("%d / 0x%08X - Connection: link manager protocol timeout", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i == 62) {
            return String.format("%d / 0x%08X - Connection: fail to establish", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i != 133) {
            return i != 256 ? str : String.format("%d / 0x%08X - Connection: cancel ", Integer.valueOf(i), Integer.valueOf(i));
        }
        return String.format("%d / 0x%08X - Connection: General GATT Error", Integer.valueOf(i), Integer.valueOf(i));
    }

    public static String gattStatusToMessage(int i) {
        String str = String.format("Unknown cause: %d / 0x%08X", Integer.valueOf(i), Integer.valueOf(i));
        if (i == 255) {
            return String.format("%d / 0x%08X - Service discovery not started", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i == 257) {
            return String.format("%d / 0x%08X - The GATT operation failed, errors other than the above", Integer.valueOf(i), Integer.valueOf(i));
        }
        if (i == 511) {
            return String.format("%d / 0x%08X - Value out of range", Integer.valueOf(i), Integer.valueOf(i));
        }
        switch (i) {
            case 0:
                return "GATT Success - The GATT operation completed successfully";
            case 1:
                return String.format("%d / 0x%08X - Invalid handle", Integer.valueOf(i), Integer.valueOf(i));
            case 2:
                return String.format("%d / 0x%08X - GATT read operation is not permitted", Integer.valueOf(i), Integer.valueOf(i));
            case 3:
                return String.format("%d / 0x%08X - GATT write operation is not permitted", Integer.valueOf(i), Integer.valueOf(i));
            case 4:
                return String.format("%d / 0x%08X - Invalid protocol data unit", Integer.valueOf(i), Integer.valueOf(i));
            case 5:
                return String.format("%d / 0x%08X - Insufficient authentication for a given operation", Integer.valueOf(i), Integer.valueOf(i));
            case 6:
                return String.format("%d / 0x%08X - The given request is not supported", Integer.valueOf(i), Integer.valueOf(i));
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                return String.format("%d / 0x%08X - The read or write operation was requested with an invalid offset", Integer.valueOf(i), Integer.valueOf(i));
            case 8:
                return String.format("%d / 0x%08X - Insufficient authorization", Integer.valueOf(i), Integer.valueOf(i));
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
                return String.format("%d / 0x%08X - Prepare queue full", Integer.valueOf(i), Integer.valueOf(i));
            case 10:
                return String.format("%d / 0x%08X - Not found", Integer.valueOf(i), Integer.valueOf(i));
            case 11:
                return String.format("%d / 0x%08X - Not long", Integer.valueOf(i), Integer.valueOf(i));
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                return String.format("%d / 0x%08X - Insufficient key size", Integer.valueOf(i), Integer.valueOf(i));
            case 13:
                return String.format("%d / 0x%08X - The write operation exceeds the maximum length of the attribute", Integer.valueOf(i), Integer.valueOf(i));
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                return String.format("%d / 0x%08X - Error unlikely", Integer.valueOf(i), Integer.valueOf(i));
            case 15:
                return String.format("%d / 0x%08X - Insufficient encryption for a given operation", Integer.valueOf(i), Integer.valueOf(i));
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
                return String.format("%d / 0x%08X - Unsupported group type", Integer.valueOf(i), Integer.valueOf(i));
            case OTResponseCode.FETCH_API_FAILED /* 17 */:
                return String.format("%d / 0x%08X - Insufficient resource", Integer.valueOf(i), Integer.valueOf(i));
            default:
                switch (i) {
                    case 128:
                        return String.format("%d / 0x%08X - No resources", Integer.valueOf(i), Integer.valueOf(i));
                    case 129:
                        return String.format("%d / 0x%08X - Internal error", Integer.valueOf(i), Integer.valueOf(i));
                    case 130:
                        return String.format("%d / 0x%08X - Wrong state", Integer.valueOf(i), Integer.valueOf(i));
                    case 131:
                        return String.format("%d / 0x%08X - Database full", Integer.valueOf(i), Integer.valueOf(i));
                    case 132:
                        return String.format("%d / 0x%08X - Busy", Integer.valueOf(i), Integer.valueOf(i));
                    case 133:
                        return String.format("%d / 0x%08X - General GATT Error", Integer.valueOf(i), Integer.valueOf(i));
                    case 134:
                        return String.format("%d / 0x%08X - Command started", Integer.valueOf(i), Integer.valueOf(i));
                    case 135:
                        return String.format("%d / 0x%08X - Illegal parameter", Integer.valueOf(i), Integer.valueOf(i));
                    case 136:
                        return String.format("%d / 0x%08X - Pending", Integer.valueOf(i), Integer.valueOf(i));
                    case 137:
                        return String.format("%d / 0x%08X - Authentication failure", Integer.valueOf(i), Integer.valueOf(i));
                    case 138:
                        return String.format("%d / 0x%08X - More", Integer.valueOf(i), Integer.valueOf(i));
                    case 139:
                        return String.format("%d / 0x%08X - Invalid configuration", Integer.valueOf(i), Integer.valueOf(i));
                    case 140:
                        return String.format("%d / 0x%08X - Service started", Integer.valueOf(i), Integer.valueOf(i));
                    case 141:
                        return String.format("%d / 0x%08X - Encrypted no man in the middle", Integer.valueOf(i), Integer.valueOf(i));
                    case 142:
                        return String.format("%d / 0x%08X - Not encrypted", Integer.valueOf(i), Integer.valueOf(i));
                    case 143:
                        return String.format("%d / 0x%08X - The remote device connection is congested", Integer.valueOf(i), Integer.valueOf(i));
                    default:
                        return str;
                }
        }
    }
}
