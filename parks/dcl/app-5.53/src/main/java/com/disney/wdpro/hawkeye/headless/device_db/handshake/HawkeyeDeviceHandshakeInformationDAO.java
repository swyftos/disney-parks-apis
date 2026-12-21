package com.disney.wdpro.hawkeye.headless.device_db.handshake;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyeDeviceHandshakeInformationDAO.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H'¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformationDAO;", "", "", "last4OfVid", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformation;", "getWithLast4OfVid", "(Ljava/lang/String;)Ljava/util/List;", "handshakeInfo", "", "insert", "(Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/HawkeyeDeviceHandshakeInformation;)V", "hawkeye-headless-device-db_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeDeviceHandshakeInformationDAO {
    List<HawkeyeDeviceHandshakeInformation> getWithLast4OfVid(String last4OfVid);

    void insert(HawkeyeDeviceHandshakeInformation handshakeInfo);
}
