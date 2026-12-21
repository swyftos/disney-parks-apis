package com.threatmetrix.TrustDefender;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class mmmmkk extends ddgggg {

    /* JADX INFO: renamed from: b04420442тттт, reason: contains not printable characters */
    public static int f2273b04420442 = 2;

    /* JADX INFO: renamed from: b0442ттттт, reason: contains not printable characters */
    public static int f2274b0442 = 17;

    /* JADX INFO: renamed from: b044Aъ044A044A044A044A, reason: contains not printable characters */
    private static final String f2275b044A044A044A044A044A;

    /* JADX INFO: renamed from: bт0442тттт, reason: contains not printable characters */
    public static int f2276b0442 = 1;

    /* JADX INFO: renamed from: bтт0442ттт, reason: contains not printable characters */
    public static int f2277b0442;

    /* JADX INFO: renamed from: bъъ044A044A044A044A, reason: contains not printable characters */
    private static final kkkkmk f2278b044A044A044A044A;

    /* JADX INFO: renamed from: bъ044A044A044A044A044A, reason: contains not printable characters */
    private OkHttpClient f2279b044A044A044A044A044A;

    @Instrumented
    public static final class kkkkmk implements Interceptor {

        /* JADX INFO: renamed from: b044204420442ттт, reason: contains not printable characters */
        public static int f2280b044204420442 = 2;

        /* JADX INFO: renamed from: b0442т0442ттт, reason: contains not printable characters */
        public static int f2281b04420442 = 0;

        /* JADX INFO: renamed from: bт04420442ттт, reason: contains not printable characters */
        public static int f2282b04420442 = 1;

        /* JADX INFO: renamed from: bттт0442тт, reason: contains not printable characters */
        public static int f2283b0442 = 57;

        /* JADX INFO: renamed from: b041F041FП041FПП, reason: contains not printable characters */
        public static int m2024b041F041F041F() {
            return 1;
        }

        /* JADX INFO: renamed from: b041FП041F041FПП, reason: contains not printable characters */
        private RequestBody m2025b041F041F041F(final RequestBody requestBody) {
            RequestBody requestBody2 = new RequestBody() { // from class: com.threatmetrix.TrustDefender.mmmmkk.kkkkmk.2

                /* JADX INFO: renamed from: b04420442тт0442т, reason: contains not printable characters */
                public static int f2291b044204420442 = 2;

                /* JADX INFO: renamed from: b0442т0442т0442т, reason: contains not printable characters */
                public static int f2292b044204420442 = 0;

                /* JADX INFO: renamed from: bт0442тт0442т, reason: contains not printable characters */
                public static int f2293b04420442 = 1;

                /* JADX INFO: renamed from: bтт0442т0442т, reason: contains not printable characters */
                public static int f2294b04420442 = 50;

                /* JADX INFO: renamed from: b041F041F041FППП, reason: contains not printable characters */
                public static int m2030b041F041F041F() {
                    return 2;
                }

                /* JADX INFO: renamed from: b041FПП041FПП, reason: contains not printable characters */
                public static int m2031b041F041F() {
                    return 1;
                }

                /* JADX INFO: renamed from: bППП041FПП, reason: contains not printable characters */
                public static int m2032b041F() {
                    return 64;
                }

                public long contentLength() {
                    if (((f2294b04420442 + m2031b041F041F()) * f2294b04420442) % f2291b044204420442 == f2292b044204420442) {
                        return -1L;
                    }
                    f2294b04420442 = m2032b041F();
                    f2292b044204420442 = 8;
                    return -1L;
                }

                public MediaType contentType() {
                    int iM2032b041F = m2032b041F();
                    if ((iM2032b041F * (f2293b04420442 + iM2032b041F)) % f2291b044204420442 != 0) {
                        f2293b04420442 = 6;
                    }
                    MediaType mediaTypeContentType = requestBody.contentType();
                    int i = f2294b04420442;
                    if ((i * (f2293b04420442 + i)) % f2291b044204420442 != 0) {
                        f2294b04420442 = 40;
                        f2293b04420442 = 70;
                    }
                    return mediaTypeContentType;
                }

                public void writeTo(BufferedSink bufferedSink) throws IOException {
                    GzipSink gzipSink = new GzipSink(bufferedSink);
                    int i = f2294b04420442;
                    int i2 = f2293b04420442;
                    if (((i + i2) * i) % f2291b044204420442 != f2292b044204420442) {
                        if (((i2 + i) * i) % m2030b041F041F041F() != f2292b044204420442) {
                            f2294b04420442 = 55;
                            f2292b044204420442 = 7;
                        }
                        f2294b04420442 = m2032b041F();
                        f2292b044204420442 = m2032b041F();
                    }
                    BufferedSink bufferedSinkBuffer = Okio.buffer(gzipSink);
                    requestBody.writeTo(bufferedSinkBuffer);
                    bufferedSinkBuffer.close();
                }
            };
            int i = f2283b0442;
            int i2 = f2282b04420442;
            int i3 = f2280b044204420442;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f2281b04420442;
            if ((i * (i2 + i)) % i3 != 0) {
                f2283b0442 = 46;
                f2281b04420442 = 26;
            }
            if (i4 != i5) {
                f2283b0442 = 10;
                f2281b04420442 = m2026b041F041F();
            }
            return requestBody2;
        }

        /* JADX INFO: renamed from: bП041FП041FПП, reason: contains not printable characters */
        public static int m2026b041F041F() {
            return 75;
        }

        /* JADX INFO: renamed from: bПП041F041FПП, reason: contains not printable characters */
        private RequestBody m2027b041F041F(final RequestBody requestBody) throws IOException {
            final Buffer buffer = new Buffer();
            int i = f2283b0442;
            if ((i * (f2282b04420442 + i)) % f2280b044204420442 != 0) {
                f2283b0442 = 35;
                f2281b04420442 = 25;
            }
            requestBody.writeTo(buffer);
            int i2 = f2283b0442;
            if ((i2 * (m2024b041F041F041F() + i2)) % f2280b044204420442 != 0) {
                f2283b0442 = m2026b041F041F();
                f2281b04420442 = m2026b041F041F();
            }
            return new RequestBody() { // from class: com.threatmetrix.TrustDefender.mmmmkk.kkkkmk.1

                /* JADX INFO: renamed from: b0442044204420442тт, reason: contains not printable characters */
                public static int f2284b0442044204420442 = 0;

                /* JADX INFO: renamed from: b0442т04420442тт, reason: contains not printable characters */
                public static int f2285b044204420442 = 2;

                /* JADX INFO: renamed from: bт044204420442тт, reason: contains not printable characters */
                public static int f2286b044204420442 = 84;

                /* JADX INFO: renamed from: bтт04420442тт, reason: contains not printable characters */
                public static int f2287b04420442 = 1;

                /* JADX INFO: renamed from: b041FП041FППП, reason: contains not printable characters */
                public static int m2028b041F041F() {
                    return 31;
                }

                /* JADX INFO: renamed from: bП041F041FППП, reason: contains not printable characters */
                public static int m2029b041F041F() {
                    return 0;
                }

                public long contentLength() {
                    int i3 = f2286b044204420442;
                    int i4 = i3 * (f2287b04420442 + i3);
                    int i5 = f2285b044204420442;
                    if (i4 % i5 != 0) {
                        f2286b044204420442 = 74;
                        f2287b04420442 = 91;
                        if (((91 + 74) * 74) % i5 != f2284b0442044204420442) {
                            f2286b044204420442 = m2028b041F041F();
                            f2284b0442044204420442 = m2028b041F041F();
                        }
                    }
                    return buffer.size();
                }

                public MediaType contentType() {
                    if (((m2028b041F041F() + f2287b04420442) * m2028b041F041F()) % f2285b044204420442 != m2029b041F041F()) {
                        f2287b04420442 = m2028b041F041F();
                    }
                    return requestBody.contentType();
                }

                public void writeTo(BufferedSink bufferedSink) throws IOException {
                    int i3 = f2286b044204420442;
                    if ((i3 * (f2287b04420442 + i3)) % f2285b044204420442 != 0) {
                        f2286b044204420442 = 63;
                        int iM2028b041F041F = m2028b041F041F();
                        f2284b0442044204420442 = iM2028b041F041F;
                        int i4 = f2286b044204420442;
                        if (((f2287b04420442 + i4) * i4) % f2285b044204420442 != iM2028b041F041F) {
                            f2286b044204420442 = 32;
                            f2284b0442044204420442 = 75;
                        }
                    }
                    bufferedSink.write(buffer.snapshot());
                }
            };
        }

        /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
        
            throw null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Response intercept(Interceptor.Chain chain) throws Throwable {
            Request request = chain.request();
            if (request.body() != null) {
                int i = 3;
                String strM1426b043704370437 = wjjjjj.m1426b043704370437("Lֵ\u001c!\"3ֺֻּ#():ׁ", (char) 181, (char) 178, (char) 3);
                Class cls = Character.TYPE;
                try {
                    if (request.header((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "Huu|nx\u007f9R|r\u007fu{\u0002{", (char) 132, (char) 0)) == null) {
                        try {
                            try {
                                Request.Builder builderMethod = request.newBuilder().header((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("3Ҟ\u0003\b\t\u001aңҤҥ\n\u000f\u0010!Ҫ", '(', (char) 1), String.class, cls, cls).invoke(null, "Aljo_gl$;cWbVZ^V", (char) 1, (char) 5), (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\nŹŸTWVeųŲNQP_ŭ", (char) 241, (char) 3), String.class, cls, cls, cls).invoke(null, "QeU]", (char) 181, (char) 178, (char) 3)).method(request.method(), m2027b041F041F(m2025b041F041F041F(request.body())));
                                Request requestBuild = builderMethod == null ? builderMethod.build() : OkHttp3Instrumentation.build(builderMethod);
                                while (true) {
                                    try {
                                        i /= 0;
                                    } catch (Exception unused) {
                                        while (true) {
                                            if (((m2026b041F041F() + f2282b04420442) * m2026b041F041F()) % f2280b044204420442 != f2281b04420442) {
                                                f2281b04420442 = m2026b041F041F();
                                            }
                                            try {
                                                try {
                                                    int[] iArr = new int[-1];
                                                } catch (Exception unused2) {
                                                    return chain.proceed(requestBuild);
                                                }
                                            } catch (Exception unused3) {
                                                throw null;
                                            }
                                        }
                                    }
                                }
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
            return chain.proceed(request);
        }
    }

    static {
        if (((m2022b041F041F041F() + f2276b0442) * m2022b041F041F041F()) % f2273b04420442 != f2277b0442) {
            f2274b0442 = m2022b041F041F041F();
            f2277b0442 = 41;
        }
        f2278b044A044A044A044A = new kkkkmk();
        String strM1514b041D041D041D = kkmkkk.m1514b041D041D041D(mmmmkk.class);
        if (((m2022b041F041F041F() + m2021b041F041F041F041F()) * m2022b041F041F041F()) % f2273b04420442 != f2277b0442) {
            f2274b0442 = m2022b041F041F041F();
            f2277b0442 = m2022b041F041F041F();
        }
        f2275b044A044A044A044A044A = strM1514b041D041D041D;
    }

    public mmmmkk(List<String> list, List<String> list2) {
        super(list, list2);
    }

    /* JADX INFO: renamed from: b041F041F041F041FПП, reason: contains not printable characters */
    public static int m2021b041F041F041F041F() {
        return 1;
    }

    /* JADX INFO: renamed from: bП041F041F041FПП, reason: contains not printable characters */
    public static int m2022b041F041F041F() {
        return 29;
    }

    /* JADX INFO: renamed from: bПППП041FП, reason: contains not printable characters */
    public static int m2023b041F() {
        return 2;
    }

    @Override // com.threatmetrix.TrustDefender.ddgggg
    public void finit() throws Throwable {
        ConnectionPool connectionPool;
        int i = f2274b0442;
        if ((i * (f2276b0442 + i)) % f2273b04420442 != 0) {
            f2274b0442 = 5;
            f2277b0442 = 38;
        }
        OkHttpClient okHttpClient = this.f2279b044A044A044A044A044A;
        if (okHttpClient == null || (connectionPool = okHttpClient.connectionPool()) == null) {
            return;
        }
        String str = f2275b044A044A044A044A044A;
        StringBuilder sb = new StringBuilder();
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("gӒ7<=NӗӘә>CDUӞ", (char) 132, (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "y*\u001c\u0015%\u0019\u001d\u0015L", 'K', (char) 2));
            sb.append(connectionPool.connectionCount());
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("`ъ,/.=хфу%('6о", (char) 1, (char) 5), String.class, cls, cls).invoke(null, "y<GED:7G;@>B", (char) 182, (char) 3));
                kkmkkk.i(str, sb.toString());
                int i2 = f2274b0442;
                if (((f2276b0442 + i2) * i2) % f2273b04420442 != f2277b0442) {
                    f2274b0442 = m2022b041F041F041F();
                    f2277b0442 = 85;
                }
                connectionPool.evictAll();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    public OkHttpClient getClient() {
        OkHttpClient okHttpClient = this.f2279b044A044A044A044A044A;
        int i = f2274b0442;
        if ((i * (f2276b0442 + i)) % f2273b04420442 != 0) {
            int iM2022b041F041F041F = m2022b041F041F041F();
            f2274b0442 = iM2022b041F041F041F;
            f2277b0442 = 61;
            if ((iM2022b041F041F041F * (f2276b0442 + iM2022b041F041F041F)) % f2273b04420442 != 0) {
                f2274b0442 = 33;
                f2277b0442 = m2022b041F041F041F();
            }
        }
        return okHttpClient;
    }

    @Override // com.threatmetrix.TrustDefender.ddgggg
    public ddgdgg getURLConnection(kkxxkk kkxxkkVar) {
        int i = f2274b0442;
        if (((f2276b0442 + i) * i) % m2023b041F() != f2277b0442) {
            f2274b0442 = 16;
            f2277b0442 = m2022b041F041F041F();
        }
        int i2 = 4;
        while (true) {
            try {
                i2 /= 0;
            } catch (Exception unused) {
                f2274b0442 = m2022b041F041F041F();
                return new mmkkmk(this, kkxxkkVar, this.f1158b04120412, this.f1159b04120412);
            }
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgggg
    public void init(int i, boolean z, boolean z2) throws Exception {
        String str = f2275b044A044A044A044A044A;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("<Ȫ\b\u000b\n\u0019ȥȤȣ\u0001\u0004\u0003\u0012Ȟ", (char) 182, (char) 3);
        Class cls = Character.TYPE;
        try {
            kkmkkk.i(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "Y\n}z\u000f\u0005\u000b\u0005>n\fi\u0017\u0018\u0015h\u0013\u0011\u000e\u0018\u001fK\u0016\u001c\"$\u0012 \u0016\u0019", (char) 22, (char) 0));
            OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
            long j = i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient.Builder builderConnectTimeout = builderNewBuilder.connectTimeout(j, timeUnit);
            int iM2022b041F041F041F = m2022b041F041F041F();
            if ((iM2022b041F041F041F * (m2021b041F041F041F041F() + iM2022b041F041F041F)) % f2273b04420442 != 0) {
                f2274b0442 = m2022b041F041F041F();
                f2276b0442 = m2022b041F041F041F();
            }
            builderConnectTimeout.writeTimeout(j, timeUnit).readTimeout(j, timeUnit).followRedirects(true).followSslRedirects(true).connectionPool(new ConnectionPool(3, 30L, TimeUnit.SECONDS));
            if (xxxxkk.xkkkxk.f2516b04180418041804180418 && z2) {
                builderNewBuilder.sslSocketFactory(new ggddgg());
            }
            if (z) {
                builderNewBuilder.interceptors().add(f2278b044A044A044A044A);
            }
            ArrayList arrayList = new ArrayList();
            int i2 = f2274b0442;
            if ((i2 * (f2276b0442 + i2)) % f2273b04420442 != 0) {
                f2274b0442 = m2022b041F041F041F();
                f2276b0442 = m2022b041F041F041F();
            }
            arrayList.add(Protocol.HTTP_1_1);
            builderNewBuilder.protocols(arrayList).retryOnConnectionFailure(true);
            this.f2279b044A044A044A044A044A = builderNewBuilder.build();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }
}
