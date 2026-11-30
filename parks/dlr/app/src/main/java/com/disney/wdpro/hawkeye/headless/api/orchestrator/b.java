package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/b;", StringUtils.EMPTY, "Ljava/util/UUID;", "hubId", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;", "a", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "deviceAddress", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orchestrator", "Lkotlinx/coroutines/p0;", "apiScope", StringUtils.EMPTY, "d", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    @Nullable
    Object a(@NotNull UUID uuid, @NotNull Continuation<? super a> continuation);

    @Nullable
    Object b(@NotNull a aVar, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object c(@NotNull String str, @NotNull Continuation<? super a> continuation);

    @Nullable
    Object d(@NotNull a aVar, @NotNull p0 p0Var, @NotNull Continuation<? super Unit> continuation);
}
