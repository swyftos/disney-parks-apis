package com.disney.wdpro.hawkeye.headless.agt;

import com.disney.wdpro.hawkeye.headless.ble.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/h;", "Lbt/c;", "logger", "Lkotlinx/coroutines/p0;", "scope", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "handshakeRepository", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "a", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;Lbt/c;Lkotlinx/coroutines/p0;Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;)Lcom/disney/wdpro/hawkeye/headless/agt/e;", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f {
    @NotNull
    public static final e a(@NotNull h hVar, @NotNull bt.c cVar, @NotNull p0 p0Var, @NotNull com.disney.wdpro.hawkeye.headless.agt.handshake.c cVar2) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(cVar2, "handshakeRepository");
        return new e(hVar, cVar, p0Var, cVar2);
    }
}
