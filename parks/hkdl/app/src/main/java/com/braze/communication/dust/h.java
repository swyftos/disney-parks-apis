package com.braze.communication.dust;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.braze.managers.a0;
import com.braze.support.BrazeLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import kn0.t;
import kn0.x;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h extends SuspendLambda implements Function2 {
    public Ref.ObjectRef a;
    public Ref.ObjectRef b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ i e;
    public final /* synthetic */ a0 f;
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, a0 a0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.e = iVar;
        this.f = a0Var;
        this.g = str;
    }

    public static final String a(String str) {
        return "Starting DUST stream to " + str;
    }

    public static final String b() {
        return "Caught unexpected exception listening to DUST stream";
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

    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.e, this.f, this.g, continuation);
        hVar.d = obj;
        return hVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x011e A[Catch: all -> 0x001d, TryCatch #7 {all -> 0x001d, blocks: (B:7:0x0018, B:38:0x00de, B:52:0x0118, B:54:0x011e, B:55:0x0131), top: B:66:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0131 A[Catch: all -> 0x001d, TRY_LEAVE, TryCatch #7 {all -> 0x001d, blocks: (B:7:0x0018, B:38:0x00de, B:52:0x0118, B:54:0x011e, B:55:0x0131), top: B:66:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x015c A[PHI: r0
  0x015c: PHI (r0v12 java.net.HttpURLConnection) = (r0v10 java.net.HttpURLConnection), (r0v15 java.net.HttpURLConnection) binds: [B:57:0x015a, B:40:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x018d  */
    public final Object invokeSuspend(Object obj) throws Throwable {
        p0 p0Var;
        final Ref.ObjectRef objectRef;
        Exception exc;
        Ref.ObjectRef objectRef2;
        Object objG;
        p0 p0Var2;
        Ref.ObjectRef objectRef3;
        Throwable th2;
        x xVarH;
        i iVar;
        a0 a0Var;
        p0 p0Var3;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.c;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            p0Var = (p0) this.d;
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            String str = i.b;
            final String str2 = this.g;
            BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.c
                public final Object invoke() {
                    return com.braze.communication.dust.h.a(str2);
                }
            }, 14, (Object) null);
            objectRef = new Ref.ObjectRef();
            try {
                try {
                    l0 l0VarB = g1.b();
                    g gVar = new g(this.g, null);
                    this.d = p0Var;
                    this.a = objectRef;
                    this.b = objectRef;
                    this.c = 1;
                    objG = kotlinx.coroutines.i.g(l0VarB, gVar, this);
                    if (objG != coroutine_suspended) {
                        p0Var2 = p0Var;
                        objectRef3 = objectRef;
                        Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        objectRef3.element = (HttpURLConnection) objG;
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.d
                            public final Object invoke() {
                                return com.braze.communication.dust.h.a(objectRef);
                            }
                        }, 14, (Object) null);
                        i iVar2 = this.e;
                        InputStream inputStream = ((HttpURLConnection) objectRef.element).getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), BmLocated.HALF_RIGHT);
                        iVar2.getClass();
                        xVarH = t.h(p0Var2, (CoroutineContext) null, 0, new e(bufferedReader, null), 3, (Object) null);
                        iVar = this.e;
                        a0Var = this.f;
                        this.d = p0Var2;
                        this.a = objectRef;
                        this.b = null;
                        this.c = 2;
                        if (iVar.a(p0Var2, xVarH, a0Var, this) != coroutine_suspended) {
                            objectRef2 = objectRef;
                            p0Var3 = p0Var2;
                            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                            String str3 = i.b;
                            BrazeLogger.brazelog$default(brazeLogger2, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.e
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.a();
                                }
                            }, 14, (Object) null);
                            BrazeLogger.brazelog$default(brazeLogger2, str3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.d();
                                }
                            }, 14, (Object) null);
                            httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th2 = th3;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                        public final Object invoke() {
                            return com.braze.communication.dust.h.d();
                        }
                    }, 14, (Object) null);
                    httpURLConnection = (HttpURLConnection) objectRef.element;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th2;
                }
            } catch (Exception e) {
                exc = e;
                objectRef2 = objectRef;
                if (q0.i(p0Var)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, BrazeLogger.Priority.E, (Throwable) exc, false, new Function0() { // from class: ye.g
                        public final Object invoke() {
                            return com.braze.communication.dust.h.b();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.h
                        public final Object invoke() {
                            return com.braze.communication.dust.h.c();
                        }
                    }, 14, (Object) null);
                }
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                    public final Object invoke() {
                        return com.braze.communication.dust.h.d();
                    }
                }, 14, (Object) null);
                httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.i
                    public final Object invoke() {
                        return com.braze.communication.dust.h.e();
                    }
                }, 14, (Object) null);
                return Unit.INSTANCE;
            }
        }
        if (i == 1) {
            Ref.ObjectRef objectRef4 = this.b;
            Ref.ObjectRef objectRef5 = this.a;
            p0Var = (p0) this.d;
            try {
                ResultKt.throwOnFailure(obj);
                p0Var2 = p0Var;
                objectRef3 = objectRef4;
                objectRef = objectRef5;
                objG = obj;
                try {
                    try {
                        Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        objectRef3.element = (HttpURLConnection) objG;
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.d
                            public final Object invoke() {
                                return com.braze.communication.dust.h.a(objectRef);
                            }
                        }, 14, (Object) null);
                        i iVar3 = this.e;
                        InputStream inputStream2 = ((HttpURLConnection) objectRef.element).getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream2, "getInputStream(...)");
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream2, Charsets.UTF_8), BmLocated.HALF_RIGHT);
                        iVar3.getClass();
                        xVarH = t.h(p0Var2, (CoroutineContext) null, 0, new e(bufferedReader2, null), 3, (Object) null);
                        iVar = this.e;
                        a0Var = this.f;
                        this.d = p0Var2;
                        this.a = objectRef;
                        this.b = null;
                        this.c = 2;
                        if (iVar.a(p0Var2, xVarH, a0Var, this) != coroutine_suspended) {
                            objectRef2 = objectRef;
                            p0Var3 = p0Var2;
                            BrazeLogger brazeLogger3 = BrazeLogger.INSTANCE;
                            String str4 = i.b;
                            BrazeLogger.brazelog$default(brazeLogger3, str4, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.e
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.a();
                                }
                            }, 14, (Object) null);
                            BrazeLogger.brazelog$default(brazeLogger3, str4, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.d();
                                }
                            }, 14, (Object) null);
                            httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e2) {
                        exc = e2;
                        objectRef2 = objectRef;
                        p0Var = p0Var2;
                        if (q0.i(p0Var)) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, BrazeLogger.Priority.E, (Throwable) exc, false, new Function0() { // from class: ye.g
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.b();
                                }
                            }, 8, (Object) null);
                        } else {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.h
                                public final Object invoke() {
                                    return com.braze.communication.dust.h.c();
                                }
                            }, 14, (Object) null);
                        }
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                            public final Object invoke() {
                                return com.braze.communication.dust.h.d();
                            }
                        }, 14, (Object) null);
                        httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    objectRef5 = objectRef;
                    objectRef = objectRef5;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                        public final Object invoke() {
                            return com.braze.communication.dust.h.d();
                        }
                    }, 14, (Object) null);
                    httpURLConnection = (HttpURLConnection) objectRef.element;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th2;
                }
            } catch (Exception e3) {
                exc = e3;
                objectRef2 = objectRef5;
                if (q0.i(p0Var)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, BrazeLogger.Priority.E, (Throwable) exc, false, new Function0() { // from class: ye.g
                        public final Object invoke() {
                            return com.braze.communication.dust.h.b();
                        }
                    }, 8, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.h
                        public final Object invoke() {
                            return com.braze.communication.dust.h.c();
                        }
                    }, 14, (Object) null);
                }
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                    public final Object invoke() {
                        return com.braze.communication.dust.h.d();
                    }
                }, 14, (Object) null);
                httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.i
                    public final Object invoke() {
                        return com.braze.communication.dust.h.e();
                    }
                }, 14, (Object) null);
                return Unit.INSTANCE;
            } catch (Throwable th5) {
                th2 = th5;
                objectRef = objectRef5;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                    public final Object invoke() {
                        return com.braze.communication.dust.h.d();
                    }
                }, 14, (Object) null);
                httpURLConnection = (HttpURLConnection) objectRef.element;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th2;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = this.a;
            p0Var3 = (p0) this.d;
            try {
                try {
                    ResultKt.throwOnFailure(obj);
                    BrazeLogger brazeLogger4 = BrazeLogger.INSTANCE;
                    String str5 = i.b;
                    BrazeLogger.brazelog$default(brazeLogger4, str5, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.e
                        public final Object invoke() {
                            return com.braze.communication.dust.h.a();
                        }
                    }, 14, (Object) null);
                    BrazeLogger.brazelog$default(brazeLogger4, str5, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                        public final Object invoke() {
                            return com.braze.communication.dust.h.d();
                        }
                    }, 14, (Object) null);
                    httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                } catch (Exception e4) {
                    exc = e4;
                    p0Var = p0Var3;
                    if (q0.i(p0Var)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, BrazeLogger.Priority.E, (Throwable) exc, false, new Function0() { // from class: ye.g
                            public final Object invoke() {
                                return com.braze.communication.dust.h.b();
                            }
                        }, 8, (Object) null);
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.h
                            public final Object invoke() {
                                return com.braze.communication.dust.h.c();
                            }
                        }, 14, (Object) null);
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                        public final Object invoke() {
                            return com.braze.communication.dust.h.d();
                        }
                    }, 14, (Object) null);
                    httpURLConnection2 = (HttpURLConnection) objectRef2.element;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                objectRef = objectRef2;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.f
                    public final Object invoke() {
                        return com.braze.communication.dust.h.d();
                    }
                }, 14, (Object) null);
                httpURLConnection = (HttpURLConnection) objectRef.element;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th2;
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ye.i
            public final Object invoke() {
                return com.braze.communication.dust.h.e();
            }
        }, 14, (Object) null);
        return Unit.INSTANCE;
    }

    public static final String a(Ref.ObjectRef objectRef) throws IOException {
        return "DUST stream response code " + ((HttpURLConnection) objectRef.element).getResponseCode();
    }

    public static final String a() {
        return "Stream job coroutine no longer active";
    }
}
