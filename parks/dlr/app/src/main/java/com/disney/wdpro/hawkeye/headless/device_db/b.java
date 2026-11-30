package com.disney.wdpro.hawkeye.headless.device_db;

import java.util.List;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H'¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/b;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/device_db/a;", "getAll", "()Ljava/util/List;", StringUtils.EMPTY, "vid", "get", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/device_db/a;", "deviceState", StringUtils.EMPTY, "c", "(Lcom/disney/wdpro/hawkeye/headless/device_db/a;)V", "b", "deviceStates", "a", "(Ljava/util/List;)V", "hawkeye-headless-device-db_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    void a(@NotNull List<HawkeyeDeviceState> deviceStates);

    void b(@NotNull HawkeyeDeviceState deviceState);

    void c(@NotNull HawkeyeDeviceState deviceState);

    @Nullable
    HawkeyeDeviceState get(@NotNull String vid);

    @NotNull
    List<HawkeyeDeviceState> getAll();
}
