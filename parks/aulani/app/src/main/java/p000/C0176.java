package p000;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδααα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001BB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0016H\u0002J'\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0082\bJ\u0015\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u001eH\u0000¢\u0006\u0002\b$J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0016J\u0015\u0010(\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b)J\b\u0010*\u001a\u00020'H\u0016J\b\u0010+\u001a\u00020'H\u0016J\u001d\u0010,\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.H\u0000¢\u0006\u0002\b/J\u001d\u00100\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00101\u001a\u000202H\u0000¢\u0006\u0002\b3J\u0015\u00104\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b5J\u0018\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u001cH\u0002J\u001d\u0010:\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020<H\u0000¢\u0006\u0002\b=J\u0015\u0010>\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b?J\u0018\u0010@\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010A\u001a\u00020'2\u0006\u00109\u001a\u00020\u001c2\u0006\u00101\u001a\u000202H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerLollipopImpl;", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/GattServerBase;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "mContext", "Landroid/content/Context;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/GattServerCallback;", "advertiseParameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/AdvertiseParameters;", "(Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/GattServerCallback;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/AdvertiseParameters;)V", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerCallbackImpl;", "connectedCharacteristicUuid", "Ljava/util/UUID;", "connectedServiceUuid", "gattServer", "Landroid/bluetooth/BluetoothGattServer;", "logger", "Lorg/slf4j/Logger;", "session", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerLollipopImpl$ConnectionSession;", "state", "Lcom/assaabloy/mobilekeys/api/ble/SessionState;", "changeState", "", "newState", "checkDeviceAndGetSession", "funName", "", "device", "Landroid/bluetooth/BluetoothDevice;", "block", "Lkotlin/Function0;", "", "connected", "bluetoothDevice", "connected$ble_release", "disconnect", "force", "", "disconnected", "disconnected$ble_release", "doStartGattServer", "doStopGattServer", "mtuChanged", "newMtu", "", "mtuChanged$ble_release", "packetReceived", "packet", "", "packetReceived$ble_release", "remoteDeviceIsReadyToReceive", "remoteDeviceIsReadyToReceive$ble_release", "sendNextPacket", "profile", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfile;", "address", "subscribedToNotifications", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "subscribedToNotifications$ble_release", "unsubscribedToNotifications", "unsubscribedToNotifications$ble_release", "updateBluetoothHandle", "writePacket", "ConnectionSession", "ble_release"}, k = 1, mv = {1, 1, 16})
public final class C0176 extends AbstractC0121 {

    /* JADX INFO: renamed from: м043C043C043Cм043C043C, reason: contains not printable characters */
    private UUID f641043C043C043C043C043C;

    /* JADX INFO: renamed from: м043C043Cмм043C043C, reason: contains not printable characters */
    private final Logger f642043C043C043C043C;

    /* JADX INFO: renamed from: м043Cм043Cм043C043C, reason: contains not printable characters */
    private C0123 f643043C043C043C043C;

    /* JADX INFO: renamed from: м043Cмм043C043C043C, reason: contains not printable characters */
    private SessionState f644043C043C043C043C;

    /* JADX INFO: renamed from: мм043C043Cм043C043C, reason: contains not printable characters */
    private BluetoothGattServer f645043C043C043C043C;

    /* JADX INFO: renamed from: ммм043Cм043C043C, reason: contains not printable characters */
    private C0178 f646043C043C043C;

    /* JADX INFO: renamed from: мммм043C043C043C, reason: contains not printable characters */
    private UUID f647043C043C043C;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδααα$ααδδααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "msg", "", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class C0177 extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: мм043C043C043C043C043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothGattServer f649043C043C043C043C043C;

        /* JADX INFO: renamed from: с0441ссссс, reason: contains not printable characters */
        public final /* synthetic */ BluetoothDevice f6500441;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0177(BluetoothGattServer bluetoothGattServer, BluetoothDevice bluetoothDevice) {
            super(1);
            this.f649043C043C043C043C043C = bluetoothGattServer;
            this.f6500441 = bluetoothDevice;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m93204260426((String) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ЦЦЦЦ04260426Ц, reason: contains not printable characters */
        public final void m93204260426(String str) {
            Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("OW\\", (char) (C0419.m1520046D046D046D() ^ 402053588), (char) (C0420.m1522046D046D() ^ 831682850), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
            Logger unused = C0176.this.f642043C043C043C043C;
            this.f649043C043C043C043C043C.cancelConnection(this.f6500441);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδααα$αδαδααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerLollipopImpl$ConnectionSession;", "", "centralDevice", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/CentralDevice;", "bluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "profile", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfile;", "(Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/CentralDevice;Landroid/bluetooth/BluetoothDevice;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfile;)V", "getBluetoothDevice", "()Landroid/bluetooth/BluetoothDevice;", "getCentralDevice", "()Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/CentralDevice;", "getProfile", "()Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfile;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ble_release"}, k = 1, mv = {1, 1, 16})
    public private static final /* data */ class C0178 {

        /* JADX INFO: renamed from: м043C043Cм043C043C043C, reason: contains not printable characters */
        private final BluetoothDevice f651043C043C043C043C043C;

        /* JADX INFO: renamed from: мм043Cм043C043C043C, reason: contains not printable characters */
        private final C0141 f652043C043C043C043C;

        /* JADX INFO: renamed from: ммм043C043C043C043C, reason: contains not printable characters */
        private final InterfaceC0173 f653043C043C043C043C;

        public C0178(C0141 c0141, BluetoothDevice bluetoothDevice, InterfaceC0173 interfaceC0173) {
            Intrinsics.checkParameterIsNotNull(c0141, C0441.m1557040F040F040F040F("$`\"b\u001dF\n\u001cyEp(d", (char) (C0419.m1520046D046D046D() ^ 402053476), (char) (C0418.m1516046D046D046D() ^ 1672317554), (char) (C0420.m1522046D046D() ^ 831682823)));
            Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1557040F040F040F040F("4y`)\u0014\feG\u0017,*\u0017bZ5", (char) (C0418.m1516046D046D046D() ^ 1672317593), (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
            Intrinsics.checkParameterIsNotNull(interfaceC0173, C0441.m1559040F040F040F("4\u000f\u001a,g\u000ef", (char) (C0419.m1520046D046D046D() ^ 402053401), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
            this.f652043C043C043C043C = c0141;
            this.f651043C043C043C043C043C = bluetoothDevice;
            this.f653043C043C043C043C = interfaceC0173;
        }

        /* JADX INFO: renamed from: Ц04260426ЦЦ0426Ц, reason: contains not printable characters */
        public static /* synthetic */ C0178 m933042604260426(C0178 c0178, C0141 c0141, BluetoothDevice bluetoothDevice, InterfaceC0173 interfaceC0173, int i, Object obj) {
            if ((i & 1) != 0) {
                c0141 = c0178.f652043C043C043C043C;
            }
            if ((i & 2) != 0) {
                bluetoothDevice = c0178.f651043C043C043C043C043C;
            }
            if ((i & 4) != 0) {
                interfaceC0173 = c0178.f653043C043C043C043C;
            }
            return c0178.m93904260426(c0141, bluetoothDevice, interfaceC0173);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0178)) {
                return false;
            }
            C0178 c0178 = (C0178) other;
            return Intrinsics.areEqual(this.f652043C043C043C043C, c0178.f652043C043C043C043C) && Intrinsics.areEqual(this.f651043C043C043C043C043C, c0178.f651043C043C043C043C043C) && Intrinsics.areEqual(this.f653043C043C043C043C, c0178.f653043C043C043C043C);
        }

        public int hashCode() {
            C0141 c0141 = this.f652043C043C043C043C;
            int iHashCode = (c0141 != null ? c0141.hashCode() : 0) * 31;
            BluetoothDevice bluetoothDevice = this.f651043C043C043C043C043C;
            int iHashCode2 = (iHashCode + (bluetoothDevice != null ? bluetoothDevice.hashCode() : 0)) * 31;
            InterfaceC0173 interfaceC0173 = this.f653043C043C043C043C;
            return iHashCode2 + (interfaceC0173 != null ? interfaceC0173.hashCode() : 0);
        }

        public String toString() {
            return GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("LZ=\rgGL!z[$&\u0018wC)\u001c5V(\u0015zl=\u001cSX[2\fa\u001b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079789)), (char) (C0418.m1516046D046D046D() ^ 1672317527), (char) (C0420.m1522046D046D() ^ 831682822))).append(this.f652043C043C043C043C).append(C0441.m1557040F040F040F040F("/$gr|m}yz\u0001uRt\u0007zuxQ", (char) (C0419.m1520046D046D046D() ^ 402053524), (char) (C0421.m1523046D046D046D046D() ^ (-2116079767)), (char) (C0420.m1522046D046D() ^ 831682820))).append(this.f651043C043C043C043C043C).append(C0441.m1559040F040F040F("b\u00068#\u007f;buAm", (char) (C0420.m1522046D046D() ^ 831683043), (char) (C0420.m1522046D046D() ^ 831682824))).append(this.f653043C043C043C043C).append(C0441.m1557040F040F040F040F("\u0012", (char) (C0420.m1522046D046D() ^ 831682839), (char) (C0418.m1516046D046D046D() ^ 1672317514), (char) (C0420.m1522046D046D() ^ 831682822))).toString();
        }

        /* JADX INFO: renamed from: Ц042604260426Ц0426Ц, reason: contains not printable characters and from getter */
        public final InterfaceC0173 getF653043C043C043C043C() {
            return this.f653043C043C043C043C;
        }

        /* JADX INFO: renamed from: Ц0426Ц0426Ц0426Ц, reason: contains not printable characters and from getter */
        public final BluetoothDevice getF651043C043C043C043C043C() {
            return this.f651043C043C043C043C043C;
        }

        /* JADX INFO: renamed from: Ц0426ЦЦЦ0426Ц, reason: contains not printable characters */
        public final BluetoothDevice m93604260426() {
            return this.f651043C043C043C043C043C;
        }

        /* JADX INFO: renamed from: ЦЦ04260426Ц0426Ц, reason: contains not printable characters and from getter */
        public final C0141 getF652043C043C043C043C() {
            return this.f652043C043C043C043C;
        }

        /* JADX INFO: renamed from: ЦЦ0426ЦЦ0426Ц, reason: contains not printable characters */
        public final InterfaceC0173 m93804260426() {
            return this.f653043C043C043C043C;
        }

        /* JADX INFO: renamed from: ЦЦЦ0426Ц0426Ц, reason: contains not printable characters */
        public final C0178 m93904260426(C0141 c0141, BluetoothDevice bluetoothDevice, InterfaceC0173 interfaceC0173) {
            Intrinsics.checkParameterIsNotNull(c0141, C0441.m1557040F040F040F040F("\b\t\u0011\u0016\u0013\u0001\u000ba\u0002\u0012\u0004|}", (char) (C0418.m1516046D046D046D() ^ 1672317619), (char) (C0421.m1523046D046D046D046D() ^ (-2116079730)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
            Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1557040F040F040F040F("8AI8F@?C6\u00111A3,-", (char) (C0420.m1522046D046D() ^ 831682873), (char) (C0418.m1516046D046D046D() ^ 1672317659), (char) (C0420.m1522046D046D() ^ 831682818)));
            Intrinsics.checkParameterIsNotNull(interfaceC0173, C0441.m1559040F040F040F("iljbfjd", (char) (C0419.m1520046D046D046D() ^ 402053420), (char) (C0419.m1520046D046D046D() ^ 402053593)));
            return new C0178(c0141, bluetoothDevice, interfaceC0173);
        }

        /* JADX INFO: renamed from: ЦЦЦЦЦ0426Ц, reason: contains not printable characters */
        public final C0141 m9400426() {
            return this.f652043C043C043C043C;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααδααα$αδδδααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "Landroid/bluetooth/BluetoothGattService;", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final class C0179 extends Lambda implements Function2<Integer, BluetoothGattService, Unit> {

        /* JADX INFO: renamed from: сс0441сссс, reason: contains not printable characters */
        public final /* synthetic */ Semaphore f6540441;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0179(Semaphore semaphore) {
            super(2);
            this.f6540441 = semaphore;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m941042604260426(((Number) obj).intValue(), (BluetoothGattService) obj2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: Ц0426ЦЦ04260426Ц, reason: contains not printable characters */
        public final void m941042604260426(int i, BluetoothGattService bluetoothGattService) {
            Intrinsics.checkParameterIsNotNull(bluetoothGattService, C0441.m1559040F040F040F("Bhvxx\u0005y|\u0004\u00030\u0002s\u0006u\u0003{\f}\f:LZ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)), (char) (C0420.m1522046D046D() ^ 831682825)));
            this.f6540441.release();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0176(InterfaceC0599 interfaceC0599, Context context, InterfaceC0166 interfaceC0166, InterfaceC0164 interfaceC0164) {
        super(interfaceC0599, context, interfaceC0166, interfaceC0164);
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("ofh`H[dVQS", (char) (C0420.m1522046D046D() ^ 831682824), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("\u001et\"\")\u001b/,", (char) (C0421.m1523046D046D046D046D() ^ (-2116079766)), (char) (C0420.m1522046D046D() ^ 831682816)));
        Intrinsics.checkParameterIsNotNull(interfaceC0166, C0441.m1557040F040F040F040F("NKUTIGHO", (char) (C0420.m1522046D046D() ^ 831682832), (char) (C0418.m1516046D046D046D() ^ 1672317489), (char) (C0420.m1522046D046D() ^ 831682818)));
        Intrinsics.checkParameterIsNotNull(interfaceC0164, C0441.m1559040F040F040F("R\u0005\u0005[H\u007f\u0011RkZmXr\u0005\u0011y(Ks", (char) (C0418.m1516046D046D046D() ^ 1672317682), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        Logger logger = LoggerFactory.getLogger((Class<?>) C0176.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f642043C043C043C043C = logger;
        this.f644043C043C043C043C = SessionState.CLOSED;
    }

    /* JADX INFO: renamed from: Ц042604260426ЦЦ0426, reason: contains not printable characters */
    private final void m9180426042604260426(C0178 c0178, BluetoothDevice bluetoothDevice) {
        this.f646043C043C043C = C0178.m933042604260426(c0178, null, bluetoothDevice, null, 5, null);
    }

    /* JADX INFO: renamed from: Ц0426Ц042604260426Ц, reason: contains not printable characters */
    private final void m9200426042604260426(SessionState sessionState) {
        this.f644043C043C043C043C = sessionState;
        m7420426().mo840464046404640464(sessionState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ЦЦ0426042604260426Ц, reason: contains not printable characters */
    private final C0178 m9210426042604260426(String str, BluetoothDevice bluetoothDevice, Function0 function0) {
        C0178 c0178;
        Object obj = this.f646043C043C043C;
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Logger unused = this.f642043C043C043C043C;
                String str2 = str + C0441.m1557040F040F040F040F("<~{\u0006\u00057\tzwx{\bus.\u0005tpx)vvz%grpoebrb`", (char) (C0421.m1523046D046D046D046D() ^ (-2116079736)), (char) (C0418.m1516046D046D046D() ^ 1672317566), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)));
                function0.invoke();
                throw null;
            }
            c0178 = (C0178) Boolean.valueOf(zBooleanValue);
        } else if (!(obj instanceof C0178)) {
            c0178 = obj;
            Logger unused2 = this.f642043C043C043C043C;
            String str3 = str + C0441.m1559040F040F040F("q45?BtJ<=>EQCA\u007fV*&2b44<f-8:930D4V", (char) (C0418.m1516046D046D046D() ^ 1672317541), (char) (C0419.m1520046D046D046D() ^ 402053594));
            function0.invoke();
            throw null;
        }
        c0178 = obj;
        if (Intrinsics.areEqual(bluetoothDevice.getAddress(), c0178.getF651043C043C043C043C043C().getAddress())) {
            return c0178;
        }
        Logger unused3 = this.f642043C043C043C043C;
        String str4 = C0441.m1559040F040F040F("~+g\u007f\u0014oK\u000bc\tw\u0015\u001flr\u001c@\u000e\u0019$\\\u001b=Ng\u0013pc'<:^9&*sIi", (char) (C0419.m1520046D046D046D() ^ 402053418), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))) + bluetoothDevice.getAddress() + C0441.m1557040F040F040F040F("=\u001a", (char) (C0421.m1523046D046D046D046D() ^ (-2116079820)), (char) (C0418.m1516046D046D046D() ^ 1672317604), (char) (C0418.m1516046D046D046D() ^ 1672317495)) + C0441.m1557040F040F040F040F("PU?o(]]Fwg\u0014Kbw)1'\u001d\u001dr8W,=", (char) (C0420.m1522046D046D() ^ 831683052), (char) (C0420.m1522046D046D() ^ 831682977), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))) + c0178.getF651043C043C043C043C043C().getAddress();
        function0.invoke();
        throw null;
    }

    /* JADX INFO: renamed from: ЦЦЦ0426ЦЦ0426, reason: contains not printable characters */
    private final void m92404260426(InterfaceC0173 interfaceC0173, String str) {
        if (!interfaceC0173.mo90904260426042604260426()) {
            m9200426042604260426(SessionState.RECEIVE);
            return;
        }
        m9200426042604260426(SessionState.TRANSMIT);
        byte[] bArrMo914042604260426 = interfaceC0173.mo914042604260426();
        Intrinsics.checkExpressionValueIsNotNull(bArrMo914042604260426, C0441.m1557040F040F040F040F("\"\u001exJ+\u0007}!?\u000f\u007fu0\u001by[4=", (char) (C0420.m1522046D046D() ^ 831682894), (char) (C0419.m1520046D046D046D() ^ 402053446), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        mo74404260426(str, bArrMo914042604260426);
    }

    /* JADX INFO: renamed from: Ц04260426042604260426Ц, reason: contains not printable characters */
    public final void m92504260426042604260426(BluetoothDevice bluetoothDevice) {
        BluetoothDevice f651043c043c043c043c043c;
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1557040F040F040F040F("? yDR{)R\u0003=cQr\u0004\u000b", (char) (C0419.m1520046D046D046D() ^ 402053387), (char) (C0419.m1520046D046D046D() ^ 402053540), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        BluetoothGattServer bluetoothGattServer = this.f645043C043C043C043C;
        if (bluetoothGattServer != null) {
            C0178 c0178 = this.f646043C043C043C;
            if (Intrinsics.areEqual((c0178 == null || (f651043c043c043c043c043c = c0178.getF651043C043C043C043C043C()) == null) ? null : f651043c043c043c043c043c.getAddress(), bluetoothDevice.getAddress())) {
                return;
            }
            bluetoothGattServer.connect(bluetoothDevice, false);
            C0177 c0177 = new C0177(bluetoothGattServer, bluetoothDevice);
            if (!m7420426().mo88046404640464(bluetoothDevice.getAddress())) {
                c0177.invoke(GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("6cjb[\u0018gio\u001ccgmd!vki%jl~rmp,", (char) (C0418.m1516046D046D046D() ^ 1672317566), (char) (C0418.m1516046D046D046D() ^ 1672317468), (char) (C0420.m1522046D046D() ^ 831682816))).append(bluetoothDevice.getAddress()).append(C0441.m1557040F040F040F040F("\u000be?q\u0013!\u0010a\u00122>X}\u0004YaM\u0016(uyUA~\u0017\u0018j\\q9=W.", (char) (C0418.m1516046D046D046D() ^ 1672317661), (char) (C0419.m1520046D046D046D() ^ 402053576), (char) (C0419.m1520046D046D046D() ^ 402053596))).append(C0441.m1557040F040F040F040F("\u001a9ACG?E?xL@MRCRT\u0001HUSR\u0006", (char) (C0421.m1523046D046D046D046D() ^ (-2116079701)), (char) (C0420.m1522046D046D() ^ 831682881), (char) (402053595 ^ C0419.m1520046D046D046D()))).append(bluetoothDevice.getAddress()).toString());
                return;
            }
            C0178 c0179 = this.f646043C043C043C;
            if (c0179 != null) {
                c0177.invoke(GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("-W\\NQSg\rGRPOMJZJ`\u001bnh qc^XXd\u0011", (char) (C0419.m1520046D046D046D() ^ 402053583), (char) (C0418.m1516046D046D046D() ^ 1672317492))).append(c0179.getF651043C043C043C043C043C().getAddress()).append(C0441.m1559040F040F040F("rc", (char) (C0420.m1522046D046D() ^ 831683002), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)))).append(C0441.m1557040F040F040F040F("\u0001 (*.&,&_3'49*9;g/<:9l", (char) (C0421.m1523046D046D046D046D() ^ (-2116079619)), (char) (C0420.m1522046D046D() ^ 831682909), (char) (402053595 ^ C0419.m1520046D046D046D()))).append(bluetoothDevice.getAddress()).toString());
                return;
            }
            GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("\u001ax4QF \u000bI\u0016b_2\u0014", (char) (C0419.m1520046D046D046D() ^ 402053517), (char) (C0418.m1516046D046D046D() ^ 1672317489))).append(bluetoothDevice.getAddress()).toString();
            C0141 c0141 = new C0141(bluetoothDevice.getAddress(), bluetoothDevice.getName());
            InterfaceC0173 interfaceC0173Mo81046404640464 = m7420426().mo81046404640464(c0141);
            if (interfaceC0173Mo81046404640464 == null || !interfaceC0173Mo81046404640464.mo9110426042604260426(c0141)) {
                c0177.invoke(GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("\u001bHOG@|LNDp5BBC;:<h>:k13E)$'b", (char) (C0418.m1516046D046D046D() ^ 1672317587), (char) (C0420.m1522046D046D() ^ 831682816))).append(c0141.address()).toString());
            } else {
                this.f646043C043C043C = new C0178(c0141, bluetoothDevice, interfaceC0173Mo81046404640464);
                m9200426042604260426(SessionState.CONNECTED);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ц04260426ЦЦЦ0426, reason: contains not printable characters */
    public final void m926042604260426(BluetoothDevice bluetoothDevice) {
        C0178 c0178;
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1559040F040F040F("\u001b\u001b+\u001d\u0016\u0017", (char) (C0420.m1522046D046D() ^ 831683016), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        bluetoothDevice.getAddress();
        String strM1559040F040F040F = C0441.m1559040F040F040F("n`ghl\\:Zj\\UV9b@RMOc=W9KHILXF", (char) (C0419.m1520046D046D046D() ^ 402053390), (char) (C0420.m1522046D046D() ^ 831682820));
        Object obj = this.f646043C043C043C;
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Logger unused = this.f642043C043C043C043C;
                String str = strM1559040F040F040F + C0441.m1559040F040F040F("j/.:;oC769>L<<xQCAK}MOU\u0002FSSTLK]OO", (char) (C0421.m1523046D046D046D046D() ^ (-2116079636)), (char) (C0420.m1522046D046D() ^ 831682818));
                return;
            }
            c0178 = (C0178) Boolean.valueOf(zBooleanValue);
        } else if (!(obj instanceof C0178)) {
            c0178 = obj;
            Logger unused2 = this.f642043C043C043C043C;
            String str2 = strM1559040F040F040F + C0441.m1559040F040F040F("H[\u001b\u000b\u000bb]\u00011$}5rc\u001f\u001dRE\u0017DU/^\u000eS\u00101i\u000f\u001fXo~", (char) (C0418.m1516046D046D046D() ^ 1672317535), (char) (C0418.m1516046D046D046D() ^ 1672317500));
            return;
        }
        c0178 = obj;
        if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), c0178.getF651043C043C043C043C043C().getAddress())) {
            Logger unused3 = this.f642043C043C043C043C;
            String str3 = C0441.m1559040F040F040F("_cl[fdcYVfVT\u000fQNXW\n[MJKNZHF\u0001FNP|@@PB;<u", (char) (C0419.m1520046D046D046D() ^ 402053471), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))) + bluetoothDevice.getAddress() + C0441.m1557040F040F040F040F("*\u001f", (char) (C0418.m1516046D046D046D() ^ 1672317682), (char) (C0420.m1522046D046D() ^ 831682997), (char) (1672317492 ^ C0418.m1516046D046D046D())) + C0441.m1557040F040F040F040F("t\u0007\u0005/q|zyol|lj%hhxjcd\u001efo\u001b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079637)), (char) (C0418.m1516046D046D046D() ^ 1672317652), (char) (C0419.m1520046D046D046D() ^ 402053594)) + c0178.getF651043C043C043C043C043C().getAddress();
            return;
        }
        m9180426042604260426(c0178, bluetoothDevice);
        InterfaceC0173 f653043c043c043c043c = c0178.getF653043C043C043C043C();
        String address = bluetoothDevice.getAddress();
        Intrinsics.checkExpressionValueIsNotNull(address, C0441.m1557040F040F040F040F("#\u001bJgtk\u0015,O+X'E}", (char) (C0418.m1516046D046D046D() ^ 1672317577), (char) (C0419.m1520046D046D046D() ^ 402053479), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        m92404260426(f653043c043c043c043c, address);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ц0426Ц0426ЦЦ0426, reason: contains not printable characters */
    public final void m927042604260426(BluetoothDevice bluetoothDevice, BluetoothGattDescriptor bluetoothGattDescriptor) {
        C0178 c0178;
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1559040F040F040F("\\\\l^WX", (char) (C0418.m1516046D046D046D() ^ 1672317592), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        Intrinsics.checkParameterIsNotNull(bluetoothGattDescriptor, C0441.m1559040F040F040F("OO\\KYOUXRT", (char) (C0418.m1516046D046D046D() ^ 1672317600), (char) (C0420.m1522046D046D() ^ 831682823)));
        String strM1557040F040F040F040F = C0441.m1557040F040F040F040F("OP<L;I?797&@\u001e>B624-*<0537", (char) (C0418.m1516046D046D046D() ^ 1672317678), (char) (C0419.m1520046D046D046D() ^ 402053485), (char) (C0419.m1520046D046D046D() ^ 402053594));
        Object obj = this.f646043C043C043C;
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Logger unused = this.f642043C043C043C043C;
                String str = strM1557040F040F040F040F + C0441.m1557040F040F040F040F("-;\u001cqTr\beF\u0013yQ#\r\u000bM!hTP\u0002m5KqH*tN7\u000bfH", (char) (C0420.m1522046D046D() ^ 831682829), (char) (C0418.m1516046D046D046D() ^ 1672317550), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)));
                return;
            }
            c0178 = (C0178) Boolean.valueOf(zBooleanValue);
        } else if (!(obj instanceof C0178)) {
            c0178 = obj;
            Logger unused2 = this.f642043C043C043C043C;
            String str2 = strM1557040F040F040F040F + C0441.m1557040F040F040F040F("R\u0017\u0016\"#W+\u001f\u001e!&4$$`9+)3e57=i.;;<43E77", (char) (C0419.m1520046D046D046D() ^ 402053576), (char) (C0418.m1516046D046D046D() ^ 1672317524), (char) (C0418.m1516046D046D046D() ^ 1672317488));
            return;
        }
        c0178 = obj;
        if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), c0178.getF651043C043C043C043C043C().getAddress())) {
            Logger unused3 = this.f642043C043C043C043C;
            String str3 = C0441.m1559040F040F040F(";?H7B@?52B20j-*43e7)&'*6$\"\\\"*,X\u001c\u001c,\u001e\u0017\u0018Q", (char) (C0421.m1523046D046D046D046D() ^ (-2116079759)), (char) (C0419.m1520046D046D046D() ^ 402053592)) + bluetoothDevice.getAddress() + C0441.m1557040F040F040F040F("DU", (char) (C0418.m1516046D046D046D() ^ 1672317603), (char) (C0420.m1522046D046D() ^ 831683042), (char) (C0420.m1522046D046D() ^ 831682819)) + C0441.m1559040F040F040F("j~~+o||}ut\u0007xx5z|\u000f\u0003}\u0001<\u0007\u0012?", (char) (C0421.m1523046D046D046D046D() ^ (-2116079706)), (char) (C0420.m1522046D046D() ^ 831682822)) + c0178.getF651043C043C043C043C043C().getAddress();
            return;
        }
        c0178.getF652043C043C043C043C().m779041A041A(true);
        BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
        Intrinsics.checkExpressionValueIsNotNull(characteristic, C0441.m1557040F040F040F040F("q+\u00108\"Q/kAz\u000f~\\\fu\u001fwA\rR b>k<", (char) (C0418.m1516046D046D046D() ^ 1672317624), (char) (C0421.m1523046D046D046D046D() ^ (-2116079763)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        this.f647043C043C043C = characteristic.getUuid();
        BluetoothGattCharacteristic characteristic2 = bluetoothGattDescriptor.getCharacteristic();
        Intrinsics.checkExpressionValueIsNotNull(characteristic2, C0441.m1557040F040F040F040F("\u0015\u0017&\u0017'\u001f',(,h\u001f%\u001f1!$6(6.9;1,", (char) (C0419.m1520046D046D046D() ^ 402053424), (char) (C0420.m1522046D046D() ^ 831683003), (char) (1672317488 ^ C0418.m1516046D046D046D())));
        BluetoothGattService service = characteristic2.getService();
        Intrinsics.checkExpressionValueIsNotNull(service, C0441.m1559040F040F040F("88E4B8>A;=w,0(8&'7'3)22&\u001fh-\u001e*-\u001f\u0018\u0019", (char) (C0418.m1516046D046D046D() ^ 1672317599), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        this.f641043C043C043C043C043C = service.getUuid();
        m9200426042604260426(SessionState.SUBSCRIBED);
        m9180426042604260426(c0178, bluetoothDevice);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ц0426ЦЦЦЦ0426, reason: contains not printable characters */
    public final void m92804260426(BluetoothDevice bluetoothDevice, int i) {
        C0178 c0178;
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1559040F040F040F("vx\u000b~y|", (char) (C0419.m1520046D046D046D() ^ 402053459), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        String strM1559040F040F040F = C0441.m1559040F040F040F("nvxGmguonn", (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)), (char) (C0418.m1516046D046D046D() ^ 1672317494));
        Object obj = this.f646043C043C043C;
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Logger unused = this.f642043C043C043C043C;
                String str = strM1559040F040F040F + C0441.m1557040F040F040F040F("d'$.-_1# !$0\u001e\u001cV-\u001d\u0019!Q\u001f\u001f#M\u0010\u001b\u0019\u0018\u000e\u000b\u001b\u000b\t", (char) (C0418.m1516046D046D046D() ^ 1672317670), (char) (C0419.m1520046D046D046D() ^ 402053564), (char) (C0418.m1516046D046D046D() ^ 1672317494));
                return;
            }
            c0178 = (C0178) Boolean.valueOf(zBooleanValue);
        } else if (!(obj instanceof C0178)) {
            c0178 = obj;
            Logger unused2 = this.f642043C043C043C043C;
            String str2 = strM1559040F040F040F + C0441.m1559040F040F040F("S\u0016\u0013\u001d$V(\u001a\u001f #/%#]4\f\b\u0010@\u0016\u0016\u001aD\u000f\u001a\u0018\u0017\u0015\u0012\"\u0012w", (char) (C0419.m1520046D046D046D() ^ 402053527), (char) (C0420.m1522046D046D() ^ 831682816));
            return;
        }
        c0178 = obj;
        if (Intrinsics.areEqual(bluetoothDevice.getAddress(), c0178.getF651043C043C043C043C043C().getAddress())) {
            m9180426042604260426(c0178, bluetoothDevice);
            c0178.getF653043C043C043C043C().mo915042604260426(i);
        } else {
            Logger unused3 = this.f642043C043C043C043C;
            String str3 = C0441.m1557040F040F040F040F("\u0013\u0019$\u0015\"\"#\u001b\u001a,\u001e\u001eZ\u001f\u001e*+_3'&).<,,h0:>l24F:58s", (char) (C0418.m1516046D046D046D() ^ 1672317654), (char) (C0421.m1523046D046D046D046D() ^ (-2116079636)), (char) (C0420.m1522046D046D() ^ 831682816)) + bluetoothDevice.getAddress() + C0441.m1557040F040F040F040F("m`", (char) (C0419.m1520046D046D046D() ^ 402053480), (char) (C0420.m1522046D046D() ^ 831682933), (char) (C0420.m1522046D046D() ^ 831682817)) + C0441.m1559040F040F040F("-?=g*532(%5%#]!!1#\u001c\u001dV\u001f(S", (char) (C0418.m1516046D046D046D() ^ 1672317568), (char) (C0418.m1516046D046D046D() ^ 1672317491)) + c0178.getF651043C043C043C043C043C().getAddress();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ЦЦ04260426ЦЦ0426, reason: contains not printable characters */
    public final void m929042604260426(BluetoothDevice bluetoothDevice) {
        C0178 c0178;
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1557040F040F040F040F("=S\u0019P\u001fY", (char) (C0418.m1516046D046D046D() ^ 1672317667), (char) (C0419.m1520046D046D046D() ^ 402053600), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        String strM1559040F040F040F = C0441.m1559040F040F040F("'!'*\u0018*\u001b+#\u001d!!\u0012.\u000e06,*.)(<299?", (char) (C0420.m1522046D046D() ^ 831683044), (char) (C0418.m1516046D046D046D() ^ 1672317501));
        Object obj = this.f646043C043C043C;
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Logger unused = this.f642043C043C043C043C;
                String str = strM1559040F040F040F + C0441.m1559040F040F040F("zx#KQX\u001d5hLP=]`&]y\u0003Ax\r3(MVL'v9#\u0016h=", (char) (C0418.m1516046D046D046D() ^ 1672317550), (char) (C0419.m1520046D046D046D() ^ 402053598));
                return;
            }
            c0178 = (C0178) Boolean.valueOf(zBooleanValue);
        } else if (!(obj instanceof C0178)) {
            c0178 = obj;
            Logger unused2 = this.f642043C043C043C043C;
            String str2 = strM1559040F040F040F + C0441.m1557040F040F040F040F("p30:9k=/,-0<*(b9)%-]++/Y\u001c'%$\u001a\u0017'\u0017\u0015", (char) (C0418.m1516046D046D046D() ^ 1672317650), (char) (C0419.m1520046D046D046D() ^ 402053603), (char) (C0419.m1520046D046D046D() ^ 402053594));
            return;
        }
        c0178 = obj;
        if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), c0178.getF651043C043C043C043C043C().getAddress())) {
            Logger unused3 = this.f642043C043C043C043C;
            String str3 = C0441.m1557040F040F040F040F("\"G!l[Qh\u007f\u0016|0u\u0007\u0012s-~\u000eeHP\u001d1Z2\u0007\u001eNI9AoPTQFe5", (char) (C0418.m1516046D046D046D() ^ 1672317449), (char) (C0418.m1516046D046D046D() ^ 1672317687), (char) (C0419.m1520046D046D046D() ^ 402053592)) + bluetoothDevice.getAddress() + C0441.m1559040F040F040F("@[", (char) (C0418.m1516046D046D046D() ^ 1672317632), (char) (C0418.m1516046D046D046D() ^ 1672317500)) + C0441.m1557040F040F040F040F("ugMCmXZI\u0003_WS9OZJ^0\r]~#4K", (char) (C0420.m1522046D046D() ^ 831683051), (char) (C0421.m1523046D046D046D046D() ^ (-2116079805)), (char) (C0419.m1520046D046D046D() ^ 402053597)) + c0178.getF651043C043C043C043C043C().getAddress();
        } else {
            c0178.getF652043C043C043C043C().m779041A041A(false);
            m9180426042604260426(c0178, bluetoothDevice);
            m9200426042604260426(SessionState.UNSUBSCRIBED);
        }
    }

    @Override // p000.AbstractC0121
    /* JADX INFO: renamed from: ЦЦ0426Ц0426ЦЦ */
    public boolean mo74404260426(String str, byte[] bArr) {
        C0178 c0178;
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("+\"\u0007\u0007n\u001f$", (char) (C0421.m1523046D046D046D046D() ^ (-2116079635)), (char) (C0420.m1522046D046D() ^ 831682842), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("cST[Tb", (char) (C0421.m1523046D046D046D046D() ^ (-2116079773)), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        BluetoothGattServer bluetoothGattServer = this.f645043C043C043C043C;
        if (bluetoothGattServer == null || (c0178 = this.f646043C043C043C) == null || !Intrinsics.areEqual(c0178.getF652043C043C043C043C().address(), str) || !c0178.getF652043C043C043C043C().m778041A041A041A041A()) {
            return false;
        }
        BluetoothGattCharacteristic characteristic = bluetoothGattServer.getService(this.f641043C043C043C043C043C).getCharacteristic(this.f647043C043C043C);
        Intrinsics.checkExpressionValueIsNotNull(characteristic, C0441.m1559040F040F040F("_c[kYZjZf\\eeYR", (char) (C0419.m1520046D046D046D() ^ 402053599), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        characteristic.setValue(bArr);
        boolean zNotifyCharacteristicChanged = bluetoothGattServer.notifyCharacteristicChanged(c0178.getF651043C043C043C043C043C(), characteristic, false);
        Boolean.valueOf(zNotifyCharacteristicChanged);
        return zNotifyCharacteristicChanged;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ЦЦ0426ЦЦЦ0426, reason: contains not printable characters */
    public final void m93004260426(BluetoothDevice bluetoothDevice, byte[] bArr) {
        C0178 c0178;
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1557040F040F040F040F("MM]OHI", (char) (C0421.m1523046D046D046D046D() ^ (-2116079818)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079778)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("gW\\cXf", (char) (C0418.m1516046D046D046D() ^ 1672317633), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        String strM1559040F040F040F = C0441.m1559040F040F040F("xjmvq\u0002`tsv{\nyy", (char) (C0421.m1523046D046D046D046D() ^ (-2116079706)), (char) (C0418.m1516046D046D046D() ^ 1672317490));
        Object obj = this.f646043C043C043C;
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Logger unused = this.f642043C043C043C043C;
                String str = strM1559040F040F040F + C0441.m1559040F040F040F(".9Et\u001d\r7+W\n\b;Ta)#0!\u0004+9\u0014p\"5+\nc.\u001c~S$", (char) (C0420.m1522046D046D() ^ 831682936), (char) (C0419.m1520046D046D046D() ^ 402053587));
                return;
            }
            c0178 = (C0178) Boolean.valueOf(zBooleanValue);
        } else if (!(obj instanceof C0178)) {
            c0178 = obj;
            Logger unused2 = this.f642043C043C043C043C;
            String str2 = strM1559040F040F040F + C0441.m1559040F040F040F("O\u0012\u000f\u0019\u0018J\u001c\u000e\u000b\f\u000f\u001b\t\u0007A\u0018\b\u0004\f<\n\n\u000e8z\u0006\u0004\u0003xu\u0006us", (char) (C0419.m1520046D046D046D() ^ 402053619), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)));
            return;
        }
        c0178 = obj;
        if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), c0178.getF651043C043C043C043C043C().getAddress())) {
            Logger unused3 = this.f642043C043C043C043C;
            String str3 = C0441.m1559040F040F040F("IMVEPNMC@P@>x;8BAsE7458D20j08:f**:,%&_", (char) (C0419.m1520046D046D046D() ^ 402053526), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))) + bluetoothDevice.getAddress() + C0441.m1557040F040F040F040F("\u001c\u000f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079760)), (char) (C0418.m1516046D046D046D() ^ 1672317581), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))) + C0441.m1559040F040F040F("-?=g*532(%5%#]!!1#\u001c\u001dV\u001f(S", (char) (C0420.m1522046D046D() ^ 831683033), (char) (C0418.m1516046D046D046D() ^ 1672317495)) + c0178.getF651043C043C043C043C043C().getAddress();
            return;
        }
        c0178.getF653043C043C043C043C().mo912042604260426();
        m9180426042604260426(c0178, bluetoothDevice);
        GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("cSX_\\jK]^_frdb; ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079660)), (char) (C0420.m1522046D046D() ^ 831682817))).append(HexUtils.toHex(bArr)).append(C0441.m1557040F040F040F040F("[2\u0012B\u0005\u0018/", (char) (C0420.m1522046D046D() ^ 831682875), (char) (C0419.m1520046D046D046D() ^ 402053376), (char) (1672317495 ^ C0418.m1516046D046D046D()))).append(bluetoothDevice.getAddress()).toString();
        c0178.getF653043C043C043C043C().mo9130426042604260426(bArr);
        InterfaceC0173 f653043c043c043c043c = c0178.getF653043C043C043C043C();
        String address = bluetoothDevice.getAddress();
        Intrinsics.checkExpressionValueIsNotNull(address, C0441.m1559040F040F040F("ffvhab*\\^]j\\ih", (char) (C0418.m1516046D046D046D() ^ 1672317640), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        m92404260426(f653043c043c043c043c, address);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ЦЦЦЦЦЦ0426, reason: contains not printable characters */
    public final void m9310426(BluetoothDevice bluetoothDevice) {
        C0178 c0178;
        Intrinsics.checkParameterIsNotNull(bluetoothDevice, C0441.m1559040F040F040F("DFXLGJ", (char) (C0418.m1516046D046D046D() ^ 1672317693), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        String strM1557040F040F040F040F = C0441.m1557040F040F040F040F("\u0005\u000b\u0016\u0007\u0014\u0014\u0015\r\f\u001e\u0010\u0010", (char) (C0419.m1520046D046D046D() ^ 402053584), (char) (C0420.m1522046D046D() ^ 831682922), (char) (C0419.m1520046D046D046D() ^ 402053599));
        Object obj = this.f646043C043C043C;
        if (obj instanceof Boolean) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!zBooleanValue) {
                Logger unused = this.f642043C043C043C043C;
                String str = strM1557040F040F040F040F + C0441.m1559040F040F040F("\u007fDCOP\u0005XLKNSaQQ\u000efXV`\u0013bdj\u0017[hhia`rdd", (char) (C0420.m1522046D046D() ^ 831683054), (char) (C0418.m1516046D046D046D() ^ 1672317490));
                return;
            }
            c0178 = (C0178) Boolean.valueOf(zBooleanValue);
        } else if (!(obj instanceof C0178)) {
            c0178 = obj;
            Logger unused2 = this.f642043C043C043C043C;
            String str2 = strM1557040F040F040F040F + C0441.m1559040F040F040F("|A@LM\u0002UIHKP^NN\u000bcUS]\u0010_ag\u0014Xeef^]oaa", (char) (C0418.m1516046D046D046D() ^ 1672317679), (char) (C0419.m1520046D046D046D() ^ 402053593));
            return;
        }
        c0178 = obj;
        if (!Intrinsics.areEqual(bluetoothDevice.getAddress(), c0178.getF651043C043C043C043C043C().getAddress())) {
            Logger unused3 = this.f642043C043C043C043C;
            String str3 = C0441.m1557040F040F040F040F("\u001e^Y)sB__\u007f?5UE\f~8l-6\fJt\u0010\"3iETt&p]}+$p\rb", (char) (C0420.m1522046D046D() ^ 831683000), (char) (C0419.m1520046D046D046D() ^ 402053466), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))) + bluetoothDevice.getAddress() + C0441.m1559040F040F040F("yl", (char) (C0419.m1520046D046D046D() ^ 402053473), (char) (C0419.m1520046D046D046D() ^ 402053599)) + C0441.m1559040F040F040F("(<<h-::;32D66r8:L@;>yDO|", (char) (C0419.m1520046D046D046D() ^ 402053561), (char) (C0420.m1522046D046D() ^ 831682822)) + c0178.getF651043C043C043C043C043C().getAddress();
        } else {
            m7420426().mo87046404640464(c0178.getF652043C043C043C043C(), this.f644043C043C043C043C);
            c0178.getF653043C043C043C043C().mo91604260426();
            m9200426042604260426(SessionState.DISCONNECTED);
            this.f646043C043C043C = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0057  */
    @Override // p000.AbstractC0121
    /* JADX INFO: renamed from: д04340434д043404340434 */
    public void mo74804340434043404340434(boolean z) {
        BluetoothGattServer bluetoothGattServer = this.f645043C043C043C043C;
        if (bluetoothGattServer != null) {
            C0178 c0178 = this.f646043C043C043C;
            Unit unit = null;
            if (c0178 != null) {
                GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("Gktcnlka^nbf^\u0016[fb_\u0011", (char) (C0420.m1522046D046D() ^ 831682893), (char) (C0418.m1516046D046D046D() ^ 1672317594), (char) (C0418.m1516046D046D046D() ^ 1672317494))).append(c0178.getF651043C043C043C043C043C().getAddress()).toString();
                bluetoothGattServer.cancelConnection(c0178.getF651043C043C043C043C043C());
                m9200426042604260426(SessionState.TIMEOUT);
                m9310426(c0178.getF651043C043C043C043C043C());
                this.f646043C043C043C = null;
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                Unit unit2 = Unit.INSTANCE;
            }
        } else {
            Unit unit3 = Unit.INSTANCE;
        }
        if (z) {
            m74004260426();
        }
    }

    @Override // p000.AbstractC0121
    /* JADX INFO: renamed from: д0434д0434043404340434 */
    public boolean mo74904340434043404340434() {
        BluetoothGattServer bluetoothGattServer = this.f645043C043C043C043C;
        if (bluetoothGattServer == null) {
            return true;
        }
        GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("\bx\n5c\u0016r\u001b!\u007f\rn\u00056D4\u0005i?~#", (char) (C0421.m1523046D046D046D046D() ^ (-2116079623)), (char) (C0419.m1520046D046D046D() ^ 402053587))).append(C0082.m619047C047C(bluetoothGattServer.hashCode())).toString();
        bluetoothGattServer.close();
        this.f645043C043C043C043C = null;
        this.f643043C043C043C043C = null;
        this.f641043C043C043C043C043C = null;
        this.f647043C043C043C = null;
        m7420426().mo65041D041D();
        return true;
    }

    @Override // p000.AbstractC0121
    /* JADX INFO: renamed from: ддд0434043404340434 */
    public boolean mo7510434043404340434() throws InterruptedException {
        InterfaceC0164 interfaceC0164M73904260426 = m73904260426();
        Semaphore semaphore = new Semaphore(0);
        InterfaceC0599 interfaceC0599M7460426 = m7460426();
        Intrinsics.checkExpressionValueIsNotNull(interfaceC0599M7460426, C0441.m1559040F040F040F("qjnhRgrfcg", (char) (C0421.m1523046D046D046D046D() ^ (-2116079780)), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        C0123 c0123 = new C0123(interfaceC0599M7460426, this, new C0179(semaphore));
        this.f643043C043C043C043C = c0123;
        BluetoothGattServer bluetoothGattServerOpenGattServer = m75004340434043404340434().openGattServer(m7450426(), c0123);
        if (bluetoothGattServerOpenGattServer == null) {
            return false;
        }
        this.f645043C043C043C043C = bluetoothGattServerOpenGattServer;
        GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("\u0002$\u001a$\u001c\u001cX\u0001{\u0010\u0011]\u0012%38(6~e", (char) (C0418.m1516046D046D046D() ^ 1672317441), (char) (C0420.m1522046D046D() ^ 831682946), (char) (C0418.m1516046D046D046D() ^ 1672317488))).append(C0082.m619047C047C(bluetoothGattServerOpenGattServer.hashCode())).toString();
        Iterator<Integer> it = interfaceC0164M73904260426.mo538047E047E().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            UUID uuidM1072041904190419 = C0227.m1072041904190419(interfaceC0164M73904260426.mo530047E047E047E(), iIntValue);
            UUID uuidM107304190419 = C0227.m107304190419(interfaceC0164M73904260426.mo51904140414041404140414(), iIntValue);
            UUID uuidFromString = UUID.fromString(interfaceC0164M73904260426.mo537047E());
            String str = C0441.m1559040F040F040F("r\u0006\u0010\u0015\u0005\u007f~T7", (char) (C0419.m1520046D046D046D() ^ 402053445), (char) (C0418.m1516046D046D046D() ^ 1672317493)) + uuidM1072041904190419 + C0441.m1557040F040F040F040F("M:lx!E\u001aMr<*k\u0013<%UX", (char) (C0420.m1522046D046D() ^ 831682861), (char) (C0421.m1523046D046D046D046D() ^ (-2116079790)), (char) (C0420.m1522046D046D() ^ 831682819)) + uuidM107304190419 + C0441.m1557040F040F040F040F("-9KeCe4r> Nt0", (char) (C0420.m1522046D046D() ^ 831682829), (char) (C0420.m1522046D046D() ^ 831682891), (char) (C0418.m1516046D046D046D() ^ 1672317491)) + uuidFromString;
            c0123.m7580426042604260426(bluetoothGattServerOpenGattServer);
            BluetoothGattDescriptor bluetoothGattDescriptor = new BluetoothGattDescriptor(uuidFromString, 17);
            bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            BluetoothGattCharacteristic bluetoothGattCharacteristic = new BluetoothGattCharacteristic(uuidM107304190419, 20, 17);
            bluetoothGattCharacteristic.setWriteType(1);
            bluetoothGattCharacteristic.addDescriptor(bluetoothGattDescriptor);
            BluetoothGattService bluetoothGattService = new BluetoothGattService(uuidM1072041904190419, 0);
            bluetoothGattService.addCharacteristic(bluetoothGattCharacteristic);
            bluetoothGattServerOpenGattServer.addService(bluetoothGattService);
            semaphore.acquire();
        }
        m7420426().mo68041D();
        return true;
    }
}
