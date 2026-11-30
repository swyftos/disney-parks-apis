package et;

import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import ct.Gadget;
import ct.HawkeyePeripheralBatteryStatus;
import ct.HawkeyePeripheralBleTokenStatus;
import ct.HawkeyePeripheralDeviceStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Let/a;", StringUtils.EMPTY, "<init>", "()V", "Lct/b;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;", "deviceStatusPayload", "Lct/f;", "a", "(Lct/b;Lcom/disney/wdpro/hawkeye/headless/agt/proto/disney/Messages$DeviceStatusEventPayload;)Lct/f;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    @NotNull
    public final HawkeyePeripheralDeviceStatus a(@NotNull Gadget gadget, @Nullable Messages.DeviceStatusEventPayload deviceStatusPayload) {
        Intrinsics.checkNotNullParameter(gadget, "gadget");
        if (deviceStatusPayload == null) {
            return new HawkeyePeripheralDeviceStatus(gadget.getSerialNumber(), new HawkeyePeripheralBatteryStatus(0, false), new HawkeyePeripheralDeviceStatus.DeviceVersions(StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY), new HawkeyePeripheralBleTokenStatus(false, 0L), new HawkeyePeripheralDeviceStatus.DeviceTogglesStatus(false, false, false, false, false, false));
        }
        String serialNumber = gadget.getSerialNumber();
        HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus = new HawkeyePeripheralBatteryStatus(deviceStatusPayload.getBatPercentage(), deviceStatusPayload.getBatCharging());
        String strValueOf = String.valueOf(deviceStatusPayload.getAgtSdkVersion());
        String assetVersion = deviceStatusPayload.getAssetVersion();
        Intrinsics.checkNotNullExpressionValue(assetVersion, "getAssetVersion(...)");
        return new HawkeyePeripheralDeviceStatus(serialNumber, hawkeyePeripheralBatteryStatus, new HawkeyePeripheralDeviceStatus.DeviceVersions(strValueOf, assetVersion, String.valueOf(deviceStatusPayload.getAppVersion())), new HawkeyePeripheralBleTokenStatus(deviceStatusPayload.getNeedsTokens(), deviceStatusPayload.getMsUntilTokensStale()), new HawkeyePeripheralDeviceStatus.DeviceTogglesStatus(deviceStatusPayload.getHapticsEnabled(), deviceStatusPayload.getIsInpark(), deviceStatusPayload.getInparkExpEnabled(), deviceStatusPayload.getGestureAccessEnabled(), !deviceStatusPayload.getLedsDisabled(), deviceStatusPayload.getLedBrightnessReduced()));
    }
}
