package com.disney.wdpro.hawkeye.headless.api;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import qt.HawkeyePeripheralBatteryStatus;
import qt.HawkeyePeripheralDeviceStatus;
import rt.HawkeyeAGTAssetUpdateConfig;
import zt.HawkeyeDevice;
import zt.HawkeyeDeviceTokenConfig;
import zt.HawkeyePersonalizedColor;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H¦@¢\u0006\u0004\b\u0010\u0010\u0011J6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H¦@¢\u0006\u0004\b\u001b\u0010\u001cJ:\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020 H¦@¢\u0006\u0004\b\"\u0010#J2\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020 H¦@¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b&\u0010'J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00062\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b)\u0010*J&\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H¦@¢\u0006\u0004\b.\u0010/J&\u00102\u001a\b\u0012\u0004\u0012\u00020-0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00101\u001a\u000200H¦@¢\u0006\u0004\b2\u00103J\u001e\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00062\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b5\u0010*J&\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00106\u001a\u00020-H¦@¢\u0006\u0004\b7\u00108J&\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00106\u001a\u00020-H¦@¢\u0006\u0004\b9\u00108J.\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010;\u001a\u00020:H¦@¢\u0006\u0004\b<\u0010=J&\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010?\u001a\u00020>H¦@¢\u0006\u0004\b@\u0010AJ&\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00106\u001a\u00020-H¦@¢\u0006\u0004\bB\u00108J&\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00106\u001a\u00020-H¦@¢\u0006\u0004\bC\u00108J&\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010D\u001a\u00020-H¦@¢\u0006\u0004\bE\u00108ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006FÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/c;", "", "Lcom/disney/wdpro/hawkeye/headless/api/e;", "e", "()Lcom/disney/wdpro/hawkeye/headless/api/e;", "Lpo0/i;", "Lju/a;", "", "Lzt/b;", "h", "()Lpo0/i;", "", "expirationTimestampInMillis", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "r", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyt/a;", "hub", "Lkotlinx/coroutines/p0;", "coroutineScope", "", "version", "", "firmwareFile", "", "l", "(Lyt/a;Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scope", "device", "connectionTimeoutInMillis", "Lzt/a;", "retryStrategy", "t", "(Lkotlinx/coroutines/p0;Lzt/b;JLzt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "(Lyt/a;JLzt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lyt/a;)V", "Lqt/e;", "u", "(Lyt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/d;", "animations", "", "d", "(Lyt/a;Lqt/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/h;", "color", "p", "(Lyt/a;Lzt/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/g;", "q", "enabled", "g", "(Lyt/a;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lrt/c;", "assetUpdateConfig", "o", "(Lyt/a;Lkotlinx/coroutines/p0;Lrt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/e;", "tokenConfig", "s", "(Lyt/a;Lzt/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "f", "enable", "m", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {
    static /* synthetic */ Object a(c cVar, yt.a aVar, long j, zt.a aVar2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
        }
        if ((i & 2) != 0) {
            j = com.disney.wdpro.hawkeye.domain.guest.repository.a.EXTRACT_PROFILE_DATA_TIMEOUT;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            aVar2 = zt.a.C0128a.INSTANCE;
        }
        return cVar.n(aVar, j2, aVar2, continuation);
    }

    static /* synthetic */ Object i(c cVar, p0 p0Var, HawkeyeDevice hawkeyeDevice, long j, zt.a aVar, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
        }
        if ((i & 4) != 0) {
            j = com.disney.wdpro.hawkeye.domain.guest.repository.a.EXTRACT_PROFILE_DATA_TIMEOUT;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            aVar = zt.a.C0128a.INSTANCE;
        }
        return cVar.t(p0Var, hawkeyeDevice, j2, aVar, continuation);
    }

    @Nullable
    Object b(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object c(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object d(@NotNull yt.a aVar, @NotNull qt.d dVar, @NotNull Continuation<? super ju.a<Boolean>> continuation);

    @NotNull
    e e();

    @Nullable
    Object f(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object g(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @NotNull
    i<ju.a<List<HawkeyeDevice>>> h();

    @Nullable
    Object j(@NotNull Continuation<? super ju.a<? extends List<HawkeyeDevice>>> continuation);

    void k(@NotNull yt.a hub);

    @Nullable
    Object l(@NotNull yt.a aVar, @NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object m(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object n(@NotNull yt.a aVar, long j, @NotNull zt.a aVar2, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object o(@NotNull yt.a aVar, @NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object p(@NotNull yt.a aVar, @NotNull HawkeyePersonalizedColor hawkeyePersonalizedColor, @NotNull Continuation<? super ju.a<Boolean>> continuation);

    @Nullable
    Object q(@NotNull yt.a aVar, @NotNull Continuation<? super ju.a<HawkeyePeripheralDeviceStatus>> continuation);

    @Nullable
    Object r(long j, @NotNull Continuation<? super ju.a<? extends com.disney.wdpro.hawkeye.headless.api.usecases.d>> continuation);

    @Nullable
    Object s(@NotNull yt.a aVar, @NotNull HawkeyeDeviceTokenConfig hawkeyeDeviceTokenConfig, @NotNull Continuation<? super ju.a<Unit>> continuation);

    @Nullable
    Object t(@NotNull p0 p0Var, @NotNull HawkeyeDevice hawkeyeDevice, long j, @NotNull zt.a aVar, @NotNull Continuation<? super ju.a<? extends yt.a>> continuation);

    @Nullable
    Object u(@NotNull yt.a aVar, @NotNull Continuation<? super ju.a<HawkeyePeripheralBatteryStatus>> continuation);
}
