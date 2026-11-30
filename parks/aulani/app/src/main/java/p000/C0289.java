package p000;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.ParcelUuid;
import com.assaabloy.mobilekeys.api.ble.ScanMode;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0017\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0002'(B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0018\u001a\u00020\u0011H\u0014J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0017H\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0011H\u0014J\b\u0010\u001f\u001a\u00020\u0011H\u0014J\b\u0010 \u001a\u00020\u001dH\u0014J\b\u0010!\u001a\u00020\u001dH\u0016J\b\u0010\"\u001a\u00020\u001dH\u0016J\b\u0010#\u001a\u00020\u001dH\u0016J\b\u0010$\u001a\u00020\u001dH\u0016J\u0006\u0010\u001b\u001a\u00020\u0017J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0011H\u0002R\u0016\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/lollipop/CentralManagerLollipop;", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/CentralManager;", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/monitor/PeripheralProximityListener;", "context", "Landroid/content/Context;", "workerThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanResultCallback;", "scanParameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanParameters;", "(Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanResultCallback;Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/ScanParameters;)V", "bluetoothLeScanner", "Landroid/bluetooth/le/BluetoothLeScanner;", "getBluetoothLeScanner", "()Landroid/bluetooth/le/BluetoothLeScanner;", "<set-?>", "", "isReadersInRange", "()Z", "mScanCallback", "Landroid/bluetooth/le/ScanCallback;", "mScanMode", "", "allowedStartScan", "createScanSettingsBuilder", "Landroid/bluetooth/le/ScanSettings$Builder;", "scanMode", "doPrepareTearDown", "", "doStartScan", "doStopScan", "doTearDown", "enhancedTapPeripheralScanned", "noEnhancedTapPeripheralsInRange", "noPeripheralsInRange", "peripheralsInRange", "scanModeFromConfiguration", "readerInRange", "Companion", "ScanCallbackImpl", "ble_release"}, k = 1, mv = {1, 1, 16})
public class C0289 extends AbstractC0334 implements InterfaceC0167 {

    /* JADX INFO: renamed from: ш044804480448ш0448ш, reason: contains not printable characters */
    private static final Comparator<ScanResult> f9370448044804480448;

    /* JADX INFO: renamed from: шш04480448ш0448ш, reason: contains not printable characters */
    private static final TreeMap<Integer, Integer> f939044804480448;

    /* JADX INFO: renamed from: ш04480448ш04480448ш, reason: contains not printable characters */
    private boolean f9410448044804480448;

    /* JADX INFO: renamed from: ш0448шш04480448ш, reason: contains not printable characters */
    private ScanCallback f942044804480448;

    /* JADX INFO: renamed from: шш0448ш04480448ш, reason: contains not printable characters */
    private int f943044804480448;

    /* JADX INFO: renamed from: шшшш04480448ш, reason: contains not printable characters */
    public static final C0293 f94004480448 = new C0293(null);

    /* JADX INFO: renamed from: ш0448ш0448ш0448ш, reason: contains not printable characters */
    private static final Logger f938044804480448 = LoggerFactory.getLogger((Class<?>) C0289.class);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐϐ$αΰΰαααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/lollipop/CentralManagerLollipop$ScanCallbackImpl;", "Landroid/bluetooth/le/ScanCallback;", "(Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/lollipop/CentralManagerLollipop;)V", "onBatchScanResults", "", "results", "", "Landroid/bluetooth/le/ScanResult;", "onScanFailed", "errorCode", "", "onScanResult", "callbackType", "result", "ble_release"}, k = 1, mv = {1, 1, 16})
    public private final class C0290 extends ScanCallback {

        /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐϐ$αΰΰαααα$αΰαΰααα, reason: contains not printable characters */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        public static final class RunnableC0291 implements Runnable {

            /* JADX INFO: renamed from: ш0448шшшш0448, reason: contains not printable characters */
            public final /* synthetic */ ScanResult f94504480448;

            public RunnableC0291(ScanResult scanResult) {
                this.f94504480448 = scanResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    BluetoothDevice device = this.f94504480448.getDevice();
                    int iM1192045B045B045B045B = C0289.f94004480448.m1192045B045B045B045B(this.f94504480448.getRssi());
                    Intrinsics.checkExpressionValueIsNotNull(device, C0441.m1557040F040F040F040F("\u0004:zc\u0011\u0007", (char) (C0419.m1520046D046D046D() ^ 402053445), (char) (C0421.m1523046D046D046D046D() ^ (-2116079768)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
                    String address = device.getAddress();
                    int rssi = this.f94504480448.getRssi() + iM1192045B045B045B045B;
                    ScanRecord scanRecord = this.f94504480448.getScanRecord();
                    if (scanRecord == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(scanRecord, C0441.m1559040F040F040F("l`orjs.tedrWkjw{n,-", (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) (C0420.m1522046D046D() ^ 831682825)));
                    C0254 c0254M1120045B045B045B045B045B = C0254.m1120045B045B045B045B045B(address, rssi, scanRecord.getBytes(), this.f94504480448.getTimestampNanos() / ((long) 1000000));
                    C0289.this.m1281045B045B045B(c0254M1120045B045B045B045B045B);
                    c0254M1120045B045B045B045B045B.m1126045B045B();
                } catch (SecurityException e) {
                    Logger unused = C0289.f938044804480448;
                    e.getMessage();
                }
            }
        }

        /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐϐ$αΰΰαααα$αααΰααα, reason: contains not printable characters */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        public static final class RunnableC0292 implements Runnable {

            /* JADX INFO: renamed from: ш04480448044804480448ш, reason: contains not printable characters */
            public final /* synthetic */ ScanResult f94704480448044804480448;

            public RunnableC0292(ScanResult scanResult) {
                this.f94704480448044804480448 = scanResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    BluetoothDevice device = this.f94704480448044804480448.getDevice();
                    Intrinsics.checkExpressionValueIsNotNull(device, C0441.m1559040F040F040F(" \"4(\u001b\u001e", (char) (C0419.m1520046D046D046D() ^ 402053400), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
                    String address = device.getAddress();
                    int rssi = this.f94704480448044804480448.getRssi() + C0289.f94004480448.m1192045B045B045B045B(this.f94704480448044804480448.getRssi());
                    ScanRecord scanRecord = this.f94704480448044804480448.getScanRecord();
                    if (scanRecord == null) {
                        Intrinsics.throwNpe();
                    }
                    Intrinsics.checkExpressionValueIsNotNull(scanRecord, C0441.m1559040F040F040F(":\n(G\\ 3f\u0004\u0017((\t\u000f\u0001\u001fh\u0011f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079774)), (char) (C0420.m1522046D046D() ^ 831682821)));
                    C0254 c0254M1120045B045B045B045B045B = C0254.m1120045B045B045B045B045B(address, rssi, scanRecord.getBytes(), this.f94704480448044804480448.getTimestampNanos() / ((long) 1000000));
                    C0289.this.m1281045B045B045B(c0254M1120045B045B045B045B045B);
                    c0254M1120045B045B045B045B045B.m1126045B045B();
                } catch (SecurityException e) {
                    Logger unused = C0289.f938044804480448;
                    e.getMessage();
                }
            }
        }

        public C0290() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> results) {
            Intrinsics.checkParameterIsNotNull(results, C0441.m1557040F040F040F040F("NP-?\r$s", (char) (C0420.m1522046D046D() ^ 831682907), (char) (C0421.m1523046D046D046D046D() ^ (-2116079852)), (char) (C0420.m1522046D046D() ^ 831682823)));
            Logger unused = C0289.f938044804480448;
            Integer.valueOf(results.size());
            Collections.sort(results, C0289.f9370448044804480448);
            Iterator<ScanResult> it = results.iterator();
            while (it.hasNext()) {
                C0289.this.f1085047904790479.mo21820457045704570457(new RunnableC0292(it.next()));
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int errorCode) {
            Logger unused = C0289.f938044804480448;
            Integer.valueOf(errorCode);
            C0289.this.m1275045B045B045B045B();
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int callbackType, ScanResult result) {
            Intrinsics.checkParameterIsNotNull(result, C0441.m1559040F040F040F("\u001eV8!\u0002F", (char) (C0421.m1523046D046D046D046D() ^ (-2116079732)), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
            C0289.this.f1085047904790479.mo21820457045704570457(new RunnableC0291(result));
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐϐ$αΰααααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/lollipop/CentralManagerLollipop$Companion;", "", "()V", "LOGGER", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "RSSI_COMPARATOR", "Ljava/util/Comparator;", "Landroid/bluetooth/le/ScanResult;", "RSSI_MODIFIER_TABLE", "Ljava/util/TreeMap;", "", "calculateRssiValueModifier", "rssi", "calculateRssiValueModifier$ble_release", "ble_release"}, k = 1, mv = {1, 1, 16})
    public static final class C0293 {

        /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐϐ$αΰααααα$ααΰαααα, reason: contains not printable characters */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "lhs", "Landroid/bluetooth/le/ScanResult;", "kotlin.jvm.PlatformType", "rhs", "compare"}, k = 3, mv = {1, 1, 16})
        public static final class C0294<T> implements Comparator<ScanResult> {

            /* JADX INFO: renamed from: шшш044804480448ш, reason: contains not printable characters */
            public static final C0294 f949044804480448 = new C0294();

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: ћћ045Bћћ045B045B, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public final int compare(ScanResult scanResult, ScanResult scanResult2) {
                Intrinsics.checkExpressionValueIsNotNull(scanResult, C0441.m1559040F040F040F("C@L", (char) (C0421.m1523046D046D046D046D() ^ (-2116079757)), (char) (C0419.m1520046D046D046D() ^ 402053593)));
                int rssi = scanResult.getRssi();
                Intrinsics.checkExpressionValueIsNotNull(scanResult2, C0441.m1559040F040F040F("LCO", (char) (C0419.m1520046D046D046D() ^ 402053379), (char) (C0420.m1522046D046D() ^ 831682817)));
                return rssi - scanResult2.getRssi();
            }
        }

        private C0293() {
        }

        public /* synthetic */ C0293(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: ћ045B045Bћћ045B045B, reason: contains not printable characters */
        public final int m1192045B045B045B045B(int i) {
            Object value = C0289.f939044804480448.lowerEntry(Integer.valueOf(i)).getValue();
            Intrinsics.checkExpressionValueIsNotNull(value, C0441.m1559040F040F040F("\n\f\t\u007f\u0013\u0002\u0001v\t\u0007\u0007\u0004\u000e\u001c\u000e{itjT\u0010\u0014\u0019\b\"u\u001c#\u001e&Q\u001d\u000b\f~?A\u000br~\u0015\u0006", (char) (C0419.m1520046D046D046D() ^ 402053485), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            return ((Number) value).intValue();
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐϐ$ααΰΰααα, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class C0295 {

        /* JADX INFO: renamed from: шш0448шшш0448, reason: contains not printable characters */
        public static final /* synthetic */ int[] f95004480448;

        static {
            int[] iArr = new int[ScanMode.values().length];
            f95004480448 = iArr;
            iArr[ScanMode.OPTIMIZE_PERFORMANCE.ordinal()] = 1;
            iArr[ScanMode.OPTIMIZE_POWER_CONSUMPTION.ordinal()] = 2;
        }
    }

    static {
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        treeMap.put(-43, 10);
        treeMap.put(-46, 9);
        treeMap.put(-49, 8);
        treeMap.put(-52, 7);
        treeMap.put(-55, 6);
        treeMap.put(-58, 5);
        treeMap.put(-61, 4);
        treeMap.put(-64, 3);
        treeMap.put(-67, 2);
        treeMap.put(-70, 1);
        treeMap.put(Integer.MIN_VALUE, 0);
        f939044804480448 = treeMap;
        f9370448044804480448 = C0293.C0294.f949044804480448;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0289(Context context, InterfaceC0599 interfaceC0599, InterfaceC0341 interfaceC0341, InterfaceC0349 interfaceC0349) {
        super(context, interfaceC0599, interfaceC0341, interfaceC0349);
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("Q^^eOc`", (char) (C0420.m1522046D046D() ^ 831683052), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1559040F040F040F("F?C=8F)>I=:>", (char) (C0419.m1520046D046D046D() ^ 402053569), (char) (C0420.m1522046D046D() ^ 831682825)));
        Intrinsics.checkParameterIsNotNull(interfaceC0341, C0441.m1559040F040F040F("\u0013\u0010\u001a\u0019\u000e\f\r\u0014", (char) (C0418.m1516046D046D046D() ^ 1672317467), (char) (C0420.m1522046D046D() ^ 831682817)));
        Intrinsics.checkParameterIsNotNull(interfaceC0349, C0441.m1559040F040F040F("YHEQ2BR@KBP@LL", (char) (C0419.m1520046D046D046D() ^ 402053590), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
    }

    /* JADX INFO: renamed from: ћ045Bћ045B045B045B045B, reason: contains not printable characters */
    private final int m1182045B045B045B045B045B(boolean z) {
        ScanMode scanMode = this.f10810479047904790479.scanMode();
        if (scanMode != null) {
            int i = C0295.f95004480448[scanMode.ordinal()];
            if (i == 1) {
                return 2;
            }
            if (i == 2) {
                return z ? 1 : 0;
            }
        }
        throw new UnsupportedOperationException(C0441.m1559040F040F040F("\u0010(,-'&$&'\u0017\u0015O\"\u0011\u000e\u001aJ\u0017\u0018\f\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079676)), (char) (C0419.m1520046D046D046D() ^ 402053592)));
    }

    /* JADX INFO: renamed from: ћћ045Bћ045B045B045B, reason: contains not printable characters */
    private final BluetoothLeScanner m1185045B045B045B045B() {
        BluetoothAdapter bluetoothAdapterM1277045B045B045B = m1277045B045B045B();
        Intrinsics.checkExpressionValueIsNotNull(bluetoothAdapterM1277045B045B045B, C0441.m1557040F040F040F040F("\u0019\"*\u0019'! $\u0017n\u0011\r\u001b\u001e\u000e\u001a", (char) (C0418.m1516046D046D046D() ^ 1672317521), (char) (C0420.m1522046D046D() ^ 831682844), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return bluetoothAdapterM1277045B045B045B.getBluetoothLeScanner();
    }

    @Override // p000.AbstractC0334, p000.InterfaceC0167
    /* JADX INFO: renamed from: є045404540454є0454є */
    public void mo2120454045404540454() {
        this.f9410448044804480448 = true;
        m1275045B045B045B045B();
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є04540454єєєє */
    public void mo21604540454() {
    }

    @Override // p000.InterfaceC0167
    /* JADX INFO: renamed from: є0454є04540454єє */
    public void mo218045404540454() {
    }

    @Override // p000.AbstractC0334, p000.InterfaceC0167
    /* JADX INFO: renamed from: єє045404540454єє */
    public void mo223045404540454() {
        this.f9410448044804480448 = false;
        m1275045B045B045B045B();
    }

    @Override // p000.AbstractC0334
    /* JADX INFO: renamed from: ћ045B045B045B045Bћћ, reason: contains not printable characters */
    public boolean mo1188045B045B045B045B() {
        return m1274045B045B045B045B() && !m1284045B045B();
    }

    /* JADX INFO: renamed from: ћ045B045Bћ045B045B045B, reason: contains not printable characters and from getter */
    public final boolean getF9410448044804480448() {
        return this.f9410448044804480448;
    }

    @Override // p000.AbstractC0334
    /* JADX INFO: renamed from: ћ045B045Bћћ045Bћ */
    public boolean mo734045B045B045B() throws SecurityException {
        BluetoothLeScanner bluetoothLeScannerM1185045B045B045B045B;
        ScanCallback scanCallback = this.f942044804480448;
        if (scanCallback == null || (bluetoothLeScannerM1185045B045B045B045B = m1185045B045B045B045B()) == null) {
            return true;
        }
        bluetoothLeScannerM1185045B045B045B045B.stopScan(scanCallback);
        this.f942044804480448 = null;
        return true;
    }

    /* JADX INFO: renamed from: ћ045Bћћ045B045B045B */
    public ScanSettings.Builder mo735045B045B045B045B(int i) {
        ScanSettings.Builder reportDelay = new ScanSettings.Builder().setScanMode(i).setReportDelay(0L);
        Intrinsics.checkExpressionValueIsNotNull(reportDelay, C0441.m1559040F040F040F("@OLXDUcbNRJU\u0017*\\Oi``l))\t\u001eℙ\u0014\u0013\u0012\u0019\u0018\u0017\u0016z?0>#5?=78\u0007'5)@m\r\u0005", (char) (C0418.m1516046D046D046D() ^ 1672317663), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        return reportDelay;
    }

    @Override // p000.AbstractC0334
    /* JADX INFO: renamed from: ћ045Bћћћ045Bћ, reason: contains not printable characters */
    public void mo1190045B045B() {
        mo734045B045B045B();
    }

    @Override // p000.AbstractC0334
    /* JADX INFO: renamed from: ћћ045Bћћ045Bћ */
    public boolean mo736045B045B() {
        int i;
        try {
            int iM1182045B045B045B045B045B = m1182045B045B045B045B045B(this.f9410448044804480448);
            if (m1284045B045B() && iM1182045B045B045B045B045B == (i = this.f943044804480448)) {
                Integer.valueOf(i);
                return false;
            }
            BluetoothLeScanner bluetoothLeScannerM1185045B045B045B045B = m1185045B045B045B045B();
            if (bluetoothLeScannerM1185045B045B045B045B == null) {
                return false;
            }
            Map<Integer, UuidPair> mapLockServiceCodeUuids = this.f10810479047904790479.lockServiceCodeUuids();
            mapLockServiceCodeUuids.keySet();
            Integer.valueOf(iM1182045B045B045B045B045B);
            ScanFilter.Builder builderScanFilterBuilder = this.f10810479047904790479.scanFilterBuilder();
            if (builderScanFilterBuilder == null) {
                builderScanFilterBuilder = new ScanFilter.Builder();
            }
            Collection<UuidPair> collectionValues = mapLockServiceCodeUuids.values();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
            for (UuidPair uuidPair : collectionValues) {
                Intrinsics.checkExpressionValueIsNotNull(uuidPair, C0441.m1557040F040F040F040F("\u0013\u001d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079637)), (char) (C0418.m1516046D046D046D() ^ 1672317516), (char) (C0420.m1522046D046D() ^ 831682817)));
                arrayList.add(builderScanFilterBuilder.setServiceUuid(new ParcelUuid(uuidPair.getServiceUuid())).build());
            }
            ScanSettings scanSettings = this.f10810479047904790479.scanSettings();
            if (scanSettings == null) {
                scanSettings = mo735045B045B045B045B(iM1182045B045B045B045B045B).build();
            }
            C0290 c0290 = new C0290();
            this.f942044804480448 = c0290;
            bluetoothLeScannerM1185045B045B045B045B.startScan(arrayList, scanSettings, c0290);
            this.f943044804480448 = iM1182045B045B045B045B045B;
            return true;
        } catch (SecurityException e) {
            e.getMessage();
            return false;
        } catch (Exception e2) {
            e2.getMessage();
            return false;
        }
    }

    /* JADX INFO: renamed from: ћћћ045B045B045B045B, reason: contains not printable characters and from getter */
    public final int getF943044804480448() {
        return this.f943044804480448;
    }

    @Override // p000.AbstractC0334
    /* JADX INFO: renamed from: ћћћ045Bћ045Bћ */
    public void mo737045B045B() {
        mo734045B045B045B();
    }
}
