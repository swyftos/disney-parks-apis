package p115x2;

import A2.d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: DefaultLottieFetchResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f21363a;

    public a(HttpURLConnection httpURLConnection) {
        this.f21363a = httpURLConnection;
    }

    private String a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                        sb.append('\n');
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
            } catch (Exception e5) {
                throw e5;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Override // p115x2.d
    public String H() {
        return this.f21363a.getContentType();
    }

    @Override // p115x2.d
    public InputStream L() throws IOException {
        return this.f21363a.getInputStream();
    }

    @Override // p115x2.d
    public boolean W() {
        try {
            return this.f21363a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f21363a.disconnect();
    }

    @Override // p115x2.d
    public String y0() {
        try {
            if (W()) {
                return null;
            }
            return "Unable to fetch " + this.f21363a.getURL() + ". Failed with " + this.f21363a.getResponseCode() + "\n" + a(this.f21363a);
        } catch (IOException e5) {
            d.d("get error failed ", e5);
            return e5.getMessage();
        }
    }
}
