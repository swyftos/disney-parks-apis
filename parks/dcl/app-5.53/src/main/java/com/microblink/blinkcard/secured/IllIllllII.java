package com.microblink.blinkcard.secured;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.twilio.voice.VoiceURLConnection;
import java.io.BufferedOutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.json.JSONObject;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public final class IllIllllII {
    public final URL IllIIIllII;
    public HttpsURLConnection llIIlIlIIl = null;
    public BufferedOutputStream IlIllIlIIl = null;
    public boolean llIIIlllll = false;

    public IllIllllII(URL url) {
        this.IllIIIllII = url;
    }

    public static IllIllllII llIIlIlIIl(String str) {
        try {
            return new IllIllllII(new URL(str));
        } catch (Exception e) {
            throw new lIlIllllII(e);
        }
    }

    public final int IlIllIlIIl() throws lIlIllllII {
        if (!this.llIIIlllll) {
            this.llIIIlllll = true;
            try {
                this.IlIllIlIIl.close();
            } catch (Exception e) {
                throw new lIlIllllII(e);
            }
        }
        try {
            return llIIlIlIIl().getResponseCode();
        } catch (Exception e2) {
            throw new lIlIllllII(e2);
        }
    }

    public final void IllIIIllII() throws lIlIllllII {
        llIIlIlIIl().setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/json; charset=UTF-8");
        llIIlIlIIl().setRequestProperty("Accept", "application/json");
        if (this.IlIllIlIIl == null) {
            try {
                llIIlIlIIl();
                this.llIIlIlIIl.setDoOutput(true);
                this.IlIllIlIIl = new BufferedOutputStream(llIIlIlIIl().getOutputStream(), 8192);
            } catch (Exception e) {
                throw new lIlIllllII(e);
            }
        }
        if (this.IlIllIlIIl == null) {
            throw new lIlIllllII(new NullPointerException("outputStream == null"));
        }
    }

    public final void llIIlIlIIl(JSONObject jSONObject) {
        IllIIIllII();
        try {
            byte[] bytes = (jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).getBytes("UTF-8");
            this.IlIllIlIIl.write(bytes, 0, bytes.length);
        } catch (Exception e) {
            throw new lIlIllllII(e);
        }
    }

    public final HttpsURLConnection llIIlIlIIl() throws lIlIllllII {
        if (this.llIIlIlIIl == null) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(this.IllIIIllII.openConnection());
                this.llIIlIlIIl = httpsURLConnection;
                httpsURLConnection.setRequestMethod(VoiceURLConnection.METHOD_TYPE_POST);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                this.llIIlIlIIl.setSSLSocketFactory(sSLContext.getSocketFactory());
            } catch (Exception e) {
                throw new lIlIllllII(e);
            }
        }
        return this.llIIlIlIIl;
    }
}
