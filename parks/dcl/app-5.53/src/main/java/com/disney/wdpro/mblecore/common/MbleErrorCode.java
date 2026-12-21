package com.disney.wdpro.mblecore.common;

import kotlin.Metadata;

/* JADX INFO: compiled from: MbleErrorCode.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/common/MbleErrorCode;", "", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MbleErrorCode {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MbleErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mblecore/common/MbleErrorCode$Companion;", "", "<init>", "()V", "MBLE_BLUETOOTH_NOT_ENABLED_ERROR", "", "getMBLE_BLUETOOTH_NOT_ENABLED_ERROR", "()I", "MBLE_TOKEN_NOT_FETCHED_ERROR", "getMBLE_TOKEN_NOT_FETCHED_ERROR", "MBLE_ADVERTISING_FAILED_ERROR", "getMBLE_ADVERTISING_FAILED_ERROR", "MBLE_ADVERTISING_NO_DATA_ERROR", "getMBLE_ADVERTISING_NO_DATA_ERROR", "MBLE_START_ADVERTISING_NOT_ALLOWED_ERROR", "getMBLE_START_ADVERTISING_NOT_ALLOWED_ERROR", "MBLE_INVALID_SWID_ERROR", "getMBLE_INVALID_SWID_ERROR", "MBLE_TOKEN_NOT_SAVED_ERROR", "getMBLE_TOKEN_NOT_SAVED_ERROR", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private static final int MBLE_BLUETOOTH_NOT_ENABLED_ERROR = 0;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int MBLE_TOKEN_NOT_FETCHED_ERROR = 2;
        private static final int MBLE_ADVERTISING_FAILED_ERROR = 3;
        private static final int MBLE_ADVERTISING_NO_DATA_ERROR = 4;
        private static final int MBLE_START_ADVERTISING_NOT_ALLOWED_ERROR = 5;
        private static final int MBLE_INVALID_SWID_ERROR = 6;
        private static final int MBLE_TOKEN_NOT_SAVED_ERROR = 20;

        private Companion() {
        }

        public final int getMBLE_BLUETOOTH_NOT_ENABLED_ERROR() {
            return MBLE_BLUETOOTH_NOT_ENABLED_ERROR;
        }

        public final int getMBLE_TOKEN_NOT_FETCHED_ERROR() {
            return MBLE_TOKEN_NOT_FETCHED_ERROR;
        }

        public final int getMBLE_ADVERTISING_FAILED_ERROR() {
            return MBLE_ADVERTISING_FAILED_ERROR;
        }

        public final int getMBLE_ADVERTISING_NO_DATA_ERROR() {
            return MBLE_ADVERTISING_NO_DATA_ERROR;
        }

        public final int getMBLE_START_ADVERTISING_NOT_ALLOWED_ERROR() {
            return MBLE_START_ADVERTISING_NOT_ALLOWED_ERROR;
        }

        public final int getMBLE_INVALID_SWID_ERROR() {
            return MBLE_INVALID_SWID_ERROR;
        }

        public final int getMBLE_TOKEN_NOT_SAVED_ERROR() {
            return MBLE_TOKEN_NOT_SAVED_ERROR;
        }
    }
}
