package p290w2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p329z2.d;

/* JADX INFO: compiled from: DefaultLottieFetchResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f57939a;

    public a(HttpURLConnection httpURLConnection) {
        this.f57939a = httpURLConnection;
    }

    private String a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            } catch (Exception e10) {
                throw e10;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @Override // p290w2.d
    public String C0() {
        try {
            if (Z()) {
                return null;
            }
            return "Unable to fetch " + this.f57939a.getURL() + ". Failed with " + this.f57939a.getResponseCode() + "\n" + a(this.f57939a);
        } catch (IOException e10) {
            d.d("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // p290w2.d
    public String L() {
        return this.f57939a.getContentType();
    }

    @Override // p290w2.d
    public InputStream O() throws IOException {
        return this.f57939a.getInputStream();
    }

    @Override // p290w2.d
    public boolean Z() {
        try {
            return this.f57939a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f57939a.disconnect();
    }
}
