package com.disney.wdpro.mblecore.api;

import kotlin.Metadata;

/* JADX INFO: compiled from: ServicesConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mblecore/api/ServicesConstants;", "", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ServicesConstants {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ServicesConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mblecore/api/ServicesConstants$Companion;", "", "<init>", "()V", "", "URL_PARAM_SWID", "Ljava/lang/String;", "getURL_PARAM_SWID", "()Ljava/lang/String;", "URL_PATH_GET_BLE_IDS_WITH_SWID", "getURL_PATH_GET_BLE_IDS_WITH_SWID", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String URL_PARAM_SWID = "swid";
        private static final String URL_PATH_GET_BLE_IDS_WITH_SWID = "vmtm/api/v0/ble-ids/by-guest/type/swid/value/";

        private Companion() {
        }

        public final String getURL_PATH_GET_BLE_IDS_WITH_SWID() {
            return URL_PATH_GET_BLE_IDS_WITH_SWID;
        }
    }
}
