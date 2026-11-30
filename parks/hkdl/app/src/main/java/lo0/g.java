package lo0;

import android.net.TrafficStats;
import android.util.Log;
import android.util.Pair;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.tika.metadata.HttpHeaders;
import org.chromium.net.j0;
import org.chromium.net.k0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class g extends HttpURLConnection {
    private static final String q = "g";
    private final org.chromium.net.e a;
    private final l b;
    private j0 c;
    private final List<Pair<String, String>> d;
    private boolean e;
    private int f;
    private boolean g;
    private int h;
    private final i i;
    private j j;
    private k0 k;
    private IOException l;
    private boolean m;
    private boolean n;
    private List<Map.Entry<String, String>> o;
    private Map<String, List<String>> p;

    private class a extends j0.b {
        public a() {
        }

        private void g(IOException iOException) {
            g.this.l = iOException;
            if (g.this.i != null) {
                g.this.i.f(iOException);
            }
            if (g.this.j != null) {
                g.this.j.l(iOException);
            }
            g.this.n = true;
            g.this.b.c();
        }

        @Override // org.chromium.net.j0.b
        public void a(j0 j0Var, k0 k0Var) {
            go0.c cVarA = go0.c.a("CronetHttpURLConnection.CronetUrlRequestCallback#onCanceled");
            try {
                g.this.k = k0Var;
                g(new IOException("disconnect() called"));
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.j0.b
        public void b(j0 j0Var, k0 k0Var, org.chromium.net.f fVar) {
            go0.c cVarA = go0.c.a("CronetHttpURLConnection.CronetUrlRequestCallback#onFailed");
            try {
                if (fVar == null) {
                    throw new IllegalStateException("Exception cannot be null in onFailed.");
                }
                g.this.k = k0Var;
                g(fVar);
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.j0.b
        public void c(j0 j0Var, k0 k0Var, ByteBuffer byteBuffer) {
            go0.c cVarA = go0.c.a("CronetHttpURLConnection.CronetUrlRequestCallback#onReadCompleted");
            try {
                g.this.k = k0Var;
                g.this.b.c();
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.j0.b
        public void d(j0 j0Var, k0 k0Var, String str) {
            go0.c cVarA = go0.c.a("CronetHttpURLConnection.CronetUrlRequestCallback#onRedirectReceived");
            try {
                g.this.m = true;
                try {
                    URL url = new URL(str);
                    boolean zEquals = url.getProtocol().equals(((HttpURLConnection) g.this).url.getProtocol());
                    if (((HttpURLConnection) g.this).instanceFollowRedirects) {
                        ((HttpURLConnection) g.this).url = url;
                    }
                    if (((HttpURLConnection) g.this).instanceFollowRedirects && zEquals) {
                        g.this.c.b();
                        if (cVarA != null) {
                            cVarA.close();
                            return;
                        }
                        return;
                    }
                } catch (MalformedURLException unused) {
                }
                g.this.k = k0Var;
                g.this.c.a();
                g(null);
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.j0.b
        public void e(j0 j0Var, k0 k0Var) {
            go0.c cVarA = go0.c.a("CronetHttpURLConnection.CronetUrlRequestCallback#onResponseStarted");
            try {
                g.this.k = k0Var;
                g.this.n = true;
                g.this.b.c();
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // org.chromium.net.j0.b
        public void f(j0 j0Var, k0 k0Var) {
            go0.c cVarA = go0.c.a("CronetHttpURLConnection.CronetUrlRequestCallback#onSucceeded");
            try {
                g.this.k = k0Var;
                g(null);
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public g(URL url, org.chromium.net.e eVar) {
        super(url);
        go0.c cVarA = go0.c.a("CronetHttpURLConnection#CronetHttpURLConnection");
        try {
            this.a = eVar;
            this.b = new l();
            this.i = new i(this);
            this.d = new ArrayList();
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void m() throws IOException {
        if (!this.n) {
            throw new IllegalStateException("No response.");
        }
        IOException iOException = this.l;
        if (iOException != null) {
            throw iOException;
        }
        if (this.k == null) {
            throw new NullPointerException("Response info is null when there is no exception.");
        }
    }

    private boolean n() {
        if (this.e) {
            return true;
        }
        int threadStatsTag = TrafficStats.getThreadStatsTag();
        if (threadStatsTag != -1) {
            this.f = threadStatsTag;
            this.e = true;
        }
        return this.e;
    }

    private boolean o() {
        if (this.g) {
            return true;
        }
        int threadStatsUid = TrafficStats.getThreadStatsUid();
        if (threadStatsUid != -1) {
            this.h = threadStatsUid;
            this.g = true;
        }
        return this.g;
    }

    private int p(String str) {
        for (int i = 0; i < this.d.size(); i++) {
            if (((String) this.d.get(i).first).equalsIgnoreCase(str)) {
                return i;
            }
        }
        return -1;
    }

    private Map<String, List<String>> q() {
        Map<String, List<String>> map = this.p;
        if (map != null) {
            return map;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry<String, String> entry : r()) {
            ArrayList arrayList = new ArrayList();
            if (treeMap.containsKey(entry.getKey())) {
                arrayList.addAll((Collection) treeMap.get(entry.getKey()));
            }
            arrayList.add(entry.getValue());
            treeMap.put(entry.getKey(), Collections.unmodifiableList(arrayList));
        }
        Map<String, List<String>> mapUnmodifiableMap = Collections.unmodifiableMap(treeMap);
        this.p = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    private List<Map.Entry<String, String>> r() {
        List<Map.Entry<String, String>> list = this.o;
        if (list != null) {
            return list;
        }
        this.o = new ArrayList();
        for (Map.Entry<String, String> entry : this.k.b()) {
            if (!entry.getKey().equalsIgnoreCase(HttpHeaders.CONTENT_ENCODING)) {
                this.o.add(new AbstractMap.SimpleImmutableEntry(entry));
            }
        }
        List<Map.Entry<String, String>> listUnmodifiableList = Collections.unmodifiableList(this.o);
        this.o = listUnmodifiableList;
        return listUnmodifiableList;
    }

    private Map.Entry<String, String> s(int i) {
        try {
            u();
            List<Map.Entry<String, String>> listR = r();
            if (i >= listR.size()) {
                return null;
            }
            return listR.get(i);
        } catch (IOException unused) {
            return null;
        }
    }

    private void u() throws IOException {
        go0.c cVarA = go0.c.a("CronetHttpURLConnection#getResponse");
        try {
            j jVar = this.j;
            if (jVar != null) {
                jVar.f();
                this.j.close();
            }
            if (!this.n) {
                y();
                this.b.a();
            }
            m();
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private long v() {
        long j = ((HttpURLConnection) this).fixedContentLength;
        long j2 = ((HttpURLConnection) this).fixedContentLengthLong;
        return j2 != -1 ? j2 : j;
    }

    private boolean w() {
        return ((HttpURLConnection) this).chunkLength > 0;
    }

    private final void x(String str, String str2, boolean z) {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Cannot modify request property after connection is made.");
        }
        int iP = p(str);
        if (iP >= 0) {
            if (!z) {
                throw new UnsupportedOperationException("Cannot add multiple headers of the same key, " + str + ". crbug.com/432719.");
            }
            this.d.remove(iP);
        }
        this.d.add(Pair.create(str, str2));
    }

    private void y() throws IOException {
        if (((HttpURLConnection) this).connected) {
            return;
        }
        j jVar = this.j;
        if (jVar == null || jVar.i()) {
            go0.c cVarA = go0.c.a("CronetHttpURLConnection#startRequest");
            try {
                org.chromium.net.k.a aVar = (org.chromium.net.k.a) this.a.b(getURL().toString(), new a(), this.b);
                if (((HttpURLConnection) this).doOutput) {
                    if (((HttpURLConnection) this).method.equals(HybridContentServer.WebRequestMethodType.GET)) {
                        ((HttpURLConnection) this).method = HybridContentServer.WebRequestMethodType.POST;
                    }
                    j jVar2 = this.j;
                    if (jVar2 != null) {
                        aVar.e(jVar2.k(), this.b);
                        if (getRequestProperty(HttpHeaders.CONTENT_LENGTH) == null && !w()) {
                            addRequestProperty(HttpHeaders.CONTENT_LENGTH, Long.toString(this.j.k().a()));
                        }
                    } else if (getRequestProperty(HttpHeaders.CONTENT_LENGTH) == null) {
                        addRequestProperty(HttpHeaders.CONTENT_LENGTH, "0");
                    }
                    if (getRequestProperty(HttpHeaders.CONTENT_TYPE) == null) {
                        addRequestProperty(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
                    }
                }
                for (Pair<String, String> pair : this.d) {
                    aVar.a((String) pair.first, (String) pair.second);
                }
                if (!getUseCaches()) {
                    aVar.h();
                }
                aVar.c(((HttpURLConnection) this).method);
                if (n()) {
                    aVar.k(this.f);
                }
                if (o()) {
                    aVar.l(this.h);
                }
                org.chromium.net.k kVarB = aVar.b();
                this.c = kVarB;
                kVarB.d();
                ((HttpURLConnection) this).connected = true;
                if (cVarA != null) {
                    cVarA.close();
                }
            } catch (Throwable th) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        x(str, str2, false);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        getOutputStream();
        y();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        if (((HttpURLConnection) this).connected) {
            this.c.a();
        }
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        try {
            u();
            if (this.k.c() >= 400) {
                return this.i;
            }
        } catch (IOException unused) {
        }
        return null;
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        try {
            u();
            Map<String, List<String>> mapQ = q();
            if (!mapQ.containsKey(str)) {
                return null;
            }
            List<String> list = mapQ.get(str);
            return list.get(list.size() - 1);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i) {
        Map.Entry<String, String> entryS = s(i);
        if (entryS == null) {
            return null;
        }
        return entryS.getKey();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        try {
            u();
            return q();
        } catch (IOException unused) {
            return Collections.EMPTY_MAP;
        }
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        u();
        if (!((HttpURLConnection) this).instanceFollowRedirects && this.m) {
            throw new IOException("Cannot read response body of a redirect.");
        }
        if (this.k.c() < 400) {
            return this.i;
        }
        throw new FileNotFoundException(((HttpURLConnection) this).url.toString());
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        if (this.j == null && ((HttpURLConnection) this).doOutput) {
            if (((HttpURLConnection) this).connected) {
                throw new ProtocolException("Cannot write to OutputStream after receiving response.");
            }
            if (w()) {
                this.j = new c(this, ((HttpURLConnection) this).chunkLength, this.b);
                y();
            } else {
                long jV = v();
                if (jV != -1) {
                    this.j = new e(this, jV, this.b);
                    y();
                } else {
                    String str = q;
                    if (Log.isLoggable(str, 3)) {
                        LogInstrumentation.d(str, "Outputstream is being buffered in memory.");
                    }
                    String requestProperty = getRequestProperty(HttpHeaders.CONTENT_LENGTH);
                    if (requestProperty == null) {
                        this.j = new lo0.a(this);
                    } else {
                        this.j = new lo0.a(this, Long.parseLong(requestProperty));
                    }
                }
            }
        }
        return this.j;
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        if (((HttpURLConnection) this).connected) {
            throw new IllegalStateException("Cannot access request headers after connection is set.");
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Pair<String, String> pair : this.d) {
            if (treeMap.containsKey(pair.first)) {
                throw new IllegalStateException("Should not have multiple values.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add((String) pair.second);
            treeMap.put((String) pair.first, Collections.unmodifiableList(arrayList));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        int iP = p(str);
        if (iP >= 0) {
            return (String) this.d.get(iP).second;
        }
        return null;
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        u();
        return this.k.c();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        u();
        return this.k.d();
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        LogInstrumentation.d(q, "setConnectTimeout is not supported by CronetHttpURLConnection");
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        x(str, str2, true);
    }

    void t(ByteBuffer byteBuffer) throws IOException {
        go0.c cVarA = go0.c.a("CronetHttpURLConnection#getMoreData");
        try {
            this.c.c(byteBuffer);
            this.b.b(getReadTimeout());
            if (cVarA != null) {
                cVarA.close();
            }
        } catch (Throwable th) {
            if (cVarA != null) {
                try {
                    cVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return false;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        Map.Entry<String, String> entryS = s(i);
        if (entryS == null) {
            return null;
        }
        return entryS.getValue();
    }
}
