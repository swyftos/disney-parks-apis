package p000;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.assaabloy.mobilekeys.api.MobileKeys;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleScanService;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκκϐκϐ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractServiceC0327 extends Service {

    /* JADX INFO: renamed from: ѹ047904790479ѹ0479ѹ, reason: contains not printable characters */
    public static final String f10640479047904790479;

    /* JADX INFO: renamed from: ѹ0479ѹѹ04790479ѹ, reason: contains not printable characters */
    private static final int f1066047904790479;

    /* JADX INFO: renamed from: ѹѹ04790479ѹ0479ѹ, reason: contains not printable characters */
    private static final Logger f1067047904790479;

    /* JADX INFO: renamed from: ѹѹѹѹ04790479ѹ, reason: contains not printable characters */
    public static final String f106904790479;

    /* JADX INFO: renamed from: ѹ04790479ѹ04790479ѹ, reason: contains not printable characters */
    private C0597 f10700479047904790479;

    /* JADX INFO: renamed from: ѹ0479ѹ047904790479ѹ, reason: contains not printable characters */
    private Notification f10710479047904790479;

    /* JADX INFO: renamed from: ѹѹ0479047904790479ѹ, reason: contains not printable characters */
    private final Lazy f10720479047904790479 = LazyKt.lazy(C0344.f10920479);

    /* JADX INFO: renamed from: ѹѹѹ047904790479ѹ, reason: contains not printable characters */
    private C0042 f1073047904790479;

    /* JADX INFO: renamed from: ѹѹ0479ѹ04790479ѹ, reason: contains not printable characters */
    public static final C0328 f1068047904790479 = new C0328(null);

    /* JADX INFO: renamed from: ѹ0479ѹ0479ѹ0479ѹ, reason: contains not printable characters */
    private static final AtomicBoolean f1065047904790479 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϐκκϐκϐ$κκϐκϐκϐ, reason: contains not printable characters */
    public static final class C0328 {
        private C0328() {
        }

        public /* synthetic */ C0328(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* JADX INFO: renamed from: Н041D041D041DН041DН, reason: contains not printable characters */
        public final void m1267041D041D041D041D(Context context) {
            Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("=JJQCWT", (char) (C0421.m1523046D046D046D046D() ^ (-2116079619)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            boolean zCompareAndSet = AbstractServiceC0327.f1065047904790479.compareAndSet(true, false);
            Logger unused = AbstractServiceC0327.f1067047904790479;
            if (zCompareAndSet) {
                C0032.f2180425042504250425.m332041D041D041D().mo422041D041D(C0441.m1559040F040F040F("\u001e>88f\u0019(%10*.&", (char) (C0421.m1523046D046D046D046D() ^ (-2116079856)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
                context.stopService(new Intent(context, (Class<?>) BleScanService.class));
                AndroidComponentUtil.toggleComponent(context, BleScanService.class, false);
            }
        }
    }

    static {
        f10640479047904790479 = C0441.m1557040F040F040F040F("\bm,\\\u001a^\u0017Z\u000f>cB\u00031i*_\u001af\u0017Z\u0015", (char) (C0418.m1516046D046D046D() ^ 1672317577), (char) (C0419.m1520046D046D046D() ^ 402053607), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)));
        f106904790479 = C0441.m1559040F040F040F("\u0012F?<:5<H\u001eDK=GN", (char) (C0421.m1523046D046D046D046D() ^ (-2116079744)), (char) (C0418.m1516046D046D046D() ^ 1672317490));
        Logger logger = LoggerFactory.getLogger((Class<?>) C0328.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        f1067047904790479 = logger;
        f10640479047904790479 = C0441.m1557040F040F040F040F("~\u000f7G\u0010)9vX\u001a<\u0016\u0001c*\r\u0005PCz\u001aw", (char) (C0418.m1516046D046D046D() ^ 1672317527), (char) (C0420.m1522046D046D() ^ 831682887), (char) (C0420.m1522046D046D() ^ 831682821));
        f106904790479 = C0441.m1559040F040F040F("'[PMOJMY3Y\\N\\c", (char) (C0418.m1516046D046D046D() ^ 1672317609), (char) (C0420.m1522046D046D() ^ 831682816));
        f1066047904790479 = 432;
    }

    /* JADX INFO: renamed from: Н041DН041D041D041DН, reason: contains not printable characters */
    private final InterfaceC0053 m1255041D041D041D041D() {
        return (InterfaceC0053) this.f10720479047904790479.getValue();
    }

    @JvmStatic
    /* JADX INFO: renamed from: НН041DННН041D, reason: contains not printable characters */
    public static final void m1258041D041D(Context context) {
        f1068047904790479.m1267041D041D041D041D(context);
    }

    /* JADX INFO: renamed from: ННН041DНН041D, reason: contains not printable characters */
    private final void m1259041D041D(String str, Intent intent) {
        m1255041D041D041D041D().mo423041D041D(str, intent);
        stopForeground(true);
        this.f10710479047904790479 = null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, C0441.m1559040F040F040F("UY^NV[", (char) (C0419.m1520046D046D046D() ^ 402053585), (char) (C0420.m1522046D046D() ^ 831682819)));
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        InterfaceC0053.C0054.m465041D(m1255041D041D041D041D(), C0441.m1559040F040F040F("HH\u001eNB?SE", (char) (C0418.m1516046D046D046D() ^ 1672317464), (char) (C0419.m1520046D046D046D() ^ 402053597)), null, 2, null);
    }

    @Override // android.app.Service
    public void onDestroy() throws InterruptedException {
        super.onDestroy();
        C0042 c0042 = this.f1073047904790479;
        if (c0042 != null) {
            C0042.m3930454045404540454(c0042, null, false, new C0229(this), 3, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Code duplicated, block: B:19:0x012b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0158  */
    /* JADX WARN: Code duplicated, block: B:24:0x0166  */
    /* JADX WARN: Code duplicated, block: B:25:0x0189  */
    /* JADX WARN: Code duplicated, block: B:27:0x018f  */
    /* JADX WARN: Code duplicated, block: B:28:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:31:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:32:0x020e  */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws TypeCastException {
        String strM1557040F040F040F040F;
        boolean zCompareAndSet;
        MobileKeysApi mobileKeysApi;
        InterfaceC0599 interfaceC0599M22890445;
        InterfaceC0053 interfaceC0053M1255041D041D041D041D;
        char cM1516046D046D046D;
        char cM1516046D046D046D2;
        char cM1522046D046D;
        String str;
        String strM1557040F040F040F040F2;
        int i3;
        m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("FF,N<NQ", (char) (C0420.m1522046D046D() ^ 831683014), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))), intent);
        if (intent != null) {
            Notification notification = (Notification) intent.getParcelableExtra(f10640479047904790479);
            if (notification == null) {
                if (intent.hasExtra(f106904790479)) {
                    m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("} \u001c\u001eNuw", (char) (C0420.m1522046D046D() ^ 831682830), (char) (C0420.m1522046D046D() ^ 831682825)), intent);
                    stopForeground(true);
                    this.f10710479047904790479 = null;
                } else if (this.f10710479047904790479 != null) {
                    m1255041D041D041D041D().mo423041D041D(C0441.m1557040F040F040F040F("XsVia\u00073&\u0005V>K5f<+)^\u0003&!\u0010\u0013\b\b\u007f\t\u007f{t", (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)), (char) (C0419.m1520046D046D046D() ^ 402053536), (char) (C0419.m1520046D046D046D() ^ 402053596)), intent);
                    i3 = f1066047904790479;
                    notification = this.f10710479047904790479;
                } else {
                    strM1557040F040F040F040F = C0441.m1557040F040F040F040F("Zj\u007f\u001c\t%:vj\u001e~h\u001fM\u007foN\u0002q\f\u0018\u0004\u0016,e3b\u0007!ta", (char) (C0418.m1516046D046D046D() ^ 1672317491), (char) (C0418.m1516046D046D046D() ^ 1672317447), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)));
                }
                zCompareAndSet = f1065047904790479.compareAndSet(false, true);
                mobileKeysApi = MobileKeysApi.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("0SGOSM4Od_.^X\u001eXWg=cikYg]`$&", (char) (C0420.m1522046D046D() ^ 831683041), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
                if (mobileKeysApi.isInitialized()) {
                    if (!BleSupportHelper.hasBlePermission(this, m1263041D041D().bluetoothMode())) {
                        interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
                        strM1557040F040F040F040F2 = C0441.m1557040F040F040F040F("a1XU\u0016}+\u001a\u0006}/\n\u00075\u0002\u0003X", (char) (C0420.m1522046D046D() ^ 831683051), (char) (C0418.m1516046D046D046D() ^ 1672317538), (char) ((-2116079837) ^ C0421.m1523046D046D046D046D()));
                        interfaceC0053M1255041D041D041D041D.mo423041D041D(strM1557040F040F040F040F2, intent);
                        stopSelf();
                    } else if (!BleSupportHelper.supportsBle(this)) {
                        interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
                        cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317614);
                        cM1516046D046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317618);
                        cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682819);
                        str = "imivR\u001e\u00118\f,,[qy";
                    } else if (zCompareAndSet) {
                        m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("y[J%uA\u0016F\u001dh", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0418.m1516046D046D046D() ^ 1672317489)), intent);
                        interfaceC0599M22890445 = C0597.m22890445(C0441.m1557040F040F040F040F("Gpxguonre", (char) (C0421.m1523046D046D046D046D() ^ (-2116079846)), (char) (C0418.m1516046D046D046D() ^ 1672317455), (char) (C0420.m1522046D046D() ^ 831682818)));
                        if (interfaceC0599M22890445 == null) {
                            throw new TypeCastException(C0441.m1559040F040F040F("_!\benu\u001e(yLU\\tg\u00187\u00199b\u0012'N!k\u001d4\u0015x.7_/4W\u0015H+\u0007\u001e\u0006>\u001a\u0001^G7\u0002<=$H2\\o3\u0017\u001au 2<Q/H\n2*wcP*\u0006W)<`T,\u0001mi#;d@d\u0019N+-\f\t@r\u0019>Q\u0019{", (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0420.m1522046D046D() ^ 831682821)));
                        }
                        C0597 c0597 = (C0597) interfaceC0599M22890445;
                        this.f10700479047904790479 = c0597;
                        C0042 c0042M1265041D041D041D = m1265041D041D041D(m1263041D041D(), c0597);
                        c0042M1265041D041D041D.m405045404540454();
                        c0042M1265041D041D041D.m407045404540454();
                        this.f1073047904790479 = c0042M1265041D041D041D;
                    }
                    m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("\u00122\u00146(:9e\u000f;7/", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317493)), intent);
                    return 3;
                }
                interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
                cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831683032);
                cM1516046D046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317587);
                cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682822);
                str = "to\u0007\u001e'@1\u001by\u000f``_";
                strM1557040F040F040F040F2 = C0441.m1557040F040F040F040F(str, cM1516046D046D046D, cM1516046D046D046D2, cM1522046D046D);
                interfaceC0053M1255041D041D041D041D.mo423041D041D(strM1557040F040F040F040F2, intent);
                stopSelf();
                m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("\u00122\u00146(:9e\u000f;7/", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317493)), intent);
                return 3;
            }
            this.f10710479047904790479 = notification;
            m1255041D041D041D041D().mo423041D041D(C0441.m1557040F040F040F040F("Z/_\"gD.`|\u0006;w/\u0018*R(\u0004sH\u000f7u,g\u0019m\u0016]\u0010", (char) (C0420.m1522046D046D() ^ 831682936), (char) (C0421.m1523046D046D046D046D() ^ (-2116079719)), (char) (402053597 ^ C0419.m1520046D046D046D())), intent);
            i3 = f1066047904790479;
            startForeground(i3, notification);
            zCompareAndSet = f1065047904790479.compareAndSet(false, true);
            mobileKeysApi = MobileKeysApi.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("0SGOSM4Od_.^X\u001eXWg=cikYg]`$&", (char) (C0420.m1522046D046D() ^ 831683041), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
            if (mobileKeysApi.isInitialized()) {
                if (!BleSupportHelper.hasBlePermission(this, m1263041D041D().bluetoothMode())) {
                    interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
                    strM1557040F040F040F040F2 = C0441.m1557040F040F040F040F("a1XU\u0016}+\u001a\u0006}/\n\u00075\u0002\u0003X", (char) (C0420.m1522046D046D() ^ 831683051), (char) (C0418.m1516046D046D046D() ^ 1672317538), (char) ((-2116079837) ^ C0421.m1523046D046D046D046D()));
                    interfaceC0053M1255041D041D041D041D.mo423041D041D(strM1557040F040F040F040F2, intent);
                    stopSelf();
                } else if (!BleSupportHelper.supportsBle(this)) {
                    interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317614);
                    cM1516046D046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317618);
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682819);
                    str = "imivR\u001e\u00118\f,,[qy";
                } else if (zCompareAndSet) {
                    m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("y[J%uA\u0016F\u001dh", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0418.m1516046D046D046D() ^ 1672317489)), intent);
                    interfaceC0599M22890445 = C0597.m22890445(C0441.m1557040F040F040F040F("Gpxguonre", (char) (C0421.m1523046D046D046D046D() ^ (-2116079846)), (char) (C0418.m1516046D046D046D() ^ 1672317455), (char) (C0420.m1522046D046D() ^ 831682818)));
                    if (interfaceC0599M22890445 == null) {
                        throw new TypeCastException(C0441.m1559040F040F040F("_!\benu\u001e(yLU\\tg\u00187\u00199b\u0012'N!k\u001d4\u0015x.7_/4W\u0015H+\u0007\u001e\u0006>\u001a\u0001^G7\u0002<=$H2\\o3\u0017\u001au 2<Q/H\n2*wcP*\u0006W)<`T,\u0001mi#;d@d\u0019N+-\f\t@r\u0019>Q\u0019{", (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0420.m1522046D046D() ^ 831682821)));
                    }
                    C0597 c0598 = (C0597) interfaceC0599M22890445;
                    this.f10700479047904790479 = c0598;
                    C0042 c0042M1265041D041D041D2 = m1265041D041D041D(m1263041D041D(), c0598);
                    c0042M1265041D041D041D2.m405045404540454();
                    c0042M1265041D041D041D2.m407045404540454();
                    this.f1073047904790479 = c0042M1265041D041D041D2;
                }
                m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("\u00122\u00146(:9e\u000f;7/", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317493)), intent);
                return 3;
            }
            interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
            cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831683032);
            cM1516046D046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317587);
            cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682822);
            str = "to\u0007\u001e'@1\u001by\u000f``_";
            strM1557040F040F040F040F2 = C0441.m1557040F040F040F040F(str, cM1516046D046D046D, cM1516046D046D046D2, cM1522046D046D);
            interfaceC0053M1255041D041D041D041D.mo423041D041D(strM1557040F040F040F040F2, intent);
            stopSelf();
            m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("\u00122\u00146(:9e\u000f;7/", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317493)), intent);
            return 3;
        }
        strM1557040F040F040F040F = C0441.m1557040F040F040F040F("M\u0003\u0002\u0007:tyV28G?z8am\\{|{;x\",!>H", (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)), (char) (C0420.m1522046D046D() ^ 831683062), (char) (402053597 ^ C0419.m1520046D046D046D()));
        m1259041D041D(strM1557040F040F040F040F, intent);
        zCompareAndSet = f1065047904790479.compareAndSet(false, true);
        mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("0SGOSM4Od_.^X\u001eXWg=cikYg]`$&", (char) (C0420.m1522046D046D() ^ 831683041), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        if (mobileKeysApi.isInitialized()) {
            if (!BleSupportHelper.hasBlePermission(this, m1263041D041D().bluetoothMode())) {
                interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
                strM1557040F040F040F040F2 = C0441.m1557040F040F040F040F("a1XU\u0016}+\u001a\u0006}/\n\u00075\u0002\u0003X", (char) (C0420.m1522046D046D() ^ 831683051), (char) (C0418.m1516046D046D046D() ^ 1672317538), (char) ((-2116079837) ^ C0421.m1523046D046D046D046D()));
                interfaceC0053M1255041D041D041D041D.mo423041D041D(strM1557040F040F040F040F2, intent);
                stopSelf();
            } else if (!BleSupportHelper.supportsBle(this)) {
                interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
                cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317614);
                cM1516046D046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317618);
                cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682819);
                str = "imivR\u001e\u00118\f,,[qy";
            } else if (zCompareAndSet) {
                m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("y[J%uA\u0016F\u001dh", (char) (C0419.m1520046D046D046D() ^ 402053613), (char) (C0418.m1516046D046D046D() ^ 1672317489)), intent);
                interfaceC0599M22890445 = C0597.m22890445(C0441.m1557040F040F040F040F("Gpxguonre", (char) (C0421.m1523046D046D046D046D() ^ (-2116079846)), (char) (C0418.m1516046D046D046D() ^ 1672317455), (char) (C0420.m1522046D046D() ^ 831682818)));
                if (interfaceC0599M22890445 == null) {
                    throw new TypeCastException(C0441.m1559040F040F040F("_!\benu\u001e(yLU\\tg\u00187\u00199b\u0012'N!k\u001d4\u0015x.7_/4W\u0015H+\u0007\u001e\u0006>\u001a\u0001^G7\u0002<=$H2\\o3\u0017\u001au 2<Q/H\n2*wcP*\u0006W)<`T,\u0001mi#;d@d\u0019N+-\f\t@r\u0019>Q\u0019{", (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0420.m1522046D046D() ^ 831682821)));
                }
                C0597 c0599 = (C0597) interfaceC0599M22890445;
                this.f10700479047904790479 = c0599;
                C0042 c0042M1265041D041D041D3 = m1265041D041D041D(m1263041D041D(), c0599);
                c0042M1265041D041D041D3.m405045404540454();
                c0042M1265041D041D041D3.m407045404540454();
                this.f1073047904790479 = c0042M1265041D041D041D3;
            }
            m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("\u00122\u00146(:9e\u000f;7/", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317493)), intent);
            return 3;
        }
        interfaceC0053M1255041D041D041D041D = m1255041D041D041D041D();
        cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831683032);
        cM1516046D046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317587);
        cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682822);
        str = "to\u0007\u001e'@1\u001by\u000f``_";
        strM1557040F040F040F040F2 = C0441.m1557040F040F040F040F(str, cM1516046D046D046D, cM1516046D046D046D2, cM1522046D046D);
        interfaceC0053M1255041D041D041D041D.mo423041D041D(strM1557040F040F040F040F2, intent);
        stopSelf();
        m1255041D041D041D041D().mo423041D041D(C0441.m1559040F040F040F("\u00122\u00146(:9e\u000f;7/", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317493)), intent);
        return 3;
    }

    /* JADX INFO: renamed from: Н041D041D041D041D041DН, reason: contains not printable characters */
    public final Notification m1261041D041D041D041D041D() {
        return this.f10710479047904790479;
    }

    /* JADX INFO: renamed from: Н041D041DННН041D, reason: contains not printable characters */
    public final void m1262041D041D041D(Notification notification) {
        this.f10710479047904790479 = notification;
    }

    /* JADX INFO: renamed from: Н041DНННН041D, reason: contains not printable characters */
    public ScanConfiguration m1263041D041D() {
        ScanConfiguration scanConfiguration = m1266041D().getScanConfiguration();
        Intrinsics.checkExpressionValueIsNotNull(scanConfiguration, C0441.m1557040F040F040F040F("l^Y[[g7b`_URbV[Y-XV[XTPOGS\u000eRA>J\u001eIG>@=JF4F:?=", (char) (C0419.m1520046D046D046D() ^ 402053602), (char) (C0421.m1523046D046D046D046D() ^ (-2116079634)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))));
        return scanConfiguration;
    }

    /* JADX INFO: renamed from: НН041D041D041D041DН, reason: contains not printable characters */
    public MobileKeys m1264041D041D041D041D() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("\u0006)\u001d%)#\n%:5\u00044.s.-=\u00139?A/=36y{", (char) (C0420.m1522046D046D() ^ 831682999), (char) (C0419.m1520046D046D046D() ^ 402053593)));
        MobileKeys mobileKeys = mobileKeysApi.getMobileKeys();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeys, C0441.m1557040F040F040F040F("\u0005[9\u0016q\u0017el/e6\u00050\u007f\u0016^>\n\bE-F:L=@ a{p<\u0016uMT=`}", (char) (C0421.m1523046D046D046D046D() ^ (-2116079738)), (char) (C0418.m1516046D046D046D() ^ 1672317642), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        return mobileKeys;
    }

    /* JADX INFO: renamed from: ННН041D041D041DН, reason: contains not printable characters */
    public C0042 m1265041D041D041D(ScanConfiguration scanConfiguration, C0597 c0597) {
        Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1557040F040F040F040F("\u0007wv\u0005Z\b\b\u0001\u0005\u0004\u0013\u0011\u0001\u0015\u000b\u0012\u0012", (char) (C0419.m1520046D046D046D() ^ 402053612), (char) (C0420.m1522046D046D() ^ 831682852), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        Intrinsics.checkParameterIsNotNull(c0597, C0441.m1559040F040F040F("F=?7\u001f2;-(*", (char) (C0419.m1520046D046D046D() ^ 402053439), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        Context applicationContext = getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, C0441.m1557040F040F040F040F("~\u0007\u0002\"EZo97@\nU\u007flLku\t", (char) (C0418.m1516046D046D046D() ^ 1672317445), (char) (C0419.m1520046D046D046D() ^ 402053524), (char) (C0419.m1520046D046D046D() ^ 402053598)));
        return new C0042(applicationContext, scanConfiguration, c0597, m1264041D041D041D041D());
    }

    /* JADX INFO: renamed from: НННННН041D, reason: contains not printable characters */
    public ReaderConnectionController m1266041D() {
        MobileKeysApi mobileKeysApi = MobileKeysApi.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(mobileKeysApi, C0441.m1559040F040F040F("^.Q~$Q\u0011&`\u001dn6Y&q\fW@\u0010+D\tg`:`?", (char) (C0418.m1516046D046D046D() ^ 1672317570), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        ReaderConnectionController readerConnectionController = mobileKeysApi.getReaderConnectionController();
        Intrinsics.checkExpressionValueIsNotNull(readerConnectionController, C0441.m1559040F040F040F("y\u001b\r\u0013\u0015\rq\u000b\u001e\u0017c\u0012\nM\u0006\u0003\u0011d\t\r\rx\u0005xḾxsuu\u0002Q|zyol|pusGrpurnjiam", (char) (C0421.m1523046D046D046D046D() ^ (-2116079667)), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        return readerConnectionController;
    }
}
