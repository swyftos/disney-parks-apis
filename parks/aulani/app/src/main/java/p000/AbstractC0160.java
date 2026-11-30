package p000;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.job.JobScheduler;
import android.app.usage.NetworkStatsManager;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.PowerManager;
import android.os.Vibrator;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.ble.SessionState;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.assaabloy.mobilekeys.api.ble.util.UuidPair;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααΰΰαΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\t\b&\u0018\u0000 Y2\u00020\u0001:\u0001YBC\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020-J\u0006\u00101\u001a\u00020'J\u0016\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u0018J\u001a\u00104\u001a\u0004\u0018\u00010\u00122\u0006\u00105\u001a\u0002062\u0006\u0010\u0013\u001a\u00020\u0014H$J\b\u00107\u001a\u00020\u0014H\u0002J\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u000209H\u0002J\u0010\u0010;\u001a\u00020/2\u0006\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010=\u001a\u00020/2\u0006\u0010>\u001a\u00020\bH\u0002J\u0006\u0010?\u001a\u00020/J\u0010\u0010@\u001a\u00020/2\u0006\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010A\u001a\u00020/2\u0006\u0010>\u001a\u00020\bH\u0002J\u0018\u0010B\u001a\u0002062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010C\u001a\u00020DH\u0002J\u0018\u0010E\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010F\u001a\u00020GH\u0016J\u0010\u0010H\u001a\u00020'2\u0006\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010I\u001a\u00020'2\u0006\u0010<\u001a\u00020\u0012H$J\u0010\u0010J\u001a\u00020/2\u0006\u0010K\u001a\u00020\bH$J\u001e\u0010L\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\b2\u0006\u00100\u001a\u00020\bJ\u001e\u0010M\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\b2\u0006\u0010>\u001a\u00020\bJ\u0016\u0010N\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\bJ\u0016\u0010O\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010P\u001a\u00020QJ\u000e\u0010R\u001a\u00020/2\u0006\u0010<\u001a\u00020\u0012J\u0018\u0010S\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00122\u0006\u0010T\u001a\u00020\bH$J\u0010\u0010U\u001a\u00020/2\u0006\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010V\u001a\u00020/2\u0006\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010W\u001a\u00020/2\u0006\u0010<\u001a\u00020\u0012H\u0002J\u001a\u0010X\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00122\b\u0010P\u001a\u0004\u0018\u00010QH\u0002R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\f\u001a\u00020\rX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0012\u0010$\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b&\u0010(R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClient;", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/concurrency/GattFailureListener;", "context", "Landroid/content/Context;", "workThread", "Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;", "lockServiceUuids", "", "", "Lcom/assaabloy/mobilekeys/api/ble/util/UuidPair;", "gattClientCallback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;", "communicationProfileParameters", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;", "connectionPriorityStrategy", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;", "(Landroid/content/Context;Lcom/assaabloy/mobilekeys/api/internal/concurrency/WorkThread;Ljava/util/Map;Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClientCallback;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters$ConnectionPriorityStrategy;)V", "bluetoothGatt", "Landroid/bluetooth/BluetoothGatt;", "callback", "Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattCallbackBase;", "characteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "<set-?>", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfile;", "communicationProfile", "getCommunicationProfile", "()Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfile;", "getCommunicationProfileParameters", "()Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileParameters;", "Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "connectedDevice", "getConnectedDevice", "()Lcom/assaabloy/mobilekeys/api/ble/internal/connection/central/PeripheralDevice;", "getContext", "()Landroid/content/Context;", "currentLockServiceCode", "Ljava/lang/Integer;", "isConnected", "", "()Z", "logger", "Lorg/slf4j/Logger;", "remainingConnectionAttempts", "state", "Lcom/assaabloy/mobilekeys/api/ble/SessionState;", "changeState", "", "newState", "close", "connect", "peripheral", "connectToBluetoothDevice", "bluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "createGattCallback", "currentCharacteristicUuid", "Ljava/util/UUID;", "currentServiceUuid", "didConnect", "gatt", "didDisconnect", "status", "disconnect", "discoverServices", "doRetryConnect", "getDevice", "address", "", "handleFailure", "exception", "Lcom/assaabloy/mobilekeys/api/ble/internal/profile/CommunicationProfileException;", "isConnectedDevice", "negotiateMtu", "newMtuReceived", "mtu", "onConnectionStateChange", "onMtuChanged", "onServicesDiscovered", "packetReceived", "value", "", "remoteDeviceIsReadyToReceive", "requestConnectionPriority", "connectionPriority", "sendNextPacket", "subscribeToCharacteristic", "updateLockServiceCode", "writePacket", "Companion", "ble_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbstractC0160 implements InterfaceC0140 {

    /* JADX INFO: renamed from: ййй0439043904390439, reason: contains not printable characters */
    public static final int f5840439043904390439 = 517;

    /* JADX INFO: renamed from: м043C043C043C043Cмм, reason: contains not printable characters */
    private final InterfaceC0183 f586043C043C043C043C;

    /* JADX INFO: renamed from: м043C043C043Cммм, reason: contains not printable characters */
    private BluetoothGattCharacteristic f587043C043C043C;

    /* JADX INFO: renamed from: м043C043Cм043Cмм, reason: contains not printable characters */
    private final Context f588043C043C043C;

    /* JADX INFO: renamed from: м043C043Cмммм, reason: contains not printable characters */
    private InterfaceC0173 f589043C043C;

    /* JADX INFO: renamed from: м043Cм043C043Cмм, reason: contains not printable characters */
    private final Map<Integer, UuidPair> f590043C043C043C;

    /* JADX INFO: renamed from: м043Cм043Cммм, reason: contains not printable characters */
    private BluetoothGatt f591043C043C;

    /* JADX INFO: renamed from: м043Cмм043Cмм, reason: contains not printable characters */
    private int f592043C043C;

    /* JADX INFO: renamed from: мм043C043C043Cмм, reason: contains not printable characters */
    private final InterfaceC0119 f593043C043C043C;

    /* JADX INFO: renamed from: мм043C043Cммм, reason: contains not printable characters */
    private Integer f594043C043C;

    /* JADX INFO: renamed from: мм043Cм043Cмм, reason: contains not printable characters */
    private SessionState f595043C043C;

    /* JADX INFO: renamed from: мм043Cмммм, reason: contains not printable characters */
    private final Logger f596043C;

    /* JADX INFO: renamed from: ммм043C043Cмм, reason: contains not printable characters */
    private final InterfaceC0599 f597043C043C;

    /* JADX INFO: renamed from: ммм043Cммм, reason: contains not printable characters */
    private C0283 f598043C;

    /* JADX INFO: renamed from: мммм043Cмм, reason: contains not printable characters */
    private C0132 f599043C;

    /* JADX INFO: renamed from: ммммм043Cм, reason: contains not printable characters */
    private final InterfaceC0183.EnumC0184 f600043C;

    /* JADX INFO: renamed from: м043Cммммм, reason: contains not printable characters */
    public static final C0161 f585043C = new C0161(null);

    /* JADX INFO: renamed from: й0439й0439043904390439, reason: contains not printable characters */
    private static final UUID f58204390439043904390439 = UUID.fromString(C0441.m1559040F040F040F("V\u001ekPJ}\u001dO)LFl722S \u0012W^\u0015i\u0018\u0019:Rx-d$\u001fj[~*X", (char) (C0420.m1522046D046D() ^ 831682924), (char) (C0419.m1520046D046D046D() ^ 402053587)));

    /* JADX INFO: renamed from: йй04390439043904390439, reason: contains not printable characters */
    private static final int f58304390439043904390439 = 3;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααΰΰαΰ$αΰαΰΰαΰ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/assaabloy/mobilekeys/api/ble/internal/gatt/client/GattClient$Companion;", "", "()V", "CHARACTERISTIC_UPDATE_NOTIFICATION_DESCRIPTOR_UUID", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "CONNECTION_RETRY_ERROR_LIMIT", "", "MAX_MTU_SIZE", "ble_release"}, k = 1, mv = {1, 1, 16})
    public static final class C0161 {
        private C0161() {
        }

        public /* synthetic */ C0161(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αααΰΰαΰ$ααΰΰΰαΰ, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u00012\u0015\u0010\u0004\u001a\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", "p1", "", "Lkotlin/ParameterName;", "name", "p0", "invoke", "com/assaabloy/mobilekeys/common/internal/util/AndroidUtilsKt$systemService$service$1"}, k = 3, mv = {1, 1, 16})
    public static final /* synthetic */ class C0162 extends FunctionReference implements Function1<String, Object> {
        public C0162(Context context) {
            super(1, context);
        }

        public final String getName() {
            return C0441.m1557040F040F040F040F("-j9W=v7g/T&r6h\"c", (char) (C0420.m1522046D046D() ^ 831682874), (char) (C0420.m1522046D046D() ^ 831682880), (char) (C0418.m1516046D046D046D() ^ 1672317490));
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(Context.class);
        }

        public final String getSignature() {
            return C0441.m1559040F040F040F("A>L*OHH8?$5AD6/0q\u00152(<&r/#/'m\u00111.$( r_\u0002\u001f\u0015)\u0013_\u001c\u0010\u001c\u0014Zy\f\u0013\r\n\u001a_", (char) (C0420.m1522046D046D() ^ 831682998), (char) (C0420.m1522046D046D() ^ 831682820));
        }

        /* JADX INFO: renamed from: дддд04340434д, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(String str) {
            Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("[G", (char) (C0420.m1522046D046D() ^ 831682890), (char) (C0418.m1516046D046D046D() ^ 1672317588), (char) (C0420.m1522046D046D() ^ 831682821)));
            return ((Context) ((FunctionReference) this).receiver).getSystemService(str);
        }
    }

    public AbstractC0160(Context context, InterfaceC0599 interfaceC0599, Map<Integer, ? extends UuidPair> map, InterfaceC0119 interfaceC0119, InterfaceC0183 interfaceC0183, InterfaceC0183.EnumC0184 enumC0184) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("+649);6", (char) (C0420.m1522046D046D() ^ 831682872), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        Intrinsics.checkParameterIsNotNull(interfaceC0599, C0441.m1557040F040F040F040F("Q\u0010L\u0003d\u0019\"3Z)", (char) (C0419.m1520046D046D046D() ^ 402053576), (char) (C0418.m1516046D046D046D() ^ 1672317533), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        Intrinsics.checkParameterIsNotNull(map, C0441.m1559040F040F040F("HLAJ3FTYMHK<]RN^", (char) (C0420.m1522046D046D() ^ 831682931), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        Intrinsics.checkParameterIsNotNull(interfaceC0119, C0441.m1559040F040F040F(" \u0019+*w \u001c\u0017/4\u0002\u001f)(\u001d\u001b\f\u0013", (char) (C0418.m1516046D046D046D() ^ 1672317571), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        Intrinsics.checkParameterIsNotNull(interfaceC0183, C0441.m1557040F040F040F040F(":GFGPJFA@TJQQ4WUMQUO;M_O\\UeWeg", (char) (C0420.m1522046D046D() ^ 831682971), (char) (C0418.m1516046D046D046D() ^ 1672317454), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        Intrinsics.checkParameterIsNotNull(enumC0184, C0441.m1559040F040F040F("B\u001e\u001fFM!\u0006Z$F\u001ef-5(D%$5n0Z\u0004x.d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079638)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        this.f588043C043C043C = context;
        this.f597043C043C = interfaceC0599;
        this.f590043C043C043C = map;
        this.f593043C043C043C = interfaceC0119;
        this.f586043C043C043C043C = interfaceC0183;
        this.f600043C = enumC0184;
        Logger logger = LoggerFactory.getLogger((Class<?>) AbstractC0160.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f596043C = logger;
        this.f594043C043C = -1;
        this.f592043C043C = f58304390439043904390439;
        this.f595043C043C = SessionState.CLOSED;
    }

    /* JADX INFO: renamed from: д04340434043404340434д, reason: contains not printable characters */
    private final UUID m84704340434043404340434() {
        UuidPair uuidPair = this.f590043C043C043C.get(this.f594043C043C);
        if (uuidPair == null) {
            Intrinsics.throwNpe();
        }
        UUID serviceUuid = uuidPair.getServiceUuid();
        Intrinsics.checkExpressionValueIsNotNull(serviceUuid, C0441.m1557040F040F040F040F("rtgnUfrug`aPob\\jQXiedV^cₓR^aSLM*UII@\u0003\u0002\u000eRCORD=>-L?9", (char) (C0421.m1523046D046D046D046D() ^ (-2116079849)), (char) (C0420.m1522046D046D() ^ 831682999), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        return serviceUuid;
    }

    /* JADX INFO: renamed from: д043404340434д04340434, reason: contains not printable characters */
    private final void m84804340434043404340434(BluetoothGatt bluetoothGatt) {
        Object next;
        Iterator<T> it = this.f590043C043C043C.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (bluetoothGatt.getService(((UuidPair) ((Map.Entry) next).getValue()).getServiceUuid()) == null);
        if (next == null) {
            throw new C0192(C0441.m1557040F040F040F040F("l\u0011\u001a\t\u0014\u001a\b\u0014@\u0013\u0004\u0010\u0013\u0005}~\f7|v}\u007fwu>/Tnuw*oizz", (char) (C0418.m1516046D046D046D() ^ 1672317649), (char) (C0421.m1523046D046D046D046D() ^ (-2116079701)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        }
        this.f594043C043C = (Integer) ((Map.Entry) next).getKey();
    }

    /* JADX INFO: renamed from: д04340434ддд0434, reason: contains not printable characters */
    private final void m849043404340434(BluetoothGatt bluetoothGatt) {
        if (!bluetoothGatt.discoverServices()) {
            throw new C0192(C0441.m1557040F040F040F040F("b\\`}~`8\u00053~8_\u0005AzrS\u001e\u0001&\"zQrYq1:\u0007M", (char) (C0421.m1523046D046D046D046D() ^ (-2116079843)), (char) (C0419.m1520046D046D046D() ^ 402053516), (char) (C0418.m1516046D046D046D() ^ 1672317489)), true);
        }
        m866043404340434(SessionState.DISCOVERING);
    }

    /* JADX INFO: renamed from: д0434д043404340434д, reason: contains not printable characters */
    private final C0132 m8500434043404340434() {
        return new C0165(this.f597043C043C, this);
    }

    /* JADX INFO: renamed from: д0434д0434д04340434, reason: contains not printable characters */
    private final void m8510434043404340434(BluetoothGatt bluetoothGatt) {
        InterfaceC0173 interfaceC0173 = this.f589043C043C;
        if (interfaceC0173 != null) {
            if (interfaceC0173.mo90904260426042604260426()) {
                m858043404340434(bluetoothGatt, interfaceC0173.mo914042604260426());
            } else {
                m866043404340434(SessionState.RECEIVE);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Code duplicated, block: B:75:0x0372  */
    /* JADX WARN: Code duplicated, block: B:77:0x03a1  */
    /* JADX INFO: renamed from: д0434дд0434д0434, reason: contains not printable characters */
    private final BluetoothDevice m852043404340434(Context context, String str) throws TypeCastException {
        char cM1522046D046D;
        char cM1522046D046D2;
        String str2;
        char cM1520046D046D046D;
        char cM1522046D046D3;
        char cM1522046D046D4;
        String str3;
        String strM1557040F040F040F040F;
        Object objInvoke;
        C0162 c0162 = new C0162(context.getApplicationContext());
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(BluetoothManager.class);
        if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(PowerManager.class))) {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WindowManager.class))) {
                cM1520046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079619));
                cM1522046D046D3 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079772));
                cM1522046D046D4 = (char) ((-2116079834) ^ C0421.m1523046D046D046D046D());
                str3 = "Q>4\u0003Um";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LayoutInflater.class))) {
                cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682820);
                cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079836));
                str2 = "pf\u007fvuualzszp|n|";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ActivityManager.class))) {
                cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079676));
                cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317491);
                str2 = "~\u007f\u0010\u0004\u0010\u0002\f\u0010";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AlarmManager.class))) {
                cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053542);
                cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053382);
                cM1522046D046D4 = (char) (C0420.m1522046D046D() ^ 831682821);
                str3 = "eb\fV!";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NotificationManager.class))) {
                cM1520046D046D046D = (char) (C0420.m1522046D046D() ^ 831682998);
                cM1522046D046D3 = (char) (C0418.m1516046D046D046D() ^ 1672317557);
                cM1522046D046D4 = (char) (C0419.m1520046D046D046D() ^ 402053595);
                str3 = "gioecgbaukrr";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(KeyguardManager.class))) {
                cM1522046D046D = (char) (C0419.m1520046D046D046D() ^ 402053492);
                cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053594);
                str2 = "\u001c\u0015(\u0015\"\r\u001d\u000e";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LocationManager.class))) {
                cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682983);
                cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053594);
                str2 = "\u0015\u0017\n\u0007\u0019\r\u0012\u0010";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SearchManager.class))) {
                cM1520046D046D046D = (char) (C0420.m1522046D046D() ^ 831682925);
                cM1522046D046D3 = (char) (C0418.m1516046D046D046D() ^ 1672317645);
                cM1522046D046D4 = (char) (C0418.m1516046D046D046D() ^ 1672317491);
                str3 = "az\u0004}s\"";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Vibrator.class))) {
                cM1520046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317462);
                cM1522046D046D3 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079762));
                cM1522046D046D4 = (char) (C0418.m1516046D046D046D() ^ 1672317494);
                str3 = "\tzr\u0002o\u0002{}";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ConnectivityManager.class))) {
                cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682869);
                cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079834));
                str2 = "x\u0004\u0002\u0001vs\u0004w\u0004u\u007f\u0004";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WifiManager.class))) {
                cM1520046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079647));
                cM1522046D046D3 = (char) (C0418.m1516046D046D046D() ^ 1672317552);
                cM1522046D046D4 = (char) (C0420.m1522046D046D() ^ 831682818);
                str3 = "m^Z\\";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AudioManager.class))) {
                cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053455);
                cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831683029);
                cM1522046D046D4 = (char) (C0418.m1516046D046D046D() ^ 1672317491);
                str3 = "v7%Z7";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(MediaRouter.class))) {
                cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079716));
                cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682821);
                str2 = "(ZG)h9da\u0019;.Y";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(TelephonyManager.class))) {
                cM1522046D046D = (char) (C0419.m1520046D046D046D() ^ 402053625);
                cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079839));
                str2 = "\n\u0001\u0007\u0005z";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(InputMethodManager.class))) {
                cM1520046D046D046D = (char) (C0420.m1522046D046D() ^ 831682951);
                cM1522046D046D3 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079671));
                cM1522046D046D4 = (char) (C0418.m1516046D046D046D() ^ 1672317493);
                str3 = "OSTXV@MDREK?";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UiModeManager.class))) {
                cM1520046D046D046D = (char) (C0420.m1522046D046D() ^ 831683049);
                cM1522046D046D3 = (char) (C0418.m1516046D046D046D() ^ 1672317530);
                cM1522046D046D4 = (char) (C0419.m1520046D046D046D() ^ 402053595);
                str3 = "ODILBD";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(DownloadManager.class))) {
                cM1520046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079650));
                cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053512);
                cM1522046D046D4 = (char) (402053598 ^ C0419.m1520046D046D046D());
                str3 = "jPy~y\u0003Bf";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BluetoothManager.class))) {
                cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053522);
                cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831683051);
                cM1522046D046D4 = (char) (C0420.m1522046D046D() ^ 831682823);
                str3 = ",\u0010\u0018raWF%\b";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BatteryManager.class))) {
                cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079742));
                cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053598);
                str2 = "\u000bdI&v>]\u0002\"\u0004|\\'>";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JobScheduler.class))) {
                cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317689);
                cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053592);
                str2 = "MQCSBFB@PF>J";
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SubscriptionManager.class))) {
                cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317615);
                cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053595);
                str2 = "XJRLPIQQeLadJ\\M]]ej`__Qfaoth[^";
            } else {
                if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NetworkStatsManager.class))) {
                    String simpleName = Reflection.getOrCreateKotlinClass(BluetoothManager.class).getSimpleName();
                    if (simpleName == null) {
                        Intrinsics.throwNpe();
                    }
                    throw new C0106(simpleName);
                }
                cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831683009);
                cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682816);
                str2 = ",$00.\u001c,,";
            }
            strM1557040F040F040F040F = C0441.m1557040F040F040F040F(str3, cM1520046D046D046D, cM1522046D046D3, cM1522046D046D4);
            objInvoke = c0162.invoke(strM1557040F040F040F040F);
            if (objInvoke != null) {
                throw new TypeCastException(C0441.m1557040F040F040F040F("_4?9n^^a\u0017v \u0007tfzB8V2\u0017G;w(J\u007f\u0003'$* V/9\u0011$$&\u0018\u0003nbQduwzWUc!LU:4$p;US\u0016\u001d\u0019\u001fkvfMa=j", (char) (C0418.m1516046D046D046D() ^ 1672317682), (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0420.m1522046D046D() ^ 831682821)));
            }
            BluetoothDevice remoteDevice = ((BluetoothManager) objInvoke).getAdapter().getRemoteDevice(str);
            Intrinsics.checkExpressionValueIsNotNull(remoteDevice, C0441.m1557040F040F040F040F("(55<.B?y@GBD6?&9GL@;>\u0016\u001dHᾄ\fFEU4HQTZL,N`TOR\u0016PTUdXgh\u001f", (char) (C0419.m1520046D046D046D() ^ 402053597), (char) (C0421.m1523046D046D046D046D() ^ (-2116079643)), (char) (C0419.m1520046D046D046D() ^ 402053599)));
            return remoteDevice;
        }
        cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079789));
        cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682817);
        str2 = "ggl[e";
        strM1557040F040F040F040F = C0441.m1559040F040F040F(str2, cM1522046D046D, cM1522046D046D2);
        objInvoke = c0162.invoke(strM1557040F040F040F040F);
        if (objInvoke != null) {
            throw new TypeCastException(C0441.m1557040F040F040F040F("_4?9n^^a\u0017v \u0007tfzB8V2\u0017G;w(J\u007f\u0003'$* V/9\u0011$$&\u0018\u0003nbQduwzWUc!LU:4$p;US\u0016\u001d\u0019\u001fkvfMa=j", (char) (C0418.m1516046D046D046D() ^ 1672317682), (char) (C0419.m1520046D046D046D() ^ 402053563), (char) (C0420.m1522046D046D() ^ 831682821)));
        }
        BluetoothDevice remoteDevice2 = ((BluetoothManager) objInvoke).getAdapter().getRemoteDevice(str);
        Intrinsics.checkExpressionValueIsNotNull(remoteDevice2, C0441.m1557040F040F040F040F("(55<.B?y@GBD6?&9GL@;>\u0016\u001dHᾄ\fFEU4HQTZL,N`TOR\u0016PTUdXgh\u001f", (char) (C0419.m1520046D046D046D() ^ 402053597), (char) (C0421.m1523046D046D046D046D() ^ (-2116079643)), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        return remoteDevice2;
    }

    /* JADX INFO: renamed from: д0434дддд0434, reason: contains not printable characters */
    private final void m85304340434(int i) {
        if (i == 0) {
            this.f593043C043C043C.mo2270454(this.f598043C, this.f595043C043C);
        } else {
            this.f593043C043C043C.mo22004540454(this.f598043C, this.f595043C043C);
        }
        m866043404340434(SessionState.DISCONNECTED);
        m869043404340434();
    }

    /* JADX INFO: renamed from: дд0434043404340434д, reason: contains not printable characters */
    private final UUID m8540434043404340434() {
        UuidPair uuidPair = this.f590043C043C043C.get(this.f594043C043C);
        if (uuidPair == null) {
            Intrinsics.throwNpe();
        }
        UUID characteristicUuid = uuidPair.getCharacteristicUuid();
        Intrinsics.checkExpressionValueIsNotNull(characteristicUuid, C0441.m1557040F040F040F040F("\u00036\u0017_4v`U\u0005o\u001en{ \u0018W\u001c\u0015SQ}aG}㐄&\bi\u000eB~|\u000fD*{W\nwY#\u000bA#\u0005/\u001en?+", (char) (C0420.m1522046D046D() ^ 831682838), (char) (C0421.m1523046D046D046D046D() ^ (-2116079626)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        return characteristicUuid;
    }

    /* JADX INFO: renamed from: дд04340434д04340434, reason: contains not printable characters */
    private final void m8550434043404340434(BluetoothGatt bluetoothGatt) throws C0192 {
        UUID uuidM8540434043404340434 = m8540434043404340434();
        BluetoothGattCharacteristic characteristic = bluetoothGatt.getService(m84704340434043404340434()).getCharacteristic(uuidM8540434043404340434);
        if (characteristic == null) {
            throw new C0192(C0441.m1557040F040F040F040F("N{\u0003zs0\u007f\u0002\b4{\u007f\u0006|9\t\u000b\u0011\u0007\u0005\u0019@\u0005\u000b\u0005\u0017\u0007\n\u001c\u000e\u001c\u0014\u001f!\u0017\u0012O", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0419.m1520046D046D046D() ^ 402053519), (char) ((-2116079835) ^ C0421.m1523046D046D046D046D())) + uuidM8540434043404340434, true);
        }
        this.f587043C043C043C = characteristic;
        characteristic.setWriteType(1);
        String str = C0441.m1559040F040F040F("HFIh)X/\u001f{uv\u0014QP0e-&cS\u0019\\n)\b#D\b\u0011`,\u000f\u0004]\n=+1Vsp\r", (char) (C0420.m1522046D046D() ^ 831682819), (char) (C0420.m1522046D046D() ^ 831682821)) + uuidM8540434043404340434;
        bluetoothGatt.setCharacteristicNotification(characteristic, true);
        UUID uuid = f58204390439043904390439;
        BluetoothGattDescriptor descriptor = characteristic.getDescriptor(uuid);
        StringBuilder sbAppend = new StringBuilder().append(C0441.m1559040F040F040F("\u000f)\u001f)\u001d!\u0019P\u0014\u0014!\u0010\u001e\u0014\u001a\u001d\u0017\u0019E\u000b\u0013\u0015A\u0004\b\u007f\u0010}~\u000f~\u000b\u0001\n\n}vL1", (char) (C0420.m1522046D046D() ^ 831682852), (char) (C0420.m1522046D046D() ^ 831682819)));
        Intrinsics.checkExpressionValueIsNotNull(descriptor, C0441.m1557040F040F040F040F("bw\u0018\u001a;D]u~\u0018", (char) (C0419.m1520046D046D046D() ^ 402053466), (char) (C0419.m1520046D046D046D() ^ 402053558), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        BluetoothGattCharacteristic characteristic2 = descriptor.getCharacteristic();
        Intrinsics.checkExpressionValueIsNotNull(characteristic2, C0441.m1559040F040F040F("\u001a\u001c'\u0018$\u001c %-1i \"\u001c*\u001a\t\u001b\t\u0017\u000b\u0016\u0014\n\u0011", (char) (C0421.m1523046D046D046D046D() ^ (-2116079636)), (char) ((-2116079835) ^ C0421.m1523046D046D046D046D())));
        sbAppend.append(characteristic2.getUuid()).toString();
        descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor);
        String str2 = C0441.m1559040F040F040F(".JBN@{PSBCFUV\u0004$\u0006", (char) (C0420.m1522046D046D() ^ 831682902), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))) + zWriteDescriptor;
        if (!zWriteDescriptor) {
            throw new C0192(GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("^\"S\u001de\u0017\u007f\rF?Ux.q1$7ZIV\u0016\\zDwI\n/nV+1o\u0007T\u000fZ\f1ne\u0005<\u0017\u0019V\u001eg\u0015?\u000fH\u0014C{5h+&$]\nU!P5@\fM|&c\u001ab2Q\u0014M\u001f\u000f\\l", (char) (C0420.m1522046D046D() ^ 831682934), (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0418.m1516046D046D046D() ^ 1672317490))).append(uuid.toString()).toString());
        }
        m866043404340434(SessionState.SUBSCRIBING);
    }

    /* JADX INFO: renamed from: ддд04340434д0434, reason: contains not printable characters */
    private final boolean m856043404340434(BluetoothGatt bluetoothGatt) {
        BluetoothDevice device = bluetoothGatt.getDevice();
        Intrinsics.checkExpressionValueIsNotNull(device, C0441.m1559040F040F040F("YRdc\u001cQQaSLM", (char) (C0418.m1516046D046D046D() ^ 1672317498), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        String address = device.getAddress();
        C0283 c0283 = this.f598043C;
        return Intrinsics.areEqual(address, c0283 != null ? c0283.address() : null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: ддд0434дд0434, reason: contains not printable characters */
    private final void m85704340434(int i) throws TypeCastException {
        BluetoothGatt bluetoothGatt = this.f591043C043C;
        InterfaceC0173 interfaceC0173 = this.f589043C043C;
        if (bluetoothGatt == null || interfaceC0173 == null) {
            return;
        }
        Pair pair = new Pair(bluetoothGatt, interfaceC0173);
        BluetoothGatt bluetoothGatt2 = (BluetoothGatt) pair.component1();
        InterfaceC0173 interfaceC0174 = (InterfaceC0173) pair.component2();
        C0283 c0283 = this.f598043C;
        if (c0283 != null) {
            if (this.f592043C043C <= 0) {
                int i2 = f58304390439043904390439;
                Integer.valueOf(i2);
                m866043404340434(SessionState.DISCONNECTED);
                this.f592043C043C = i2;
                throw new C0192(GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("5QZ^XX\u0015jf\u0018\\iijbas bhwiw&", (char) (C0419.m1520046D046D046D() ^ 402053564), (char) (C0420.m1522046D046D() ^ 831682823), (char) (C0419.m1520046D046D046D() ^ 402053595))).append(i2).append(C0441.m1559040F040F040F("d%76&-/20", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0418.m1516046D046D046D() ^ 1672317488))).toString(), true);
            }
            GattErrors.gattConnectionStatusToMessage(i);
            interfaceC0174.mo91604260426();
            bluetoothGatt2.disconnect();
            bluetoothGatt2.close();
            if (this.f592043C043C == 1) {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException unused) {
                }
            }
            m8620434043404340434(c0283, interfaceC0174);
        }
    }

    /* JADX INFO: renamed from: дддд043404340434, reason: contains not printable characters */
    private final void m858043404340434(BluetoothGatt bluetoothGatt, byte[] bArr) {
        m866043404340434(SessionState.TRANSMIT);
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f587043C043C043C;
        if (bluetoothGattCharacteristic == null) {
            throw new C0192(C0441.m1557040F040F040F040F("!Kh5gIg~m\b&< V`Be/Y{\u000f\u0004\u00102\u001c3X\u001c`z\u0005vT2\u001d-J8>#`hB'\u000b.B ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079628)), (char) (C0419.m1520046D046D046D() ^ 402053457), (char) (402053596 ^ C0419.m1520046D046D046D())), true);
        }
        bluetoothGattCharacteristic.setValue(bArr);
        if (!bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
            throw new C0192(GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("e\u007f\u0007\t\u0001~9\r\u00076\r\u0007|\u0007v0\u0004}-osk{ijzjvluuib*\u001dbm[`e\\di.\u0013", (char) (C0421.m1523046D046D046D046D() ^ (-2116079622)), (char) (402053596 ^ C0419.m1520046D046D046D()))).append(HexUtils.toHex(bArr)).toString(), true);
        }
        HexUtils.toHex(bArr);
    }

    /* JADX INFO: renamed from: дддддд0434, reason: contains not printable characters */
    private final void m8590434(BluetoothGatt bluetoothGatt) {
        m866043404340434(SessionState.CONNECTED);
        if (this.f600043C == InterfaceC0183.EnumC0184.f66004410441) {
            mo802043404340434(bluetoothGatt, this.f586043C043C043C043C.getConnectionPriority());
        }
        this.f593043C043C043C.mo235047E047E047E047E(this.f598043C, this.f592043C043C);
        m849043404340434(bluetoothGatt);
    }

    /* JADX INFO: renamed from: д0434043404340434д0434, reason: contains not printable characters */
    public final void m86004340434043404340434(BluetoothGatt bluetoothGatt, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1559040F040F040F("MFXW", (char) (C0421.m1523046D046D046D046D() ^ (-2116079684)), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        if (m856043404340434(bluetoothGatt) && m8630434043404340434()) {
            this.f595043C043C.toString();
            GattErrors.connectionStateToString(i2);
            if (i2 == 2 && i == 0) {
                m8590434(bluetoothGatt);
                return;
            }
            if (i2 == 0 && this.f595043C043C.canReconnect()) {
                m85704340434(i);
            } else if (i2 == 0) {
                m85304340434(i);
            } else {
                String str = C0441.m1557040F040F040F040F("a8d\r\u00076L9\u0016ewBJ\u0003y\u0019y\u001c:@U*\n:\u0015AK\"&&|", (char) (C0419.m1520046D046D046D() ^ 402053591), (char) (C0421.m1523046D046D046D046D() ^ (-2116079712)), (char) (C0419.m1520046D046D046D() ^ 402053592)) + i2;
            }
        }
    }

    /* JADX INFO: renamed from: д043404340434дд0434, reason: contains not printable characters and from getter */
    public final C0283 getF598043C() {
        return this.f598043C;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX INFO: renamed from: д04340434д04340434д, reason: contains not printable characters */
    public final boolean m8620434043404340434(C0283 c0283, InterfaceC0173 interfaceC0173) throws TypeCastException {
        Intrinsics.checkParameterIsNotNull(c0283, C0441.m1557040F040F040F040F("@Ns$CT\n/Wz", (char) (C0419.m1520046D046D046D() ^ 402053611), (char) (C0419.m1520046D046D046D() ^ 402053501), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        Intrinsics.checkParameterIsNotNull(interfaceC0173, C0441.m1559040F040F040F("\u0007\u0014\u0013\u0014\u001d\u0017\u0013\u000e\r!\u0017\u001e\u001e\u0001$\"\u001a\u001e\"\u001c", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        c0283.address();
        this.f589043C043C = interfaceC0173;
        if (interfaceC0173.mo9110426042604260426(c0283)) {
            m866043404340434(SessionState.CONNECTING);
            Context context = this.f588043C043C043C;
            String strAddress = c0283.address();
            Intrinsics.checkExpressionValueIsNotNull(strAddress, C0441.m1557040F040F040F040F("eYe[aXT`NX\u0019KMLYKXW\u000b\u000b", (char) (C0418.m1516046D046D046D() ^ 1672317627), (char) (C0418.m1516046D046D046D() ^ 1672317518), (char) (C0419.m1520046D046D046D() ^ 402053593)));
            BluetoothDevice bluetoothDeviceM852043404340434 = m852043404340434(context, strAddress);
            C0132 c0132M8500434043404340434 = m8500434043404340434();
            this.f599043C = c0132M8500434043404340434;
            this.f592043C043C--;
            BluetoothGatt bluetoothGattMo762043404340434 = mo762043404340434(bluetoothDeviceM852043404340434, c0132M8500434043404340434);
            if (bluetoothGattMo762043404340434 != null) {
                this.f591043C043C = bluetoothGattMo762043404340434;
                this.f598043C = c0283;
                if (this.f600043C != InterfaceC0183.EnumC0184.f65904410441) {
                    return true;
                }
                mo802043404340434(bluetoothGattMo762043404340434, this.f586043C043C043C043C.getConnectionPriority());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: д04340434д0434д0434, reason: contains not printable characters */
    public final boolean m8630434043404340434() {
        return !this.f595043C043C.isFinal();
    }

    /* JADX INFO: renamed from: д04340434дд04340434, reason: contains not printable characters */
    public final void m8640434043404340434(BluetoothGatt bluetoothGatt) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1559040F040F040F("9`\u00189", (char) (C0418.m1516046D046D046D() ^ 1672317475), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        m8510434043404340434(bluetoothGatt);
    }

    /* JADX INFO: renamed from: д0434д04340434д0434 */
    public abstract boolean mo8000434043404340434(BluetoothGatt bluetoothGatt);

    /* JADX INFO: renamed from: д0434д0434дд0434, reason: contains not printable characters and from getter */
    public final InterfaceC0173 getF589043C043C() {
        return this.f589043C043C;
    }

    /* JADX INFO: renamed from: д0434дд04340434д, reason: contains not printable characters */
    public final void m866043404340434(SessionState sessionState) {
        Intrinsics.checkParameterIsNotNull(sessionState, C0441.m1557040F040F040F040F("mbnHcN[J", (char) (C0420.m1522046D046D() ^ 831682944), (char) (C0420.m1522046D046D() ^ 831682947), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        this.f595043C043C = sessionState;
        this.f593043C043C043C.mo219045404540454(sessionState);
    }

    /* JADX INFO: renamed from: д0434ддд04340434, reason: contains not printable characters */
    public final void m867043404340434(BluetoothGatt bluetoothGatt, int i) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1559040F040F040F("c\\nm", (char) (C0421.m1523046D046D046D046D() ^ (-2116079778)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        if (m8630434043404340434()) {
            GattErrors.gattStatusToMessage(i);
            m84804340434043404340434(bluetoothGatt);
            m866043404340434(SessionState.DISCOVERED);
            if (mo8000434043404340434(bluetoothGatt)) {
                return;
            }
            m8550434043404340434(bluetoothGatt);
        }
    }

    /* JADX INFO: renamed from: дд043404340434д0434 */
    public abstract void mo8010434043404340434(int i);

    /* JADX INFO: renamed from: дд04340434дд0434, reason: contains not printable characters and from getter */
    public final InterfaceC0183 getF586043C043C043C043C() {
        return this.f586043C043C043C043C;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c A[PHI: r0 r1
  0x003c: PHI (r0v3 νεββρλνλοϕγώγθθ.ααααδαα) = (r0v2 νεββρλνλοϕγώγθθ.ααααδαα), (r0v6 νεββρλνλοϕγώγθθ.ααααδαα) binds: [B:16:0x003a, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]
  0x003c: PHI (r1v5 boolean) = (r1v0 boolean), (r1v7 boolean) binds: [B:16:0x003a, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: дд0434д04340434д, reason: contains not printable characters */
    public final boolean m869043404340434() {
        InterfaceC0173 interfaceC0173;
        BluetoothGatt bluetoothGatt = this.f591043C043C;
        boolean z = false;
        if (bluetoothGatt != null) {
            try {
                mo802043404340434(bluetoothGatt, 0);
                bluetoothGatt.close();
                this.f591043C043C = null;
                this.f599043C = null;
                this.f598043C = null;
                interfaceC0173 = this.f589043C043C;
                z = true;
                if (interfaceC0173 != null) {
                    interfaceC0173.mo91604260426();
                }
            } catch (RuntimeException unused) {
                this.f591043C043C = null;
                this.f599043C = null;
                this.f598043C = null;
                interfaceC0173 = this.f589043C043C;
                if (interfaceC0173 != null) {
                    interfaceC0173.mo91604260426();
                }
            } finally {
                this.f591043C043C = null;
                this.f599043C = null;
                this.f598043C = null;
                InterfaceC0173 interfaceC0174 = this.f589043C043C;
                if (interfaceC0174 != null) {
                    interfaceC0174.mo91604260426();
                }
                this.f589043C043C = null;
                this.f592043C043C = f58304390439043904390439;
                m866043404340434(SessionState.CLOSED);
            }
        }
        return z;
    }

    @Override // p000.InterfaceC0140
    /* JADX INFO: renamed from: дд0434д0434д0434 */
    public void mo777043404340434(BluetoothGatt bluetoothGatt, C0192 c0192) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1559040F040F040F("\b\u0001\u0013\u0012", (char) (C0419.m1520046D046D046D() ^ 402053556), (char) (C0419.m1520046D046D046D() ^ 402053592)));
        Intrinsics.checkParameterIsNotNull(c0192, C0441.m1559040F040F040F("+=+,25-2<", (char) (C0421.m1523046D046D046D046D() ^ (-2116079776)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        if (bluetoothGatt == this.f591043C043C) {
            C0283 c0283 = this.f598043C;
            m87104340434();
            this.f593043C043C043C.mo22004540454(c0283, this.f595043C043C);
        }
    }

    /* JADX INFO: renamed from: дд0434дд04340434, reason: contains not printable characters */
    public final void m870043404340434(BluetoothGatt bluetoothGatt, byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1559040F040F040F("TMcb", (char) (C0421.m1523046D046D046D046D() ^ (-2116079689)), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        Intrinsics.checkParameterIsNotNull(bArr, C0441.m1559040F040F040F("A+5=,", (char) (C0419.m1520046D046D046D() ^ 402053607), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        if (!m856043404340434(bluetoothGatt)) {
            GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("\u000e\u0014Bpx\f]M?OkG_\u0010<\\e\u001e)\u001d\u000fu\u0011HW=!88x\u0016,>!^_Kg'i\u0017\u00110", (char) (C0419.m1520046D046D046D() ^ 402053560), (char) (C0418.m1516046D046D046D() ^ 1672317684), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)))).append(HexUtils.toHex(bArr)).append(C0441.m1559040F040F040F("n*\u0006+j\u0019gvF$[", (char) (C0420.m1522046D046D() ^ 831683037), (char) (C0418.m1516046D046D046D() ^ 1672317500))).toString();
            return;
        }
        InterfaceC0173 interfaceC0173 = this.f589043C043C;
        if (interfaceC0173 != null) {
            interfaceC0173.mo912042604260426();
            HexUtils.toHex(bArr);
            interfaceC0173.mo9130426042604260426(bArr);
            m8510434043404340434(bluetoothGatt);
        }
    }

    /* JADX INFO: renamed from: дд0434ддд0434, reason: contains not printable characters */
    public final void m87104340434() {
        BluetoothGatt bluetoothGatt = this.f591043C043C;
        if (bluetoothGatt != null) {
            try {
                Thread.sleep(100L);
                m866043404340434(SessionState.DISCONNECTING);
                bluetoothGatt.disconnect();
            } catch (InterruptedException | RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ддд043404340434д */
    public abstract BluetoothGatt mo762043404340434(BluetoothDevice bluetoothDevice, C0132 c0132);

    /* JADX INFO: renamed from: ддд0434д04340434 */
    public abstract void mo802043404340434(BluetoothGatt bluetoothGatt, int i);

    /* JADX INFO: renamed from: дддд0434д0434, reason: contains not printable characters and from getter */
    public final Context getF588043C043C043C() {
        return this.f588043C043C043C;
    }

    /* JADX INFO: renamed from: ддддд04340434, reason: contains not printable characters */
    public final void m87304340434(BluetoothGatt bluetoothGatt, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(bluetoothGatt, C0441.m1559040F040F040F("\u0007\u0002\u0016\u0017", (char) (C0418.m1516046D046D046D() ^ 1672317610), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        mo8010434043404340434(i);
        m866043404340434(SessionState.MTU_UPDATED);
        m8550434043404340434(bluetoothGatt);
    }
}
