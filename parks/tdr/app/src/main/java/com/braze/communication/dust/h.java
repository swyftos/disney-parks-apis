package com.braze.communication.dust;

import Ka.p;
import Xa.I;
import Xa.J;
import Xa.K;
import Xa.a0;
import Za.q;
import Za.u;
import com.braze.managers.d0;
import com.braze.managers.e0;
import com.braze.managers.f0;
import com.braze.support.BrazeLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.t;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N f14289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N f14290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f14292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f14293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f14294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f14295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d0 f14296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f14297i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, f0 f0Var, e0 e0Var, d0 d0Var, String str, Ca.e eVar) {
        super(2, eVar);
        this.f14293e = iVar;
        this.f14294f = f0Var;
        this.f14295g = e0Var;
        this.f14296h = d0Var;
        this.f14297i = str;
    }

    public static final String a(String str) {
        return "Starting DUST stream to " + str;
    }

    public static final String b(N n5) throws IOException {
        return "DUST stream connection failed with response code " + ((HttpURLConnection) n5.a).getResponseCode();
    }

    public static final String c() {
        return "Stream connection job cancelled";
    }

    public static final String d() {
        return "Closing stream connection data";
    }

    public static final String e() {
        return "Stream job finished";
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        h hVar = new h(this.f14293e, this.f14294f, this.f14295g, this.f14296h, this.f14297i, eVar);
        hVar.f14292d = obj;
        return hVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((J) obj, (Ca.e) obj2).invokeSuspend(G.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:47:0x0168 A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:7:0x0019, B:32:0x0107, B:45:0x0162, B:47:0x0168, B:49:0x018d, B:48:0x017b), top: B:63:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x017b A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:7:0x0019, B:32:0x0107, B:45:0x0162, B:47:0x0168, B:49:0x018d, B:48:0x017b), top: B:63:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01aa A[PHI: r0
  0x01aa: PHI (r0v12 java.net.HttpURLConnection) = (r0v10 java.net.HttpURLConnection), (r0v16 java.net.HttpURLConnection) binds: [B:51:0x01a8, B:40:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    public final Object invokeSuspend(Object obj) throws Throwable {
        final N n5;
        Exception exc;
        J j5;
        N n6;
        Object objG;
        J j6;
        N n7;
        int iH;
        int responseCode;
        HttpURLConnection httpURLConnection;
        Object objF = Da.b.f();
        int i5 = this.f14291c;
        try {
            if (i5 == 0) {
                s.b(obj);
                J j7 = (J) this.f14292d;
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                String str = i.f14298d;
                final String str2 = this.f14297i;
                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.c
                    public final Object invoke() {
                        return com.braze.communication.dust.h.a(str2);
                    }
                }, 14, (Object) null);
                this.f14293e.a(false);
                n5 = new N();
                try {
                    I iB = a0.b();
                    g gVar = new g(this.f14297i, null);
                    this.f14292d = j7;
                    this.f14289a = n5;
                    this.f14290b = n5;
                    this.f14291c = 1;
                    objG = Xa.g.g(iB, gVar, this);
                    if (objG != objF) {
                        j6 = j7;
                        n7 = n5;
                        t.d(objG, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        n7.a = (HttpURLConnection) objG;
                        BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                        String str3 = i.f14298d;
                        BrazeLogger.brazelog$default(brazeLogger2, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.d
                            public final Object invoke() {
                                return com.braze.communication.dust.h.a(n5);
                            }
                        }, 14, (Object) null);
                        Pa.e eVar = i.f14299e;
                        iH = eVar.h();
                        int i6 = eVar.i();
                        responseCode = ((HttpURLConnection) n5.a).getResponseCode();
                        if (iH > responseCode) {
                        }
                        BrazeLogger.brazelog$default(brazeLogger2, str3, BrazeLogger.Priority.E, (Throwable) null, false, new Ka.a() { // from class: E2.f
                            public final Object invoke() {
                                return com.braze.communication.dust.h.b(n5);
                            }
                        }, 12, (Object) null);
                        this.f14294f.invoke(kotlin.coroutines.jvm.internal.b.b(((HttpURLConnection) n5.a).getResponseCode()));
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                            public final Object invoke() {
                                return com.braze.communication.dust.h.d();
                            }
                        }, 14, (Object) null);
                        httpURLConnection = (HttpURLConnection) n5.a;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                    return objF;
                } catch (Exception e5) {
                    exc = e5;
                    j5 = j7;
                    n6 = n5;
                    if (K.d(j5)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: E2.h
                            public final Object invoke() {
                                return com.braze.communication.dust.h.b();
                            }
                        }, 8, (Object) null);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.i
                            public final Object invoke() {
                                return com.braze.communication.dust.h.c();
                            }
                        }, 14, (Object) null);
                    }
                    this.f14294f.invoke(null);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                        public final Object invoke() {
                            return com.braze.communication.dust.h.d();
                        }
                    }, 14, (Object) null);
                    httpURLConnection = (HttpURLConnection) n6.a;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.f14293e.a(false);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.j
                        public final Object invoke() {
                            return com.braze.communication.dust.h.e();
                        }
                    }, 14, (Object) null);
                    return G.a;
                }
            }
            if (i5 == 1) {
                n7 = this.f14290b;
                n5 = this.f14289a;
                J j8 = (J) this.f14292d;
                try {
                    s.b(obj);
                    j6 = j8;
                    objG = obj;
                    try {
                        t.d(objG, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        n7.a = (HttpURLConnection) objG;
                        BrazeLogger brazeLogger3 = BrazeLogger.INSTANCE;
                        String str4 = i.f14298d;
                        BrazeLogger.brazelog$default(brazeLogger3, str4, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.d
                            public final Object invoke() {
                                return com.braze.communication.dust.h.a(n5);
                            }
                        }, 14, (Object) null);
                        Pa.e eVar2 = i.f14299e;
                        iH = eVar2.h();
                        int i7 = eVar2.i();
                        responseCode = ((HttpURLConnection) n5.a).getResponseCode();
                        if (iH > responseCode && responseCode <= i7) {
                            this.f14293e.a(true);
                            this.f14295g.invoke();
                            InputStream inputStream = ((HttpURLConnection) n5.a).getInputStream();
                            t.e(inputStream, "getInputStream(...)");
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Ua.d.b), 8192);
                            t.f(j6, "<this>");
                            t.f(bufferedReader, "inputReader");
                            u uVarC = q.c(j6, (Ca.i) null, 0, new e(bufferedReader, null), 3, (Object) null);
                            i iVar = this.f14293e;
                            d0 d0Var = this.f14296h;
                            this.f14292d = j6;
                            this.f14289a = n5;
                            this.f14290b = null;
                            this.f14291c = 2;
                            if (iVar.a(j6, uVarC, d0Var, this) != objF) {
                                n6 = n5;
                                j5 = j6;
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.e
                                    public final Object invoke() {
                                        return com.braze.communication.dust.h.a();
                                    }
                                }, 14, (Object) null);
                                n5 = n6;
                            }
                            return objF;
                        }
                        BrazeLogger.brazelog$default(brazeLogger3, str4, BrazeLogger.Priority.E, (Throwable) null, false, new Ka.a() { // from class: E2.f
                            public final Object invoke() {
                                return com.braze.communication.dust.h.b(n5);
                            }
                        }, 12, (Object) null);
                        this.f14294f.invoke(kotlin.coroutines.jvm.internal.b.b(((HttpURLConnection) n5.a).getResponseCode()));
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                            public final Object invoke() {
                                return com.braze.communication.dust.h.d();
                            }
                        }, 14, (Object) null);
                        httpURLConnection = (HttpURLConnection) n5.a;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Exception e6) {
                        exc = e6;
                        n6 = n5;
                        j5 = j6;
                        if (K.d(j5)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: E2.h
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.b();
                                }
                            }, 8, (Object) null);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.i
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.c();
                                }
                            }, 14, (Object) null);
                        }
                        this.f14294f.invoke(null);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                            public final Object invoke() {
                                return com.braze.communication.dust.h.d();
                            }
                        }, 14, (Object) null);
                        httpURLConnection = (HttpURLConnection) n6.a;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                } catch (Exception e7) {
                    exc = e7;
                    n6 = n5;
                    j5 = j8;
                    if (K.d(j5)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: E2.h
                            public final Object invoke() {
                                return com.braze.communication.dust.h.b();
                            }
                        }, 8, (Object) null);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.i
                            public final Object invoke() {
                                return com.braze.communication.dust.h.c();
                            }
                        }, 14, (Object) null);
                    }
                    this.f14294f.invoke(null);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                        public final Object invoke() {
                            return com.braze.communication.dust.h.d();
                        }
                    }, 14, (Object) null);
                    httpURLConnection = (HttpURLConnection) n6.a;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.f14293e.a(false);
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.j
                        public final Object invoke() {
                            return com.braze.communication.dust.h.e();
                        }
                    }, 14, (Object) null);
                    return G.a;
                }
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n6 = this.f14289a;
                j5 = (J) this.f14292d;
                try {
                    try {
                        s.b(obj);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.e
                            public final Object invoke() {
                                return com.braze.communication.dust.h.a();
                            }
                        }, 14, (Object) null);
                        n5 = n6;
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                            public final Object invoke() {
                                return com.braze.communication.dust.h.d();
                            }
                        }, 14, (Object) null);
                        httpURLConnection = (HttpURLConnection) n5.a;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Exception e8) {
                        exc = e8;
                        if (K.d(j5)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: E2.h
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.b();
                                }
                            }, 8, (Object) null);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.i
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.c();
                                }
                            }, 14, (Object) null);
                        }
                        this.f14294f.invoke(null);
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                            public final Object invoke() {
                                return com.braze.communication.dust.h.d();
                            }
                        }, 14, (Object) null);
                        httpURLConnection = (HttpURLConnection) n6.a;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    N n8 = n6;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.g
                        public final Object invoke() {
                            return com.braze.communication.dust.h.d();
                        }
                    }, 14, (Object) null);
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) n8.a;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
            }
            this.f14293e.a(false);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f14298d, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: E2.j
                public final Object invoke() {
                    return com.braze.communication.dust.h.e();
                }
            }, 14, (Object) null);
            return G.a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final String a(N n5) throws IOException {
        return "DUST stream response code " + ((HttpURLConnection) n5.a).getResponseCode();
    }

    public static final String b() {
        return "Caught unexpected exception listening to DUST stream";
    }

    public static final String a() {
        return "Stream job coroutine no longer active";
    }
}
