package com.disney.wdpro.hawkeye.headless.device_db;

import androidx.room.RoomDatabase;
import com.disney.wdpro.hawkeye.headless.device_db.handshake.HawkeyeDeviceHandshakeInformationDAO;
import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyeDeviceStatesDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStatesDatabase;", "Landroidx/room/RoomDatabase;", "()V", "getDeviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "getDevieceHandshakeInformationDao", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformationDAO;", "hawkeye-headless-device-db_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class HawkeyeDeviceStatesDatabase extends RoomDatabase {
    public abstract HawkeyeDeviceStateDao getDeviceStateDao();

    public abstract HawkeyeDeviceHandshakeInformationDAO getDevieceHandshakeInformationDao();
}
