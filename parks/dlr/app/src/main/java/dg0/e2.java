package dg0;

import com.looksery.sdk.domain.uriservice.LensTextInputConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.BufferedOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class e2 {
    public final URL c;
    public HttpsURLConnection a = null;
    public BufferedOutputStream b = null;
    public boolean d = false;

    public e2(URL url) {
        this.c = url;
    }

    public static e2 c(String str) {
        try {
            return new e2(new URL(str));
        } catch (Exception e) {
            throw new q3(e);
        }
    }

    public final int a() throws q3 {
        if (!this.d) {
            this.d = true;
            try {
                this.b.close();
            } catch (Exception e) {
                throw new q3(e);
            }
        }
        try {
            return d().getResponseCode();
        } catch (Exception e2) {
            throw new q3(e2);
        }
    }

    public final void b() throws q3 {
        d().setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/json; charset=UTF-8");
        d().setRequestProperty("Accept", Constants.Network.ContentType.JSON);
        if (this.b == null) {
            try {
                d();
                this.a.setDoOutput(true);
                this.b = new BufferedOutputStream(d().getOutputStream(), 8192);
            } catch (Exception e) {
                throw new q3(e);
            }
        }
        if (this.b == null) {
            throw new q3(new NullPointerException("outputStream == null"));
        }
    }

    public final HttpsURLConnection d() throws q3 {
        if (this.a == null) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(this.c.openConnection());
                this.a = httpsURLConnection;
                httpsURLConnection.setRequestMethod(LensTextInputConstants.REQUEST_METHOD);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                this.a.setSSLSocketFactory(sSLContext.getSocketFactory());
            } catch (Exception e) {
                throw new q3(e);
            }
        }
        return this.a;
    }

    public final void e(JSONObject jSONObject) {
        b();
        try {
            byte[] bytes = (jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).getBytes("UTF-8");
            this.b.write(bytes, 0, bytes.length);
        } catch (Exception e) {
            throw new q3(e);
        }
    }
}
