package YU;

import android.app.Application;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Instrumented
public class Um extends U {
    private static final Um ASkEYG = new Um();
    private static final String VYuAUs = "Um";
    public static int n_P = 6639;
    public static int xvc = 4966;

    /* JADX INFO: Incorrect field signature: Lint; */
    private String ASgdDM;
    private String AxmNkj;
    private String XXNbrr;
    private long nmpDlk;
    private String veGMOh;
    private Fn xMPunc;

    class An implements Runnable {
        An() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Um um = Um.this;
            um.VdzCWS(um.getPowData());
        }
    }

    interface Fn {
        void onCCACancel();

        void onCCAFailure(String str);

        void onCCAProgress(float f);

        void onCCASuccess();

        void onFinish();
    }

    private Um() {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (n_P > 6638) {
            this.nmpDlk = jCurrentTimeMillis;
            this.ASgdDM = "";
        } else {
            do {
                i = n_P + 13;
                if (i == 79) {
                    while (true) {
                        n_P = ((n_P % 109) >> 85) * 88;
                    }
                }
            } while (i != 121);
            while (true) {
                n_P = (n_P ^ 3771) * 434;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 37, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:113:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c8 A[LOOP:1: B:117:0x02c8->B:140:0x02c8, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:119:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:138:0x02dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[LOOP:2: B:85:0x0259->B:147:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x020e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0215 A[PHI: r0
  0x0215: PHI (r0v8 boolean) = (r0v6 boolean), (r0v7 boolean), (r0v10 boolean) binds: [B:73:0x0213, B:78:0x0236, B:83:0x0256] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x022f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0251  */
    /* JADX WARN: Code duplicated, block: B:87:0x0261  */
    /* JADX WARN: Code duplicated, block: B:89:0x0265  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x028a, code lost:
    
        if (r12 == 286) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x028e, code lost:
    
        if (r12 == 476) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0291, code lost:
    
        YU.Um.n_P = ((r13 >> 10) % 36) * 126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0299, code lost:
    
        r12 = ((YU.Um.n_P + r13) + r13) + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x029f, code lost:
    
        YU.Um.n_P = (YU.Um.n_P % 71) + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02a6, code lost:
    
        r12 = (YU.Um.n_P ^ 4355) * 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x02ac, code lost:
    
        YU.Um.n_P = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02ac, code lost:
    
        r12 = (YU.Um.n_P ^ 4355) * 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01ef, code lost:
    
        if (YU.Um.n_P <= 6638) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x027a, code lost:
    
        if ((YU.Um.n_P ^ 6639) != 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x027c, code lost:
    
        r13 = YU.Um.n_P;
        r12 = r13 + 143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0282, code lost:
    
        if (r12 == 43) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0286, code lost:
    
        if (r12 == 241) goto L108;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean VdzCWS(String str) throws Throwable {
        boolean z;
        boolean z2;
        int i;
        int i2;
        Fn fn;
        int i3;
        int i4;
        setState(3);
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(getBaseUrl() + CircleProgressBar.zw("6ZljN\u0006O[}BH~jHGMM\\\u0017AKOU]K")).openConnection());
                try {
                    try {
                        httpURLConnection2.setReadTimeout(10000);
                        httpURLConnection2.setConnectTimeout(15000);
                        httpURLConnection2.setRequestMethod(CircleProgressBar.zw("IJL["));
                        httpURLConnection2.setUseCaches(false);
                        httpURLConnection2.setRequestProperty(CircleProgressBar.zw("Zjq{HGX\u0006vXPz"), CircleProgressBar.zw("xuocDJM_KNN0lWMM"));
                        httpURLConnection2.setRequestProperty(CircleProgressBar.zw("Lvz}\u0000hKNLU"), Y.getUserAgent());
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(CircleProgressBar.zw("ijhP_L_[MOSz"), str);
                        jSONObject.put(CircleProgressBar.zw("zjq{HQX"), this.veGMOh);
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                        dataOutputStream.write(JSONObjectInstrumentation.toString(jSONObject).getBytes(CircleProgressBar.zw("LQY\"\u0015")));
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        if (httpURLConnection2.getResponseCode() == 200) {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                            StringBuffer stringBuffer = new StringBuffer();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                stringBuffer.append(line);
                            }
                            bufferedReader.close();
                            JSONObject jSONObject2 = new JSONObject(stringBuffer.toString());
                            z2 = jSONObject2.getBoolean(CircleProgressBar.zw("jp|lHZ_"));
                            try {
                                if (getState() != 3) {
                                    O.w(VYuAUs, CircleProgressBar.zw("ZdqlHE\f}GSIy\u007f"), new Throwable[0]);
                                    this.xMPunc.onFinish();
                                    httpURLConnection2.disconnect();
                                    return false;
                                }
                                if (z2) {
                                    this.XXNbrr = jSONObject2.getString(CircleProgressBar.zw("mjtjC"));
                                    this.nmpDlk = System.currentTimeMillis() + (getTtl() * 1000);
                                } else {
                                    if (jSONObject2.has(CircleProgressBar.zw("idfcBHH"))) {
                                        this.ASgdDM = jSONObject2.getString(CircleProgressBar.zw("idfcBHH"));
                                        this.xMPunc.onCCAProgress(0.0f);
                                        setState(0);
                                        getParamsDelayed(100L, 1);
                                        httpURLConnection2.disconnect();
                                        return false;
                                    }
                                    z2 = false;
                                }
                                O.d(VYuAUs, CircleProgressBar.zw("Jp|lHZ_\u0011\u0002") + z2 + CircleProgressBar.zw("9%K`FLB\u0011\u0002") + this.XXNbrr + CircleProgressBar.zw("9%MjLZCE\u0018\u0001") + this.AxmNkj + CircleProgressBar.zw("9%OnTECJF\u001b\u0000") + this.ASgdDM, new Throwable[0]);
                            } catch (MalformedURLException e) {
                                e = e;
                                z = z2;
                                httpURLConnection = httpURLConnection2;
                                O.e(VYuAUs, e.toString(), new Throwable[0]);
                                this.AxmNkj = CircleProgressBar.zw("TdsiB[ANFtrSC\\AFZMQX@");
                                e.printStackTrace();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                    if (xvc <= 4965) {
                                        z2 = z;
                                        while (true) {
                                            i = xvc;
                                            i2 = i + 143;
                                            if (i2 != 49) {
                                                if (i2 == 176) {
                                                    xvc = (i % 7) + i;
                                                } else if (i2 == 229) {
                                                    xvc = (i + i) % 42;
                                                }
                                            }
                                            while (true) {
                                                xvc = ((xvc * 6) + i) >> 24;
                                            }
                                        }
                                    }
                                }
                                z2 = z;
                            } catch (ProtocolException e2) {
                                e = e2;
                                z = z2;
                                httpURLConnection = httpURLConnection2;
                                O.e(VYuAUs, e.toString(), new Throwable[0]);
                                this.AxmNkj = CircleProgressBar.zw("Iwp{BJCGgYCzvPKLD");
                                e.printStackTrace();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                    if ((xvc ^ 4966) != 0) {
                                        z2 = z;
                                        while (true) {
                                            i = xvc;
                                            i2 = i + 143;
                                            if (i2 != 49) {
                                                if (i2 == 176) {
                                                    xvc = (i % 7) + i;
                                                } else if (i2 == 229) {
                                                    xvc = (i + i) % 42;
                                                }
                                            }
                                            while (true) {
                                                xvc = ((xvc * 6) + i) >> 24;
                                            }
                                        }
                                    }
                                }
                                z2 = z;
                            } catch (IOException e3) {
                                e = e3;
                                z = z2;
                                httpURLConnection = httpURLConnection2;
                                O.e(VYuAUs, e.toString(), new Throwable[0]);
                                this.AxmNkj = CircleProgressBar.zw("PJZwNL\\_KNN");
                                e.printStackTrace();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                    if (xvc <= 4965) {
                                        z2 = z;
                                        while (true) {
                                            i = xvc;
                                            i2 = i + 143;
                                            if (i2 != 49) {
                                                if (i2 == 176) {
                                                    xvc = (i % 7) + i;
                                                } else if (i2 == 229) {
                                                    xvc = (i + i) % 42;
                                                }
                                            }
                                            while (true) {
                                                xvc = ((xvc * 6) + i) >> 24;
                                            }
                                        }
                                    }
                                }
                                z2 = z;
                            } catch (JSONException e4) {
                                e = e4;
                                z = z2;
                                httpURLConnection = httpURLConnection2;
                                O.e(VYuAUs, e.toString(), new Throwable[0]);
                                this.AxmNkj = CircleProgressBar.zw("SVPAhQONRUIph");
                                e.printStackTrace();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                z2 = z;
                            }
                        } else {
                            this.AxmNkj = httpURLConnection2.getResponseMessage();
                            z2 = false;
                        }
                        httpURLConnection2.disconnect();
                        if ((xvc ^ 4966) != 0) {
                            while (true) {
                                i = xvc;
                                i2 = i + 143;
                                if (i2 != 49) {
                                    if (i2 == 176) {
                                        xvc = (i % 7) + i;
                                    } else if (i2 == 229) {
                                        xvc = (i + i) % 42;
                                    }
                                }
                                while (true) {
                                    xvc = ((xvc * 6) + i) >> 24;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (MalformedURLException e5) {
                    e = e5;
                    httpURLConnection = httpURLConnection2;
                    z = false;
                    O.e(VYuAUs, e.toString(), new Throwable[0]);
                    this.AxmNkj = CircleProgressBar.zw("TdsiB[ANFtrSC\\AFZMQX@");
                    e.printStackTrace();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        if (xvc <= 4965) {
                            z2 = z;
                            while (true) {
                                i = xvc;
                                i2 = i + 143;
                                if (i2 != 49) {
                                    if (i2 == 176) {
                                        xvc = (i % 7) + i;
                                    } else if (i2 == 229) {
                                        xvc = (i + i) % 42;
                                    }
                                }
                                while (true) {
                                    xvc = ((xvc * 6) + i) >> 24;
                                }
                            }
                        }
                        if (getState() == 3) {
                            fn = this.xMPunc;
                            if (z2) {
                                fn.onCCASuccess();
                                if (xvc <= 4965) {
                                    while (true) {
                                        i3 = xvc;
                                        i4 = i3 + 195;
                                        if (i4 == 69) {
                                            if (i4 != 75) {
                                                xvc = ((i3 % 89) % 63) ^ 1962;
                                            }
                                        }
                                        xvc = (xvc * 83) % 26;
                                    }
                                }
                            } else {
                                fn.onCCAFailure(this.AxmNkj);
                            }
                            setState(0);
                        }
                        this.xMPunc.onFinish();
                        return z2;
                    }
                    z2 = z;
                    if (getState() == 3) {
                        fn = this.xMPunc;
                        if (z2) {
                            fn.onCCASuccess();
                            if (xvc <= 4965) {
                                while (true) {
                                    i3 = xvc;
                                    i4 = i3 + 195;
                                    if (i4 == 69) {
                                        if (i4 != 75) {
                                            xvc = ((i3 % 89) % 63) ^ 1962;
                                        }
                                    }
                                    xvc = (xvc * 83) % 26;
                                }
                            }
                        } else {
                            fn.onCCAFailure(this.AxmNkj);
                        }
                        setState(0);
                    }
                    this.xMPunc.onFinish();
                    return z2;
                } catch (ProtocolException e6) {
                    e = e6;
                    httpURLConnection = httpURLConnection2;
                    z = false;
                    O.e(VYuAUs, e.toString(), new Throwable[0]);
                    this.AxmNkj = CircleProgressBar.zw("Iwp{BJCGgYCzvPKLD");
                    e.printStackTrace();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        if ((xvc ^ 4966) != 0) {
                            z2 = z;
                            while (true) {
                                i = xvc;
                                i2 = i + 143;
                                if (i2 != 49) {
                                    if (i2 == 176) {
                                        xvc = (i % 7) + i;
                                    } else if (i2 == 229) {
                                        xvc = (i + i) % 42;
                                    }
                                }
                                while (true) {
                                    xvc = ((xvc * 6) + i) >> 24;
                                }
                            }
                        }
                        if (getState() == 3) {
                            fn = this.xMPunc;
                            if (z2) {
                                fn.onCCASuccess();
                                if (xvc <= 4965) {
                                    while (true) {
                                        i3 = xvc;
                                        i4 = i3 + 195;
                                        if (i4 == 69) {
                                            if (i4 != 75) {
                                                xvc = ((i3 % 89) % 63) ^ 1962;
                                            }
                                        }
                                        xvc = (xvc * 83) % 26;
                                    }
                                }
                            } else {
                                fn.onCCAFailure(this.AxmNkj);
                            }
                            setState(0);
                        }
                        this.xMPunc.onFinish();
                        return z2;
                    }
                    z2 = z;
                    if (getState() == 3) {
                        fn = this.xMPunc;
                        if (z2) {
                            fn.onCCASuccess();
                            if (xvc <= 4965) {
                                while (true) {
                                    i3 = xvc;
                                    i4 = i3 + 195;
                                    if (i4 == 69) {
                                        if (i4 != 75) {
                                            xvc = ((i3 % 89) % 63) ^ 1962;
                                        }
                                    }
                                    xvc = (xvc * 83) % 26;
                                }
                            }
                        } else {
                            fn.onCCAFailure(this.AxmNkj);
                        }
                        setState(0);
                    }
                    this.xMPunc.onFinish();
                    return z2;
                } catch (IOException e7) {
                    e = e7;
                    httpURLConnection = httpURLConnection2;
                    z = false;
                    O.e(VYuAUs, e.toString(), new Throwable[0]);
                    this.AxmNkj = CircleProgressBar.zw("PJZwNL\\_KNN");
                    e.printStackTrace();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        if (xvc <= 4965) {
                            z2 = z;
                            while (true) {
                                i = xvc;
                                i2 = i + 143;
                                if (i2 != 49) {
                                    if (i2 == 176) {
                                        xvc = (i % 7) + i;
                                    } else if (i2 == 229) {
                                        xvc = (i + i) % 42;
                                    }
                                }
                                while (true) {
                                    xvc = ((xvc * 6) + i) >> 24;
                                }
                            }
                        }
                        if (getState() == 3) {
                            fn = this.xMPunc;
                            if (z2) {
                                fn.onCCASuccess();
                                if (xvc <= 4965) {
                                    while (true) {
                                        i3 = xvc;
                                        i4 = i3 + 195;
                                        if (i4 == 69) {
                                            if (i4 != 75) {
                                                xvc = ((i3 % 89) % 63) ^ 1962;
                                            }
                                        }
                                        xvc = (xvc * 83) % 26;
                                    }
                                }
                            } else {
                                fn.onCCAFailure(this.AxmNkj);
                            }
                            setState(0);
                        }
                        this.xMPunc.onFinish();
                        return z2;
                    }
                    z2 = z;
                    if (getState() == 3) {
                        fn = this.xMPunc;
                        if (z2) {
                            fn.onCCASuccess();
                            if (xvc <= 4965) {
                                while (true) {
                                    i3 = xvc;
                                    i4 = i3 + 195;
                                    if (i4 == 69) {
                                        if (i4 != 75) {
                                            xvc = ((i3 % 89) % 63) ^ 1962;
                                        }
                                    }
                                    xvc = (xvc * 83) % 26;
                                }
                            }
                        } else {
                            fn.onCCAFailure(this.AxmNkj);
                        }
                        setState(0);
                    }
                    this.xMPunc.onFinish();
                    return z2;
                } catch (JSONException e8) {
                    e = e8;
                    httpURLConnection = httpURLConnection2;
                    z = false;
                    O.e(VYuAUs, e.toString(), new Throwable[0]);
                    this.AxmNkj = CircleProgressBar.zw("SVPAhQONRUIph");
                    e.printStackTrace();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    z2 = z;
                    if (getState() == 3) {
                        fn = this.xMPunc;
                        if (z2) {
                            fn.onCCASuccess();
                            if (xvc <= 4965) {
                                while (true) {
                                    i3 = xvc;
                                    i4 = i3 + 195;
                                    if (i4 == 69) {
                                        if (i4 != 75) {
                                            xvc = ((i3 % 89) % 63) ^ 1962;
                                        }
                                    }
                                    xvc = (xvc * 83) % 26;
                                }
                            }
                        } else {
                            fn.onCCAFailure(this.AxmNkj);
                        }
                        setState(0);
                    }
                    this.xMPunc.onFinish();
                    return z2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MalformedURLException e9) {
            e = e9;
        } catch (ProtocolException e10) {
            e = e10;
        } catch (IOException e11) {
            e = e11;
        } catch (JSONException e12) {
            e = e12;
        }
        if (getState() == 3) {
            fn = this.xMPunc;
            if (z2) {
                fn.onCCASuccess();
                if (xvc <= 4965) {
                    while (true) {
                        i3 = xvc;
                        i4 = i3 + 195;
                        if (i4 == 69) {
                            if (i4 != 75) {
                                xvc = ((i3 % 89) % 63) ^ 1962;
                            }
                        }
                        xvc = (xvc * 83) % 26;
                    }
                }
            } else {
                fn.onCCAFailure(this.AxmNkj);
            }
            setState(0);
        }
        this.xMPunc.onFinish();
        return z2;
    }

    public static Um getInstance() {
        return ASkEYG;
    }

    @Override // YU.U
    String buildURL() {
        StringBuilder sb = new StringBuilder(getBaseUrl() + CircleProgressBar.zw("6Z}b\u0002NI_}QAmgIQ\u001c^@HR\u0013NXP\u001fRSN"));
        try {
            String str = this.veGMOh;
            if (str != null && !str.equals("")) {
                sb.append(CircleProgressBar.zw("?fpaYLT_\u001f"));
                sb.append(URLEncoder.encode(this.veGMOh, CircleProgressBar.zw("LQY\"\u0015")));
            }
            String str2 = this.ASgdDM;
            if (str2 != null && !str2.equals("")) {
                sb.append(CircleProgressBar.zw("?u~vAFMO\u001f"));
                sb.append(URLEncoder.encode(this.ASgdDM, CircleProgressBar.zw("LQY\"\u0015")));
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.ASgdDM = "";
        return sb.toString();
    }

    void computeChallengeAction(Fn fn, String str) {
        this.xMPunc = fn;
        if (getState() == 1 || getState() == 3) {
            return;
        }
        this.veGMOh = str;
        getParamsDelayed(100L, 1);
    }

    public synchronized String getToken() {
        if (this.XXNbrr != null && System.currentTimeMillis() <= this.nmpDlk) {
            return this.XXNbrr;
        }
        return "";
    }

    @Override // YU.U
    public void initialize(Application application, String str, JSONObject jSONObject) {
        configurePoW(application, str);
    }

    @Override // YU.U
    protected void onError(String str) {
        O.e(VYuAUs, CircleProgressBar.zw("\\wm`_\u0013\f") + str, new Throwable[0]);
        this.xMPunc.onFinish();
        this.xMPunc.onCCAFailure(str);
    }

    @Override // YU.U
    protected void powCancel() {
        super.powCancel();
        this.xMPunc.onFinish();
        this.xMPunc.onCCACancel();
        setState(0);
    }

    @Override // YU.U
    protected void powFinished() {
        new Thread(new An()).start();
    }

    @Override // YU.U
    protected void powMiniSolved(int i) {
        this.xMPunc.onCCAProgress(i / 10.0f);
    }

    void stopCryptoChallenge() {
        int i;
        if (getState() == 1) {
            i = 2;
        } else if (getState() != 3) {
            return;
        } else {
            i = 0;
        }
        setState(i);
    }
}
