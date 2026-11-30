package p000;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattService;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ@\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J \u0010\u001d\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016J@\u0010 \u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010#\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\bH\u0016J\u0018\u0010%\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\bH\u0016J\u0018\u0010&\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010'\u001a\u00020\tH\u0016J \u0010(\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010)\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerCallbackImpl;", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerCallbackBase;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerLollipopImpl;", "serviceAddedCallback", "Lkotlin/Function2;", "", "Landroid/bluetooth/BluetoothGattService;", "", "(Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/server/lollipop/GattServerLollipopImpl;Lkotlin/jvm/functions/Function2;)V", "gattServer", "Landroid/bluetooth/BluetoothGattServer;", "logger", "Lorg/slf4j/Logger;", "Ljava/lang/ref/WeakReference;", "onCharacteristicWriteRequest", "device", "Landroid/bluetooth/BluetoothDevice;", "requestId", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "preparedWrite", "", "responseNeeded", "offset", "value", "", "onConnectionStateChange", "status", "newState", "onDescriptorWriteRequest", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "onMtuChanged", "rawMtu", "onNotificationSent", "onServiceAdded", "service", "sendResponse", "setGattServer", "ble_release"}, k = 1, mv = {1, 1, 16})
public final class C0123 extends C0156 {

    /* JADX INFO: renamed from: м043C043C043C043C043Cм, reason: contains not printable characters */
    private BluetoothGattServer f489043C043C043C043C043C;

    /* JADX INFO: renamed from: м043Cм043C043C043Cм, reason: contains not printable characters */
    private final Logger f490043C043C043C043C;

    /* JADX INFO: renamed from: м043Cмммм043C, reason: contains not printable characters */
    private final Function2<Integer, BluetoothGattService, Unit> f491043C043C;

    /* JADX INFO: renamed from: мм043C043C043C043Cм, reason: contains not printable characters */
    private final WeakReference<InterfaceC0599> f492043C043C043C043C;

    /* JADX INFO: renamed from: мммммм043C, reason: contains not printable characters */
    private final C0176 f493043C;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰΰΰ$αΰαΰΰΰΰ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class RunnableC0124 implements Runnable {

        /* JADX INFO: renamed from: м043C043C043Cмм043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothDevice f494043C043C043C043C;

        /* JADX INFO: renamed from: мм043C043Cмм043C, reason: contains not printable characters */
        public final /* synthetic */ int f496043C043C043C;

        public RunnableC0124(int i, BluetoothDevice bluetoothDevice) {
            this.f496043C043C043C = i;
            this.f494043C043C043C043C = bluetoothDevice;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = this.f496043C043C043C;
            if (i == 0) {
                C0123.this.f493043C.m9310426(this.f494043C043C043C043C);
            } else {
                if (i != 2) {
                    return;
                }
                C0123.this.f493043C.m92504260426042604260426(this.f494043C043C043C043C);
            }
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰΰΰ$ααΰΰΰΰΰ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class RunnableC0125 implements Runnable {

        /* JADX INFO: renamed from: м043Cмм043Cм043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothDevice f497043C043C043C;

        /* JADX INFO: renamed from: мм043Cм043Cм043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothGattDescriptor f498043C043C043C;

        public RunnableC0125(BluetoothDevice bluetoothDevice, BluetoothGattDescriptor bluetoothGattDescriptor) {
            this.f497043C043C043C = bluetoothDevice;
            this.f498043C043C043C = bluetoothGattDescriptor;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0123.this.f493043C.m927042604260426(this.f497043C043C043C, this.f498043C043C043C);
            C0123.this.f493043C.m926042604260426(this.f497043C043C043C);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰΰΰ$αααΰΰΰΰ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class RunnableC0126 implements Runnable {

        /* JADX INFO: renamed from: м043C043Cммм043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothDevice f500043C043C043C;

        /* JADX INFO: renamed from: ммм043Cмм043C, reason: contains not printable characters */
        public final /* synthetic */ byte[] f502043C043C;

        public RunnableC0126(BluetoothDevice bluetoothDevice, byte[] bArr) {
            this.f500043C043C043C = bluetoothDevice;
            this.f502043C043C = bArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0123.this.f493043C.m93004260426(this.f500043C043C043C, this.f502043C043C);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰΰΰ$ααδαααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class RunnableC0127 implements Runnable {

        /* JADX INFO: renamed from: м043C043C043C043Cм043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothDevice f503043C043C043C043C043C;

        /* JADX INFO: renamed from: мм043C043C043Cм043C, reason: contains not printable characters */
        public final /* synthetic */ int f505043C043C043C043C;

        public RunnableC0127(int i, BluetoothDevice bluetoothDevice) {
            this.f505043C043C043C043C = i;
            this.f503043C043C043C043C043C = bluetoothDevice;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Logger unused = C0123.this.f490043C043C043C043C;
            String str = C0441.m1559040F040F040F("kkGouDf`b\\WW$\u0019lXXbO%\u0010", (char) (C0419.m1520046D046D046D() ^ 402053409), (char) (C0419.m1520046D046D046D() ^ 402053594)) + this.f505043C043C043C043C;
            C0123.this.f493043C.m92804260426(this.f503043C043C043C043C043C, this.f505043C043C043C043C);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰΰΰ$αδααααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class RunnableC0128 implements Runnable {

        /* JADX INFO: renamed from: ммм043C043Cм043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothDevice f507043C043C043C;

        public RunnableC0128(BluetoothDevice bluetoothDevice) {
            this.f507043C043C043C = bluetoothDevice;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0123.this.f493043C.m929042604260426(this.f507043C043C043C);
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰΰαΰΰΰ$αδδαααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    public static final class RunnableC0129 implements Runnable {

        /* JADX INFO: renamed from: м043Cммм043C043C, reason: contains not printable characters */
        public final /* synthetic */ int f508043C043C043C;

        /* JADX INFO: renamed from: мм043Cмм043C043C, reason: contains not printable characters */
        public final /* synthetic */ BluetoothDevice f509043C043C043C;

        public RunnableC0129(int i, BluetoothDevice bluetoothDevice) {
            this.f508043C043C043C = i;
            this.f509043C043C043C = bluetoothDevice;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f508043C043C043C == 0) {
                C0123.this.f493043C.m926042604260426(this.f509043C043C043C);
            } else {
                Logger unused = C0123.this.f490043C043C043C043C;
                Integer.valueOf(this.f508043C043C043C);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0123(InterfaceC0599 interfaceC0599, C0176 c0176, Function2<? super Integer, ? super BluetoothGattService, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1557040F040F040F040F("\u0014\u000b\r\u0005l\u007f\tzuw", (char) (C0418.m1516046D046D046D() ^ 1672317615), (char) (C0419.m1520046D046D046D() ^ 402053532), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        Intrinsics.checkParameterIsNotNull(c0176, C0441.m1557040F040F040F040F("qnxwljkr", (char) (C0420.m1522046D046D() ^ 831682836), (char) (C0421.m1523046D046D046D046D() ^ (-2116079752)), (char) (C0420.m1522046D046D() ^ 831682818)));
        this.f493043C = c0176;
        this.f491043C043C = function2;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0123.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f490043C043C043C043C = logger;
        this.f492043C043C043C043C = new WeakReference<>(interfaceC0599);
    }

    public /* synthetic */ C0123(InterfaceC0599 interfaceC0599, C0176 c0176, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0599, c0176, (i & 4) != 0 ? null : function2);
    }

    /* JADX INFO: renamed from: ЦЦ042604260426ЦЦ, reason: contains not printable characters */
    private final void m756042604260426(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        BluetoothGattServer bluetoothGattServer = this.f489043C043C043C043C043C;
        if (bluetoothGattServer != null) {
            bluetoothGattServer.sendResponse(bluetoothDevice, i, 0, 0, bArr);
        }
    }

    @Override // p000.C0156, android.bluetooth.BluetoothGattServerCallback
    public void onCharacteristicWriteRequest(BluetoothDevice device, int requestId, BluetoothGattCharacteristic characteristic, boolean preparedWrite, boolean responseNeeded, int offset, byte[] value) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1557040F040F040F040F("^x\u0017#*5", (char) (C0420.m1522046D046D() ^ 831682822), (char) (C0418.m1516046D046D046D() ^ 1672317657), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        Intrinsics.checkParameterIsNotNull(characteristic, C0441.m1559040F040F040F("\u0002\u0006}\u000e{|\r|\t~\b\b{t", (char) (C0419.m1520046D046D046D() ^ 402053428), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        Intrinsics.checkParameterIsNotNull(value, C0441.m1559040F040F040F("\u0015~\t\u0011\u007f", (char) (C0419.m1520046D046D046D() ^ 402053428), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        super.onCharacteristicWriteRequest(device, requestId, characteristic, preparedWrite, responseNeeded, offset, value);
        InterfaceC0599 interfaceC0599 = this.f492043C043C043C043C.get();
        if (interfaceC0599 != null) {
            interfaceC0599.mo21820457045704570457(new RunnableC0126(device, value));
        }
        if (responseNeeded) {
            m756042604260426(device, requestId, value);
        }
    }

    @Override // p000.C0156, android.bluetooth.BluetoothGattServerCallback
    public void onConnectionStateChange(BluetoothDevice device, int status, int newState) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1559040F040F040F("\u0011\u0013%\u0019\u0014\u0017", (char) (C0419.m1520046D046D046D() ^ 402053581), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        super.onConnectionStateChange(device, status, newState);
        InterfaceC0599 interfaceC0599 = this.f492043C043C043C043C.get();
        if (interfaceC0599 != null) {
            interfaceC0599.mo21820457045704570457(new RunnableC0124(newState, device));
        }
    }

    @Override // p000.C0156, android.bluetooth.BluetoothGattServerCallback
    public void onDescriptorWriteRequest(BluetoothDevice device, int requestId, BluetoothGattDescriptor descriptor, boolean preparedWrite, boolean responseNeeded, int offset, byte[] value) {
        InterfaceC0599 interfaceC0599;
        Runnable runnableC0128;
        Intrinsics.checkParameterIsNotNull(device, C0441.m1559040F040F040F("DDTF?@", (char) (C0418.m1516046D046D046D() ^ 1672317568), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        Intrinsics.checkParameterIsNotNull(descriptor, C0441.m1557040F040F040F040F("tv\u0006v\u0007~\u0007\f\b\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079805)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079757)), (char) ((-2116079839) ^ C0421.m1523046D046D046D046D())));
        Intrinsics.checkParameterIsNotNull(value, C0441.m1559040F040F040F("0\u001c(2#", (char) (C0420.m1522046D046D() ^ 831683000), (char) (C0420.m1522046D046D() ^ 831682818)));
        super.onDescriptorWriteRequest(device, requestId, descriptor, preparedWrite, responseNeeded, offset, value);
        byte[] bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
        Intrinsics.checkExpressionValueIsNotNull(bArr, C0441.m1559040F040F040F("Z\u0006\u0010\u0001\u0011\r\u000e\u0014\th\u0004\u0018\u0019i\f\u001b\f\u001c\u0014\u001c!\u001d!]u\u007fsu\u0001z\u0016\u0006\b\u000e\u0004\u0002\u0006\u0001\u007f\u0014\n\u0011\u0011#\u001b\u0007\u0013\u001d\u000e", (char) (C0418.m1516046D046D046D() ^ 1672317500), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        if (Arrays.equals(bArr, value)) {
            String str = C0441.m1559040F040F040F("?`L\\KYOGI\u0003FFVHAB{OIxFFJ>:<52D8=;?\u0005i", (char) (C0419.m1520046D046D046D() ^ 402053610), (char) (C0418.m1516046D046D046D() ^ 1672317488)) + device;
            interfaceC0599 = this.f492043C043C043C043C.get();
            if (interfaceC0599 != null) {
                runnableC0128 = new RunnableC0125(device, descriptor);
                interfaceC0599.mo21820457045704570457(runnableC0128);
            }
        } else {
            byte[] bArr2 = BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
            Intrinsics.checkExpressionValueIsNotNull(bArr2, C0441.m1559040F040F040F("\b1=,60376\u00141C>\r1>9GAGF@F\u0001\"&3 \u001c%!:44<0(*'$B6?=I?-7K:", (char) (C0418.m1516046D046D046D() ^ 1672317553), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            if (Arrays.equals(bArr2, value)) {
                String str2 = C0441.m1557040F040F040F040F("=z.q>\u0014R)|F%bu\u001c_\u0010!\u001a]\u001dP_'tL^ff@o%`6i\u0018n|BG", (char) (C0419.m1520046D046D046D() ^ 402053591), (char) (C0418.m1516046D046D046D() ^ 1672317460), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))) + device;
                interfaceC0599 = this.f492043C043C043C043C.get();
                if (interfaceC0599 != null) {
                    runnableC0128 = new RunnableC0128(device);
                    interfaceC0599.mo21820457045704570457(runnableC0128);
                }
            }
        }
        if (responseNeeded) {
            descriptor.setValue(value);
            m756042604260426(device, requestId, value);
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public void onMtuChanged(BluetoothDevice device, int rawMtu) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1557040F040F040F040F("XZl`[^", (char) (C0418.m1516046D046D046D() ^ 1672317549), (char) (C0418.m1516046D046D046D() ^ 1672317486), (char) (C0420.m1522046D046D() ^ 831682816)));
        InterfaceC0599 interfaceC0599 = this.f492043C043C043C043C.get();
        if (interfaceC0599 != null) {
            interfaceC0599.mo21820457045704570457(new RunnableC0127(rawMtu, device));
        }
    }

    @Override // p000.C0156, android.bluetooth.BluetoothGattServerCallback
    public void onNotificationSent(BluetoothDevice device, int status) {
        Intrinsics.checkParameterIsNotNull(device, C0441.m1557040F040F040F040F("r`Q.Fq", (char) (C0418.m1516046D046D046D() ^ 1672317625), (char) (C0418.m1516046D046D046D() ^ 1672317479), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        super.onNotificationSent(device, status);
        InterfaceC0599 interfaceC0599 = this.f492043C043C043C043C.get();
        if (interfaceC0599 != null) {
            interfaceC0599.mo21820457045704570457(new RunnableC0129(status, device));
        }
    }

    @Override // p000.C0156, android.bluetooth.BluetoothGattServerCallback
    public void onServiceAdded(int status, BluetoothGattService service) {
        Intrinsics.checkParameterIsNotNull(service, C0441.m1559040F040F040F("\u001chE(\u0001-I", (char) (C0418.m1516046D046D046D() ^ 1672317468), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        super.onServiceAdded(status, service);
        Function2<Integer, BluetoothGattService, Unit> function2 = this.f491043C043C;
        if (function2 != null) {
        }
    }

    /* JADX INFO: renamed from: Ц0426042604260426ЦЦ, reason: contains not printable characters */
    public final void m7580426042604260426(BluetoothGattServer bluetoothGattServer) {
        Intrinsics.checkParameterIsNotNull(bluetoothGattServer, C0441.m1557040F040F040F040F("\u000e\u0007\u0019\u0018u\u0007\u0013\u0016\u0004\u0010", (char) (C0421.m1523046D046D046D046D() ^ (-2116079636)), (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        this.f489043C043C043C043C043C = bluetoothGattServer;
    }
}
