package com.disney.wdpro.hawkeye.headless.device_db;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H'¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/a;", "getAll", "()Ljava/util/List;", "", "time", "a", "(J)Ljava/util/List;", "", "vid", "get", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/device_db/a;", "deviceState", "", "d", "(Lcom/disney/wdpro/hawkeye/headless/device_db/a;)V", "c", "deviceStates", "b", "(Ljava/util/List;)V", "hawkeye-headless-device-db_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    @NotNull
    List<HawkeyeDeviceState> a(long time);

    void b(@NotNull List<HawkeyeDeviceState> deviceStates);

    void c(@NotNull HawkeyeDeviceState deviceState);

    void d(@NotNull HawkeyeDeviceState deviceState);

    @Nullable
    HawkeyeDeviceState get(@NotNull String vid);

    @NotNull
    List<HawkeyeDeviceState> getAll();
}
