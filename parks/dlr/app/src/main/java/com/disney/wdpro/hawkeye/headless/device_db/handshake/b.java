package com.disney.wdpro.hawkeye.headless.device_db.handshake;

import java.util.List;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H'¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/b;", StringUtils.EMPTY, StringUtils.EMPTY, "last4OfVid", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/a;", "a", "(Ljava/lang/String;)Ljava/util/List;", "handshakeInfo", StringUtils.EMPTY, "b", "(Lcom/disney/wdpro/hawkeye/headless/device_db/handshake/a;)V", "hawkeye-headless-device-db_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    @Nullable
    List<HawkeyeDeviceHandshakeInformation> a(@NotNull String last4OfVid);

    void b(@NotNull HawkeyeDeviceHandshakeInformation handshakeInfo);
}
