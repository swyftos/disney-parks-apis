package p000;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰαααΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0014J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bH\u0014J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J\u0018\u0010 \u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\bH\u0014R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/kitkat/GattClientKitKatImpl;", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClient;", "context", "Landroid/content/Context;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "lockServiceUuids", "", "", "Lcom/assaabloy/mobilekeys/api/ble/util/UuidPair;", "gattClientCallback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;", "communicationProfileParameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;", "connectionPriorityStrategy", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;", "(Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Ljava/util/Map;Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;)V", "logger", "Lorg/slf4j/Logger;", "connectToBluetoothDevice", "Landroid/bluetooth/BluetoothGatt;", "bluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattCallbackBase;", "negotiateMtu", "", "gatt", "newMtuReceived", "", "mtu", "refreshDeviceCache", "requestConnectionPriority", "connectionPriority", "ble_release"}, k = 1, mv = {1, 1, 16})
public class C0147 extends AbstractC0160 {

    /* JADX INFO: renamed from: м043Cммм043Cм, reason: contains not printable characters */
    private final Logger f534043C043C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0147(Context context, InterfaceC0599 interfaceC0599, Map<Integer, ? extends UuidPair> map, InterfaceC0119 interfaceC0119, InterfaceC0183 interfaceC0183, InterfaceC0183.EnumC0184 enumC0184) {
        super(context, interfaceC0599, map, interfaceC0119, interfaceC0183, enumC0184);
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("P{\u001e)\u000fW\u0018", (char) (C0421.m1523046D046D046D046D() ^ (-2116079666)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079794)), (char) (C0420.m1522046D046D() ^ 831682819)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("\u007fx|v`u\u0001tqu", (char) (C0420.m1522046D046D() ^ 831682861), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        Intrinsics.checkParameterIsNotNull(map, C0441.m1557040F040F040F040F("CG<E.AOTHCF7XMIY", (char) (C0421.m1523046D046D046D046D() ^ (-2116079621)), (char) (C0420.m1522046D046D() ^ 831682952), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        Intrinsics.checkParameterIsNotNull(interfaceC0119, C0441.m1559040F040F040F("\n^?\u001cb.S\u007f)$tp,\"(qJ@", (char) (C0420.m1522046D046D() ^ 831682977), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        Intrinsics.checkParameterIsNotNull(interfaceC0183, C0441.m1557040F040F040F040F("C4W{)FfEg 9d\bN\u00167Sz#@\u0010F{\u0010@]Qf\u0019>", (char) (C0418.m1516046D046D046D() ^ 1672317460), (char) (C0418.m1516046D046D046D() ^ 1672317487), (char) (C0420.m1522046D046D() ^ 831682822)));
        Intrinsics.checkParameterIsNotNull(enumC0184, C0441.m1559040F040F040F("f8Kq#M*6\bjJJ\u0011\u0011\f`A@az4~_TR@", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        Logger logger = LoggerFactory.getLogger((Class<?>) C0147.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f534043C043C = logger;
    }

    /* JADX INFO: renamed from: дд0434д043404340434, reason: contains not printable characters */
    private final void m7990434043404340434(BluetoothGatt bluetoothGatt) {
        try {
            bluetoothGatt.getClass().getMethod(C0441.m1557040F040F040F040F("x\rpI]EM", (char) (C0419.m1520046D046D046D() ^ 402053597), (char) (C0419.m1520046D046D046D() ^ 402053556), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), new Class[0]).invoke(bluetoothGatt, new Object[0]);
        } catch (Exception unused) {
        }
    }

    @Override // p000.AbstractC0160
    /* JADX INFO: renamed from: д0434д04340434д0434, reason: contains not printable characters */
    public boolean mo8000434043404340434(BluetoothGatt bluetoothGatt) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1559040F040F040F("{v\u000b\f", (char) (C0420.m1522046D046D() ^ 831682992), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        return false;
    }

    @Override // p000.AbstractC0160
    /* JADX INFO: renamed from: дд043404340434д0434, reason: contains not printable characters */
    public void mo8010434043404340434(int i) {
        String str = C0441.m1559040F040F040F("( \u0016(\u001f\u0013\u0010 \u0010\u000eH\u0011\u0015\u001c\u0014\u0007\u0004\u0016\n\u000f\r=c|\u000f\u000e[\u0004\u007fz\u0003\bLK~t\u0006Z\u0001\u0001\\nklo{ig*", (char) (C0421.m1523046D046D046D046D() ^ (-2116079775)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))) + i + ')';
    }

    @Override // p000.AbstractC0160
    /* JADX INFO: renamed from: ддд043404340434д */
    public BluetoothGatt mo762043404340434(BluetoothDevice bluetoothDevice, C0132 c0132) {
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1559040F040F040F("U^fUc]\\`S.N^PIJ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079619)), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(c0132, C0441.m1557040F040F040F040F("Q\u0011a\u0013q:k>", (char) (C0418.m1516046D046D046D() ^ 1672317529), (char) (C0420.m1522046D046D() ^ 831682959), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(getF588043C043C043C(), getF586043C043C043C043C().autoConnect(), c0132);
        Intrinsics.checkExpressionValueIsNotNull(bluetoothGattConnectGatt, C0441.m1559040F040F040F("\u0017!", (char) (C0419.m1520046D046D046D() ^ 402053547), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        m7990434043404340434(bluetoothGattConnectGatt);
        return bluetoothGattConnectGatt;
    }

    @Override // p000.AbstractC0160
    /* JADX INFO: renamed from: ддд0434д04340434, reason: contains not printable characters */
    public void mo802043404340434(BluetoothGatt bluetoothGatt, int i) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1557040F040F040F040F(":3ED", (char) (C0418.m1516046D046D046D() ^ 1672317517), (char) (C0419.m1520046D046D046D() ^ 402053392), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
    }
}
