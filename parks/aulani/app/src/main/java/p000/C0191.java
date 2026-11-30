package p000;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.job.JobScheduler;
import android.app.usage.NetworkStatsManager;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.Vibrator;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.assaabloy.mobilekeys.api.ReaderConnectionController;
import com.assaabloy.mobilekeys.api.ble.BleScanService;
import com.assaabloy.mobilekeys.api.ble.OpeningType;
import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.ScanConfiguration;
import com.assaabloy.mobilekeys.api.ble.ServiceNotInForegroundException;
import com.assaabloy.mobilekeys.api.hce.HceService;
import com.assaabloy.mobilekeys.api.hce.NfcParameters;
import com.assaabloy.mobilekeys.api.network.NetworkParameters;
import com.assaabloy.mobilekeys.api.network.NetworkReaderController;
import com.assaabloy.mobilekeys.api.network.NfcTagNetworkReaderActivity;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααδααδδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0191 implements ReaderConnectionController {

    /* JADX INFO: renamed from: Ѷ04760476047604760476Ѷ, reason: contains not printable characters */
    private final ScanConfiguration f69004760476047604760476;

    /* JADX INFO: renamed from: Ѷ0476Ѷ047604760476Ѷ, reason: contains not printable characters */
    private final Lazy f6910476047604760476;

    /* JADX INFO: renamed from: Ѷ0476ѶѶѶѶ0476, reason: contains not printable characters */
    private final NetworkReaderController f69204760476;

    /* JADX INFO: renamed from: ѶѶ0476047604760476Ѷ, reason: contains not printable characters */
    private final Logger f6930476047604760476;

    /* JADX INFO: renamed from: ѶѶѶ047604760476Ѷ, reason: contains not printable characters */
    private final Context f694047604760476;

    /* JADX INFO: renamed from: ѶѶѶѶѶѶ0476, reason: contains not printable characters */
    private final NfcParameters f6950476;

    public C0191(Context context, ScanConfiguration scanConfiguration, NfcParameters nfcParameters, NetworkReaderController networkReaderController) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("MXV[K]X", (char) (C0420.m1522046D046D() ^ 831683035), (char) (C0421.m1523046D046D046D046D() ^ (-2116079773)), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        Intrinsics.checkParameterIsNotNull(scanConfiguration, C0441.m1559040F040F040F("-\u001c\u0019%x$\"\u0019\u001b\u0018%!\u000f!\u0015\u001a\u0018", (char) (C0419.m1520046D046D046D() ^ 402053497), (char) (C0420.m1522046D046D() ^ 831682819)));
        Intrinsics.checkParameterIsNotNull(nfcParameters, C0441.m1559040F040F040F("4-+\u0019+=-:3C5CE", (char) (C0420.m1522046D046D() ^ 831682966), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
        Intrinsics.checkParameterIsNotNull(networkReaderController, C0441.m1559040F040F040F("5-9=26,\u00144113=\u000f88KJDB?9C", (char) (C0419.m1520046D046D046D() ^ 402053602), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        this.f69004760476047604760476 = scanConfiguration;
        this.f6950476 = nfcParameters;
        this.f69204760476 = networkReaderController;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, C0441.m1559040F040F040F("LWUZJ\\W\u0010BPOJF?<NBGE\u0019DBG7ID", (char) (C0421.m1523046D046D046D046D() ^ (-2116079633)), (char) (C0420.m1522046D046D() ^ 831682819)));
        this.f694047604760476 = applicationContext;
        this.f6910476047604760476 = LazyKt.lazy(C0193.f697045A045A045A045A045A);
        Logger logger = LoggerFactory.getLogger((Class<?>) C0191.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f6930476047604760476 = logger;
    }

    /* JADX INFO: renamed from: ї0457045704570457її, reason: contains not printable characters */
    private final Handler m9770457045704570457() {
        return (Handler) this.f6910476047604760476.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ї0457ї04570457її, reason: contains not printable characters */
    public final void m978045704570457(int i) {
        if (m9800457()) {
            BleScanService.startScanning(this.f694047604760476);
        } else if (i > 0) {
            m9770457045704570457().postDelayed(new RunnableC0174(this, i), 200L);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Code duplicated, block: B:75:0x0369  */
    /* JADX WARN: Code duplicated, block: B:77:0x0372  */
    /* JADX WARN: Code duplicated, block: B:80:0x037c  */
    /* JADX WARN: Code duplicated, block: B:91:0x039a  */
    /* JADX WARN: Code duplicated, block: B:99:0x038c A[SYNTHETIC] */
    /* JADX INFO: renamed from: їїїїї0457ї, reason: contains not printable characters */
    private final boolean m9800457() throws TypeCastException {
        char cM1522046D046D;
        char cM1522046D046D2;
        String str;
        char cM1516046D046D046D;
        char cM1522046D046D3;
        char cM1523046D046D046D046D;
        String str2;
        String strM1557040F040F040F040F;
        Object objInvoke;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Iterator<T> it;
        Object next;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
        C0221 c0221 = new C0221(this.f694047604760476.getApplicationContext());
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ActivityManager.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(PowerManager.class))) {
            cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079707));
            cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079835));
            str = "omtam";
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WindowManager.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LayoutInflater.class))) {
                    cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682820);
                    cM1522046D046D3 = (char) (C0418.m1516046D046D046D() ^ 1672317478);
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053592);
                    str2 = "p+N2l.\u001a\u001af\u0012\u0011N&[R";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ActivityManager.class))) {
                    cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831683034);
                    cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053496);
                    cM1523046D046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317493);
                    str2 = "*+;/;-7;";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AlarmManager.class))) {
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682833);
                    cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317495);
                    str = "?I=MG";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NotificationManager.class))) {
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682953);
                    cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079838));
                    str = "ddh\\XZSPbV[Y";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(KeyguardManager.class))) {
                    cM1522046D046D = (char) (C0419.m1520046D046D046D() ^ 402053525);
                    cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317500);
                    str = "N\u0018yKY\u001b\fU";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LocationManager.class))) {
                    cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682899);
                    cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831682831);
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053595);
                    str2 = "OSHG[QXX";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SearchManager.class))) {
                    cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079869));
                    cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079833));
                    str = "\u001a\r\n\u001c\u000e\u0014";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Vibrator.class))) {
                    cM1516046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079711));
                    cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831682991);
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053598);
                    str2 = "l\u007f_Ygh\u000e\u0018";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ConnectivityManager.class))) {
                    cM1522046D046D = (char) (C0419.m1520046D046D046D() ^ 402053549);
                    cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079838));
                    str = "lwutjgwkwisw";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WifiManager.class))) {
                    cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682875);
                    cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053553);
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053593);
                    str2 = "QB>@";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AudioManager.class))) {
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682864);
                    cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317489);
                    str = "\u0012`?#~";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(MediaRouter.class))) {
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317543);
                    cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053510);
                    cM1523046D046D046D046D = (char) (1672317489 ^ C0418.m1516046D046D046D());
                    str2 = "F\u0007U-DSYi\u000e\u0005\u000bd";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(TelephonyManager.class))) {
                    cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682825);
                    cM1522046D046D3 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079688));
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053596);
                    str2 = "y}%Pg";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(InputMethodManager.class))) {
                    cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079854));
                    cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053586);
                    str = "\u0010\u0016\u0019\u001f\u001f\u000b\u001a\u0013#\u0018 \u0016";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UiModeManager.class))) {
                    cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317480);
                    cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079828));
                    str = "J?DG=?";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(DownloadManager.class))) {
                    cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317610);
                    cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317490);
                    str = "#/80/3&*";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BluetoothManager.class))) {
                    cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079699));
                    cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682821);
                    str = "kNiu-Z2(\\";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BatteryManager.class))) {
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317518);
                    cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831682988);
                    cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079834));
                    str2 = "]]3vp\u001f8z\n\u0006\u0005V01";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JobScheduler.class))) {
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682891);
                    cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053594);
                    str = "6:,<37319/'3";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SubscriptionManager.class))) {
                    cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317442);
                    cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053594);
                    str = "+\u001d!\u001b#\u001c  8\u001f03\u001d/\u001c,\u0010\u0018\u0019\u000f\u0012\u0012\u007f\u0015\u0014\"#\u0017\u000e\u0011";
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NetworkStatsManager.class))) {
                        String simpleName = Reflection.getOrCreateKotlinClass(ActivityManager.class).getSimpleName();
                        if (simpleName == null) {
                            Intrinsics.throwNpe();
                        }
                        throw new C0106(simpleName);
                    }
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831683056);
                    cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682818);
                    str = "`XhhjXll";
                }
                strM1557040F040F040F040F = C0441.m1557040F040F040F040F(str2, cM1516046D046D046D, cM1522046D046D3, cM1523046D046D046D046D);
                objInvoke = c0221.invoke(strM1557040F040F040F040F);
                if (objInvoke != null) {
                    throw new TypeCastException(C0441.m1557040F040F040F040F("xa0 +PF#\u001b{Zu\u0010r%:0\"z\u0016D\u001fGe^?U\u0007e<69\u0006j9 2SX\u001e&\u0003T?`u|L\u0002tpq>+\u0016ro#\u000f\fX>4\u0011", (char) (C0421.m1523046D046D046D046D() ^ (-2116079792)), (char) (C0418.m1516046D046D046D() ^ 1672317650), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
                }
                runningAppProcesses = ((ActivityManager) objInvoke).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    it = runningAppProcesses.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((ActivityManager.RunningAppProcessInfo) next).pid != Process.myPid());
                    runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                    if (runningAppProcessInfo == null && runningAppProcessInfo.importance <= 100) {
                        return true;
                    }
                }
                return false;
            }
            cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317587);
            cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079840));
            str = " lC\u0016\u0001C";
        }
        strM1557040F040F040F040F = C0441.m1559040F040F040F(str, cM1522046D046D, cM1522046D046D2);
        objInvoke = c0221.invoke(strM1557040F040F040F040F);
        if (objInvoke != null) {
            throw new TypeCastException(C0441.m1557040F040F040F040F("xa0 +PF#\u001b{Zu\u0010r%:0\"z\u0016D\u001fGe^?U\u0007e<69\u0006j9 2SX\u001e&\u0003T?`u|L\u0002tpq>+\u0016ro#\u000f\fX>4\u0011", (char) (C0421.m1523046D046D046D046D() ^ (-2116079792)), (char) (C0418.m1516046D046D046D() ^ 1672317650), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        }
        runningAppProcesses = ((ActivityManager) objInvoke).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            it = runningAppProcesses.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.RunningAppProcessInfo) next).pid != Process.myPid());
            runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
            if (runningAppProcessInfo == null) {
            }
        }
        return false;
    }

    public int countReaders() {
        return this.f69004760476047604760476.getRootOpeningTrigger().listReaders().size();
    }

    public void disableHce() {
        AndroidComponentUtil.toggleComponent(this.f694047604760476, HceService.class, false);
    }

    public void disableNetworkOpeningsViaNfc() {
        NfcTagNetworkReaderActivity.Companion.setEnabled(false);
    }

    public void enableHce() {
        AndroidComponentUtil.toggleComponent(this.f694047604760476, HceService.class, true);
    }

    public void enableNetworkOpeningsViaNfc() {
        NfcTagNetworkReaderActivity.Companion.setEnabled(true);
    }

    public NetworkParameters getNetworkParameters() {
        return this.f69204760476.networkConfiguration();
    }

    public NfcParameters getNfcParameters() {
        return this.f6950476;
    }

    public ScanConfiguration getScanConfiguration() {
        return this.f69004760476047604760476;
    }

    public boolean isScanning() {
        return AndroidComponentUtil.isServiceRunning(this.f694047604760476, BleScanService.class);
    }

    public List<Reader> listReaders() {
        return this.f69004760476047604760476.getRootOpeningTrigger().listReaders();
    }

    public void openNetworkReader(String str) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("X\\]l`op", (char) (C0421.m1523046D046D046D046D() ^ (-2116079749)), (char) (C0419.m1520046D046D046D() ^ 402053564), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        this.f69204760476.openNetworkReader(Uri.parse(str));
    }

    public void openReader(Reader reader, OpeningType openingType) {
        Intrinsics.checkParameterIsNotNull(reader, C0441.m1559040F040F040F("gYTVVb", (char) (C0420.m1522046D046D() ^ 831682989), (char) (C0420.m1522046D046D() ^ 831682820)));
        Intrinsics.checkParameterIsNotNull(openingType, C0441.m1559040F040F040F("\u001cd'\u0019{=JwK7&", (char) (C0418.m1516046D046D046D() ^ 1672317660), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        this.f69004760476047604760476.getRootOpeningTrigger().openReader(reader, openingType);
    }

    public void startForegroundScanning(Notification notification) {
        if (notification == null) {
            throw new IllegalArgumentException(C0441.m1557040F040F040F040F("\r\u0001\u000f\u0012[SdAc2\u000b4_\u001eSD2\u0017P\u0010Z\u00130Ybjh8]", (char) (C0421.m1523046D046D046D046D() ^ (-2116079787)), (char) (C0418.m1516046D046D046D() ^ 1672317670), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        }
        BleScanService.startForegroundScanning(this.f694047604760476, notification);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.ble.ServiceNotInForegroundException */
    public void startScanning() throws ServiceNotInForegroundException {
        if (!this.f69004760476047604760476.allowBackgroundScanning()) {
            throw new ServiceNotInForegroundException(C0441.m1559040F040F040F("\u0003!\")$.*/'\u001cV)\u0018\u0015! \u001a\u001e\u0016M\u0016\u001fJ\u0018\u0018\u001cF\u0007\u0011\u0010\u0012\u0019\u0006\u0004>\u007f\u0016;~~~x\f\u0002\tA2e\u007f/qumyqn({nnw#dfh`tfkm&\u0019k\\[\u0015GVS_3^\\SUR_[I[OTR\u001d\u001cBLKMT\u001e<=D?IEJB7%41=<6:2", (char) (C0421.m1523046D046D046D046D() ^ (-2116079846)), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        }
        m9770457045704570457().removeCallbacksAndMessages(null);
        m978045704570457(3);
    }

    public void stopScanning() {
        m9770457045704570457().removeCallbacksAndMessages(null);
        BleScanService.stopScanning(this.f694047604760476);
    }

    /* JADX INFO: renamed from: її045704570457її, reason: contains not printable characters */
    public final NetworkReaderController m981045704570457() {
        return this.f69204760476;
    }
}
