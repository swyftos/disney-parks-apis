package xg0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
public final class d2 {
    public final URL c;
    public HttpsURLConnection a = null;
    public BufferedOutputStream b = null;
    public boolean d = false;

    public d2(URL url) {
        this.c = url;
    }

    public static d2 d(String str) throws p3 {
        try {
            return new d2(new URL(str));
        } catch (Exception e) {
            throw new p3(e);
        }
    }

    public final int a() throws p3 {
        if (!this.d) {
            this.d = true;
            try {
                this.b.close();
            } catch (Exception e) {
                throw new p3(e);
            }
        }
        try {
            return c().getResponseCode();
        } catch (Exception e2) {
            throw new p3(e2);
        }
    }

    public final void b() throws p3 {
        c().setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        c().setRequestProperty("Accept", "application/json");
        if (this.b == null) {
            try {
                c();
                this.a.setDoOutput(true);
                this.b = new BufferedOutputStream(c().getOutputStream(), 8192);
            } catch (Exception e) {
                throw new p3(e);
            }
        }
        if (this.b == null) {
            throw new p3(new NullPointerException("outputStream == null"));
        }
    }

    public final HttpsURLConnection c() throws p3 {
        if (this.a == null) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(this.c.openConnection());
                this.a = httpsURLConnection;
                httpsURLConnection.setRequestMethod("POST");
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                this.a.setSSLSocketFactory(sSLContext.getSocketFactory());
            } catch (Exception e) {
                throw new p3(e);
            }
        }
        return this.a;
    }

    public final void e(JSONObject jSONObject) throws p3 {
        b();
        try {
            byte[] bytes = (jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).getBytes("UTF-8");
            this.b.write(bytes, 0, bytes.length);
        } catch (Exception e) {
            throw new p3(e);
        }
    }
}
