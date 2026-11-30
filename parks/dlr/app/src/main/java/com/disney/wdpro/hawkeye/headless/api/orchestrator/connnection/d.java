package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001JH\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H¦@¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/d;", StringUtils.EMPTY, "T", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "agtPeripheral", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "onConnectionSuccess", "Lwt/a;", "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/e;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface d {
    @Nullable
    <T> Object a(@NotNull com.disney.wdpro.hawkeye.headless.agt.e eVar, @NotNull Function2<? super com.disney.wdpro.hawkeye.headless.agt.e, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super wt.a<? extends T>> continuation);
}
