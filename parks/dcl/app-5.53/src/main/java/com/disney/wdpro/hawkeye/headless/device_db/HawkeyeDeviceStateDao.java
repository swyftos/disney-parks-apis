package com.disney.wdpro.hawkeye.headless.device_db;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: HawkeyeDeviceStateDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H'¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceState;", "getAll", "()Ljava/util/List;", "", "vid", "get", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceState;", "deviceState", "", "insert", "(Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceState;)V", "update", "deviceStates", "deleteList", "(Ljava/util/List;)V", "hawkeye-headless-device-db_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeDeviceStateDao {
    void deleteList(List<HawkeyeDeviceState> deviceStates);

    HawkeyeDeviceState get(String vid);

    List<HawkeyeDeviceState> getAll();

    void insert(HawkeyeDeviceState deviceState);

    void update(HawkeyeDeviceState deviceState);
}
