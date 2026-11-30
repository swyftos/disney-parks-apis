package com.disney.wdpro.hawkeye.headless.api;

import ct.HawkeyePeripheralBatteryStatus;
import ct.HawkeyePeripheralDeviceStatus;
import dt.HawkeyeAGTAssetUpdateConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p0;
import mt.HawkeyeDevice;
import mt.HawkeyePersonalizedColor;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00060\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H¦@¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH¦@¢\u0006\u0004\b\u001e\u0010\u001fJ2\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH¦@¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\"\u0010#J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00062\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b%\u0010&J&\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H¦@¢\u0006\u0004\b*\u0010+J&\u0010.\u001a\b\u0012\u0004\u0012\u00020)0\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H¦@¢\u0006\u0004\b.\u0010/J\u001e\u00101\u001a\b\u0012\u0004\u0012\u0002000\u00062\u0006\u0010\u000e\u001a\u00020\rH¦@¢\u0006\u0004\b1\u0010&J&\u00103\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00102\u001a\u00020)H¦@¢\u0006\u0004\b3\u00104J&\u00105\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00102\u001a\u00020)H¦@¢\u0006\u0004\b5\u00104J.\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H¦@¢\u0006\u0004\b8\u00109J&\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00102\u001a\u00020)H¦@¢\u0006\u0004\b:\u00104J&\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00102\u001a\u00020)H¦@¢\u0006\u0004\b;\u00104J&\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010<\u001a\u00020)H¦@¢\u0006\u0004\b=\u00104ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006>À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/api/e;", "e", "()Lcom/disney/wdpro/hawkeye/headless/api/e;", "Lzm0/i;", "Lwt/a;", StringUtils.EMPTY, "Lmt/b;", "k", "()Lzm0/i;", "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Llt/a;", "hub", "Lkotlinx/coroutines/p0;", "coroutineScope", StringUtils.EMPTY, "version", StringUtils.EMPTY, "firmwareFile", StringUtils.EMPTY, "s", "(Llt/a;Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scope", "device", StringUtils.EMPTY, "connectionTimeoutInMillis", "Lmt/a;", "retryStrategy", "g", "(Lkotlinx/coroutines/p0;Lmt/b;JLmt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Llt/a;JLmt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Llt/a;)V", "Lct/d;", "i", "(Llt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lct/c;", "animations", StringUtils.EMPTY, "f", "(Llt/a;Lct/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmt/f;", "color", "p", "(Llt/a;Lmt/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lct/f;", "o", "enabled", "j", "(Llt/a;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ldt/c;", "assetUpdateConfig", "n", "(Llt/a;Lkotlinx/coroutines/p0;Ldt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "q", "enable", "h", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {
    static /* synthetic */ Object c(c cVar, lt.a aVar, long j, mt.a aVar2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
        }
        if ((i & 2) != 0) {
            j = com.disney.wdpro.hawkeye.domain.guest.repository.a.EXTRACT_PROFILE_DATA_TIMEOUT;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            aVar2 = mt.a.C0102a.INSTANCE;
        }
        return cVar.b(aVar, j2, aVar2, continuation);
    }

    static /* synthetic */ Object r(c cVar, p0 p0Var, HawkeyeDevice hawkeyeDevice, long j, mt.a aVar, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
        }
        if ((i & 4) != 0) {
            j = com.disney.wdpro.hawkeye.domain.guest.repository.a.EXTRACT_PROFILE_DATA_TIMEOUT;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            aVar = mt.a.C0102a.INSTANCE;
        }
        return cVar.g(p0Var, hawkeyeDevice, j2, aVar, continuation);
    }

    @Nullable
    Object a(@NotNull lt.a aVar, boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation);

    @Nullable
    Object b(@NotNull lt.a aVar, long j, @NotNull mt.a aVar2, @NotNull Continuation<? super wt.a<Unit>> continuation);

    void d(@NotNull lt.a hub);

    @NotNull
    e e();

    @Nullable
    Object f(@NotNull lt.a aVar, @NotNull ct.c cVar, @NotNull Continuation<? super wt.a<Boolean>> continuation);

    @Nullable
    Object g(@NotNull p0 p0Var, @NotNull HawkeyeDevice hawkeyeDevice, long j, @NotNull mt.a aVar, @NotNull Continuation<? super wt.a<? extends lt.a>> continuation);

    @Nullable
    Object h(@NotNull lt.a aVar, boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation);

    @Nullable
    Object i(@NotNull lt.a aVar, @NotNull Continuation<? super wt.a<HawkeyePeripheralBatteryStatus>> continuation);

    @Nullable
    Object j(@NotNull lt.a aVar, boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation);

    @NotNull
    i<wt.a<List<HawkeyeDevice>>> k();

    @Nullable
    Object l(@NotNull lt.a aVar, boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation);

    @Nullable
    Object m(@NotNull Continuation<? super wt.a<? extends List<HawkeyeDevice>>> continuation);

    @Nullable
    Object n(@NotNull lt.a aVar, @NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super wt.a<Unit>> continuation);

    @Nullable
    Object o(@NotNull lt.a aVar, @NotNull Continuation<? super wt.a<HawkeyePeripheralDeviceStatus>> continuation);

    @Nullable
    Object p(@NotNull lt.a aVar, @NotNull HawkeyePersonalizedColor hawkeyePersonalizedColor, @NotNull Continuation<? super wt.a<Boolean>> continuation);

    @Nullable
    Object q(@NotNull lt.a aVar, boolean z, @NotNull Continuation<? super wt.a<Unit>> continuation);

    @Nullable
    Object s(@NotNull lt.a aVar, @NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super wt.a<Unit>> continuation);
}
