package YU;

import Iax.FYP.QWM.IKC;
import Qdl.QHg;
import android.app.Application;
import android.os.SystemClock;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.braze.Constants;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.UByte;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class U {
    public static int Iqk = 6031;
    public static int ZZc = 1958;
    private long FJXOBi;
    private int UETUQc;
    private long UtkuHe;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private long VQFSTu;
    private String hMqOuQ;
    private String hShQzI;
    private String izijSu;
    private long ndjFZg;
    private int vQfVEE;
    private long vjWcRF;
    private String wKeYrL;
    private long wcpSqj;
    private long xAXFnO;
    private String xuHLdS;
    private static final Locale ArBksJ = Locale.US;
    private static final U ASkEYG = new U();
    private int VnTjZL = -1;
    private ArrayList qRjPDe = new ArrayList();
    private ArrayList UpXChT = new ArrayList();
    private QHg vZCMIH = new ArrayList();
    private String QckHI = "";
    private IKC ePHdYf = "";
    private int nAgmAM = 0;
    private String vpVOsF = "";

    /* JADX INFO: Incorrect field signature: LObI/Nmj; */
    private int VDqOph = 0;

    /* JADX INFO: Incorrect field signature: LGAz/ImJ/Ptz/PKF; */
    private int FfQfkT = 0;

    class F extends TimerTask {
        final /* synthetic */ int xCdDKB;

        class A implements Runnable {
            A() {
            }

            @Override // java.lang.Runnable
            public void run() {
                F f = F.this;
                U.this.VShhjl(f.xCdDKB);
            }
        }

        F(int i) {
            this.xCdDKB = i;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new Thread(new A()).start();
        }
    }

    class UG extends TimerTask {
        final /* synthetic */ int xCdDKB;

        class Fe implements Runnable {
            Fe() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                UG ug = UG.this;
                U.this.XSEhqT(ug.xCdDKB);
            }
        }

        UG(int i) {
            this.xCdDKB = i;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new Thread(new Fe()).start();
        }
    }

    U() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void VShhjl(int i) {
        String str;
        String str2;
        long j;
        String str3 = "zjr\u007fX]I{PNOyIBuLXR\u0002\u0017";
        if (this.VDqOph == 2) {
            nBiBMH();
            return;
        }
        String str4 = "IjH";
        O.i(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("zjr\u007fX]I{PNOyIBuLXR\u0014\u0017mU]W^T^HS\u0015w\\oG|=\u001d") + this.vQfVEE, new Throwable[0]);
        this.vpVOsF = CircleProgressBar.zw("JjsyDGK\u000bob\u001a?") + this.vQfVEE;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j2 = this.xAXFnO + ((long) this.vQfVEE);
            Random random = new Random();
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(ArBksJ);
            decimalFormat.applyPattern(CircleProgressBar.zw(":+<,\u000e\n\u000f\b\u0001\u0002\u0003<%\u0007"));
            boolean z = false;
            long jUptimeMillis2 = 0;
            while (!z) {
                String str5 = decimalFormat.format(random.nextDouble());
                String str6 = this.hShQzI + j2 + str5;
                MessageDigest messageDigest = MessageDigest.getInstance(CircleProgressBar.zw("JM^\"\u001f\u001c\u001a"));
                messageDigest.update(str6.getBytes());
                if (XNYJWd(messageDigest.digest(), j2) != 0) {
                    str = str3;
                    str2 = str4;
                    j = jUptimeMillis;
                    int i2 = this.UETUQc + 1;
                    this.UETUQc = i2;
                    if (i2 % 1000 == 0) {
                        jUptimeMillis2 = SystemClock.uptimeMillis() - j;
                        long j3 = this.wcpSqj;
                        if (jUptimeMillis2 > j3 && this.VDqOph != 2) {
                            qfJNYd(j3 + 1000, i);
                            break;
                        }
                    }
                } else {
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    jUptimeMillis2 = jUptimeMillis3 - jUptimeMillis;
                    str = str3;
                    str2 = str4;
                    try {
                        long j4 = jUptimeMillis3 - this.UtkuHe;
                        String strZw = CircleProgressBar.zw(str2);
                        StringBuilder sb = new StringBuilder();
                        j = jUptimeMillis;
                        sb.append(CircleProgressBar.zw("Zm~cALBLG\u0001\b"));
                        sb.append(str6);
                        sb.append(CircleProgressBar.zw("0%"));
                        sb.append(this.vQfVEE);
                        sb.append(CircleProgressBar.zw("9vpc[LH\u000bCU\u0000vrAPB^PWY\u0014\u001d"));
                        sb.append(this.UETUQc);
                        sb.append(CircleProgressBar.zw("9lq/"));
                        sb.append(j4);
                        sb.append(CircleProgressBar.zw("tv"));
                        O.i(strZw, sb.toString(), new Throwable[0]);
                        this.qRjPDe.add(str5);
                        this.vZCMIH.add(Integer.valueOf(this.UETUQc));
                        this.UpXChT.add(Long.valueOf(j4));
                        z = true;
                    } catch (NoSuchAlgorithmException e) {
                        e = e;
                        O.e(CircleProgressBar.zw(str2), CircleProgressBar.zw(str) + e.toString(), new Throwable[0]);
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        O.e(CircleProgressBar.zw(str2), CircleProgressBar.zw(str) + e.toString(), new Throwable[0]);
                        return;
                    }
                }
                if (this.VDqOph == 2) {
                    nBiBMH();
                    return;
                } else {
                    str3 = str;
                    str4 = str2;
                    jUptimeMillis = j;
                }
            }
            if (z) {
                this.vQfVEE++;
                this.UtkuHe = SystemClock.uptimeMillis();
                powMiniSolved(this.vQfVEE);
                if (this.vQfVEE < 10) {
                    this.UETUQc = 0;
                    qfJNYd(this.vjWcRF + jUptimeMillis2, i);
                    return;
                }
                this.UETUQc = 0;
                ieTDZY();
                this.qRjPDe = new ArrayList();
                this.UpXChT = new ArrayList();
                this.vZCMIH = new ArrayList();
                setState(0);
                if (SystemClock.uptimeMillis() - this.ndjFZg > this.VQFSTu * 1000 && i == 0) {
                    getParamsDelayed(100L, i);
                }
                powFinished();
            }
        } catch (NoSuchAlgorithmException e3) {
            e = e3;
            str = str3;
            str2 = str4;
        } catch (Exception e4) {
            e = e4;
            str = str3;
            str2 = str4;
        }
    }

    private long XNYJWd(byte[] bArr, long j) {
        int i;
        long j2 = 0;
        int i2 = 0;
        while (i2 < bArr.length) {
            j2 = ((j2 << 8) | ((long) (bArr[i2] & UByte.MAX_VALUE))) % j;
            i2++;
            if (ZZc <= 1957) {
                if ((Iqk ^ 6031) != 0) {
                    while (true) {
                        int i3 = Iqk;
                        int i4 = i3 + 39;
                        if (i4 == 75) {
                            break;
                        }
                        if (i4 == 114) {
                            Iqk = (i3 % 38) ^ 5332;
                        } else if (i4 == 204) {
                            Iqk = (i3 ^ 2305) % 27;
                            break;
                        }
                    }
                    while (true) {
                        Iqk = (Iqk % 27) ^ 3482;
                    }
                } else {
                    do {
                        i = ZZc;
                    } while (i + 26 != 96);
                    ZZc = ((i + i) ^ 4899) + i;
                    if ((Iqk ^ 6031) != 0) {
                        while (true) {
                            int i5 = Iqk;
                            if (i5 + 26 == 49) {
                                Iqk = (i5 >> 65) + i5;
                            }
                        }
                    }
                }
            }
        }
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 63, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:108:0x0206  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x008d: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:21:0x008d */
    public void XSEhqT(int i) throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        int i2;
        int i3;
        boolean zBooleanValue;
        synchronized (this) {
            try {
                int i4 = this.VDqOph;
                if (i4 != 0) {
                    if (i4 == 2) {
                        powCancel();
                    }
                    return;
                }
                this.VDqOph = 1;
                O.i(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("^`k{DGK\u000brNw?VEPBG\\LR\\N\u001c]@^]\u000fw^U^{@&)\u0013\u000b"), new Throwable[0]);
                HttpURLConnection httpURLConnection3 = null;
                jSONObject = null;
                JSONObject jSONObject = null;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(buildURL()).openConnection());
                        try {
                            httpURLConnection.setReadTimeout(10000);
                            httpURLConnection.setConnectTimeout(15000);
                            httpURLConnection.setRequestMethod(CircleProgressBar.zw("^@K"));
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.setRequestProperty(CircleProgressBar.zw("Lvz}\u0000hKNLU"), Y.getUserAgent());
                            int responseCode = httpURLConnection.getResponseCode();
                            if (responseCode != 200) {
                                O.e(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004rL}\u0019hV\\\\QH\u001e\u0011x{be\u0014A\u007fZxhSZi+and[\u001e!") + responseCode, new Throwable[0]);
                                zBooleanValue = false;
                            } else {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        stringBuffer.append(line);
                                    }
                                }
                                bufferedReader.close();
                                jSONObject = new JSONObject(stringBuffer.toString());
                                zBooleanValue = true;
                            }
                            httpURLConnection.disconnect();
                            if (Iqk <= 6030) {
                                while (true) {
                                    int i5 = Iqk;
                                    int i6 = i5 + 104;
                                    if (i6 != 90) {
                                        if (i6 != 146) {
                                            if (i6 != 308) {
                                                if (i6 != 383) {
                                                }
                                            }
                                            while (true) {
                                                Iqk = Iqk + i5 + i5;
                                            }
                                        } else {
                                            Iqk = ((i5 * 11) % 91) + i5;
                                        }
                                        Iqk = ((Iqk + i5) * 108) + i5;
                                        while (true) {
                                            Iqk = Iqk + i5 + i5;
                                        }
                                    } else {
                                        Iqk = (i5 + i5) >> 78;
                                    }
                                }
                            }
                        } catch (JSONException e) {
                            e = e;
                            O.e(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("SVPAhQONRUIph\u001e") + e.toString(), new Throwable[0]);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            zBooleanValue = false;
                        } catch (Exception e2) {
                            e = e2;
                            O.e(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("\\}|j]]EDL\u001b") + e.toString(), new Throwable[0]);
                            e.printStackTrace();
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                if ((ZZc ^ 1958) != 0) {
                                    if ((Iqk ^ 6031) == 0) {
                                        while (true) {
                                            int i7 = ZZc;
                                            int i8 = i7 + 104;
                                            if (i8 == 38) {
                                                do {
                                                    ZZc = ((ZZc * 13) ^ 1550) * 39;
                                                } while (Iqk > 6030);
                                                do {
                                                    int i9 = Iqk;
                                                    i3 = i9 + 195;
                                                    if (i3 == 62) {
                                                        while (true) {
                                                            Iqk = (Iqk ^ 2796) + i9 + i9;
                                                        }
                                                    } else if (i3 == 259) {
                                                        while (true) {
                                                            Iqk = ((Iqk ^ 2105) + i9) % 63;
                                                        }
                                                    }
                                                } while (i3 != 286);
                                                while (true) {
                                                    Iqk = (Iqk >> 91) % 91;
                                                }
                                            } else if (i8 == 89) {
                                                ZZc = (i7 >> 39) * 5250;
                                                if ((Iqk ^ 6031) != 0) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    while (true) {
                                        i2 = Iqk;
                                        int i10 = i2 + 117;
                                        if (i10 == 10) {
                                            Iqk = (i2 * 39) % 119;
                                        } else if (i10 != 23) {
                                            if (i10 == 143) {
                                                Iqk = (i2 >> 64) % 16;
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    while (true) {
                                        Iqk = Iqk + i2 + i2;
                                    }
                                }
                            }
                            zBooleanValue = false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection3 = httpURLConnection2;
                        if (httpURLConnection3 != null) {
                            httpURLConnection3.disconnect();
                        }
                        throw th;
                    }
                } catch (JSONException e3) {
                    e = e3;
                    httpURLConnection = null;
                } catch (Exception e4) {
                    e = e4;
                    httpURLConnection = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                    }
                    throw th;
                }
                if (jSONObject != null) {
                    zBooleanValue = iBpBaE(jSONObject, i).booleanValue();
                }
                if (zBooleanValue) {
                    return;
                }
                onError(CircleProgressBar.zw("^`k/}H^JOR\u0000ztVMQ"));
                if (i == 1) {
                    setState(0);
                    return;
                }
                int i11 = this.FfQfkT;
                if (i11 < 10) {
                    this.FfQfkT = i11 + 1;
                    getParamsDelayed(ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS, i);
                }
                setState(0);
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public static U getInstance() {
        return ASkEYG;
    }

    private Boolean iBpBaE(JSONObject jSONObject, int i) {
        try {
            this.VnTjZL = jSONObject.getInt(CircleProgressBar.zw("tj{j"));
            this.izijSu = jSONObject.getString(CircleProgressBar.zw("wjqlH"));
            this.VQFSTu = jSONObject.getLong(CircleProgressBar.zw("mqs"));
            this.xAXFnO = jSONObject.getLong(CircleProgressBar.zw("}lyiDJYGVX"));
            this.vjWcRF = jSONObject.getLong(CircleProgressBar.zw("mlrjB\\X"));
            if (i == 0) {
                this.FJXOBi = jSONObject.getLong(Constants.BRAZE_PUSH_CUSTOM_NOTIFICATION_ID);
            }
            this.wcpSqj = jSONObject.getLong(CircleProgressBar.zw("jZkf@LC^V"));
            this.hMqOuQ = jSONObject.getString(CircleProgressBar.zw("zmzlFZYF"));
            O.d(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("IjH/}H^JOR\u001a?kKFF\u0017") + this.VnTjZL + CircleProgressBar.zw("5%q`CJI\u0016") + this.izijSu + CircleProgressBar.zw("5%k{A\u0014") + this.VQFSTu + CircleProgressBar.zw("5%{fKOEHWMTf;") + this.xAXFnO + CircleProgressBar.zw("5%kf@LC^V\u001c") + this.vjWcRF + CircleProgressBar.zw("5%q2") + this.FJXOBi + CircleProgressBar.zw("5%lPY@ANMTT\"") + this.wcpSqj + CircleProgressBar.zw("5%|gHJGXWL\u001d") + this.hMqOuQ, new Throwable[0]);
            if (this.VnTjZL != 0) {
                this.vpVOsF = CircleProgressBar.zw("\\k~mALH");
                this.FfQfkT = 0;
                this.ndjFZg = SystemClock.uptimeMillis();
                this.hShQzI = this.wKeYrL + this.ndjFZg + this.izijSu;
                this.QckHI = this.wKeYrL + com.go.disney.disneycruise.athome.utils.Constants.SEMICOLON + this.ndjFZg + com.go.disney.disneycruise.athome.utils.Constants.SEMICOLON + this.izijSu + com.go.disney.disneycruise.athome.utils.Constants.SEMICOLON + this.xAXFnO + com.go.disney.disneycruise.athome.utils.Constants.SEMICOLON + this.hMqOuQ;
                this.UtkuHe = SystemClock.uptimeMillis();
                this.vQfVEE = 0;
                if (this.VDqOph == 2) {
                    O.w(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("ZdqlHE\flGU\u0000OgVCNY"), new Throwable[0]);
                    powCancel();
                    return Boolean.TRUE;
                }
                qfJNYd(100L, i);
            } else {
                setState(0);
                this.vpVOsF = CircleProgressBar.zw("]llnOEIO");
            }
            if (i == 0) {
                getParamsDelayed(this.VQFSTu * 1000, i);
            }
            return Boolean.TRUE;
        } catch (Exception e) {
            O.e(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("\\}|j]]EDL\u001b") + e, new Throwable[0]);
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Failed to build post-dominance tree
    java.lang.ArrayIndexOutOfBoundsException: Index 84 out of bounds for length 44
    	at jadx.core.dex.visitors.blocks.DominatorTree.build(DominatorTree.java:68)
    	at jadx.core.dex.visitors.blocks.PostDominatorTree.compute(PostDominatorTree.java:32)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:93)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a3 -> B:33:0x00b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void ieTDZY() {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: YU.U.ieTDZY():void");
    }

    private void nBiBMH() {
        this.vQfVEE = 0;
        this.UETUQc = 0;
        this.qRjPDe = new ArrayList();
        this.UpXChT = new ArrayList();
        this.vZCMIH = new ArrayList();
        powCancel();
    }

    private void qfJNYd(long j, int i) {
        if (j > 0) {
            try {
                new Timer().schedule(new F(i), j);
            } catch (IllegalArgumentException e) {
                O.e(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("\\}|j]]EDL\u001b") + e, new Throwable[0]);
            }
        }
    }

    String buildURL() {
        return this.xuHLdS + CircleProgressBar.zw("6Z}b\u0002NI_}QAmgIQ\u001c^@HR\u0013NXP\u001fA_X");
    }

    void configurePoW(Application application, String str) {
        this.xuHLdS = str;
        this.wKeYrL = Y.getAndroidId(application);
    }

    String getBaseUrl() {
        return this.xuHLdS;
    }

    void getParamsDelayed(long j, int i) {
        if (j > 0) {
            try {
                new Timer().schedule(new UG(i), j);
            } catch (IllegalArgumentException e) {
                O.e(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("\\}|j]]EDL\u001b") + e, new Throwable[0]);
            }
        }
    }

    String getPowData() {
        return this.ePHdYf;
    }

    public synchronized String getSensorData() {
        if (this.VnTjZL == 0) {
            return "";
        }
        if (this.ePHdYf.length() == 0) {
            if (this.QckHI.length() == 0) {
                return UA.getInstance().getPoWResponse();
            }
            return this.QckHI;
        }
        int i = this.nAgmAM + 1;
        this.nAgmAM = i;
        if (i >= this.FJXOBi * 0.9d) {
            getParamsDelayed(100L, 0);
        }
        return this.ePHdYf;
    }

    int getState() {
        return this.VDqOph;
    }

    long getTtl() {
        return this.VQFSTu;
    }

    public void initialize(Application application, String str, JSONObject jSONObject) {
        configurePoW(application, str);
        if (jSONObject == null) {
            getParamsDelayed(1000L, 0);
        } else {
            iBpBaE(jSONObject, 0);
        }
    }

    protected void onError(String str) {
        O.e(CircleProgressBar.zw("IjH"), CircleProgressBar.zw("\\wm`_\u0013\f") + str, new Throwable[0]);
    }

    protected void powCancel() {
    }

    protected void powFinished() {
        UA.getInstance().savePoWResponse(this.ePHdYf);
    }

    protected void powMiniSolved(int i) {
    }

    void setState(int i) {
        synchronized (this) {
            this.VDqOph = i;
        }
    }
}
