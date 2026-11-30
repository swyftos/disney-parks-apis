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
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.BatteryManager;
import android.os.PowerManager;
import android.os.Vibrator;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςςήής, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u001a\u001a\u0010\u0004\u001a\u0002H\u0005\"\u0006\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006H\u0086\b¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"doAsync", "", "action", "Lkotlin/Function0;", "systemService", "T", "Landroid/content/Context;", "(Landroid/content/Context;)Ljava/lang/Object;", "android-common_release"}, k = 2, mv = {1, 1, 16})
public final class C0112 {

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςςήής$ήήήήςής, reason: contains not printable characters */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u00012\u0015\u0010\u0004\u001a\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "T", "p1", "", "Lkotlin/ParameterName;", "name", "p0", "invoke"}, k = 3, mv = {1, 1, 16})
    public static final /* synthetic */ class C0113 extends FunctionReference implements Function1<String, Object> {
        public C0113(Context context) {
            super(1, context);
        }

        public final String getName() {
            return C0441.m1559040F040F040F("\u001c\u0019'\u0005*##\u0013\u001a~\u0010\u001c\u001f\u0011\n\u000b", (char) (C0418.m1516046D046D046D() ^ 1672317521), (char) (C0419.m1520046D046D046D() ^ 402053592));
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(Context.class);
        }

        public final String getSignature() {
            return C0441.m1557040F040F040F040F("`C'ZU4\nO,v]?\u0018o>\u0015,5(s]-Oa+\u001dj\u0007\u007f\u0006X$}[\u0004F>A\rv6hzD&\u0004 \u0015|i9\fq\u001d", (char) (C0420.m1522046D046D() ^ 831682823), (char) (C0419.m1520046D046D046D() ^ 402053501), (char) (C0419.m1520046D046D046D() ^ 402053597));
        }

        /* JADX INFO: renamed from: Ъ042AЪЪЪ042A042A, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(String str) {
            Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("s3", (char) (C0418.m1516046D046D046D() ^ 1672317512), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
            return ((Context) ((FunctionReference) this).receiver).getSystemService(str);
        }
    }

    /* JADX INFO: renamed from: Ъ042A042AЪЪ042A042A, reason: contains not printable characters */
    public static final /* synthetic */ <T> T m723042A042A042A042A(Context context) {
        char cM1516046D046D046D;
        char cM1523046D046D046D046D;
        char cM1522046D046D;
        String str;
        char cM1522046D046D2;
        char cM1522046D046D3;
        String str2;
        String strM1559040F040F040F;
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("W)\u001e +\\-4/1#,\u0013&49-(+", (char) (C0419.m1520046D046D046D() ^ 402053534), (char) (C0421.m1523046D046D046D046D() ^ (-2116079800)), (char) (C0418.m1516046D046D046D() ^ 1672317492)));
        C0113 c0113 = new C0113(context.getApplicationContext());
        Intrinsics.reifiedOperationMarker(4, C0441.m1559040F040F040F("6", (char) (C0418.m1516046D046D046D() ^ 1672317652), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(PowerManager.class))) {
            cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682947);
            cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079798));
            cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317492);
            str = "ddm\\j";
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WindowManager.class))) {
            cM1516046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053495);
            cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079853));
            cM1522046D046D = (char) (C0419.m1520046D046D046D() ^ 402053599);
            str = "nag^js";
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LayoutInflater.class))) {
            cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682946);
            cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053398);
            cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079835));
            str = ">4MDKK7BHAH>RDR";
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ActivityManager.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AlarmManager.class))) {
                    cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682831);
                    cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053594);
                    str2 = "pzn~x";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NotificationManager.class))) {
                    cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682839);
                    cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053598);
                    str2 = "\u0006Cx\f\u0007d8\u0005d\u0010\u001at";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(KeyguardManager.class))) {
                    cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079760));
                    cM1522046D046D3 = (char) (C0419.m1520046D046D046D() ^ 402053595);
                    str2 = "\u0016\u0011\"\u0011$\u0011\u001f\u0012";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(LocationManager.class))) {
                    cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682839);
                    cM1523046D046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317649);
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682822);
                    str = "U{\u0003$jr\u001c\u000e";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SearchManager.class))) {
                    cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079841));
                    cM1522046D046D3 = (char) (C0418.m1516046D046D046D() ^ 1672317500);
                    str2 = "~>J}!J";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Vibrator.class))) {
                    cM1522046D046D2 = (char) (C0419.m1520046D046D046D() ^ 402053522);
                    cM1522046D046D3 = (char) (C0418.m1516046D046D046D() ^ 1672317489);
                    str2 = "@\u0010\u0015BW\u001erS";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ConnectivityManager.class))) {
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317486);
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053606);
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682823);
                    str = "}\u0017O\u001dU\u0011k\u001el-q\u0004";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(WifiManager.class))) {
                    cM1522046D046D2 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079812));
                    cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831682820);
                    str2 = ",\u001d\u0019\u001b";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(AudioManager.class))) {
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317600);
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053525);
                    cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079837));
                    str = "L\u001a\\j@";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(MediaRouter.class))) {
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317500);
                    cM1523046D046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317688);
                    cM1522046D046D = (char) (C0419.m1520046D046D046D() ^ 402053597);
                    str = "e Qx#c)H\u0001Be\u0015";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(TelephonyManager.class))) {
                    cM1516046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079665));
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053434);
                    cM1522046D046D = (char) (C0419.m1520046D046D046D() ^ 402053598);
                    str = "\u0019\u0007yq\r";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(InputMethodManager.class))) {
                    cM1516046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053407);
                    cM1523046D046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317454);
                    cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317492);
                    str = "iorxxdsl|qyo";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UiModeManager.class))) {
                    cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317638);
                    cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831682821);
                    str2 = "i\u0016\be2v";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(DownloadManager.class))) {
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317465);
                    cM1523046D046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317480);
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682819);
                    str = "\u0012\u0013\u007fx\u0014N}%";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BluetoothManager.class))) {
                    cM1522046D046D2 = (char) (C0418.m1516046D046D046D() ^ 1672317596);
                    cM1522046D046D3 = (char) (C0421.m1523046D046D046D046D() ^ (-2116079827));
                    str2 = "\u0010_8\u000f\b?Q\u0019;";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(BatteryManager.class))) {
                    cM1522046D046D2 = (char) (C0420.m1522046D046D() ^ 831682938);
                    cM1522046D046D3 = (char) (C0420.m1522046D046D() ^ 831682823);
                    str2 = "gewvfrxk^j\\a^j";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JobScheduler.class))) {
                    cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831682874);
                    cM1523046D046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053629);
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682818);
                    str = "\n\u000e\u007f\u0010~\u0003~|\r\u0003z\u0007";
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(SubscriptionManager.class))) {
                    cM1516046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053420);
                    cM1523046D046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317470);
                    cM1522046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317494);
                    str = "QAG?I@FDN3FG3C2@6<?386&9*69+$%";
                } else {
                    if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(NetworkStatsManager.class))) {
                        Intrinsics.reifiedOperationMarker(4, C0441.m1557040F040F040F040F("_", (char) (C0420.m1522046D046D() ^ 831682822), (char) (C0421.m1523046D046D046D046D() ^ (-2116079777)), (char) (C0419.m1520046D046D046D() ^ 402053599)));
                        String simpleName = Reflection.getOrCreateKotlinClass(Object.class).getSimpleName();
                        if (simpleName == null) {
                            Intrinsics.throwNpe();
                        }
                        throw new C0106(simpleName);
                    }
                    cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317472);
                    cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079634));
                    cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682818);
                    str = "\u000e\u0004\u0012\u0010\u0010{\u000e\f";
                }
                strM1559040F040F040F = C0441.m1559040F040F040F(str2, cM1522046D046D2, cM1522046D046D3);
                T t = (T) c0113.invoke(strM1559040F040F040F);
                Intrinsics.reifiedOperationMarker(1, C0441.m1557040F040F040F040F("}", (char) (C0419.m1520046D046D046D() ^ 402053452), (char) (C0418.m1516046D046D046D() ^ 1672317684), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
                return t;
            }
            cM1516046D046D046D = (char) (C0420.m1522046D046D() ^ 831683009);
            cM1523046D046D046D046D = (char) (C0420.m1522046D046D() ^ 831682882);
            cM1522046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079840));
            str = "\\J\u0012\u0012HA3\u0013";
        }
        strM1559040F040F040F = C0441.m1557040F040F040F040F(str, cM1516046D046D046D, cM1523046D046D046D046D, cM1522046D046D);
        T t2 = (T) c0113.invoke(strM1559040F040F040F);
        Intrinsics.reifiedOperationMarker(1, C0441.m1557040F040F040F040F("}", (char) (C0419.m1520046D046D046D() ^ 402053452), (char) (C0418.m1516046D046D046D() ^ 1672317684), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return t2;
    }

    /* JADX INFO: renamed from: ЪЪ042AЪЪ042A042A, reason: contains not printable characters */
    public static final void m724042A042A042A(Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(function0, C0441.m1557040F040F040F040F(">?OCHF", (char) (C0421.m1523046D046D046D046D() ^ (-2116079861)), (char) (C0419.m1520046D046D046D() ^ 402053457), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        AsyncTaskC0088 asyncTaskC0088 = new AsyncTaskC0088(function0);
        Void[] voidArr = new Void[0];
        if (asyncTaskC0088 instanceof AsyncTask) {
            AsyncTaskInstrumentation.execute(asyncTaskC0088, voidArr);
        } else {
            asyncTaskC0088.execute(voidArr);
        }
    }
}
