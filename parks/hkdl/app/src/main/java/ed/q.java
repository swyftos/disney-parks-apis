package ed;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class q {
    private static final String c = "q";
    protected final HttpsURLConnection a;
    protected a b = a.GET;

    protected enum a {
        GET(false),
        POST(true);

        private final boolean doOutputSetting;

        a(boolean z) {
            this.doOutputSetting = z;
        }

        public boolean isDoOutput() {
            return this.doOutputSetting;
        }
    }

    q(URL url) throws IOException {
        this.a = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
    }

    o a(byte[] bArr) {
        t.a("Services", c, String.format("Connecting to URL %s (%s)", this.a.getURL() == null ? "" : this.a.getURL().toString(), this.b.toString()), new Object[0]);
        a aVar = this.b;
        a aVar2 = a.POST;
        if (aVar == aVar2 && bArr != null) {
            this.a.setFixedLengthStreamingMode(bArr.length);
        }
        try {
            this.a.connect();
            if (this.b == aVar2 && bArr != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.a.getOutputStream());
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            }
        } catch (Error | Exception e) {
            t.f("Services", c, String.format("Connection failure (%s)", e), new Object[0]);
        } catch (SocketTimeoutException e2) {
            t.f("Services", c, String.format("Connection failure, socket timeout (%s)", e2), new Object[0]);
        } catch (IOException e3) {
            t.f("Services", c, String.format("Connection failure (%s)", e3.getLocalizedMessage() != null ? e3.getLocalizedMessage() : e3.getMessage()), new Object[0]);
        }
        return new p(this.a);
    }

    boolean b(r rVar) {
        if (rVar == null) {
            return false;
        }
        try {
            a aVarValueOf = a.valueOf(rVar.name());
            this.a.setRequestMethod(aVarValueOf.name());
            this.a.setDoOutput(aVarValueOf.isDoOutput());
            this.a.setUseCaches(false);
            this.b = aVarValueOf;
            return true;
        } catch (Error | Exception e) {
            t.f("Services", c, String.format("Failed to set http command (%s)!", e), new Object[0]);
            return false;
        } catch (IllegalArgumentException e2) {
            t.f("Services", c, String.format("%s command is not supported (%s)!", rVar, e2), new Object[0]);
            return false;
        } catch (IllegalStateException e3) {
            t.f("Services", c, String.format("Cannot set command after connect (%s)!", e3), new Object[0]);
            return false;
        } catch (ProtocolException e4) {
            t.f("Services", c, String.format("%s is not a valid HTTP command (%s)!", rVar, e4), new Object[0]);
            return false;
        }
    }

    void c(int i) {
        try {
            this.a.setConnectTimeout(i);
        } catch (Error | Exception e) {
            t.f("Services", c, String.format("Failed to set connection timeout (%s)!", e), new Object[0]);
        } catch (IllegalArgumentException e2) {
            t.f("Services", c, String.format(i + " is not valid timeout value (%s)", e2), new Object[0]);
        }
    }

    void d(int i) {
        try {
            this.a.setReadTimeout(i);
        } catch (Error | Exception e) {
            t.f("Services", c, String.format("Failed to set read timeout (%s)!", e), new Object[0]);
        } catch (IllegalArgumentException e2) {
            t.f("Services", c, String.format(i + " is not valid timeout value (%s)", e2), new Object[0]);
        }
    }

    void e(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                this.a.setRequestProperty(entry.getKey(), entry.getValue());
            } catch (Error | Exception e) {
                t.f("Services", c, String.format("Failed to set request property (%s)!", e), new Object[0]);
            } catch (IllegalStateException e2) {
                t.f("Services", c, String.format("Cannot set header field after connect (%s)!", e2), new Object[0]);
                return;
            }
        }
    }
}
