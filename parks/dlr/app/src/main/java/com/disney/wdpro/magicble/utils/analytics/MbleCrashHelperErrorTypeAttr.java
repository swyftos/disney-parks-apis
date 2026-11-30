package com.disney.wdpro.magicble.utils.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/magicble/utils/analytics/MbleCrashHelperErrorTypeAttr;", "", "<init>", "()V", "UNKNOWN_ERROR", "", "getUNKNOWN_ERROR", "()Ljava/lang/String;", "TOKEN_LIST_FETCH_ERROR", "getTOKEN_LIST_FETCH_ERROR", "START_ADVERT_ERROR", "getSTART_ADVERT_ERROR", "TOKEN_LIST_SAVE_ERROR", "getTOKEN_LIST_SAVE_ERROR", "BLUETOOTH_NOT_ENABLED_ERROR", "getBLUETOOTH_NOT_ENABLED_ERROR", "START_ADVERTISING_NOT_ALLOWED", "getSTART_ADVERTISING_NOT_ALLOWED", "INVALID_SWID", "getINVALID_SWID", "HTTP_ERROR", "getHTTP_ERROR", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleCrashHelperErrorTypeAttr {

    @NotNull
    public static final MbleCrashHelperErrorTypeAttr INSTANCE = new MbleCrashHelperErrorTypeAttr();

    @NotNull
    private static final String UNKNOWN_ERROR = "unknownError";

    @NotNull
    private static final String TOKEN_LIST_FETCH_ERROR = "tokenListFetchError";

    @NotNull
    private static final String START_ADVERT_ERROR = "startAdvertisingError";

    @NotNull
    private static final String TOKEN_LIST_SAVE_ERROR = "tokenListSaveError";

    @NotNull
    private static final String BLUETOOTH_NOT_ENABLED_ERROR = "bluetoothNotEnabled";

    @NotNull
    private static final String START_ADVERTISING_NOT_ALLOWED = "startAdvertisingNotAllowed";

    @NotNull
    private static final String INVALID_SWID = "invalidSWID";

    @NotNull
    private static final String HTTP_ERROR = "HTTP Error";

    private MbleCrashHelperErrorTypeAttr() {
    }

    @NotNull
    public final String getBLUETOOTH_NOT_ENABLED_ERROR() {
        return BLUETOOTH_NOT_ENABLED_ERROR;
    }

    @NotNull
    public final String getHTTP_ERROR() {
        return HTTP_ERROR;
    }

    @NotNull
    public final String getINVALID_SWID() {
        return INVALID_SWID;
    }

    @NotNull
    public final String getSTART_ADVERTISING_NOT_ALLOWED() {
        return START_ADVERTISING_NOT_ALLOWED;
    }

    @NotNull
    public final String getSTART_ADVERT_ERROR() {
        return START_ADVERT_ERROR;
    }

    @NotNull
    public final String getTOKEN_LIST_FETCH_ERROR() {
        return TOKEN_LIST_FETCH_ERROR;
    }

    @NotNull
    public final String getTOKEN_LIST_SAVE_ERROR() {
        return TOKEN_LIST_SAVE_ERROR;
    }

    @NotNull
    public final String getUNKNOWN_ERROR() {
        return UNKNOWN_ERROR;
    }
}
