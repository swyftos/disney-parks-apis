package p000;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααΰαΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0014¨\u0006\u0017"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/oreo/GattClientOreoImpl;", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/marshmallow/GattClientMarshmallowImpl;", "context", "Landroid/content/Context;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "lockServiceUuids", "", "", "Lcom/assaabloy/mobilekeys/api/ble/util/UuidPair;", "gattClientCallback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;", "communicationProfileParameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;", "connectionPriorityStrategy", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;", "(Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Ljava/util/Map;Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;)V", "connectToBluetoothDevice", "Landroid/bluetooth/BluetoothGatt;", "bluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattCallbackBase;", "ble_release"}, k = 1, mv = {1, 1, 16})
public final class C0163 extends C0133 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0163(Context context, InterfaceC0599 interfaceC0599, Map<Integer, ? extends UuidPair> map, InterfaceC0119 interfaceC0119, InterfaceC0183 interfaceC0183, InterfaceC0183.EnumC0184 enumC0184) {
        super(context, interfaceC0599, map, interfaceC0119, interfaceC0183, enumC0184);
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("P]]dVjg", (char) (C0418.m1516046D046D046D() ^ 1672317442), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("\u0018j?\u0015m,^q*\u0012", (char) (C0419.m1520046D046D046D() ^ 402053444), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        Intrinsics.checkParameterIsNotNull(map, C0441.m1557040F040F040F040F("\u001d!\u0016\u001f\b\u001b).\"\u001d \u00112'#3", (char) (C0418.m1516046D046D046D() ^ 1672317627), (char) (C0420.m1522046D046D() ^ 831682911), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(interfaceC0119, C0441.m1559040F040F040F("LEWV,TPK[`.K]\\QOX_", (char) (C0419.m1520046D046D046D() ^ 402053432), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        Intrinsics.checkParameterIsNotNull(interfaceC0183, C0441.m1557040F040F040F040F("\u0003Dm=}3*+\u0015M#9\u0010\f6AT/cZp(uX0k5Z;g", (char) (C0418.m1516046D046D046D() ^ 1672317595), (char) (C0419.m1520046D046D046D() ^ 402053570), (char) (C0420.m1522046D046D() ^ 831682821)));
        Intrinsics.checkParameterIsNotNull(enumC0184, C0441.m1559040F040F040F("0==>65G=DD'JBIMEQW2TSCWIL_", (char) (C0421.m1523046D046D046D046D() ^ (-2116079869)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
    }

    @Override // p000.C0133, p000.C0158, p000.C0147, p000.AbstractC0160
    /* JADX INFO: renamed from: ддд043404340434д */
    public BluetoothGatt mo762043404340434(BluetoothDevice bluetoothDevice, C0132 c0132) {
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1559040F040F040F("[dl[icbfY4TdVOP", (char) (C0418.m1516046D046D046D() ^ 1672317666), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        Intrinsics.checkParameterIsNotNull(c0132, C0441.m1559040F040F040F("43?@77:C", (char) (C0419.m1520046D046D046D() ^ 402053500), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        return bluetoothDevice.connectGatt(getF588043C043C043C(), getF586043C043C043C043C().autoConnect(), c0132, getF586043C043C043C043C().transportFlags(), getF586043C043C043C043C().physicalFlags());
    }
}
