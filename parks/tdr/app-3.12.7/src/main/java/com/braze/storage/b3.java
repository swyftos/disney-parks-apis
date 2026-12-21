package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.M;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p157lb.C4465f;
import p157lb.W0;
import p170mb.AbstractC4557b;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f24605f = (int) TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f24606g = (int) TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.events.d f24607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3 f24608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f24609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p091gb.a f24610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.braze.models.response.m f24611e;

    public b3(Context context, String apiKey, com.braze.events.d internalEventPublisher) {
        b3 b3Var;
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        C4448t.f(internalEventPublisher, "internalEventPublisher");
        this.f24607a = internalEventPublisher;
        a3 a3Var = new a3(context, apiKey);
        this.f24608b = a3Var;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f24609c = reentrantLock;
        this.f24610d = p091gb.g.b(false, 1, null);
        DataStoreKey dataStoreKey = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
        final String string = a3Var.readString(dataStoreKey, "");
        final String str = "41.0.0";
        if (C4448t.a("41.0.0", string)) {
            b3Var = this;
        } else {
            b3Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b3Var, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.d1
                @Override // Ka.a
                public final Object invoke() {
                    return b3.a(string, str);
                }
            }, 6, (Object) null);
            a3Var.writeData(DataStoreKey.CONFIG_TIME, 0L);
            a3Var.writeData(dataStoreKey, "41.0.0");
        }
        com.braze.models.response.m mVar = new com.braze.models.response.m();
        mVar.f24366c = b3Var.e();
        mVar.f24365b = b3Var.f();
        mVar.f24367d = b3Var.g();
        mVar.f24364a = b3Var.i();
        mVar.f24374k = b3Var.r();
        mVar.f24368e = b3Var.t();
        mVar.f24369f = b3Var.s();
        mVar.f24370g = b3Var.q();
        mVar.f24372i = b3Var.I();
        mVar.f24371h = b3Var.J();
        mVar.f24373j = b3Var.E();
        mVar.f24375l = b3Var.G();
        mVar.f24376m = b3Var.H();
        mVar.f24377n = b3Var.m();
        mVar.f24378o = b3Var.L();
        mVar.f24379p = b3Var.u();
        mVar.f24383t = b3Var.F();
        mVar.f24384u = b3Var.D();
        mVar.f24380q = b3Var.K();
        mVar.f24381r = b3Var.o();
        mVar.f24382s = b3Var.n();
        mVar.f24385v = b3Var.v();
        mVar.f24388y = b3Var.l();
        mVar.f24386w = b3Var.k();
        mVar.f24387x = b3Var.j();
        mVar.f24389z = b3Var.M();
        mVar.f24356A = b3Var.y();
        mVar.f24358C = b3Var.A();
        mVar.f24359D = b3Var.B();
        mVar.f24360E = b3Var.C();
        mVar.f24357B = Long.valueOf(b3Var.z());
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar2 = b3Var.f24611e;
            Map mapW = (mVar2 == null || (mapW = mVar2.f24361F) == null) ? b3Var.w() : mapW;
            reentrantLock.unlock();
            mVar.f24361F = mapW;
            mVar.f24362G = b3Var.d();
            mVar.f24363H = b3Var.p();
            reentrantLock.lock();
            try {
                b3Var.f24611e = mVar;
                G g10 = G.f62060a;
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String O() {
        return "Attempting to unlock server config info";
    }

    public static final String P() {
        return "Unlocking config info lock.";
    }

    public static final String Q() {
        return "Tried to unlock server config info when not locked.";
    }

    public static final String R() {
        return "Could not persist server config to DataStore.";
    }

    public static final String S() {
        return "Could not persist server config to DataStore.";
    }

    public static final String T() {
        return "Server config is older than previous config time. Not sending out ConfigChangeEvent.";
    }

    public static final String a(String str, String str2) {
        return "Detected SDK update from '" + str + "' -> '" + str2 + "'. Clearing config update time.";
    }

    public static final String b(com.braze.models.response.m mVar) {
        return "Finishing updating server config to " + mVar;
    }

    public static final String c() {
        return "Not allowing server config info unlock. Returning null.";
    }

    public static final String h() {
        return "Experienced exception retrieving blocklisted strings from local storage. Returning empty set.";
    }

    public static final String x() {
        return "Failed to parse endpoint override from storage";
    }

    public final long A() {
        long j10;
        long jLongValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                j10 = 0;
                Long l10 = this.f24608b.readLong(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES, 0L);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                }
                return j10;
            }
            jLongValue = mVar.f24358C;
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long B() {
        long j10;
        long jLongValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                j10 = 0;
                Long l10 = this.f24608b.readLong(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS, 0L);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                }
                return j10;
            }
            jLongValue = mVar.f24359D;
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long C() {
        long j10;
        long jLongValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                j10 = 0;
                Long l10 = this.f24608b.readLong(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES, 0L);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                }
                return j10;
            }
            jLongValue = mVar.f24360E;
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean D() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24384u;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.DUST_SHOULD_BLOCK_CC_REFRESH, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean E() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24373j;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.CONTENT_CARDS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean F() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24383t;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.DUST_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean G() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24375l;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.EPHEMERAL_EVENTS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean H() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24376m;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.FEATURE_FLAGS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean I() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24372i;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.GEOFENCES_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean J() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24371h;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.GEOFENCES_ENABLED_SET, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean K() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24380q;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_ENABLED, Boolean.TRUE);
                zBooleanValue = bool != null ? bool.booleanValue() : true;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean L() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24378o;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.PUSH_MAX_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean M() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24389z;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.SDK_DEBUGGER_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void N() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.i1
            @Override // Ka.a
            public final Object invoke() {
                return b3.O();
            }
        }, 6, (Object) null);
        if (this.f24610d.f()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.j1
                @Override // Ka.a
                public final Object invoke() {
                    return b3.P();
                }
            }, 7, (Object) null);
            try {
                p091gb.a.C0336a.b(this.f24610d, null, 1, null);
            } catch (IllegalStateException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.Y0
                    @Override // Ka.a
                    public final Object invoke() {
                        return b3.Q();
                    }
                }, 4, (Object) null);
            }
        }
    }

    public final boolean d() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                zBooleanValue = mVar.f24362G;
            } else {
                Boolean bool = this.f24608b.readBoolean(DataStoreKey.BANNERS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set e() {
        Set setA;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null || (setA = mVar.f24366c) == null) {
                setA = a(DataStoreKey.BLOCKLISTED_ATTRIBUTES);
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set f() {
        Set setA;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null || (setA = mVar.f24365b) == null) {
                setA = a(DataStoreKey.BLOCKLISTED_EVENTS);
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set g() {
        Set setA;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null || (setA = mVar.f24367d) == null) {
                setA = a(DataStoreKey.BLOCKLISTED_PURCHASES);
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long i() {
        long j10;
        long jLongValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                j10 = 0;
                Long l10 = this.f24608b.readLong(DataStoreKey.CONFIG_TIME, 0L);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                }
                return j10;
            }
            jLongValue = mVar.f24364a;
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int j() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                a3 a3Var = this.f24608b;
                DataStoreKey dataStoreKey = DataStoreKey.DEFAULT_REQUEST_BACKOFF_MAX_SLEEP_DURATION_MS;
                i10 = f24606g;
                Integer num = a3Var.readInt(dataStoreKey, Integer.valueOf(i10));
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24387x;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int k() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                a3 a3Var = this.f24608b;
                DataStoreKey dataStoreKey = DataStoreKey.DEFAULT_REQUEST_BACKOFF_MIN_SLEEP_DURATION_MS;
                i10 = f24605f;
                Integer num = a3Var.readInt(dataStoreKey, Integer.valueOf(i10));
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24386w;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int l() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = 3;
                Integer num = this.f24608b.readInt(DataStoreKey.DEFAULT_REQUEST_BACKOFF_SCALE_FACTOR, 3);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24388y;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int m() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = -1;
                Integer num = this.f24608b.readInt(DataStoreKey.FEATURE_FLAGS_RATE_REFRESH_RATE_LIMIT, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24377n;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int n() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = 30;
                Integer num = this.f24608b.readInt(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_CAPACITY, 30);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24382s;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int o() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = 30;
                Integer num = this.f24608b.readInt(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_REFILL_RATE, 30);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24381r;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int p() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = 0;
                Integer num = this.f24608b.readInt(DataStoreKey.MAX_BANNER_PLACEMENTS, 0);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24363H;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int q() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = -1;
                Integer num = this.f24608b.readInt(DataStoreKey.GEOFENCES_MAX_NUM_TO_REGISTER, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24370g;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long r() {
        long j10;
        long jLongValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                j10 = -1;
                Long l10 = this.f24608b.readLong(DataStoreKey.MESSAGING_SESSION_TIMEOUT, -1L);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                }
                return j10;
            }
            jLongValue = mVar.f24374k;
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int s() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = -1;
                Integer num = this.f24608b.readInt(DataStoreKey.GEOFENCES_MIN_TIME_REPORT, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24369f;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int t() {
        int i10;
        int iIntValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                i10 = -1;
                Integer num = this.f24608b.readInt(DataStoreKey.GEOFENCES_MIN_TIME_REQUEST, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i10;
            }
            iIntValue = mVar.f24368e;
            i10 = iIntValue;
            return i10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long u() {
        long j10;
        long jLongValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                j10 = 86400;
                Long l10 = this.f24608b.readLong(DataStoreKey.PUSH_MAX_REDELIVER_BUFFER, 86400L);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                }
                return j10;
            }
            jLongValue = mVar.f24379p;
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long v() {
        long j10;
        long jLongValue;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null) {
                j10 = -1;
                Long l10 = this.f24608b.readLong(DataStoreKey.PUSH_MAX_REDELIVER_DEDUPE_BUFFER, -1L);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                }
                return j10;
            }
            jLongValue = mVar.f24385v;
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final LinkedHashMap w() {
        String str = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String string = this.f24608b.readString(DataStoreKey.GLOBAL_REQUEST_RATE_LIMIT_ENDPOINT_OVERRIDES, "");
            if (string != null) {
                str = string;
            }
            if (str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                C4448t.e(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    com.braze.requests.m mVar = com.braze.requests.n.f24519b;
                    C4448t.c(next);
                    com.braze.requests.n nVarA = mVar.a(next);
                    if (nVarA != null) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        linkedHashMap.put(nVarA, new com.braze.models.response.j(jSONObject2.getInt("capacity"), jSONObject2.getInt("refill")));
                    }
                }
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.e1
                @Override // Ka.a
                public final Object invoke() {
                    return b3.x();
                }
            }, 4, (Object) null);
        }
        return linkedHashMap;
    }

    public final String y() {
        String string;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null || (string = mVar.f24356A) == null) {
                string = this.f24608b.readString(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE, null);
            }
            return string;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long z() {
        long j10;
        long jLongValue;
        Long l10;
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar == null || (l10 = mVar.f24357B) == null) {
                j10 = -1;
                Long l11 = this.f24608b.readLong(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME, -1L);
                if (l11 != null) {
                    jLongValue = l11.longValue();
                }
                return j10;
            }
            jLongValue = l10.longValue();
            j10 = jLongValue;
            return j10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String b() {
        return "Attempting to acquire server config lock";
    }

    public final void a(final com.braze.models.response.m serverConfig) {
        String strB;
        String strB2;
        C4448t.f(serverConfig, "serverConfig");
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            this.f24611e = serverConfig;
            G g10 = G.f62060a;
            reentrantLock.unlock();
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set set = serverConfig.f24365b;
                String strB3 = "[]";
                if (set != null) {
                    String key = DataStoreKey.BLOCKLISTED_EVENTS.getKey();
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    List listC1 = C4423q.c1(set);
                    try {
                        AbstractC4557b.Companion aVar = AbstractC4557b.INSTANCE;
                        aVar.getSerializersModule();
                        strB2 = aVar.b(new C4465f(W0.f47548a), listC1);
                    } catch (Exception e10) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                        strB2 = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                    }
                    linkedHashMap.put(key, strB2);
                }
                Set set2 = serverConfig.f24366c;
                if (set2 != null) {
                    String key2 = DataStoreKey.BLOCKLISTED_ATTRIBUTES.getKey();
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    List listC2 = C4423q.c1(set2);
                    try {
                        AbstractC4557b.Companion aVar2 = AbstractC4557b.INSTANCE;
                        aVar2.getSerializersModule();
                        strB = aVar2.b(new C4465f(W0.f47548a), listC2);
                    } catch (Exception e11) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                        strB = ((listC2 instanceof Map) || listC2 == null) ? "{}" : "[]";
                    }
                    linkedHashMap.put(key2, strB);
                }
                Set set3 = serverConfig.f24367d;
                if (set3 != null) {
                    String key3 = DataStoreKey.BLOCKLISTED_PURCHASES.getKey();
                    DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                    List listC3 = C4423q.c1(set3);
                    try {
                        AbstractC4557b.Companion aVar3 = AbstractC4557b.INSTANCE;
                        aVar3.getSerializersModule();
                        strB3 = aVar3.b(new C4465f(W0.f47548a), listC3);
                    } catch (Exception e12) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e12, false, (Ka.a) com.braze.support.i.f24845a, 4, (Object) null);
                        if ((listC3 instanceof Map) || listC3 == null) {
                            strB3 = "{}";
                        }
                    }
                    linkedHashMap.put(key3, strB3);
                }
                Map map = serverConfig.f24361F;
                if (map != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (com.braze.requests.n nVar : map.keySet()) {
                        com.braze.models.response.j jVar = (com.braze.models.response.j) map.get(nVar);
                        if (jVar != null) {
                            jSONObject.put(nVar.name(), new JSONObject().put("refill", jVar.f24353b).put("capacity", jVar.f24352a));
                        }
                    }
                    linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMIT_ENDPOINT_OVERRIDES.getKey(), jSONObject.toString());
                }
                linkedHashMap.put(DataStoreKey.CONFIG_TIME.getKey(), Long.valueOf(serverConfig.f24364a));
                linkedHashMap.put(DataStoreKey.EPHEMERAL_EVENTS_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24375l));
                linkedHashMap.put(DataStoreKey.GEOFENCES_ENABLED_SET.getKey(), Boolean.valueOf(serverConfig.f24371h));
                linkedHashMap.put(DataStoreKey.GEOFENCES_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24372i));
                linkedHashMap.put(DataStoreKey.GEOFENCES_MIN_TIME_REQUEST.getKey(), Integer.valueOf(serverConfig.f24368e));
                linkedHashMap.put(DataStoreKey.GEOFENCES_MIN_TIME_REPORT.getKey(), Integer.valueOf(serverConfig.f24369f));
                linkedHashMap.put(DataStoreKey.GEOFENCES_MAX_NUM_TO_REGISTER.getKey(), Integer.valueOf(serverConfig.f24370g));
                linkedHashMap.put(DataStoreKey.MESSAGING_SESSION_TIMEOUT.getKey(), Long.valueOf(serverConfig.f24374k));
                linkedHashMap.put(DataStoreKey.DUST_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24383t));
                linkedHashMap.put(DataStoreKey.DUST_SHOULD_BLOCK_CC_REFRESH.getKey(), Boolean.valueOf(serverConfig.f24384u));
                linkedHashMap.put(DataStoreKey.CONTENT_CARDS_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24373j));
                linkedHashMap.put(DataStoreKey.FEATURE_FLAGS_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24376m));
                linkedHashMap.put(DataStoreKey.FEATURE_FLAGS_RATE_REFRESH_RATE_LIMIT.getKey(), Integer.valueOf(serverConfig.f24377n));
                linkedHashMap.put(DataStoreKey.PUSH_MAX_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24378o));
                linkedHashMap.put(DataStoreKey.PUSH_MAX_REDELIVER_BUFFER.getKey(), Long.valueOf(serverConfig.f24379p));
                linkedHashMap.put(DataStoreKey.PUSH_MAX_REDELIVER_DEDUPE_BUFFER.getKey(), Long.valueOf(serverConfig.f24385v));
                linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24380q));
                linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_CAPACITY.getKey(), Integer.valueOf(serverConfig.f24382s));
                linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_REFILL_RATE.getKey(), Integer.valueOf(serverConfig.f24381r));
                linkedHashMap.put(DataStoreKey.DEFAULT_REQUEST_BACKOFF_MIN_SLEEP_DURATION_MS.getKey(), Integer.valueOf(serverConfig.f24386w));
                linkedHashMap.put(DataStoreKey.DEFAULT_REQUEST_BACKOFF_MAX_SLEEP_DURATION_MS.getKey(), Integer.valueOf(serverConfig.f24387x));
                linkedHashMap.put(DataStoreKey.DEFAULT_REQUEST_BACKOFF_SCALE_FACTOR.getKey(), Integer.valueOf(serverConfig.f24388y));
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24389z));
                Long l10 = serverConfig.f24357B;
                if (l10 != null) {
                    linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME.getKey(), Long.valueOf(l10.longValue()));
                }
                String str = serverConfig.f24356A;
                if (str != null) {
                    linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE.getKey(), str);
                }
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES.getKey(), Long.valueOf(serverConfig.f24358C));
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS.getKey(), Long.valueOf(serverConfig.f24359D));
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES.getKey(), Long.valueOf(serverConfig.f24360E));
                linkedHashMap.put(DataStoreKey.BANNERS_ENABLED.getKey(), Boolean.valueOf(serverConfig.f24362G));
                linkedHashMap.put(DataStoreKey.MAX_BANNER_PLACEMENTS.getKey(), Integer.valueOf(serverConfig.f24363H));
                this.f24608b.batchUpdate(linkedHashMap, U.d());
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e13, false, new Ka.a() { // from class: a3.X0
                    @Override // Ka.a
                    public final Object invoke() {
                        return b3.S();
                    }
                }, 4, (Object) null);
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.b1
                @Override // Ka.a
                public final Object invoke() {
                    return b3.b(serverConfig);
                }
            }, 6, (Object) null);
            if (mVar != null) {
                if (serverConfig.f24364a > mVar.f24364a) {
                    this.f24607a.b(new com.braze.events.internal.d(mVar, serverConfig), com.braze.events.internal.d.class);
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: a3.c1
                        @Override // Ka.a
                        public final Object invoke() {
                            return b3.T();
                        }
                    }, 7, (Object) null);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void a(com.braze.managers.d1 sdkDebugConfig) {
        C4448t.f(sdkDebugConfig, "sdkDebugConfig");
        ReentrantLock reentrantLock = this.f24609c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f24611e;
            if (mVar != null) {
                mVar.f24389z = sdkDebugConfig.f24060a;
            }
            if (mVar != null) {
                mVar.f24358C = sdkDebugConfig.f24063d;
            }
            if (mVar != null) {
                mVar.f24359D = sdkDebugConfig.f24064e;
            }
            if (mVar != null) {
                mVar.f24360E = sdkDebugConfig.f24065f;
            }
            String str = sdkDebugConfig.f24062c;
            if (str != null && mVar != null) {
                mVar.f24356A = str;
            }
            Long l10 = sdkDebugConfig.f24061b;
            if (l10 != null) {
                long jLongValue = l10.longValue();
                com.braze.models.response.m mVar2 = this.f24611e;
                if (mVar2 != null) {
                    mVar2.f24357B = Long.valueOf(jLongValue);
                }
                G g10 = G.f62060a;
            }
            reentrantLock.unlock();
            try {
                com.braze.models.response.m mVar3 = this.f24611e;
                if (mVar3 != null) {
                    Map<String, ? extends Object> mapL = M.l(p337za.w.a(DataStoreKey.SDK_DEBUGGER_ENABLED.getKey(), Boolean.valueOf(mVar3.f24389z)), p337za.w.a(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES.getKey(), Long.valueOf(mVar3.f24358C)), p337za.w.a(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS.getKey(), Long.valueOf(mVar3.f24359D)), p337za.w.a(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES.getKey(), Long.valueOf(mVar3.f24360E)));
                    Long l11 = mVar3.f24357B;
                    if (l11 != null) {
                        mapL.put(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME.getKey(), Long.valueOf(l11.longValue()));
                    }
                    String str2 = mVar3.f24356A;
                    if (str2 != null) {
                        mapL.put(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE.getKey(), str2);
                    }
                    this.f24608b.batchUpdate(mapL, U.d());
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.Z0
                    @Override // Ka.a
                    public final Object invoke() {
                        return b3.R();
                    }
                }, 4, (Object) null);
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: a3.a1
                @Override // Ka.a
                public final Object invoke() {
                    return b3.a(this.f14523a);
                }
            }, 6, (Object) null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String a(b3 b3Var) {
        return "Finishing updating server config to " + b3Var.f24611e;
    }

    public final p337za.q a() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: a3.g1
            @Override // Ka.a
            public final Object invoke() {
                return b3.b();
            }
        }, 6, (Object) null);
        if (!p091gb.a.C0336a.a(this.f24610d, null, 1, null)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: a3.h1
                @Override // Ka.a
                public final Object invoke() {
                    return b3.c();
                }
            }, 6, (Object) null);
            return null;
        }
        return new p337za.q(Long.valueOf(i()), Boolean.valueOf(i() <= 0));
    }

    public final HashSet a(DataStoreKey dataStoreKey) {
        Iterable arrayList;
        List listK;
        try {
            a3 a3Var = this.f24608b;
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
                arrayList = new ArrayList();
            } else {
                try {
                    Object data = a3Var.readData(dataStoreKey, "");
                    C4448t.d(data, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) data;
                    if (Ua.s.i0(str)) {
                        arrayList = new ArrayList();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        if (Ua.s.i0(str) || C4448t.a(Ua.s.d1(str).toString(), "null")) {
                            listK = C4423q.k();
                        } else {
                            try {
                                AbstractC4557b.Companion aVar = AbstractC4557b.INSTANCE;
                                aVar.getSerializersModule();
                                listK = (List) aVar.a(new C4465f(W0.f47548a), str);
                            } catch (Exception e10) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e10, false, (Ka.a) new com.braze.support.e(str), 4, (Object) null);
                                listK = C4423q.k();
                            }
                        }
                        arrayList = C4423q.e1(listK);
                    }
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e11, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                    arrayList = new ArrayList();
                }
            }
            return C4423q.a1(arrayList);
        } catch (Exception e12) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e12, false, new Ka.a() { // from class: a3.f1
                @Override // Ka.a
                public final Object invoke() {
                    return b3.h();
                }
            }, 4, (Object) null);
            return new HashSet();
        }
    }
}
