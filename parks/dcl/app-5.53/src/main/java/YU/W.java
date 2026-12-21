package YU;

import IHb.ESu.JTq;
import OHh.LHT;
import QzW.Niz.PMm;
import android.os.Handler;
import android.os.Looper;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
final class W {
    static String njpDJO;
    static Lhw xsJKLV;
    private JTq vSKvCa;
    private final ExecutorService ejnZKU = Executors.newSingleThreadExecutor();
    private final Handler vYqdvx = new Handler(Looper.getMainLooper());

    class AY implements Runnable {
        static String ecaDpG;
        final /* synthetic */ LHT xtjUgx;

        static {
            UHV(false);
        }

        AY(JSONObject jSONObject) {
            this.xtjUgx = jSONObject;
        }

        public static /* synthetic */ void UHV(boolean z) {
            if (z) {
                UHV(false);
            }
            ecaDpG = CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004fB^X");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.xtjUgx != null) {
                W.this.vSKvCa.onSuccess(this.xtjUgx);
            } else {
                W.this.vSKvCa.onFailure(ecaDpG);
            }
        }
    }

    @Instrumented
    class l implements Runnable {
        static PMm Xwwcqz;
        static String hCabEU;
        static String njpDJO;
        static String vFJBDK;
        static String wsGQEW;
        static String xsJKLV;
        final /* synthetic */ URL iXMYTK;

        static {
            Uqe(false);
        }

        l(URL url) {
            this.iXMYTK = url;
        }

        public static /* synthetic */ void Uqe(boolean z) {
            if (z) {
                Uqe(false);
            }
            njpDJO = CircleProgressBar.zw("\\}|j]]EDL\u001b");
            Xwwcqz = CircleProgressBar.zw("_dvcHM\f_M\u0001Gzr\u0004rL}\u0019hV\\\\QH\u001e\u0011x{be\u0014A\u007fZxhSZi+and[\u001e!");
            wsGQEW = CircleProgressBar.zw("^@K");
            xsJKLV = CircleProgressBar.zw("Z\\YAH][DPJsztRK@OmYDE");
            vFJBDK = CircleProgressBar.zw("SVPAhQONRUIph\u001e");
            hCabEU = CircleProgressBar.zw("Lvz}\u0000hKNLU");
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00ae A[PHI: r2
  0x00ae: PHI (r2v5 java.net.HttpURLConnection) = (r2v4 java.net.HttpURLConnection), (r2v6 java.net.HttpURLConnection) binds: [B:29:0x00ac, B:33:0x00d3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d9  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            HttpURLConnection httpURLConnection;
            JSONObject jSONObject = null;
            Object[] objArr = 0;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(this.iXMYTK.openConnection());
                    try {
                        httpURLConnection.setReadTimeout(10000);
                        httpURLConnection.setConnectTimeout(15000);
                        httpURLConnection.setRequestMethod(wsGQEW);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setRequestProperty(hCabEU, Y.getUserAgent());
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode != 200) {
                            O.e(xsJKLV, ((String) Xwwcqz) + responseCode, new Throwable[0]);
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
                        }
                        httpURLConnection.disconnect();
                        W.this.ndOHrX(jSONObject);
                    } catch (JSONException e) {
                        e = e;
                        O.e(xsJKLV, vFJBDK + e.toString(), new Throwable[0]);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        W.this.ndOHrX(null);
                    } catch (Exception e2) {
                        e = e2;
                        O.e(xsJKLV, njpDJO + e.toString(), new Throwable[0]);
                        e.printStackTrace();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        W.this.ndOHrX(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    if (0 != 0) {
                        (objArr == true ? 1 : 0).disconnect();
                    }
                    W.this.ndOHrX(null);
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
                if (0 != 0) {
                    (objArr == true ? 1 : 0).disconnect();
                }
                W.this.ndOHrX(null);
                throw th;
            }
        }
    }

    static {
        Fvf(false);
    }

    W(Up.Ud ud) {
        this.vSKvCa = ud;
    }

    public static /* synthetic */ void Fvf(boolean z) {
        if (z) {
            Fvf(false);
        }
        xsJKLV = CircleProgressBar.zw("Z\\YAH][DPJsztRK@OmYDE");
        njpDJO = CircleProgressBar.zw("\\}|j]]EDL\u001b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ndOHrX(JSONObject jSONObject) {
        this.vYqdvx.post(new AY(jSONObject));
    }

    public void performAsyncGetCall(URL url) {
        try {
            this.ejnZKU.execute(new l(url));
        } catch (Exception e) {
            O.e(xsJKLV, njpDJO + e, new Throwable[0]);
            ndOHrX(null);
        }
    }
}
