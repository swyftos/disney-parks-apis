package javax.activation;

import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class URLDataSource implements DataSource {
    private URL url;
    private URLConnection url_conn = null;

    public URLDataSource(URL url) {
        this.url = url;
    }

    @Override // javax.activation.DataSource
    public String getContentType() throws IOException {
        String contentType;
        try {
            if (this.url_conn == null) {
                this.url_conn = this.url.openConnection();
            }
        } catch (IOException unused) {
        }
        URLConnection uRLConnection = this.url_conn;
        if (uRLConnection != null) {
            InstrumentationCallbacks.requestAboutToBeSent(uRLConnection);
            try {
                contentType = uRLConnection.getContentType();
                InstrumentationCallbacks.requestHarvestable(uRLConnection);
            } catch (IOException e) {
                InstrumentationCallbacks.networkError(uRLConnection, e);
                throw e;
            }
        } else {
            contentType = null;
        }
        return contentType == null ? "application/octet-stream" : contentType;
    }

    @Override // javax.activation.DataSource
    public String getName() {
        return this.url.getFile();
    }

    @Override // javax.activation.DataSource
    public InputStream getInputStream() throws IOException {
        return this.url.openStream();
    }

    @Override // javax.activation.DataSource
    public OutputStream getOutputStream() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.url.openConnection();
        this.url_conn = uRLConnectionOpenConnection;
        if (uRLConnectionOpenConnection == null) {
            return null;
        }
        uRLConnectionOpenConnection.setDoOutput(true);
        URLConnection uRLConnection = this.url_conn;
        InstrumentationCallbacks.requestAboutToBeSent(uRLConnection);
        try {
            OutputStream outputStream = uRLConnection.getOutputStream();
            InstrumentationCallbacks.requestSent(uRLConnection);
            return outputStream;
        } catch (IOException e) {
            InstrumentationCallbacks.networkError(uRLConnection, e);
            throw e;
        }
    }

    public URL getURL() {
        return this.url;
    }
}
