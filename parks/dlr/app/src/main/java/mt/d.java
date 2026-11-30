package mt;

import ct.HawkeyePeripheralBatteryStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lmt/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "handshakeStage", "Lmt/b$c;", "b", "(Lmt/b;Lcom/disney/wdpro/hawkeye/headless/agt/c;)Lmt/b$c;", "Lct/d;", "hawkeyePeripheralBatteryStatus", "Lmt/b$d;", "a", "(Lmt/b;Lct/d;)Lmt/b$d;", "hawkeye-headless-api_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class d {
    @NotNull
    public static final HawkeyeDevice.Properties a(@NotNull HawkeyeDevice hawkeyeDevice, @NotNull HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus) {
        Intrinsics.checkNotNullParameter(hawkeyeDevice, "<this>");
        Intrinsics.checkNotNullParameter(hawkeyePeripheralBatteryStatus, "hawkeyePeripheralBatteryStatus");
        return HawkeyeDevice.Properties.b(hawkeyeDevice.getProperties(), null, null, null, new HawkeyeDevice.BatteryStatus(Integer.valueOf(hawkeyePeripheralBatteryStatus.getChargePercentage()), Boolean.valueOf(hawkeyePeripheralBatteryStatus.getIsCharging())), 7, null);
    }

    @NotNull
    public static final HawkeyeDevice.HardwareInfo b(@NotNull HawkeyeDevice hawkeyeDevice, @NotNull com.disney.wdpro.hawkeye.headless.agt.c cVar) {
        Intrinsics.checkNotNullParameter(hawkeyeDevice, "<this>");
        Intrinsics.checkNotNullParameter(cVar, "handshakeStage");
        return HawkeyeDevice.HardwareInfo.b(hawkeyeDevice.getHardwareInfo(), null, null, null, null, cVar, 15, null);
    }
}
