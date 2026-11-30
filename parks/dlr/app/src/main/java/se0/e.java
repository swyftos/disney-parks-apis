package se0;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.zip.GZIPOutputStream;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
public final class e implements n {
    private static final MediaType i = MediaType.parse("application/json; charset=utf-8");
    private static final SimpleDateFormat j = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
    private static final Object k = new Object();
    private final OkHttpClient a;
    private final boolean b;
    private final Headers c;
    private final String d;
    private final String e;
    final long f;
    private final le0.c g;
    private final boolean h;

    private static class a<T> {
        final T a;
        final boolean b;

        a(T t, boolean z) {
            this.a = t;
            this.b = z;
        }
    }

    private final class b implements le0.e.c {
        private final byte[] a;

        b(byte[] bArr) {
            this.a = bArr;
        }

        @Override // le0.e.c
        public String get() {
            byte[] bArr = this.a;
            return bArr == null ? "" : new String(bArr, Charset.forName("UTF-8"));
        }
    }

    public e(te0.d dVar, String str, String str2, long j2, boolean z, le0.c cVar) {
        if (dVar.c() == null) {
            this.a = dVar.g().build();
            this.b = true;
        } else {
            this.a = dVar.c();
            this.b = false;
        }
        this.g = cVar;
        this.h = z;
        this.c = dVar.f().add(Constants.Network.CONTENT_TYPE_HEADER, Constants.Network.ContentType.JSON).build();
        this.d = str == null ? "/bulk" : str;
        this.e = str2 == null ? "/diagnostic" : str2;
        this.f = j2 <= 0 ? 1000L : j2;
    }

    private a<byte[]> a(byte[] bArr) {
        if (!this.h) {
            return new a<>(bArr, false);
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                return new a<>(byteArrayOutputStream.toByteArray(), true);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException e) {
            this.g.o("Failed to compress event data, falling back to uncompressed: {}", e.toString());
            return new a<>(bArr, false);
        }
    }

    private final Date b(Response response) {
        Date date;
        String strHeader = response.header("Date");
        if (strHeader == null) {
            return null;
        }
        try {
            synchronized (k) {
                try {
                    date = j.parse(strHeader);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return date;
        } catch (ParseException unused) {
            this.g.n("Received invalid Date header from events service");
            return null;
        }
    }

    private n.a c(boolean z, byte[] bArr, int i2, URI uri) {
        String str;
        String str2;
        boolean z2 = true;
        if (bArr == null || bArr.length == 0) {
            return new n.a(true, false, null);
        }
        Headers.Builder builderNewBuilder = this.c.newBuilder();
        if (z) {
            str = this.e;
            str2 = "diagnostic event";
        } else {
            str = this.d;
            builderNewBuilder.add("X-LaunchDarkly-Payload-ID", UUID.randomUUID().toString());
            builderNewBuilder.add("X-LaunchDarkly-Event-Schema", "4");
            str2 = String.format("%d event(s)", Integer.valueOf(i2));
        }
        URI uriA = te0.c.a(uri, str);
        a<byte[]> aVarA = a(bArr);
        RequestBody requestBodyCreate = RequestBody.create(aVarA.a, i);
        if (aVarA.b) {
            builderNewBuilder.add(Constants.Network.CONTENT_ENCODING_HEADER, "gzip");
        }
        Headers headersBuild = builderNewBuilder.build();
        this.g.d("Posting {} to {} with payload: {}", str2, uriA, le0.e.a(new b(bArr)));
        int i3 = 0;
        boolean z3 = false;
        while (i3 < 2) {
            if (i3 > 0) {
                this.g.p("Will retry posting {} after {}ms", str2, Long.valueOf(this.f));
                try {
                    Thread.sleep(this.f);
                } catch (InterruptedException unused) {
                }
            }
            Request.Builder builderHeaders = new Request.Builder().url(uriA.toASCIIString()).post(requestBodyCreate).headers(headersBuild);
            Request requestBuild = builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = i3 == 0 ? "will retry" : "some events were dropped";
            String str4 = "posting " + str2;
            try {
                OkHttpClient okHttpClient = this.a;
                Response responseExecute = (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute();
                try {
                    this.g.d("{} delivery took {} ms, response status {}", str2, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(responseExecute.code()));
                    if (responseExecute.isSuccessful()) {
                        n.a aVar = new n.a(true, false, b(responseExecute));
                        responseExecute.close();
                        return aVar;
                    }
                    if (te0.b.a(this.g, te0.b.b(responseExecute.code()), str4, responseExecute.code(), str3)) {
                        responseExecute.close();
                        i3++;
                    } else {
                        try {
                            responseExecute.close();
                            return new n.a(false, z2, null);
                        } catch (IOException e) {
                            e = e;
                            z3 = true;
                        }
                    }
                    i3++;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (responseExecute == null) {
                            throw th2;
                        }
                        try {
                            responseExecute.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                            throw th2;
                        }
                    }
                }
            } catch (IOException e2) {
                e = e2;
            }
            e = e2;
            te0.b.a(this.g, e.toString(), str4, 0, str3);
        }
        z2 = z3;
        return new n.a(false, z2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.b) {
            te0.d.e(this.a);
        }
    }

    @Override // se0.n
    public n.a l(byte[] bArr, URI uri) {
        return c(true, bArr, 1, uri);
    }

    @Override // se0.n
    public n.a m0(byte[] bArr, int i2, URI uri) {
        return c(false, bArr, i2, uri);
    }
}
