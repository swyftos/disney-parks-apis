package com.github.jknack.handlebars.io;

import com.github.jknack.handlebars.Handlebars;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.net.URLConnection;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class URLTemplateSource extends AbstractTemplateSource {
    private String filename;
    private long lastModified;
    private URL resource;

    public URLTemplateSource(String str, URL url) {
        this.filename = (String) Validate.notEmpty(str, "The filename is required.", new Object[0]);
        this.resource = (URL) Validate.notNull(url, "A resource is required.", new Object[0]);
        this.lastModified = lastModified(url);
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public String content() throws Throwable {
        Reader erVar;
        try {
            erVar = reader();
            try {
                char[] cArr = new char[1024];
                StringBuilder sb = new StringBuilder(1024);
                while (true) {
                    int i = erVar.read(cArr, 0, 1024);
                    if (i == -1) {
                        break;
                    }
                    sb.append(cArr, 0, i);
                }
                String string = sb.toString();
                if (erVar != null) {
                    erVar.close();
                }
                return string;
            } catch (Throwable th) {
                th = th;
                if (erVar != null) {
                    erVar.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            erVar = null;
        }
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public String filename() {
        return this.filename;
    }

    @Override // com.github.jknack.handlebars.io.TemplateSource
    public long lastModified() {
        return this.lastModified;
    }

    private Reader reader() throws IOException {
        return new InputStreamReader(this.resource.openStream(), "UTF-8");
    }

    private long lastModified(URL url) {
        URLConnection uRLConnectionOpenConnection = null;
        try {
            try {
                uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
                long lastModified = uRLConnectionOpenConnection.getLastModified();
                if (uRLConnectionOpenConnection != null) {
                    try {
                        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
                        if (inputStream != null) {
                            inputStream.close();
                            return lastModified;
                        }
                    } catch (IOException unused) {
                        Handlebars.warn("Can't close: %s", url);
                    }
                }
                return lastModified;
            } catch (IOException unused2) {
                Handlebars.warn("Can't get last modified date of: %s", url);
                if (uRLConnectionOpenConnection == null) {
                    return -1L;
                }
                try {
                    InputStream inputStream2 = uRLConnectionOpenConnection.getInputStream();
                    if (inputStream2 == null) {
                        return -1L;
                    }
                    inputStream2.close();
                    return -1L;
                } catch (IOException unused3) {
                    Handlebars.warn("Can't close: %s", url);
                    return -1L;
                }
            }
        } catch (Throwable th) {
            if (uRLConnectionOpenConnection != null) {
                try {
                    InputStream inputStream3 = uRLConnectionOpenConnection.getInputStream();
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                } catch (IOException unused4) {
                    Handlebars.warn("Can't close: %s", url);
                }
            }
            throw th;
        }
    }
}
