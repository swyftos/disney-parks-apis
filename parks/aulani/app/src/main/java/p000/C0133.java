package p000;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰααΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0014¨\u0006\u0017"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/marshmallow/GattClientMarshmallowImpl;", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/lollipop/GattClientLollipopImpl;", "context", "Landroid/content/Context;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "lockServiceUuids", "", "", "Lcom/assaabloy/mobilekeys/api/ble/util/UuidPair;", "gattClientCallback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;", "communicationProfileParameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;", "connectionPriorityStrategy", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;", "(Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Ljava/util/Map;Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;)V", "connectToBluetoothDevice", "Landroid/bluetooth/BluetoothGatt;", "bluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattCallbackBase;", "ble_release"}, k = 1, mv = {1, 1, 16})
public class C0133 extends C0158 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0133(Context context, InterfaceC0599 interfaceC0599, Map<Integer, ? extends UuidPair> map, InterfaceC0119 interfaceC0119, InterfaceC0183 interfaceC0183, InterfaceC0183.EnumC0184 enumC0184) {
        super(context, interfaceC0599, map, interfaceC0119, interfaceC0183, enumC0184);
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("\u000f\n'`\u001bpT", (char) (C0418.m1516046D046D046D() ^ 1672317471), (char) (C0421.m1523046D046D046D046D() ^ (-2116079693)), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("\u0001y}wav\u0002urv", (char) (C0420.m1522046D046D() ^ 831683011), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        Intrinsics.checkParameterIsNotNull(map, C0441.m1559040F040F040F("\u0007\u000b\u007f\tq\u0005\u0013\u0018\f\u0007\nz\u001c\u0011\r\u001d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079850)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        Intrinsics.checkParameterIsNotNull(interfaceC0119, C0441.m1559040F040F040F("\u001d\u0016('t\u001d\u0019\u0014\u001c!n\f\u0016\u0015\n\b\t\u0010", (char) (C0420.m1522046D046D() ^ 831683017), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        Intrinsics.checkParameterIsNotNull(interfaceC0183, C0441.m1559040F040F040F("P]\\]f`\\WVj`ggJmkcgkeQcuerk{m{}", (char) (C0421.m1523046D046D046D046D() ^ (-2116079666)), (char) (C0420.m1522046D046D() ^ 831682818)));
        Intrinsics.checkParameterIsNotNull(enumC0184, C0441.m1559040F040F040F("o||}ml~tssVyiptl\u0011\u0017q\u0014\u000bz\u000f\u0001{\u000f", (char) (C0418.m1516046D046D046D() ^ 1672317511), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
    }

    @Override // p000.C0158, p000.C0147, p000.AbstractC0160
    /* JADX INFO: renamed from: ддд043404340434д, reason: contains not printable characters */
    public BluetoothGatt mo762043404340434(BluetoothDevice bluetoothDevice, C0132 c0132) {
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1557040F040F040F040F("[dl[icbfY4TdVOP", (char) (C0421.m1523046D046D046D046D() ^ (-2116079704)), (char) (C0420.m1522046D046D() ^ 831682950), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        Intrinsics.checkParameterIsNotNull(c0132, C0441.m1557040F040F040F040F("r\u007f\u0015!\u000bL\u001au", (char) (C0421.m1523046D046D046D046D() ^ (-2116079843)), (char) (C0420.m1522046D046D() ^ 831682972), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        return bluetoothDevice.connectGatt(getF588043C043C043C(), getF586043C043C043C043C().autoConnect(), c0132, getF586043C043C043C043C().transportFlags());
    }
}
