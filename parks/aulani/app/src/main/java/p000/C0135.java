package p000;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.content.Context;
import android.os.ParcelUuid;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.util.AdvertisementErrorCodeUtils;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.mobilekeys.common.tools.StringUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰαΰΰΰα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 +2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0003)*+B-\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010!\u001a\u00020\u001fH\u0014J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010%\u001a\u00020#H\u0002J\b\u0010&\u001a\u00020#H\u0002J\b\u0010'\u001a\u00020#H\u0002J\b\u0010(\u001a\u00020#H\u0002R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00148BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/lollipop/PeripheralManagerLollipopImpl;", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/PeripheralManager;", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/PulseCallback;", "", "context", "Landroid/content/Context;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "parameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/AdvertiseParameters;", "scanParameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanParameters;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/PeripheralManagerCallback;", "(Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/AdvertiseParameters;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanParameters;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/PeripheralManagerCallback;)V", "advertiseCallbacks", "", "Landroid/bluetooth/le/AdvertiseCallback;", "beaconAdvertiseCallbacks", "bluetoothLeAdvertiser", "Landroid/bluetooth/le/BluetoothLeAdvertiser;", "getBluetoothLeAdvertiser", "()Landroid/bluetooth/le/BluetoothLeAdvertiser;", "restartAdvertisingPulse", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/Pulse;", "advertiseData", "Landroid/bluetooth/le/AdvertiseData;", "preferences", "serviceCode", "", "allowedStartAdvertising", "", "doStartAdvertising", "doStopAdvertising", "onPulsation", "", "o", "startAdvertise", "startBeaconAdvertising", "stopAdvertise", "stopBeaconAdvertise", "AdvertiseCallbackImpl", "BeaconAdvertiseCallbackImpl", "Companion", "ble_release"}, k = 1, mv = {1, 1, 16})
public final class C0135 extends AbstractC0153 implements InterfaceC0590<Object> {

    /* JADX INFO: renamed from: й04390439043904390439й, reason: contains not printable characters */
    private BluetoothLeAdvertiser f51604390439043904390439;

    /* JADX INFO: renamed from: й0439йййй0439, reason: contains not printable characters */
    private List<? extends AdvertiseCallback> f51704390439;

    /* JADX INFO: renamed from: йй0439ййй0439, reason: contains not printable characters */
    private final RunnableC0574<Object> f51804390439;

    /* JADX INFO: renamed from: йййййй0439, reason: contains not printable characters */
    private List<? extends AdvertiseCallback> f5190439;

    /* JADX INFO: renamed from: йй0439043904390439й, reason: contains not printable characters */
    public static final C0138 f5140439043904390439 = new C0138(null);

    /* JADX INFO: renamed from: ййй043904390439й, reason: contains not printable characters */
    private static final Logger f515043904390439 = LoggerFactory.getLogger((Class<?>) C0135.class);

    /* JADX INFO: renamed from: й0439й043904390439й, reason: contains not printable characters */
    private static final long f5130439043904390439 = TimeUnit.MINUTES.toMillis(10);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰαΰΰΰα$αΰΰΰΰΰα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/lollipop/PeripheralManagerLollipopImpl$BeaconAdvertiseCallbackImpl;", "Landroid/bluetooth/le/AdvertiseCallback;", "(Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/lollipop/PeripheralManagerLollipopImpl;)V", "onStartFailure", "", "errorCode", "", "onStartSuccess", "settingsInEffect", "Landroid/bluetooth/le/AdvertiseSettings;", "ble_release"}, k = 1, mv = {1, 1, 16})
    public final class C0136 extends AdvertiseCallback {
        public C0136() {
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int errorCode) {
            Logger unused = C0135.f515043904390439;
            AdvertisementErrorCodeUtils.asString(errorCode);
            C0135.this.m832041A041A041A();
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings settingsInEffect) {
            C0135.this.m827041A041A041A041A041A();
            Logger unused = C0135.f515043904390439;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰαΰΰΰα$ααΰΰΰΰα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/lollipop/PeripheralManagerLollipopImpl$AdvertiseCallbackImpl;", "Landroid/bluetooth/le/AdvertiseCallback;", "(Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/lollipop/PeripheralManagerLollipopImpl;)V", "onStartFailure", "", "errorCode", "", "onStartSuccess", "settingsInEffect", "Landroid/bluetooth/le/AdvertiseSettings;", "ble_release"}, k = 1, mv = {1, 1, 16})
    public final class C0137 extends AdvertiseCallback {
        public C0137() {
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int errorCode) {
            Logger unused = C0135.f515043904390439;
            AdvertisementErrorCodeUtils.asString(errorCode);
            C0135.this.m840041A041A();
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings settingsInEffect) {
            C0135.this.m835041A041A041A041A();
            Logger unused = C0135.f515043904390439;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰαΰΰΰα$ααααααΰ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/peripheral/lollipop/PeripheralManagerLollipopImpl$Companion;", "", "()V", "LOGGER", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "RESTART_ADVERTISING_INTERVAL", "", "ble_release"}, k = 1, mv = {1, 1, 16})
    public static final class C0138 {
        private C0138() {
        }

        public /* synthetic */ C0138(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0135(Context context, InterfaceC0599 interfaceC0599, InterfaceC0164 interfaceC0164, InterfaceC0349 interfaceC0349, InterfaceC0157 interfaceC0157) {
        super(interfaceC0599, context, interfaceC0164, interfaceC0349, interfaceC0157);
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("\u0012\u001f\u001f&\u0018,)", (char) (C0419.m1520046D046D046D() ^ 402053453), (char) (C0420.m1522046D046D() ^ 831682822)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("wptnXmxlim", (char) (C0421.m1523046D046D046D046D() ^ (-2116079653)), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        Intrinsics.checkParameterIsNotNull(interfaceC0164, C0441.m1559040F040F040F("SCSALCQAMM", (char) (C0420.m1522046D046D() ^ 831682995), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(interfaceC0349, C0441.m1559040F040F040F("Nm\u001aJ<\u0013\u0014J.5FU.%", (char) (C0420.m1522046D046D() ^ 831682898), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        Intrinsics.checkParameterIsNotNull(interfaceC0157, C0441.m1559040F040F040F("nmyzqqt}", (char) (C0419.m1520046D046D046D() ^ 402053457), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        this.f5190439 = CollectionsKt.emptyList();
        this.f51704390439 = CollectionsKt.emptyList();
        this.f51804390439 = new RunnableC0574<>(interfaceC0599, this, f5130439043904390439);
    }

    /* JADX INFO: renamed from: д04340434д0434дд, reason: contains not printable characters */
    private final void m764043404340434() {
        InterfaceC0164 interfaceC0164M838041A041A041A = m838041A041A041A();
        String strMo534047E047E047E = interfaceC0164M838041A041A041A.mo534047E047E047E();
        if (strMo534047E047E047E != null && strMo534047E047E047E.length() != 0) {
            BluetoothManager bluetoothManagerM836041A041A041A = m836041A041A041A();
            Intrinsics.checkExpressionValueIsNotNull(bluetoothManagerM836041A041A041A, C0441.m1557040F040F040F040F("\u001f*4%5128-\u0013(6*10>", (char) (C0421.m1523046D046D046D046D() ^ (-2116079752)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079624)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
            BluetoothAdapter adapter = bluetoothManagerM836041A041A041A.getAdapter();
            Intrinsics.checkExpressionValueIsNotNull(adapter, C0441.m1557040F040F040F040F("\f\u001aZpdXy\tvwYM;\u0001:X\u0015<,)@\u0013 }", (char) (C0419.m1520046D046D046D() ^ 402053618), (char) (C0418.m1516046D046D046D() ^ 1672317693), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
            adapter.setName(interfaceC0164M838041A041A041A.mo534047E047E047E());
        }
        List<Integer> listMo538047E047E = interfaceC0164M838041A041A041A.mo538047E047E();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMo538047E047E, 10));
        Iterator<T> it = listMo538047E047E.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(interfaceC0164M838041A041A041A.mo525041404140414()).setConnectable(true).setTxPowerLevel(interfaceC0164M838041A041A041A.mo541047E()).build();
            UUID uuidM1072041904190419 = C0227.m1072041904190419(interfaceC0164M838041A041A041A.mo530047E047E047E(), iIntValue);
            AdvertiseData.Builder builderAddServiceUuid = new AdvertiseData.Builder().setIncludeDeviceName(!StringUtils.isEmpty(interfaceC0164M838041A041A041A.mo534047E047E047E())).setIncludeTxPowerLevel(true).addServiceUuid(new ParcelUuid(uuidM1072041904190419));
            C0137 c0137 = new C0137();
            if (interfaceC0164M838041A041A041A.mo536047E047E()) {
                byte[] bArrM107604190419 = C0227.m107604190419(interfaceC0164M838041A041A041A.mo532047E047E(), interfaceC0164M838041A041A041A.mo526047E047E047E047E());
                builderAddServiceUuid.addManufacturerData(interfaceC0164M838041A041A041A.mo529047E047E(), bArrM107604190419);
                AdvertiseData advertiseDataBuild = builderAddServiceUuid.build();
                uuidM1072041904190419.toString();
                HexUtils.toHex(bArrM107604190419);
                BluetoothLeAdvertiser bluetoothLeAdvertiserM77004340434 = m77004340434();
                if (bluetoothLeAdvertiserM77004340434 == null) {
                    Intrinsics.throwNpe();
                }
                bluetoothLeAdvertiserM77004340434.startAdvertising(advertiseSettingsBuild, advertiseDataBuild, c0137);
            } else {
                AdvertiseData advertiseDataBuild2 = builderAddServiceUuid.build();
                byte[] bArrM1070041904190419 = C0227.m1070041904190419(interfaceC0164M838041A041A041A.mo532047E047E(), interfaceC0164M838041A041A041A.mo526047E047E047E047E(), interfaceC0164M838041A041A041A.mo539047E(), interfaceC0164M838041A041A041A.mo528047E047E047E(), interfaceC0164M838041A041A041A.mo5230414041404140414(), interfaceC0164M838041A041A041A.mo5210414041404140414(), interfaceC0164M838041A041A041A.mo540047E(), interfaceC0164M838041A041A041A.mo536047E047E(), interfaceC0164M838041A041A041A.mo535047E047E(), interfaceC0164M838041A041A041A.mo531047E047E(), interfaceC0164M838041A041A041A.mo527047E047E047E());
                uuidM1072041904190419.toString();
                HexUtils.toHex(bArrM1070041904190419);
                AdvertiseData advertiseDataBuild3 = new AdvertiseData.Builder().addManufacturerData(m838041A041A041A().mo529047E047E(), bArrM1070041904190419).build();
                BluetoothLeAdvertiser bluetoothLeAdvertiserM77004340435 = m77004340434();
                if (bluetoothLeAdvertiserM77004340435 == null) {
                    Intrinsics.throwNpe();
                }
                bluetoothLeAdvertiserM77004340435.startAdvertising(advertiseSettingsBuild, advertiseDataBuild2, advertiseDataBuild3, c0137);
            }
            arrayList.add(c0137);
        }
        this.f51704390439 = arrayList;
    }

    /* JADX INFO: renamed from: д0434д04340434дд, reason: contains not printable characters */
    private final void m765043404340434() {
        for (AdvertiseCallback advertiseCallback : this.f51704390439) {
            BluetoothLeAdvertiser bluetoothLeAdvertiserM77004340434 = m77004340434();
            if (bluetoothLeAdvertiserM77004340434 != null) {
                bluetoothLeAdvertiserM77004340434.stopAdvertising(advertiseCallback);
            }
        }
        super.m829041A041A041A041A041A();
    }

    /* JADX INFO: renamed from: д0434дд0434дд, reason: contains not printable characters */
    private final AdvertiseData m76704340434(InterfaceC0164 interfaceC0164, int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        byteBufferAllocate.put((byte) 2);
        byteBufferAllocate.put((byte) 21);
        UUID uuidM107404190419 = C0227.m107404190419(interfaceC0164.mo52004140414041404140414(), i);
        Intrinsics.checkExpressionValueIsNotNull(uuidM107404190419, C0441.m1557040F040F040F040F("*\n\u001cR", (char) (C0418.m1516046D046D046D() ^ 1672317521), (char) (C0418.m1516046D046D046D() ^ 1672317528), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        byte[] bArrM608042A042A042A042A042A = C0079.m608042A042A042A042A042A(uuidM107404190419);
        Intrinsics.checkExpressionValueIsNotNull(bArrM608042A042A042A042A042A, C0441.m1559040F040F040F("\\,aD\u000ey\u0019\u001b\u0006t;=>0\u001f\\PK", (char) (C0420.m1522046D046D() ^ 831683019), (char) (C0420.m1522046D046D() ^ 831682824)));
        for (byte b : bArrM608042A042A042A042A042A) {
            byteBufferAllocate.put(b);
        }
        byte[] bytes = HexUtils.toBytes(interfaceC0164.mo52204140414041404140414());
        Intrinsics.checkExpressionValueIsNotNull(bytes, C0441.m1557040F040F040F040F("Qm\u007f[ymou/tn@vp`m!hi[[YeW_STa\u001bU-OJKVT2EMQS-HLLN\u0003\u0003\u0002", (char) (C0420.m1522046D046D() ^ 831682932), (char) (C0419.m1520046D046D046D() ^ 402053542), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        Iterator it = ArraysKt.take(bytes, 4).iterator();
        while (it.hasNext()) {
            byteBufferAllocate.put(((Number) it.next()).byteValue());
        }
        byteBufferAllocate.put((byte) 181);
        AdvertiseData advertiseDataBuild = new AdvertiseData.Builder().addManufacturerData(76, byteBufferAllocate.array()).build();
        Intrinsics.checkExpressionValueIsNotNull(advertiseDataBuild, C0441.m1557040F040F040F040F("\"\u0012ne=\f\u000b_Y\u0003l\nAVttr@\u0001\feep\u001a౨`Q\u0005HXzEO\u0018bn9\u0002\fVb-\u0004B `m.{G", (char) (C0420.m1522046D046D() ^ 831682974), (char) (C0421.m1523046D046D046D046D() ^ (-2116079639)), (char) (C0420.m1522046D046D() ^ 831682822)));
        return advertiseDataBuild;
    }

    /* JADX INFO: renamed from: дд043404340434дд, reason: contains not printable characters */
    private final void m768043404340434() {
        for (AdvertiseCallback advertiseCallback : this.f5190439) {
            BluetoothLeAdvertiser bluetoothLeAdvertiserM77004340434 = m77004340434();
            if (bluetoothLeAdvertiserM77004340434 != null) {
                bluetoothLeAdvertiserM77004340434.stopAdvertising(advertiseCallback);
            }
        }
        super.m833041A041A041A041A041A();
    }

    /* JADX INFO: renamed from: дд0434д0434дд, reason: contains not printable characters */
    private final BluetoothLeAdvertiser m77004340434() {
        if (this.f51604390439043904390439 == null) {
            BluetoothManager bluetoothManagerM836041A041A041A = m836041A041A041A();
            Intrinsics.checkExpressionValueIsNotNull(bluetoothManagerM836041A041A041A, C0441.m1559040F040F040F("\u0007\u0010\u0018\u0007\u0015\u000f\u000e\u0012\u0005h{\by~{\b", (char) (C0420.m1522046D046D() ^ 831683052), (char) (C0420.m1522046D046D() ^ 831682819)));
            BluetoothAdapter adapter = bluetoothManagerM836041A041A041A.getAdapter();
            Intrinsics.checkExpressionValueIsNotNull(adapter, C0441.m1557040F040F040F040F("\u001ba5a\u001fV!b\u0005&\u0005No2zD/\u001dl(c\"_+", (char) (C0418.m1516046D046D046D() ^ 1672317571), (char) (C0421.m1523046D046D046D046D() ^ (-2116079775)), (char) (C0419.m1520046D046D046D() ^ 402053596)));
            BluetoothLeAdvertiser bluetoothLeAdvertiser = adapter.getBluetoothLeAdvertiser();
            if (bluetoothLeAdvertiser == null) {
                throw new IllegalStateException(C0441.m1557040F040F040F040F("\u001d\"x\u0007dmK\u001b!2\u0012h8C.gwY\"DW,{\u0007cvGk", (char) (C0421.m1523046D046D046D046D() ^ (-2116079620)), (char) (C0418.m1516046D046D046D() ^ 1672317529), (char) (C0420.m1522046D046D() ^ 831682823)));
            }
            this.f51604390439043904390439 = bluetoothLeAdvertiser;
        }
        return this.f51604390439043904390439;
    }

    /* JADX INFO: renamed from: ддд04340434дд, reason: contains not printable characters */
    private final void m77104340434() {
        InterfaceC0164 interfaceC0164M838041A041A041A = m838041A041A041A();
        BluetoothManager bluetoothManagerM836041A041A041A = m836041A041A041A();
        Intrinsics.checkExpressionValueIsNotNull(bluetoothManagerM836041A041A041A, C0441.m1559040F040F040F("?JTEMIJP=#8F298F", (char) (C0419.m1520046D046D046D() ^ 402053624), (char) (C0420.m1522046D046D() ^ 831682816)));
        BluetoothAdapter adapter = bluetoothManagerM836041A041A041A.getAdapter();
        Intrinsics.checkExpressionValueIsNotNull(adapter, C0441.m1557040F040F040F040F("7BL=MIJPE+@NBIHV\u0013GKIY^P^", (char) (C0421.m1523046D046D046D046D() ^ (-2116079743)), (char) (C0419.m1520046D046D046D() ^ 402053493), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        adapter.setName(interfaceC0164M838041A041A041A.mo534047E047E047E());
        List<Integer> listMo538047E047E = interfaceC0164M838041A041A041A.mo538047E047E();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMo538047E047E, 10));
        Iterator<T> it = listMo538047E047E.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AdvertiseSettings advertiseSettingsBuild = new AdvertiseSettings.Builder().setAdvertiseMode(interfaceC0164M838041A041A041A.mo525041404140414()).setConnectable(false).setTimeout(60000).setTxPowerLevel(interfaceC0164M838041A041A041A.mo541047E()).build();
            Intrinsics.checkExpressionValueIsNotNull(interfaceC0164M838041A041A041A, C0441.m1557040F040F040F040F("XYKKIUGOCDQ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079739)), (char) (C0419.m1520046D046D046D() ^ 402053459), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            AdvertiseData advertiseDataM76704340434 = m76704340434(interfaceC0164M838041A041A041A, iIntValue);
            C0136 c0136 = new C0136();
            BluetoothLeAdvertiser bluetoothLeAdvertiserM77004340434 = m77004340434();
            if (bluetoothLeAdvertiserM77004340434 == null) {
                Intrinsics.throwNpe();
            }
            bluetoothLeAdvertiserM77004340434.startAdvertising(advertiseSettingsBuild, advertiseDataM76704340434, c0136);
            arrayList.add(c0136);
        }
        this.f5190439 = arrayList;
    }

    @Override // p000.AbstractC0153
    /* JADX INFO: renamed from: К041A041A041A041AК041A, reason: contains not printable characters */
    public boolean mo774041A041A041A041A041A() {
        this.f51804390439.m2239044504450445();
        m765043404340434();
        m768043404340434();
        return true;
    }

    @Override // p000.AbstractC0153
    /* JADX INFO: renamed from: К041AК041A041AК041A, reason: contains not printable characters */
    public boolean mo775041A041A041A041A() {
        return BleSupportHelper.isBleEnabled(m828041A041A041A041A(), true);
    }

    @Override // p000.AbstractC0153
    /* JADX INFO: renamed from: КК041A041A041AК041A, reason: contains not printable characters */
    public boolean mo776041A041A041A041A() {
        this.f51804390439.m22430445();
        m764043404340434();
        if (!m838041A041A041A().mo533047E()) {
            return true;
        }
        m77104340434();
        return true;
    }

    @Override // p000.InterfaceC0590
    /* JADX INFO: renamed from: КК041AКККК */
    public void mo733041A(Object obj) {
        if (m830041A041A041A041A()) {
            m834041A041A041A041A();
        }
    }
}
