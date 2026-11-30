package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;

/* JADX INFO: compiled from: BleCentralManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0019J5\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/BleCentralManager;", "", "", "period", "Ljava/util/UUID;", "serviceDataFilter", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/Advertisement;", "scan", "(JLjava/util/UUID;)Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Landroid/content/Context;", "context", "", MultipleAddresses.Address.ELEMENT, "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "connect", "(Landroid/content/Context;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Landroid/bluetooth/BluetoothDevice;", "getBondedDevices", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface BleCentralManager {
    Object connect(Context context, String str, CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<? extends BluetoothPeripheral>> continuation);

    Object getBondedDevices(Continuation<? super HawkeyeResult<? extends Set<BluetoothDevice>>> continuation);

    HawkeyeResult<Flow<List<Advertisement>>> scan(long period, UUID serviceDataFilter);

    /* JADX INFO: compiled from: BleCentralManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ HawkeyeResult scan$default(BleCentralManager bleCentralManager, long j, UUID SERVICE_DATA_FILTER, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scan");
            }
            if ((i & 1) != 0) {
                j = ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS;
            }
            if ((i & 2) != 0) {
                SERVICE_DATA_FILTER = Companion.SERVICE_DATA_FILTER;
                Intrinsics.checkNotNullExpressionValue(SERVICE_DATA_FILTER, "SERVICE_DATA_FILTER");
            }
            return bleCentralManager.scan(j, SERVICE_DATA_FILTER);
        }
    }

    /* JADX INFO: compiled from: BleCentralManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/BleCentralManager$Companion;", "", "<init>", "()V", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "SERVICE_DATA_FILTER", "Ljava/util/UUID;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final UUID SERVICE_DATA_FILTER = UUID.fromString("0000FE03-0000-1000-8000-00805F9B34FB");

        private Companion() {
        }
    }
}
