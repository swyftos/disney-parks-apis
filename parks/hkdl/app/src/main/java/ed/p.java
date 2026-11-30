package ed;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.UnknownServiceException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class p implements o {
    private static final String b = "p";
    private final HttpURLConnection a;

    p(HttpURLConnection httpURLConnection) {
        this.a = httpURLConnection;
    }

    @Override // ed.o
    public InputStream a() {
        try {
            return this.a.getErrorStream();
        } catch (Error | Exception e) {
            t.f("Services", b, String.format("Could not get the input stream. (%s)", e), new Object[0]);
            return null;
        }
    }

    @Override // ed.o
    public String b(String str) {
        return this.a.getHeaderField(str);
    }

    @Override // ed.o
    public int c() {
        try {
            return this.a.getResponseCode();
        } catch (Error | Exception e) {
            t.f("Services", b, String.format("Could not get response code. (%s)", e), new Object[0]);
            return -1;
        }
    }

    @Override // ed.o
    public void close() {
        InputStream inputStream = getInputStream();
        InputStream inputStreamA = a();
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Error | Exception e) {
                t.f("Services", b, String.format("Could not close the input stream. (%s)", e), new Object[0]);
            }
        }
        if (inputStreamA != null) {
            try {
                inputStreamA.close();
            } catch (Error | Exception e2) {
                t.f("Services", b, String.format("Could not close the error stream. (%s)", e2), new Object[0]);
            }
        }
        this.a.disconnect();
    }

    @Override // ed.o
    public String d() {
        try {
            return this.a.getResponseMessage();
        } catch (Error | Exception e) {
            t.f("Services", b, String.format("Could not get the response message. (%s)", e), new Object[0]);
            return null;
        }
    }

    @Override // ed.o
    public InputStream getInputStream() {
        try {
            return this.a.getInputStream();
        } catch (Error | Exception e) {
            t.f("Services", b, String.format("Could not get the input stream. (%s)", e), new Object[0]);
            return null;
        } catch (UnknownServiceException e2) {
            t.f("Services", b, String.format("Could not get the input stream, protocol does not support input. (%s)", e2), new Object[0]);
            return null;
        }
    }
}
