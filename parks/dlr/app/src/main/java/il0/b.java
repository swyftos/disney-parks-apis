package il0;

import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.os.NetworkOnMainThreadException;
import android.util.Base64;
import com.google.android.gms.common.util.Strings;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import hl0.c;
import hl0.j;
import hl0.r;
import hl0.t;
import hl0.y;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.io.OutputStreamWriter;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public class b extends a {
    private final c a;
    private int b = -1;
    private String c = Utils.Str.EMPTY_STRING;
    private String d = Utils.Str.EMPTY_STRING;
    private y e;
    private int f;

    public b(c cVar) {
        this.a = cVar;
        y yVarD = y.D(cVar.F());
        this.e = yVarD;
        this.f = yVarD.T();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[Catch: all -> 0x007f, IOException -> 0x0083, InterruptedIOException -> 0x0087, SocketTimeoutException -> 0x008c, SocketException -> 0x0091, FileNotFoundException -> 0x00c3, TRY_LEAVE, TryCatch #4 {FileNotFoundException -> 0x00c3, blocks: (B:40:0x00af, B:42:0x00b5, B:45:0x00c5), top: B:86:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0177  */
    private a.b h(String str, int i) throws Throwable {
        a.b bVar;
        y yVarD = y.D(this.a.F());
        HttpsURLConnection httpsURLConnection = null;
        try {
            try {
                int iZ = yVarD.Z();
                int iQ = yVarD.q();
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(new URL(str + (str.contains("?") ? "&" : "?") + "retryNumber=" + i).openConnection());
                try {
                    httpsURLConnection2.setConnectTimeout(iQ);
                    httpsURLConnection2.setReadTimeout(iZ);
                    String headerField = httpsURLConnection2.getHeaderField(r.RequestId.getKey());
                    int responseCode = httpsURLConnection2.getResponseCode();
                    if (responseCode >= 500 && i < this.f) {
                        try {
                            Thread.sleep(yVarD.U());
                        } catch (InterruptedException e) {
                            j.b(j(e, str, i));
                        }
                        a.b bVarH = h(str, i + 1);
                        httpsURLConnection2.disconnect();
                        l();
                        return bVarH;
                    }
                    if (responseCode != 200) {
                        try {
                            if (httpsURLConnection2.getErrorStream() != null) {
                                bVar = new a.b(k(httpsURLConnection2.getErrorStream()), responseCode);
                            } else {
                                bVar = new a.b(k(httpsURLConnection2.getInputStream()), responseCode);
                            }
                        } catch (FileNotFoundException e2) {
                            j.b(j(e2, str, i));
                            bVar = new a.b(null, responseCode);
                        }
                    } else {
                        bVar = new a.b(k(httpsURLConnection2.getInputStream()), responseCode);
                    }
                    bVar.c = Strings.emptyToNull(headerField);
                    httpsURLConnection2.disconnect();
                    l();
                    return bVar;
                } catch (InterruptedIOException e3) {
                    httpsURLConnection = httpsURLConnection2;
                    e = e3;
                    j.b(j(e, str, i));
                    if (i >= this.f) {
                        throw new a.C0028a(-120, e.getMessage());
                    }
                    try {
                        Thread.sleep(yVarD.U());
                    } catch (InterruptedException e4) {
                        j.b(j(e4, str, i));
                    }
                    a.b bVarH2 = h(str, i + 1);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    return bVarH2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    throw th;
                } catch (SocketException e5) {
                    e = e5;
                    j.b(j(e, str, i));
                    throw new a.C0028a(-113, e.getMessage());
                } catch (SocketTimeoutException e6) {
                    httpsURLConnection = httpsURLConnection2;
                    e = e6;
                    if (i >= this.f) {
                        throw new a.C0028a(-111, e.getMessage());
                    }
                    try {
                        Thread.sleep(yVarD.U());
                    } catch (InterruptedException e7) {
                        j.b(j(e7, str, i));
                    }
                    a.b bVarH3 = h(str, i + 1);
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    return bVarH3;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    throw th;
                } catch (IOException e8) {
                    e = e8;
                    j.b(j(e, str, i));
                    throw new a.C0028a(-113, e.getMessage());
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection = httpsURLConnection2;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        l();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (InterruptedIOException e9) {
            e = e9;
        } catch (SocketException e10) {
            e = e10;
        } catch (SocketTimeoutException e11) {
            e = e11;
        } catch (IOException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0308  */
    /* JADX WARN: Code duplicated, block: B:49:0x0184 A[Catch: all -> 0x008c, Exception -> 0x0090, IOException -> 0x0094, InterruptedIOException -> 0x009a, SocketTimeoutException -> 0x00a0, FileNotFoundException -> 0x017f, TryCatch #3 {FileNotFoundException -> 0x017f, blocks: (B:44:0x012e, B:46:0x0134, B:49:0x0184, B:51:0x018e), top: B:129:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x018e A[Catch: all -> 0x008c, Exception -> 0x0090, IOException -> 0x0094, InterruptedIOException -> 0x009a, SocketTimeoutException -> 0x00a0, FileNotFoundException -> 0x017f, TRY_LEAVE, TryCatch #3 {FileNotFoundException -> 0x017f, blocks: (B:44:0x012e, B:46:0x0134, B:49:0x0184, B:51:0x018e), top: B:129:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01bf A[Catch: all -> 0x008c, Exception -> 0x0090, IOException -> 0x01b4, InterruptedIOException -> 0x01b7, SocketTimeoutException -> 0x01ba, FileNotFoundException -> 0x01bd, TryCatch #11 {FileNotFoundException -> 0x01bd, blocks: (B:53:0x019d, B:63:0x01ce, B:62:0x01bf), top: B:134:0x018c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    private a.b i(String str, JSONObject jSONObject, int i) throws Throwable {
        ?? r10;
        ?? r11;
        a.b bVar;
        y yVarD = y.D(this.a.F());
        int iZ = yVarD.Z();
        int iQ = yVarD.q();
        try {
            jSONObject.put("retryNumber", i);
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Caught JSONException, retry number: ");
            sb.append(i);
            sb.append(Constants.SINGLE_SPACE);
            sb.append(e.getMessage());
            r10 = " stacktrace: ";
            sb.append(" stacktrace: ");
            sb.append(j.j(e));
            j.b(sb.toString());
        }
        try {
            try {
                TrafficStats.setThreadStatsTag(102);
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
                try {
                    try {
                        httpsURLConnection.setConnectTimeout(iQ);
                        httpsURLConnection.setReadTimeout(iZ);
                        httpsURLConnection.setDoInput(true);
                        httpsURLConnection.setDoOutput(true);
                        t tVar = t.QRCodeTag;
                        if (str.contains(tVar.getKey())) {
                            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpsURLConnection.setRequestProperty("Accept", "image/*");
                        } else {
                            httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                            httpsURLConnection.setRequestProperty("Accept", "application/json");
                        }
                        httpsURLConnection.setRequestMethod(HybridContentServer.WebRequestMethodType.POST);
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream());
                        outputStreamWriter.write(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
                        outputStreamWriter.flush();
                        outputStreamWriter.close();
                        String headerField = httpsURLConnection.getHeaderField(r.RequestId.getKey());
                        this.d = headerField;
                        int responseCode = httpsURLConnection.getResponseCode();
                        this.b = responseCode;
                        this.c = httpsURLConnection.getResponseMessage();
                        j.a("lastResponseMessage " + this.c);
                        if (responseCode < 500 || i >= this.f) {
                            try {
                                if (responseCode != 200) {
                                    try {
                                        if (httpsURLConnection.getErrorStream() != null) {
                                            j.b("Branch Networking Error: \nURL: " + str + "\nResponse Code: " + this.b + "\nResponse Message: " + this.c + "\nRetry number: " + i + "\nFinal attempt: true\nrequestId: " + this.d + "\nObject: " + this);
                                            bVar = new a.b(k(httpsURLConnection.getErrorStream()), responseCode);
                                        } else {
                                            try {
                                                if (str.contains(tVar.getKey())) {
                                                    Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(httpsURLConnection.getInputStream());
                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                    bitmapDecodeStream.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                                                    bVar = new a.b(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0), responseCode);
                                                } else {
                                                    bVar = new a.b(k(httpsURLConnection.getInputStream()), responseCode);
                                                }
                                                j.l("Branch Networking Success\nURL: " + str + "\nResponse Code: " + this.b + "\nResponse Message: " + this.c + "\nRetry number: " + i + "\nrequestId: " + this.d + "\nObject: " + this);
                                            } catch (FileNotFoundException e2) {
                                                e = e2;
                                                j.b(j(e, str, i));
                                                bVar = new a.b(null, responseCode);
                                            }
                                        }
                                    } catch (FileNotFoundException e3) {
                                        e = e3;
                                        j.b(j(e, str, i));
                                        bVar = new a.b(null, responseCode);
                                        bVar.c = headerField;
                                        httpsURLConnection.disconnect();
                                        l();
                                        return bVar;
                                    }
                                } else {
                                    if (str.contains(tVar.getKey())) {
                                        Bitmap bitmapDecodeStream2 = BitmapFactoryInstrumentation.decodeStream(httpsURLConnection.getInputStream());
                                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                        bitmapDecodeStream2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream2);
                                        bVar = new a.b(Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0), responseCode);
                                    } else {
                                        bVar = new a.b(k(httpsURLConnection.getInputStream()), responseCode);
                                    }
                                    j.l("Branch Networking Success\nURL: " + str + "\nResponse Code: " + this.b + "\nResponse Message: " + this.c + "\nRetry number: " + i + "\nrequestId: " + this.d + "\nObject: " + this);
                                }
                                bVar.c = headerField;
                            } catch (SocketTimeoutException e4) {
                                e = e4;
                                r10 = httpsURLConnection;
                                j.b(j(e, str, i));
                                if (i >= this.f) {
                                    throw new a.C0028a(-111, e.getMessage());
                                }
                                try {
                                    Thread.sleep(yVarD.U());
                                } catch (InterruptedException e5) {
                                    j.b(j(e5, str, i));
                                }
                                a.b bVarI = i(str, jSONObject, i + 1);
                                if (r10 != 0) {
                                    r10.disconnect();
                                    l();
                                }
                                return bVarI;
                            } catch (InterruptedIOException e6) {
                                e = e6;
                                r10 = httpsURLConnection;
                                j.b(j(e, str, i));
                                if (i >= this.f) {
                                    throw new a.C0028a(-120, e.getMessage());
                                }
                                try {
                                    Thread.sleep(yVarD.U());
                                } catch (InterruptedException e7) {
                                    j.b(j(e7, str, i));
                                }
                                a.b bVarI2 = i(str, jSONObject, i + 1);
                                if (r10 != 0) {
                                    r10.disconnect();
                                    l();
                                }
                                return bVarI2;
                            } catch (IOException e8) {
                                e = e8;
                                r10 = httpsURLConnection;
                                j.b(j(e, str, i));
                                if (i >= this.f) {
                                    throw new a.C0028a(-113, e.getMessage());
                                }
                                try {
                                    Thread.sleep(yVarD.U());
                                } catch (InterruptedException e9) {
                                    j.b(j(e9, str, i));
                                }
                                a.b bVarI3 = i(str, jSONObject, i + 1);
                                if (r10 != 0) {
                                    r10.disconnect();
                                    l();
                                }
                                return bVarI3;
                            }
                        } else {
                            try {
                                Thread.sleep(yVarD.U());
                            } catch (InterruptedException e10) {
                                j.b(j(e10, str, i));
                            }
                            bVar = i(str, jSONObject, i + 1);
                        }
                        httpsURLConnection.disconnect();
                        l();
                        return bVar;
                    } catch (Exception e11) {
                        e = e11;
                        j.b(j(e, str, i));
                        if (!(e instanceof NetworkOnMainThreadException)) {
                            throw new a.C0028a(-122, e.getMessage());
                        }
                        j.b("Cannot make network request on main thread.");
                        throw new a.C0028a(-121, e.getMessage());
                    } catch (Throwable th) {
                        th = th;
                        r11 = httpsURLConnection;
                        if (r11 != 0) {
                            r11.disconnect();
                            l();
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException e12) {
                    e = e12;
                } catch (InterruptedIOException e13) {
                    e = e13;
                } catch (IOException e14) {
                    e = e14;
                }
            } catch (Throwable th2) {
                th = th2;
                r11 = r10;
                if (r11 != 0) {
                    r11.disconnect();
                    l();
                }
                throw th;
            }
        } catch (SocketTimeoutException e15) {
            e = e15;
            r10 = 0;
        } catch (InterruptedIOException e16) {
            e = e16;
            r10 = 0;
        } catch (IOException e17) {
            e = e17;
            r10 = 0;
        } catch (Exception e18) {
            e = e18;
        } catch (Throwable th3) {
            th = th3;
            r11 = 0;
        }
    }

    private String k(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (IOException e) {
            j.a(e.getMessage());
            return null;
        }
    }

    private void l() {
        this.d = Utils.Str.EMPTY_STRING;
        this.b = -1;
        this.c = Utils.Str.EMPTY_STRING;
    }

    @Override // il0.a
    public a.b c(String str) throws a.C0028a {
        return h(str, 0);
    }

    @Override // il0.a
    public a.b d(String str, JSONObject jSONObject) throws a.C0028a {
        return i(str, jSONObject, 0);
    }

    String j(Exception exc, String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("Branch Networking Error: \nURL: ");
        sb.append(str);
        sb.append("\nResponse Code: ");
        sb.append(this.b);
        sb.append("\nResponse Message: ");
        sb.append(this.c);
        sb.append("\nCaught exception type: ");
        sb.append(exc.getClass().getCanonicalName());
        sb.append("\nRetry number: ");
        sb.append(i);
        sb.append("\nrequestId: ");
        sb.append(this.d);
        sb.append("\nFinal attempt: ");
        sb.append(i >= this.f);
        sb.append("\nObject: ");
        sb.append(this);
        sb.append("\nException Message: ");
        sb.append(exc.getMessage());
        sb.append("\nStacktrace: ");
        sb.append(j.j(exc));
        return sb.toString();
    }
}
