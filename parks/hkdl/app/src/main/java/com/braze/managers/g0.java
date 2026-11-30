package com.braze.managers;

import android.content.Context;
import com.braze.support.BrazeLogger;
import com.braze.support.ReflectionUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g0 {
    public final Context a;
    public final l0 b;
    public final Lazy c;
    public final Lazy d;

    public g0(Context context, l0 l0Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(l0Var, "registrationDataProvider");
        this.a = context;
        this.b = l0Var;
        this.c = LazyKt.lazy(new Function0() { // from class: ff.p2
            public final Object invoke() {
                return Boolean.valueOf(com.braze.managers.g0.c());
            }
        });
        this.d = LazyKt.lazy(new Function0() { // from class: ff.v2
            public final Object invoke() {
                return Boolean.valueOf(com.braze.managers.g0.d());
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
        Intrinsics.checkNotNullParameter(str, "firebaseSenderId");
        try {
            if (((Boolean) this.d.getValue()).booleanValue()) {
                FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: ff.x2
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void onComplete(Task task) throws NoWhenBranchMatchedException {
                        com.braze.managers.g0.a(this.a, task);
                    }
                });
            } else if (((Boolean) this.c.getValue()).booleanValue()) {
                c(str);
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.y2
                public final Object invoke() {
                    return com.braze.managers.g0.e();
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
        g0 g0Var;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: ff.z2
            public final Object invoke() {
                return com.braze.managers.g0.d(str);
            }
        }, 6, (Object) null);
        try {
            Method methodQuietly = ReflectionUtils.getMethodQuietly("com.google.firebase.iid.FirebaseInstanceId", "getInstance", (Class<?>[]) new Class[0]);
            if (methodQuietly == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.a3
                    public final Object invoke() {
                        return com.braze.managers.g0.j();
                    }
                }, 7, (Object) null);
                return;
            }
            Pair<Boolean, Object> pairInvokeMethodQuietly = ReflectionUtils.invokeMethodQuietly(null, methodQuietly, new Object[0]);
            if (!((Boolean) pairInvokeMethodQuietly.getFirst()).booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.b3
                    public final Object invoke() {
                        return com.braze.managers.g0.k();
                    }
                }, 7, (Object) null);
                return;
            }
            Object second = pairInvokeMethodQuietly.getSecond();
            if (second == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.c3
                    public final Object invoke() {
                        return com.braze.managers.g0.f();
                    }
                }, 7, (Object) null);
                return;
            }
            Method methodQuietly2 = ReflectionUtils.getMethodQuietly(second.getClass(), "getToken", (Class<?>[]) new Class[]{String.class, String.class});
            if (methodQuietly2 == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.d3
                    public final Object invoke() {
                        return com.braze.managers.g0.g();
                    }
                }, 7, (Object) null);
                return;
            }
            Pair<Boolean, Object> pairInvokeMethodQuietly2 = ReflectionUtils.invokeMethodQuietly(second, methodQuietly2, str, "FCM");
            if (!((Boolean) pairInvokeMethodQuietly2.getFirst()).booleanValue()) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.q2
                    public final Object invoke() {
                        return com.braze.managers.g0.h();
                    }
                }, 7, (Object) null);
                return;
            }
            final Object second2 = pairInvokeMethodQuietly2.getSecond();
            if (second2 instanceof String) {
                g0Var = this;
                try {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, priority, (Throwable) null, false, new Function0() { // from class: ff.r2
                        public final Object invoke() {
                            return com.braze.managers.g0.a(second2);
                        }
                    }, 6, (Object) null);
                    ((u0) g0Var.b).a((String) second2);
                } catch (Exception e) {
                    e = e;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.s2
                        public final Object invoke() {
                            return com.braze.managers.g0.i();
                        }
                    }, 4, (Object) null);
                }
            }
        } catch (Exception e2) {
            e = e2;
            g0Var = this;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(g0 g0Var, final Task task) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ff.t2
                public final Object invoke() {
                    return com.braze.managers.g0.a(task);
                }
            }, 6, (Object) null);
            return;
        }
        final String str = (String) task.getResult();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ff.u2
            public final Object invoke() {
                return com.braze.managers.g0.b(str);
            }
        }, 6, (Object) null);
        ((u0) g0Var.b).a(str);
    }

    public static final String a(Task task) {
        return "Fetching registration token failed using FirebaseMessaging instance with default Firebase installation with exception " + task.getException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean a() throws NoWhenBranchMatchedException {
        if (com.braze.support.o.b(this.a)) {
            return ((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.c.getValue()).booleanValue();
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: ff.w2
            public final Object invoke() {
                return com.braze.managers.g0.b();
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String a(Object obj) {
        return "Automatically obtained Firebase Cloud Messaging token: " + obj;
    }
}
