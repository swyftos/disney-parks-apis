package com.disney.wdpro.hawkeye.headless.agt.handshake;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;", "handshakeInfo", StringUtils.EMPTY, "b", "(Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;)V", StringUtils.EMPTY, "last4OfVid", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/hawkeye/headless/agt/handshake/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {
    @Nullable
    HawkeyeHandshakeInfo a(@Nullable String last4OfVid);

    void b(@NotNull HawkeyeHandshakeInfo handshakeInfo);
}
