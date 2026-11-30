package kq0;

import HuJ.TxL.Rfl;
import MPK.HuT.Ehf;
import Qql.OTQ.JdP;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
final class r {
    static String d;
    static String e;
    private t0.b a;
    private final ExecutorService b = Executors.newSingleThreadExecutor();
    private final JdP c = new Handler(Looper.getMainLooper());

    @Instrumented
    class a implements Runnable {
        static String c;
        static Rfl d;
        static Ehf e;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String f;
        static String g;
        final /* synthetic */ URL a;

        static {
            a(false);
        }

        a(URL url) {
            this.a = url;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            c = s0.b("fXL");
            d = s0.b("bD^APvVLXB{B\\[EHfdO{k");
            e = s0.b("tn}}\u0018CFFD]");
            f = s0.b("kNWApzBFZ]AH@\u0017");
            g = s0.b("de{jEvHLD\u0013");
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0096 A[PHI: r2
  0x0096: PHI (r2v5 java.net.HttpURLConnection) = (r2v4 java.net.HttpURLConnection), (r2v6 java.net.HttpURLConnection) binds: [B:29:0x0094, B:33:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            HttpURLConnection httpURLConnection;
            JSONObject jSONObject = null;
            Object[] objArr = 0;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(this.a.openConnection());
                    try {
                        httpURLConnection.setReadTimeout(OrionGeniePlusV2PurchaseFlowActivity.FLOW_CANCELED_REQUEST_CODE);
                        httpURLConnection.setConnectTimeout(15000);
                        httpURLConnection.setRequestMethod(c);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setRequestProperty(e, c.m());
                        if (httpURLConnection.getResponseCode() == 200) {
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
                        r.this.a(jSONObject);
                    } catch (JSONException e2) {
                        e = e2;
                        a.a.d(d, f + e.toString(), new Throwable[0]);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        r.this.a(null);
                    } catch (Exception e3) {
                        e = e3;
                        a.a.d(d, g + e.toString(), new Throwable[0]);
                        e.printStackTrace();
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        r.this.a(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    if (0 != 0) {
                        (objArr == true ? 1 : 0).disconnect();
                    }
                    r.this.a(null);
                    throw th;
                }
            } catch (JSONException e4) {
                e = e4;
                httpURLConnection = null;
            } catch (Exception e5) {
                e = e5;
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    (objArr == true ? 1 : 0).disconnect();
                }
                r.this.a(null);
                throw th;
            }
        }
    }

    class b implements Runnable {
        static String c;
        final /* synthetic */ JSONObject a;

        static {
            a(false);
        }

        b(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            c = s0.b("g|qcPf\u0001WE\tOBZ\rhJwQ");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                r.this.a.c(this.a);
            } else {
                r.this.a.a(c);
            }
        }
    }

    static {
        e(false);
    }

    r(t0.b bVar) {
        this.a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        this.c.post(new b(jSONObject));
    }

    public static /* synthetic */ void e(boolean z) {
        if (z) {
            e(false);
        }
        d = s0.b("de{jEvHLD\u0013");
        e = s0.b("bD^APvVLXB{B\\[EHfdO{k");
    }

    public void d(URL url) {
        try {
            this.b.execute(new a(url));
        } catch (Exception e2) {
            a.a.d(e, d + e2, new Throwable[0]);
            a(null);
        }
    }
}
