package com.braze.managers;

import android.content.Context;
import com.braze.support.BrazeLogger;
import com.braze.support.ReflectionUtils;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.reflect.Method;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f14679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f14680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final za.k f14681d;

    public l0(Context context, q0 q0Var) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(q0Var, "registrationDataProvider");
        this.f14678a = context;
        this.f14679b = q0Var;
        this.f14680c = za.l.a(new Ka.a() { // from class: M2.N1
            public final Object invoke() {
                return Boolean.valueOf(com.braze.managers.l0.c());
            }
        });
        this.f14681d = za.l.a(new Ka.a() { // from class: M2.O1
            public final Object invoke() {
                return Boolean.valueOf(com.braze.managers.l0.d());
            }
        });
    }

    public static final String b(String str) {
        return "Automatically obtained Firebase Cloud Messaging push token: " + str;
    }

    public static final boolean c() {
        return ReflectionUtils.doesMethodExist("com.google.firebase.iid.FirebaseInstanceId", "getToken", String.class, String.class);
    }

    public static final boolean d() {
        return ReflectionUtils.doesMethodExist("com.google.firebase.messaging.FirebaseMessaging", "getToken", new Class[0]);
    }

    public static final String e() {
        return "Failed to register for Firebase Cloud Messaging";
    }

    public static final String f() {
        return "Firebase Cloud Messaging 'InstanceId' object could not be invoked. Not registering for Firebase Cloud Messaging.";
    }

    public static final String g() {
        return "Firebase Cloud Messaging 'FirebaseInstanceId.getInstance().getToken()' method could not obtained. Not registering for Firebase Cloud Messaging.";
    }

    public static final String h() {
        return "Could not invoke 'getToken()' Not registering for Firebase Cloud Messaging.";
    }

    public static final String i() {
        return "Failed to get push token via instance id";
    }

    public static final String j() {
        return "Firebase Cloud Messaging 'getInstance' method could not obtained. Not registering for Firebase Cloud Messaging.";
    }

    public static final String k() {
        return "Could not call 'getInstance' method. Not registering for Firebase Cloud Messaging.";
    }

    public final void a(String str) {
        kotlin.jvm.internal.t.f(str, "firebaseSenderId");
        try {
            if (((Boolean) this.f14681d.getValue()).booleanValue()) {
                FirebaseMessaging.getInstance().getToken().b(new X4.e() { // from class: M2.L1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void a(X4.j jVar) throws NoWhenBranchMatchedException {
                        com.braze.managers.l0.a(this.f2869a, jVar);
                    }
                });
            } else if (((Boolean) this.f14680c.getValue()).booleanValue()) {
                c(str);
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.M1
                public final Object invoke() {
                    return com.braze.managers.l0.e();
                }
            }, 4, (Object) null);
        }
    }

    public static final String b() {
        return "Firebase Cloud Messaging requires the Google Play Store to be installed.";
    }

    public static final String d(String str) {
        return "Registering for Firebase Cloud Messaging token using sender id: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(final String str) throws NoWhenBranchMatchedException {
        l0 l0Var;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.R1
            public final Object invoke() {
                return com.braze.managers.l0.d(str);
            }
        }, 6, (Object) null);
        try {
            Method methodQuietly = ReflectionUtils.getMethodQuietly("com.google.firebase.iid.FirebaseInstanceId", "getInstance", (Class<?>[]) new Class[0]);
            if (methodQuietly == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.S1
                    public final Object invoke() {
                        return com.braze.managers.l0.j();
                    }
                }, 7, (Object) null);
                return;
            }
            za.q<Boolean, Object> qVarInvokeMethodQuietly = ReflectionUtils.invokeMethodQuietly(null, methodQuietly, new Object[0]);
            if (!((Boolean) qVarInvokeMethodQuietly.c()).booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.T1
                    public final Object invoke() {
                        return com.braze.managers.l0.k();
                    }
                }, 7, (Object) null);
                return;
            }
            Object objD = qVarInvokeMethodQuietly.d();
            if (objD == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.G1
                    public final Object invoke() {
                        return com.braze.managers.l0.f();
                    }
                }, 7, (Object) null);
                return;
            }
            Method methodQuietly2 = ReflectionUtils.getMethodQuietly(objD.getClass(), "getToken", (Class<?>[]) new Class[]{String.class, String.class});
            if (methodQuietly2 == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.H1
                    public final Object invoke() {
                        return com.braze.managers.l0.g();
                    }
                }, 7, (Object) null);
                return;
            }
            za.q<Boolean, Object> qVarInvokeMethodQuietly2 = ReflectionUtils.invokeMethodQuietly(objD, methodQuietly2, str, "FCM");
            if (!((Boolean) qVarInvokeMethodQuietly2.c()).booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.I1
                    public final Object invoke() {
                        return com.braze.managers.l0.h();
                    }
                }, 7, (Object) null);
                return;
            }
            final Object objD2 = qVarInvokeMethodQuietly2.d();
            if (objD2 instanceof String) {
                l0Var = this;
                try {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) l0Var, priority, (Throwable) null, false, new Ka.a() { // from class: M2.J1
                        public final Object invoke() {
                            return com.braze.managers.l0.a(objD2);
                        }
                    }, 6, (Object) null);
                    ((z0) l0Var.f14679b).a((String) objD2);
                } catch (Exception e5) {
                    e = e5;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.E, (Throwable) e, false, new Ka.a() { // from class: M2.K1
                        public final Object invoke() {
                            return com.braze.managers.l0.i();
                        }
                    }, 4, (Object) null);
                }
            }
        } catch (Exception e6) {
            e = e6;
            l0Var = this;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(l0 l0Var, final X4.j jVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(jVar, "task");
        if (!jVar.r()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.P1
                public final Object invoke() {
                    return com.braze.managers.l0.a(jVar);
                }
            }, 6, (Object) null);
            return;
        }
        final String str = (String) jVar.n();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.Q1
            public final Object invoke() {
                return com.braze.managers.l0.b(str);
            }
        }, 6, (Object) null);
        ((z0) l0Var.f14679b).a(str);
    }

    public static final String a(X4.j jVar) {
        return "Fetching registration token failed using FirebaseMessaging instance with default Firebase installation with exception " + jVar.m();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a() throws NoWhenBranchMatchedException {
        if (com.braze.support.p.b(this.f14678a)) {
            return ((Boolean) this.f14681d.getValue()).booleanValue() || ((Boolean) this.f14680c.getValue()).booleanValue();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: M2.F1
            public final Object invoke() {
                return com.braze.managers.l0.b();
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String a(Object obj) {
        return "Automatically obtained Firebase Cloud Messaging token: " + obj;
    }
}
