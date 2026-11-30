package com.braze.managers;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.SessionStateChangedEvent;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.IntentUtils;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class v {
    public static final String m = BrazeLogger.getBrazeLogTag((Class<?>) v.class);
    public static final long n;
    public static final long o;
    public final Context a;
    public final com.braze.storage.t0 b;
    public final com.braze.events.d c;
    public final com.braze.events.e d;
    public final AlarmManager e;
    public final int f;
    public final boolean g;
    public final ReentrantLock h;
    public final String i;
    public final t j;
    public f2 k;
    public com.braze.models.n l;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        n = timeUnit.toMillis(10L);
        o = timeUnit.toMillis(10L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public v(Context context, com.braze.storage.t0 t0Var, com.braze.events.d dVar, com.braze.events.e eVar, AlarmManager alarmManager, int i, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(t0Var, "sessionStorageManager");
        Intrinsics.checkNotNullParameter(dVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(eVar, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(alarmManager, "alarmManager");
        this.a = context;
        this.b = t0Var;
        this.c = dVar;
        this.d = eVar;
        this.e = alarmManager;
        this.f = i;
        this.g = z;
        this.h = new ReentrantLock();
        this.k = i2.b((f2) null, 1, (Object) null);
        t tVar = new t(this);
        this.j = tVar;
        String str = context.getPackageName() + ".intent.BRAZE_SESSION_SHOULD_SEAL";
        this.i = str;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(tVar, new IntentFilter(str), 2);
            } else {
                context.registerReceiver(tVar, new IntentFilter(str));
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.e7
                public final Object invoke() {
                    return com.braze.managers.v.a(this.a);
                }
            }, 4, (Object) null);
            this.j = null;
        }
    }

    public static final String a(v vVar) {
        return "Failed to register dynamic receiver for " + vVar.i;
    }

    public static final String b(com.braze.models.n nVar) {
        return "New session created with ID: " + nVar.e();
    }

    public static final String c(com.braze.models.n nVar) {
        return "Checking if this session needs to be sealed: " + nVar.e();
    }

    public static final String d(com.braze.models.n nVar) {
        return "Session [" + nVar.e() + "] being sealed because its end time is over the grace period. Session: " + nVar;
    }

    public static final String e(com.braze.models.n nVar) {
        return "Closed session with id " + nVar.e();
    }

    public static final String j() {
        return "Getting the stored open session";
    }

    public static final String m() {
        return "Failed to unregister session seal receiver.";
    }

    public final boolean f() {
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            i();
            final com.braze.models.n nVar = this.l;
            boolean z = true;
            if (nVar == null || nVar.d) {
                h();
                if (nVar != null && nVar.d) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.k7
                        public final Object invoke() {
                            return com.braze.managers.v.a(nVar);
                        }
                    }, 7, (Object) null);
                    this.b.a(nVar.a.b);
                }
            } else if (nVar.c != null) {
                nVar.c = null;
            } else {
                z = false;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final com.braze.models.q g() {
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            i();
            com.braze.models.n nVar = this.l;
            return nVar != null ? nVar.a : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h() throws NoWhenBranchMatchedException {
        final com.braze.models.n nVar = new com.braze.models.n();
        this.l = nVar;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.p7
            public final Object invoke() {
                return com.braze.managers.v.b(nVar);
            }
        }, 6, (Object) null);
        this.c.b(new com.braze.events.internal.y(nVar), com.braze.events.internal.y.class);
        ((com.braze.events.d) this.d).b(new SessionStateChangedEvent(nVar.a.b, SessionStateChangedEvent.ChangeType.SESSION_STARTED), SessionStateChangedEvent.class);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009a A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0007, B:5:0x000c, B:7:0x0023, B:11:0x0037, B:12:0x0039, B:14:0x003d, B:16:0x0050, B:18:0x0054, B:20:0x006b, B:25:0x0083, B:27:0x009a, B:29:0x009e, B:23:0x0079, B:30:0x00a7), top: B:35:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    public final void i() {
        com.braze.models.n nVar;
        com.braze.models.q qVar;
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            if (this.l == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.h7
                    public final Object invoke() {
                        return com.braze.managers.v.j();
                    }
                }, 7, (Object) null);
                com.braze.models.p pVarC = this.b.c();
                this.l = pVarC != null ? new com.braze.models.n(pVarC.a, pVarC.b, pVarC.d(), pVarC.d) : null;
            }
            final com.braze.models.n nVar2 = this.l;
            if (nVar2 != null) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.i7
                    public final Object invoke() {
                        return com.braze.managers.v.c(nVar2);
                    }
                }, 7, (Object) null);
                Double d = nVar2.c;
                if (d != null && !nVar2.d) {
                    double d2 = nVar2.b;
                    double dDoubleValue = d.doubleValue();
                    int i = this.f;
                    boolean z = this.g;
                    long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    long millis = timeUnit.toMillis(i);
                    if (z) {
                        if (timeUnit.toMillis((long) d2) + millis + o <= jNowInMilliseconds) {
                            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.j7
                                public final Object invoke() {
                                    return com.braze.managers.v.d(nVar2);
                                }
                            }, 6, (Object) null);
                            k();
                            com.braze.storage.t0 t0Var = this.b;
                            nVar = this.l;
                            if (nVar != null) {
                                qVar = nVar.a;
                            } else {
                                qVar = null;
                            }
                            t0Var.a(String.valueOf(qVar));
                            this.l = null;
                        }
                    } else if (timeUnit.toMillis((long) dDoubleValue) + millis <= jNowInMilliseconds) {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: ff.j7
                            public final Object invoke() {
                                return com.braze.managers.v.d(nVar2);
                            }
                        }, 6, (Object) null);
                        k();
                        com.braze.storage.t0 t0Var2 = this.b;
                        nVar = this.l;
                        if (nVar != null) {
                            qVar = nVar.a;
                        } else {
                            qVar = null;
                        }
                        t0Var2.a(String.valueOf(qVar));
                        this.l = null;
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void k() {
        com.braze.models.n nVar = this.l;
        if (nVar != null) {
            ReentrantLock reentrantLock = this.h;
            reentrantLock.lock();
            try {
                nVar.d = true;
                nVar.c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.b.a(nVar);
                this.c.b(new com.braze.events.internal.z(nVar), com.braze.events.internal.z.class);
                ((com.braze.events.d) this.d).b(new SessionStateChangedEvent(nVar.a.b, SessionStateChangedEvent.ChangeType.SESSION_ENDED), SessionStateChangedEvent.class);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l() throws NoWhenBranchMatchedException {
        try {
            t tVar = this.j;
            if (tVar != null) {
                this.a.unregisterReceiver(tVar);
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.o7
                public final Object invoke() {
                    return com.braze.managers.v.m();
                }
            }, 4, (Object) null);
        }
    }

    public final void n() {
        ReentrantLock reentrantLock = this.h;
        reentrantLock.lock();
        try {
            f();
            final com.braze.models.n nVar = this.l;
            if (nVar != null) {
                nVar.c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.b.a(nVar);
                f2.a.b(this.k, (CancellationException) null, 1, (Object) null);
                this.k = kotlinx.coroutines.i.d(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new u(this, null), 3, (Object) null);
                d();
                this.c.b(com.braze.events.internal.b0.a, com.braze.events.internal.b0.class);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.l7
                    public final Object invoke() {
                        return com.braze.managers.v.e(nVar);
                    }
                }, 7, (Object) null);
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String a(com.braze.models.n nVar) {
        return "Clearing completely dispatched sealed session " + nVar.e();
    }

    public static final String b() {
        return "Cancelling session seal alarm";
    }

    public static final String c() {
        return "Failed to cancel session seal alarm";
    }

    public static final String e() {
        return "Failed to create session seal alarm";
    }

    public static final String a(long j) {
        return "Creating a session seal alarm with a delay of " + j + " ms";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d() throws NoWhenBranchMatchedException {
        com.braze.models.n nVar = this.l;
        if (nVar != null) {
            int i = this.f;
            boolean z = this.g;
            Intrinsics.checkNotNullParameter(nVar, "mutableSession");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long millis = timeUnit.toMillis(i);
            if (z) {
                millis = Math.max(o, (timeUnit.toMillis((long) nVar.b) + millis) - DateTimeUtils.nowInMilliseconds());
            }
            final long j = millis;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.f7
                public final Object invoke() {
                    return com.braze.managers.v.a(j);
                }
            }, 7, (Object) null);
            try {
                Intent intent = new Intent(this.i);
                intent.putExtra("session_id", nVar.toString());
                this.e.set(1, DateTimeUtils.nowInMilliseconds() + j, PendingIntent.getBroadcast(this.a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.g7
                    public final Object invoke() {
                        return com.braze.managers.v.e();
                    }
                }, 4, (Object) null);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ff.m7
            public final Object invoke() {
                return com.braze.managers.v.b();
            }
        }, 7, (Object) null);
        try {
            Intent intent = new Intent(this.i);
            intent.putExtra("session_id", String.valueOf(this.l));
            this.e.cancel(PendingIntent.getBroadcast(this.a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ff.n7
                public final Object invoke() {
                    return com.braze.managers.v.c();
                }
            }, 4, (Object) null);
        }
    }
}
