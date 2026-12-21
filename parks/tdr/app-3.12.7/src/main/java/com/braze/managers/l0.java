package com.braze.managers;

import W4.AbstractC2002j;
import W4.InterfaceC1997e;
import android.content.Context;
import com.braze.support.BrazeLogger;
import com.braze.support.ReflectionUtils;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.reflect.Method;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f24157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p337za.k f24159d;

    public l0(Context context, q0 registrationDataProvider) {
        C4448t.f(context, "context");
        C4448t.f(registrationDataProvider, "registrationDataProvider");
        this.f24156a = context;
        this.f24157b = registrationDataProvider;
        this.f24158c = p337za.l.a(new Ka.a() { // from class: L2.N1
            @Override // Ka.a
            public final Object invoke() {
                return Boolean.valueOf(com.braze.managers.l0.c());
            }
        });
        this.f24159d = p337za.l.a(new Ka.a() { // from class: L2.O1
            @Override // Ka.a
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

    public final void a(String firebaseSenderId) {
        C4448t.f(firebaseSenderId, "firebaseSenderId");
        try {
            if (((Boolean) this.f24159d.getValue()).booleanValue()) {
                FirebaseMessaging.getInstance().getToken().b(new InterfaceC1997e() { // from class: L2.L1
                    @Override // W4.InterfaceC1997e
                    public final void a(AbstractC2002j abstractC2002j) {
                        com.braze.managers.l0.a(this.f5192a, abstractC2002j);
                    }
                });
            } else if (((Boolean) this.f24158c.getValue()).booleanValue()) {
                c(firebaseSenderId);
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.M1
                @Override // Ka.a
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

    public final void c(final String str) {
        l0 l0Var;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.R1
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.l0.d(str);
            }
        }, 6, (Object) null);
        try {
            Method methodQuietly = ReflectionUtils.getMethodQuietly("com.google.firebase.iid.FirebaseInstanceId", "getInstance", (Class<?>[]) new Class[0]);
            if (methodQuietly == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.S1
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.l0.j();
                    }
                }, 7, (Object) null);
                return;
            }
            p337za.q<Boolean, Object> qVarInvokeMethodQuietly = ReflectionUtils.invokeMethodQuietly(null, methodQuietly, new Object[0]);
            if (!qVarInvokeMethodQuietly.c().booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.T1
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.l0.k();
                    }
                }, 7, (Object) null);
                return;
            }
            Object objD = qVarInvokeMethodQuietly.d();
            if (objD == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.G1
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.l0.f();
                    }
                }, 7, (Object) null);
                return;
            }
            Method methodQuietly2 = ReflectionUtils.getMethodQuietly(objD.getClass(), "getToken", (Class<?>[]) new Class[]{String.class, String.class});
            if (methodQuietly2 == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.H1
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.l0.g();
                    }
                }, 7, (Object) null);
                return;
            }
            p337za.q<Boolean, Object> qVarInvokeMethodQuietly2 = ReflectionUtils.invokeMethodQuietly(objD, methodQuietly2, str, FirebaseMessaging.INSTANCE_ID_SCOPE);
            if (!qVarInvokeMethodQuietly2.c().booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.I1
                    @Override // Ka.a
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
                    BrazeLogger.brazelog$default(brazeLogger, (Object) l0Var, priority, (Throwable) null, false, new Ka.a() { // from class: L2.J1
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.l0.a(objD2);
                        }
                    }, 6, (Object) null);
                    ((z0) l0Var.f24157b).a((String) objD2);
                } catch (Exception e10) {
                    e = e10;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.E, (Throwable) e, false, new Ka.a() { // from class: L2.K1
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.l0.i();
                        }
                    }, 4, (Object) null);
                }
            }
        } catch (Exception e11) {
            e = e11;
            l0Var = this;
        }
    }

    public static final void a(l0 l0Var, final AbstractC2002j task) {
        C4448t.f(task, "task");
        if (!task.r()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.P1
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.l0.a(task);
                }
            }, 6, (Object) null);
            return;
        }
        final String str = (String) task.n();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) l0Var, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.Q1
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.l0.b(str);
            }
        }, 6, (Object) null);
        ((z0) l0Var.f24157b).a(str);
    }

    public static final String a(AbstractC2002j abstractC2002j) {
        return "Fetching registration token failed using FirebaseMessaging instance with default Firebase installation with exception " + abstractC2002j.m();
    }

    public final boolean a() {
        if (com.braze.support.p.b(this.f24156a)) {
            return ((Boolean) this.f24159d.getValue()).booleanValue() || ((Boolean) this.f24158c.getValue()).booleanValue();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: L2.F1
            @Override // Ka.a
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
