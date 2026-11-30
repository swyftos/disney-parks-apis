package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0017J5\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0006H¦@¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/b;", StringUtils.EMPTY, StringUtils.EMPTY, "period", "Ljava/util/UUID;", "serviceDataFilter", "Lwt/a;", "Lzm0/i;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/ble/a;", "d", "(JLjava/util/UUID;)Lwt/a;", "Landroid/content/Context;", "context", StringUtils.EMPTY, "address", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "b", "(Landroid/content/Context;Ljava/lang/String;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothDevice;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/b$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "SCAN_PERIOD_INTERVAL", "J", StringUtils.EMPTY, "MAX_BLE_CONNECTIONS", "I", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "SERVICE_DATA_FILTER", "Ljava/util/UUID;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private static final int MAX_BLE_CONNECTIONS = 5;
        private static final long SCAN_PERIOD_INTERVAL = 5000;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final UUID SERVICE_DATA_FILTER = UUID.fromString("0000FE03-0000-1000-8000-00805F9B34FB");

        private Companion() {
        }
    }

    static /* synthetic */ wt.a c(b bVar, long j, UUID uuid, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scan");
        }
        if ((i & 1) != 0) {
            j = 5000;
        }
        if ((i & 2) != 0) {
            uuid = Companion.SERVICE_DATA_FILTER;
            Intrinsics.checkNotNullExpressionValue(uuid, "access$getSERVICE_DATA_FILTER$p(...)");
        }
        return bVar.d(j, uuid);
    }

    @Nullable
    Object a(@NotNull Continuation<? super wt.a<? extends Set<BluetoothDevice>>> continuation);

    @Nullable
    Object b(@NotNull Context context, @NotNull String str, @NotNull p0 p0Var, @NotNull Continuation<? super wt.a<? extends h>> continuation);

    @NotNull
    wt.a<zm0.i<List<Advertisement>>> d(long period, @NotNull UUID serviceDataFilter);
}
