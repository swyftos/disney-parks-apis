package com.disney.wdpro.hawkeye.headless.api.orchestrator;

import com.disney.wdpro.hawkeye.headless.agt.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qt.HawkeyePeripheralBatteryStatus;
import qt.HawkeyePeripheralDeviceStatus;
import rt.HawkeyeAGTAssetUpdateConfig;
import zt.HawkeyeDeviceTokenConfig;
import zt.HawkeyePersonalizedColor;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH¦@¢\u0006\u0004\b\u000b\u0010\u0005J\u0010\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\r\u0010\u0005J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H¦@¢\u0006\u0004\b\u000e\u0010\u0005J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0010\u001a\u00020\u000fH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002H¦@¢\u0006\u0004\b\u0018\u0010\u0005J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0019\u001a\u00020\bH¦@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0019\u001a\u00020\bH¦@¢\u0006\u0004\b\u001c\u0010\u001bJ&\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH¦@¢\u0006\u0004\b \u0010!J.\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H¦@¢\u0006\u0004\b'\u0010(J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010*\u001a\u00020)H¦@¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\fH¦@¢\u0006\u0004\b-\u0010\u0005J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0019\u001a\u00020\bH¦@¢\u0006\u0004\b.\u0010\u001bJ\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0019\u001a\u00020\bH¦@¢\u0006\u0004\b/\u0010\u001bJ\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u00100\u001a\u00020\bH¦@¢\u0006\u0004\b1\u0010\u001bR\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0:8&X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006?À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/a;", "", "Lju/a;", "Lqt/e;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/d;", "animation", "", "k", "(Lqt/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "", "o", "a", "Lzt/h;", "color", "s", "(Lzt/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/p0;", "subscriberScope", "f", "(Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/g;", "l", "enabled", "h", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "viewModelScope", "Lrt/c;", "assetUpdateConfig", "j", "(Lkotlinx/coroutines/p0;Lrt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coroutineScope", "", "version", "", "firmwareFile", "b", "(Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/e;", "tokensConfig", "r", "(Lzt/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "n", "g", "disable", "p", "Lyt/a;", "m", "()Lyt/a;", "hub", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "c", "()Lcom/disney/wdpro/hawkeye/headless/agt/e;", "peripheral", "Lkotlinx/coroutines/flow/StateFlow;", "", "t", "()Lkotlinx/coroutines/flow/StateFlow;", "subscriberCount", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @Nullable
    Object a(@NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object b(@NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @NotNull
    e c();

    @Nullable
    Object d(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object e(@NotNull Continuation<? super ju.a<HawkeyePeripheralBatteryStatus>> continuation);

    @Nullable
    Object f(@NotNull p0 p0Var, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object g(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object h(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object i(@NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object j(@NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object k(@NotNull qt.d dVar, @NotNull Continuation<? super ju.a<Boolean>> continuation);

    @Nullable
    Object l(@NotNull Continuation<? super ju.a<HawkeyePeripheralDeviceStatus>> continuation);

    @NotNull
    yt.a m();

    @Nullable
    Object n(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object o(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object p(boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object q(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object r(@NotNull HawkeyeDeviceTokenConfig hawkeyeDeviceTokenConfig, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object s(@NotNull HawkeyePersonalizedColor hawkeyePersonalizedColor, @NotNull Continuation<? super ju.a<Boolean>> continuation);

    @NotNull
    StateFlow<Integer> t();
}
