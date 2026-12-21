package com.cyberfend.cyfsecurity;

import NGU.FaX;
import YU.Ai;
import YU.N;
import YU.O;
import YU.Q;
import YU.S;
import YU.U;
import YU.UA;
import YU.Ue;
import YU.Up;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@SuppressLint({"Registered"})
@Instrumented
@Deprecated
public class CYFMonitor {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static boolean UglLWC;
    private static boolean VIMjax;
    private static boolean vpaxpB;
    private static CYFManager wKusiA;

    /* JADX INFO: Incorrect field signature: Lint; */
    private static boolean wepnPF;
    private static FaX xuHLdS;

    static {
        LogInstrumentation.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("Pkv{DH@BXHNx&eIBGXQ\u0017lpl\u001bau{\u000f`PF@sFf'\t\u0007<%6"));
        SensorDataBuilder.getInstance().initialize();
        wKusiA = new CYFManager();
        wepnPF = false;
        VIMjax = false;
        UglLWC = false;
        xuHLdS = null;
        vpaxpB = false;
    }

    private static void FRUljm(final Boolean bool, final Application application) {
        new Thread(new Runnable() { // from class: com.cyberfend.cyfsecurity.CYFMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                CYFMonitor._fetchOrRefreshDSC(bool.booleanValue(), application);
            }
        }).start();
    }

    public static void _fetchOrRefreshDSC(final boolean z, final Application application) {
        try {
            wKusiA.decryptString();
            FaX faX = xuHLdS;
            if (faX == null || faX.length() <= 0) {
                return;
            }
            vpaxpB = true;
            int i = z ? 3 : 2;
            wKusiA.setDciStatus(13);
            Up.getInstance().getParams(application, xuHLdS, i, new Up.Ud() { // from class: com.cyberfend.cyfsecurity.CYFMonitor.2
                static String xSSKAS;

                static {
                    FpU(false);
                }

                public static /* synthetic */ void FpU(boolean z2) {
                    if (z2) {
                        FpU(false);
                    }
                    xSSKAS = CircleProgressBar.zw("j`myH[_BFDSvaJCO");
                }

                public void onFailure(String str) {
                    if (z) {
                        U.getInstance().initialize(application, CYFMonitor.xuHLdS, (JSONObject) null);
                    }
                    CYFMonitor.wKusiA.encryptString();
                    CYFMonitor.wKusiA.initializeDCIManager(application, CYFMonitor.xuHLdS, null);
                    CYFMonitor.wKusiA.setDciStatus(2);
                    boolean unused = CYFMonitor.vpaxpB = false;
                    Ue.getInstance().checkForConfigAPIIntegrity(false);
                }

                public void onNoInternet() {
                    CYFMonitor.wKusiA.setDciStatus(3);
                    boolean unused = CYFMonitor.vpaxpB = false;
                    N.registerForNetworkCallbackAndRefreshDSC();
                    Ue.getInstance().checkForConfigAPIIntegrity(false);
                }

                public void onSuccess(JSONObject jSONObject) {
                    String string;
                    N.unregisterCallBack();
                    CYFMonitor.wKusiA.encryptString();
                    if (z) {
                        U.getInstance().initialize(application, CYFMonitor.xuHLdS, jSONObject);
                    }
                    try {
                        string = jSONObject.getString(xSSKAS);
                    } catch (JSONException unused) {
                        CYFMonitor.wKusiA.setDciStatus(4);
                        string = null;
                    }
                    CYFMonitor.wKusiA.initializeDCIManager(application, CYFMonitor.xuHLdS, string);
                    boolean unused2 = CYFMonitor.vpaxpB = false;
                    Ue.getInstance().checkForConfigAPIIntegrity(true);
                }
            });
        } catch (Exception unused) {
            vpaxpB = false;
        }
    }

    public static boolean _isDSCFetchingCompleted() {
        return wKusiA.isDCIAvailable().booleanValue();
    }

    public static void _refreshDSCSignal(Application application) {
        try {
            if (!wKusiA.canRefreshDSC().booleanValue() || vpaxpB) {
                return;
            }
            _fetchOrRefreshDSC(false, application);
        } catch (Exception unused) {
        }
    }

    public static void _startCollectingSensorData(Activity activity) {
        try {
            O.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("Jq~}Y\tODNME|rMLD\nJ]Y]RN\u001bVPDN"), new Throwable[0]);
            if (Q.UYUkKB == 0) {
                Q.UYUkKB = SystemClock.uptimeMillis();
            }
            if (Q.ndjFZg == 0) {
                Q.ndjFZg = System.currentTimeMillis();
            }
            wKusiA.startMotionListener();
            wKusiA.startOrientationListener();
            if (CYFManager.checkRep(activity.getWindow())) {
                return;
            }
            wKusiA.setTouchListener(activity.getWindow());
            wKusiA.setTextListener((ViewGroup) activity.findViewById(R.id.content), activity.getApplication().getBaseContext());
            wKusiA.setFocusListener(activity);
        } catch (Exception unused) {
            Ue.getInstance().checkForEventListenerIntegrity(Boolean.FALSE);
        }
    }

    public static void _stopCollectingSensorData() {
        try {
            O.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("Jqp\u007f\rJCGNDCkoJE\u0003Y\\VDAO\u001c_SEQ"), new Throwable[0]);
            wKusiA.stopMotionListener();
            wKusiA.stopOrientationListener();
        } catch (Exception unused) {
        }
    }

    public static CYFManager getManager() {
        return wKusiA;
    }

    public static synchronized String getSensorData() {
        return wKusiA.getSensorData();
    }

    public static synchronized void initializeSDK(Application application, String str) {
        initializeSDK(application, str, Boolean.FALSE);
    }

    static void initializeSDK(Application application, String str, Boolean bool) {
        LogInstrumentation.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("Pkv{DH@BXHNx&eIBGXQ\u0017lpl\u001b\u007f^^FBZF"));
        if (!isValidUrl(str)) {
            O.e(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("Pkv{\roMBNDD?+\u0004kM\\XT^J\u001dii~"), new Throwable[0]);
            throw new RuntimeException(CircleProgressBar.zw("Mmz/x{`\u000bDNRrgP\u0002JY\u0019OEAS[\u0015\u0012|_]S\u0015PVnHakN\td\u007fvqs\u0004\u000b.pfiq|xmn2zyp}n\u007f;w|W$FI]C]I\bGWX\fVQEKXiD\u0002NISASTL\u001cAW_2J`sj\u0005bbqc`z`vf)c\u007fkI\u007f\u007f6}ef:lcsurTs\u001aqy`"));
        }
        if (VIMjax) {
            return;
        }
        if (SensorDataBuilder.isLoadLibraryFailure) {
            O.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("Uj~k\reEIP@Rf&bCJFLJR"), new Throwable[0]);
            return;
        }
        N.setAppContext(application);
        LogInstrumentation.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("XgpzY\tXD\u0002BAsj\u0004azlpVCKZNRFHsGSV_Vh"));
        Ue.getInstance(application).checkInitialization(str, bool.booleanValue());
        wKusiA.setBaseUrl(str);
        wKusiA.setDciStatus(0);
        long jUptimeMillis = SystemClock.uptimeMillis();
        O.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("K`xf^]IYKOG?gGVJ\\PLN\u000eQU]WRILZP\u0014P{Ede\\Jgx"), new Throwable[0]);
        UA.getInstance().initialize(application);
        wKusiA.initializeSystemInfoManager(application);
        wKusiA.initializeBackgroundEventManager(application);
        wKusiA.initializeAdditionalManager(application);
        wKusiA.createMotionListener(application);
        wKusiA.createOrientationListener(application);
        S.getInstance().startDataCapture();
        application.registerActivityLifecycleCallbacks(new Ai());
        VIMjax = true;
        wepnPF = true;
        xuHLdS = str;
        FRUljm(bool, application);
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        O.i(CircleProgressBar.zw("Z\\YBBGE_MS"), CircleProgressBar.zw("Pkv{DH@BXD\rKoIG\u0019\n") + jUptimeMillis2 + CircleProgressBar.zw("tv"), new Throwable[0]);
    }

    public static boolean isActivityVisible() {
        return UglLWC;
    }

    static boolean isValidUrl(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (str.isEmpty()) {
                return false;
            }
            new URL(str);
            return true;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static void setActivityVisible(boolean z) {
        UglLWC = z;
    }
}
