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
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.M;
import kotlin.collections.U;
import lb.W0;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15127f = (int) TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15128g = (int) TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.events.d f15129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3 f15130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f15131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gb.a f15132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.braze.models.response.m f15133e;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public b3(Context context, String str, com.braze.events.d dVar) throws NoWhenBranchMatchedException {
        b3 b3Var;
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        kotlin.jvm.internal.t.f(dVar, "internalEventPublisher");
        this.f15129a = dVar;
        a3 a3Var = new a3(context, str);
        this.f15130b = a3Var;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f15131c = reentrantLock;
        this.f15132d = gb.g.b(false, 1, (Object) null);
        DataStoreKey dataStoreKey = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
        final String string = a3Var.readString(dataStoreKey, "");
        final String str2 = "41.0.0";
        if (kotlin.jvm.internal.t.a("41.0.0", string)) {
            b3Var = this;
        } else {
            b3Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b3Var, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.d1
                public final Object invoke() {
                    return b3.a(string, str2);
                }
            }, 6, (Object) null);
            a3Var.writeData(DataStoreKey.CONFIG_TIME, 0L);
            a3Var.writeData(dataStoreKey, "41.0.0");
        }
        com.braze.models.response.m mVar = new com.braze.models.response.m();
        mVar.f14888c = b3Var.e();
        mVar.f14887b = b3Var.f();
        mVar.f14889d = b3Var.g();
        mVar.f14886a = b3Var.i();
        mVar.f14896k = b3Var.r();
        mVar.f14890e = b3Var.t();
        mVar.f14891f = b3Var.s();
        mVar.f14892g = b3Var.q();
        mVar.f14894i = b3Var.I();
        mVar.f14893h = b3Var.J();
        mVar.f14895j = b3Var.E();
        mVar.f14897l = b3Var.G();
        mVar.f14898m = b3Var.H();
        mVar.f14899n = b3Var.m();
        mVar.f14900o = b3Var.L();
        mVar.f14901p = b3Var.u();
        mVar.f14905t = b3Var.F();
        mVar.f14906u = b3Var.D();
        mVar.f14902q = b3Var.K();
        mVar.f14903r = b3Var.o();
        mVar.f14904s = b3Var.n();
        mVar.f14907v = b3Var.v();
        mVar.f14910y = b3Var.l();
        mVar.f14908w = b3Var.k();
        mVar.f14909x = b3Var.j();
        mVar.f14911z = b3Var.M();
        mVar.f14878A = b3Var.y();
        mVar.f14880C = b3Var.A();
        mVar.f14881D = b3Var.B();
        mVar.f14882E = b3Var.C();
        mVar.f14879B = Long.valueOf(b3Var.z());
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar2 = b3Var.f15133e;
            Map mapW = (mVar2 == null || (mapW = mVar2.f14883F) == null) ? b3Var.w() : mapW;
            reentrantLock.unlock();
            mVar.f14883F = mapW;
            mVar.f14884G = b3Var.d();
            mVar.f14885H = b3Var.p();
            reentrantLock.lock();
            try {
                b3Var.f15133e = mVar;
                G g5 = G.a;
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
        long j5;
        long jLongValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                j5 = 0;
                Long l5 = this.f15130b.readLong(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES, 0L);
                if (l5 != null) {
                    jLongValue = l5.longValue();
                }
                return j5;
            }
            jLongValue = mVar.f14880C;
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long B() {
        long j5;
        long jLongValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                j5 = 0;
                Long l5 = this.f15130b.readLong(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS, 0L);
                if (l5 != null) {
                    jLongValue = l5.longValue();
                }
                return j5;
            }
            jLongValue = mVar.f14881D;
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long C() {
        long j5;
        long jLongValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                j5 = 0;
                Long l5 = this.f15130b.readLong(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES, 0L);
                if (l5 != null) {
                    jLongValue = l5.longValue();
                }
                return j5;
            }
            jLongValue = mVar.f14882E;
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean D() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14906u;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.DUST_SHOULD_BLOCK_CC_REFRESH, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean E() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14895j;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.CONTENT_CARDS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean F() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14905t;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.DUST_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean G() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14897l;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.EPHEMERAL_EVENTS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean H() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14898m;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.FEATURE_FLAGS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean I() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14894i;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.GEOFENCES_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean J() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14893h;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.GEOFENCES_ENABLED_SET, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean K() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14902q;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_ENABLED, Boolean.TRUE);
                zBooleanValue = bool != null ? bool.booleanValue() : true;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean L() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14900o;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.PUSH_MAX_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean M() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14911z;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.SDK_DEBUGGER_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void N() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.i1
            public final Object invoke() {
                return b3.O();
            }
        }, 6, (Object) null);
        if (this.f15132d.f()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.j1
                public final Object invoke() {
                    return b3.P();
                }
            }, 7, (Object) null);
            try {
                gb.a.a.b(this.f15132d, (Object) null, 1, (Object) null);
            } catch (IllegalStateException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.Y0
                    public final Object invoke() {
                        return b3.Q();
                    }
                }, 4, (Object) null);
            }
        }
    }

    public final boolean d() {
        boolean zBooleanValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                zBooleanValue = mVar.f14884G;
            } else {
                Boolean bool = this.f15130b.readBoolean(DataStoreKey.BANNERS_ENABLED, Boolean.FALSE);
                zBooleanValue = bool != null ? bool.booleanValue() : false;
            }
            return zBooleanValue;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set e() {
        Set setA;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null || (setA = mVar.f14888c) == null) {
                setA = a(DataStoreKey.BLOCKLISTED_ATTRIBUTES);
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set f() {
        Set setA;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null || (setA = mVar.f14887b) == null) {
                setA = a(DataStoreKey.BLOCKLISTED_EVENTS);
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set g() {
        Set setA;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null || (setA = mVar.f14889d) == null) {
                setA = a(DataStoreKey.BLOCKLISTED_PURCHASES);
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long i() {
        long j5;
        long jLongValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                j5 = 0;
                Long l5 = this.f15130b.readLong(DataStoreKey.CONFIG_TIME, 0L);
                if (l5 != null) {
                    jLongValue = l5.longValue();
                }
                return j5;
            }
            jLongValue = mVar.f14886a;
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int j() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                a3 a3Var = this.f15130b;
                DataStoreKey dataStoreKey = DataStoreKey.DEFAULT_REQUEST_BACKOFF_MAX_SLEEP_DURATION_MS;
                i5 = f15128g;
                Integer num = a3Var.readInt(dataStoreKey, Integer.valueOf(i5));
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14909x;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int k() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                a3 a3Var = this.f15130b;
                DataStoreKey dataStoreKey = DataStoreKey.DEFAULT_REQUEST_BACKOFF_MIN_SLEEP_DURATION_MS;
                i5 = f15127f;
                Integer num = a3Var.readInt(dataStoreKey, Integer.valueOf(i5));
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14908w;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int l() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = 3;
                Integer num = this.f15130b.readInt(DataStoreKey.DEFAULT_REQUEST_BACKOFF_SCALE_FACTOR, 3);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14910y;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int m() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = -1;
                Integer num = this.f15130b.readInt(DataStoreKey.FEATURE_FLAGS_RATE_REFRESH_RATE_LIMIT, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14899n;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int n() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = 30;
                Integer num = this.f15130b.readInt(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_CAPACITY, 30);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14904s;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int o() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = 30;
                Integer num = this.f15130b.readInt(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_REFILL_RATE, 30);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14903r;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int p() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = 0;
                Integer num = this.f15130b.readInt(DataStoreKey.MAX_BANNER_PLACEMENTS, 0);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14885H;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int q() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = -1;
                Integer num = this.f15130b.readInt(DataStoreKey.GEOFENCES_MAX_NUM_TO_REGISTER, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14892g;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long r() {
        long j5;
        long jLongValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                j5 = -1;
                Long l5 = this.f15130b.readLong(DataStoreKey.MESSAGING_SESSION_TIMEOUT, -1L);
                if (l5 != null) {
                    jLongValue = l5.longValue();
                }
                return j5;
            }
            jLongValue = mVar.f14896k;
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int s() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = -1;
                Integer num = this.f15130b.readInt(DataStoreKey.GEOFENCES_MIN_TIME_REPORT, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14891f;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int t() {
        int i5;
        int iIntValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                i5 = -1;
                Integer num = this.f15130b.readInt(DataStoreKey.GEOFENCES_MIN_TIME_REQUEST, -1);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                return i5;
            }
            iIntValue = mVar.f14890e;
            i5 = iIntValue;
            return i5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long u() {
        long j5;
        long jLongValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                j5 = 86400;
                Long l5 = this.f15130b.readLong(DataStoreKey.PUSH_MAX_REDELIVER_BUFFER, 86400L);
                if (l5 != null) {
                    jLongValue = l5.longValue();
                }
                return j5;
            }
            jLongValue = mVar.f14901p;
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long v() {
        long j5;
        long jLongValue;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null) {
                j5 = -1;
                Long l5 = this.f15130b.readLong(DataStoreKey.PUSH_MAX_REDELIVER_DEDUPE_BUFFER, -1L);
                if (l5 != null) {
                    jLongValue = l5.longValue();
                }
                return j5;
            }
            jLongValue = mVar.f14907v;
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final LinkedHashMap w() throws NoWhenBranchMatchedException {
        String str = "";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String string = this.f15130b.readString(DataStoreKey.GLOBAL_REQUEST_RATE_LIMIT_ENDPOINT_OVERRIDES, "");
            if (string != null) {
                str = string;
            }
            if (str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                kotlin.jvm.internal.t.e(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    com.braze.requests.m mVar = com.braze.requests.n.f15041b;
                    kotlin.jvm.internal.t.c(next);
                    com.braze.requests.n nVarA = mVar.a(next);
                    if (nVarA != null) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        linkedHashMap.put(nVarA, new com.braze.models.response.j(jSONObject2.getInt("capacity"), jSONObject2.getInt("refill")));
                    }
                }
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.e1
                public final Object invoke() {
                    return b3.x();
                }
            }, 4, (Object) null);
        }
        return linkedHashMap;
    }

    public final String y() {
        String string;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null || (string = mVar.f14878A) == null) {
                string = this.f15130b.readString(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE, null);
            }
            return string;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long z() {
        long j5;
        long jLongValue;
        Long l5;
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar == null || (l5 = mVar.f14879B) == null) {
                j5 = -1;
                Long l6 = this.f15130b.readLong(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME, -1L);
                if (l6 != null) {
                    jLongValue = l6.longValue();
                }
                return j5;
            }
            jLongValue = l5.longValue();
            j5 = jLongValue;
            return j5;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String b() {
        return "Attempting to acquire server config lock";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.models.response.m mVar) throws NoWhenBranchMatchedException {
        String strB;
        String strB2;
        kotlin.jvm.internal.t.f(mVar, "serverConfig");
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar2 = this.f15133e;
            this.f15133e = mVar;
            G g5 = G.a;
            reentrantLock.unlock();
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set set = mVar.f14887b;
                String strB3 = "[]";
                if (set != null) {
                    String key = DataStoreKey.BLOCKLISTED_EVENTS.getKey();
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    List listC1 = kotlin.collections.q.c1(set);
                    try {
                        mb.b.a aVar = mb.b.d;
                        aVar.d();
                        strB2 = aVar.b(new lb.f(W0.a), listC1);
                    } catch (Exception e5) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        strB2 = ((listC1 instanceof Map) || listC1 == null) ? "{}" : "[]";
                    }
                    linkedHashMap.put(key, strB2);
                }
                Set set2 = mVar.f14888c;
                if (set2 != null) {
                    String key2 = DataStoreKey.BLOCKLISTED_ATTRIBUTES.getKey();
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    List listC2 = kotlin.collections.q.c1(set2);
                    try {
                        mb.b.a aVar2 = mb.b.d;
                        aVar2.d();
                        strB = aVar2.b(new lb.f(W0.a), listC2);
                    } catch (Exception e6) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        strB = ((listC2 instanceof Map) || listC2 == null) ? "{}" : "[]";
                    }
                    linkedHashMap.put(key2, strB);
                }
                Set set3 = mVar.f14889d;
                if (set3 != null) {
                    String key3 = DataStoreKey.BLOCKLISTED_PURCHASES.getKey();
                    DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                    List listC3 = kotlin.collections.q.c1(set3);
                    try {
                        mb.b.a aVar3 = mb.b.d;
                        aVar3.d();
                        strB3 = aVar3.b(new lb.f(W0.a), listC3);
                    } catch (Exception e7) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.E, (Throwable) e7, false, (Ka.a) com.braze.support.i.f15367a, 4, (Object) null);
                        if ((listC3 instanceof Map) || listC3 == null) {
                            strB3 = "{}";
                        }
                    }
                    linkedHashMap.put(key3, strB3);
                }
                Map map = mVar.f14883F;
                if (map != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (com.braze.requests.n nVar : map.keySet()) {
                        com.braze.models.response.j jVar = (com.braze.models.response.j) map.get(nVar);
                        if (jVar != null) {
                            jSONObject.put(nVar.name(), new JSONObject().put("refill", jVar.f14875b).put("capacity", jVar.f14874a));
                        }
                    }
                    linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMIT_ENDPOINT_OVERRIDES.getKey(), jSONObject.toString());
                }
                linkedHashMap.put(DataStoreKey.CONFIG_TIME.getKey(), Long.valueOf(mVar.f14886a));
                linkedHashMap.put(DataStoreKey.EPHEMERAL_EVENTS_ENABLED.getKey(), Boolean.valueOf(mVar.f14897l));
                linkedHashMap.put(DataStoreKey.GEOFENCES_ENABLED_SET.getKey(), Boolean.valueOf(mVar.f14893h));
                linkedHashMap.put(DataStoreKey.GEOFENCES_ENABLED.getKey(), Boolean.valueOf(mVar.f14894i));
                linkedHashMap.put(DataStoreKey.GEOFENCES_MIN_TIME_REQUEST.getKey(), Integer.valueOf(mVar.f14890e));
                linkedHashMap.put(DataStoreKey.GEOFENCES_MIN_TIME_REPORT.getKey(), Integer.valueOf(mVar.f14891f));
                linkedHashMap.put(DataStoreKey.GEOFENCES_MAX_NUM_TO_REGISTER.getKey(), Integer.valueOf(mVar.f14892g));
                linkedHashMap.put(DataStoreKey.MESSAGING_SESSION_TIMEOUT.getKey(), Long.valueOf(mVar.f14896k));
                linkedHashMap.put(DataStoreKey.DUST_ENABLED.getKey(), Boolean.valueOf(mVar.f14905t));
                linkedHashMap.put(DataStoreKey.DUST_SHOULD_BLOCK_CC_REFRESH.getKey(), Boolean.valueOf(mVar.f14906u));
                linkedHashMap.put(DataStoreKey.CONTENT_CARDS_ENABLED.getKey(), Boolean.valueOf(mVar.f14895j));
                linkedHashMap.put(DataStoreKey.FEATURE_FLAGS_ENABLED.getKey(), Boolean.valueOf(mVar.f14898m));
                linkedHashMap.put(DataStoreKey.FEATURE_FLAGS_RATE_REFRESH_RATE_LIMIT.getKey(), Integer.valueOf(mVar.f14899n));
                linkedHashMap.put(DataStoreKey.PUSH_MAX_ENABLED.getKey(), Boolean.valueOf(mVar.f14900o));
                linkedHashMap.put(DataStoreKey.PUSH_MAX_REDELIVER_BUFFER.getKey(), Long.valueOf(mVar.f14901p));
                linkedHashMap.put(DataStoreKey.PUSH_MAX_REDELIVER_DEDUPE_BUFFER.getKey(), Long.valueOf(mVar.f14907v));
                linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_ENABLED.getKey(), Boolean.valueOf(mVar.f14902q));
                linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_CAPACITY.getKey(), Integer.valueOf(mVar.f14904s));
                linkedHashMap.put(DataStoreKey.GLOBAL_REQUEST_RATE_LIMITING_REFILL_RATE.getKey(), Integer.valueOf(mVar.f14903r));
                linkedHashMap.put(DataStoreKey.DEFAULT_REQUEST_BACKOFF_MIN_SLEEP_DURATION_MS.getKey(), Integer.valueOf(mVar.f14908w));
                linkedHashMap.put(DataStoreKey.DEFAULT_REQUEST_BACKOFF_MAX_SLEEP_DURATION_MS.getKey(), Integer.valueOf(mVar.f14909x));
                linkedHashMap.put(DataStoreKey.DEFAULT_REQUEST_BACKOFF_SCALE_FACTOR.getKey(), Integer.valueOf(mVar.f14910y));
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_ENABLED.getKey(), Boolean.valueOf(mVar.f14911z));
                Long l5 = mVar.f14879B;
                if (l5 != null) {
                    linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME.getKey(), Long.valueOf(l5.longValue()));
                }
                String str = mVar.f14878A;
                if (str != null) {
                    linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE.getKey(), str);
                }
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES.getKey(), Long.valueOf(mVar.f14880C));
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS.getKey(), Long.valueOf(mVar.f14881D));
                linkedHashMap.put(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES.getKey(), Long.valueOf(mVar.f14882E));
                linkedHashMap.put(DataStoreKey.BANNERS_ENABLED.getKey(), Boolean.valueOf(mVar.f14884G));
                linkedHashMap.put(DataStoreKey.MAX_BANNER_PLACEMENTS.getKey(), Integer.valueOf(mVar.f14885H));
                this.f15130b.batchUpdate(linkedHashMap, U.d());
            } catch (Exception e8) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e8, false, new Ka.a() { // from class: b3.X0
                    public final Object invoke() {
                        return b3.S();
                    }
                }, 4, (Object) null);
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.b1
                public final Object invoke() {
                    return b3.b(mVar);
                }
            }, 6, (Object) null);
            if (mVar2 != null) {
                if (mVar.f14886a > mVar2.f14886a) {
                    this.f15129a.b(new com.braze.events.internal.d(mVar2, mVar), com.braze.events.internal.d.class);
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.c1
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.managers.d1 d1Var) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(d1Var, "sdkDebugConfig");
        ReentrantLock reentrantLock = this.f15131c;
        reentrantLock.lock();
        try {
            com.braze.models.response.m mVar = this.f15133e;
            if (mVar != null) {
                mVar.f14911z = d1Var.f14582a;
            }
            if (mVar != null) {
                mVar.f14880C = d1Var.f14585d;
            }
            if (mVar != null) {
                mVar.f14881D = d1Var.f14586e;
            }
            if (mVar != null) {
                mVar.f14882E = d1Var.f14587f;
            }
            String str = d1Var.f14584c;
            if (str != null && mVar != null) {
                mVar.f14878A = str;
            }
            Long l5 = d1Var.f14583b;
            if (l5 != null) {
                long jLongValue = l5.longValue();
                com.braze.models.response.m mVar2 = this.f15133e;
                if (mVar2 != null) {
                    mVar2.f14879B = Long.valueOf(jLongValue);
                }
                G g5 = G.a;
            }
            reentrantLock.unlock();
            try {
                com.braze.models.response.m mVar3 = this.f15133e;
                if (mVar3 != null) {
                    Map<String, ? extends Object> mapL = M.l(new za.q[]{za.w.a(DataStoreKey.SDK_DEBUGGER_ENABLED.getKey(), Boolean.valueOf(mVar3.f14911z)), za.w.a(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_BYTES.getKey(), Long.valueOf(mVar3.f14880C)), za.w.a(DataStoreKey.SDK_DEBUGGER_FLUSH_INTERVAL_SECONDS.getKey(), Long.valueOf(mVar3.f14881D)), za.w.a(DataStoreKey.SDK_DEBUGGER_MAX_PAYLOAD_BYTES.getKey(), Long.valueOf(mVar3.f14882E))});
                    Long l6 = mVar3.f14879B;
                    if (l6 != null) {
                        mapL.put(DataStoreKey.SDK_DEBUGGER_EXPIRATION_TIME.getKey(), Long.valueOf(l6.longValue()));
                    }
                    String str2 = mVar3.f14878A;
                    if (str2 != null) {
                        mapL.put(DataStoreKey.SDK_DEBUGGER_AUTHORIZATION_CODE.getKey(), str2);
                    }
                    this.f15130b.batchUpdate(mapL, U.d());
                }
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.Z0
                    public final Object invoke() {
                        return b3.R();
                    }
                }, 4, (Object) null);
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: b3.a1
                public final Object invoke() {
                    return b3.a(this.f13302a);
                }
            }, 6, (Object) null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String a(b3 b3Var) {
        return "Finishing updating server config to " + b3Var.f15133e;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final za.q a() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: b3.g1
            public final Object invoke() {
                return b3.b();
            }
        }, 6, (Object) null);
        if (!gb.a.a.a(this.f15132d, (Object) null, 1, (Object) null)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: b3.h1
                public final Object invoke() {
                    return b3.c();
                }
            }, 6, (Object) null);
            return null;
        }
        return new za.q(Long.valueOf(i()), Boolean.valueOf(i() <= 0));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final HashSet a(DataStoreKey dataStoreKey) throws NoWhenBranchMatchedException {
        Iterable arrayList;
        List listK;
        try {
            a3 a3Var = this.f15130b;
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) null, false, (Ka.a) new h0(dataStoreKey), 12, (Object) null);
                arrayList = new ArrayList();
            } else {
                try {
                    Object data = a3Var.readData(dataStoreKey, "");
                    kotlin.jvm.internal.t.d(data, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) data;
                    if (Ua.s.i0(str)) {
                        arrayList = new ArrayList();
                    } else {
                        DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                        if (Ua.s.i0(str) || kotlin.jvm.internal.t.a(Ua.s.d1(str).toString(), "null")) {
                            listK = kotlin.collections.q.k();
                        } else {
                            try {
                                mb.b.a aVar = mb.b.d;
                                aVar.d();
                                listK = (List) aVar.a(new lb.f(W0.a), str);
                            } catch (Exception e5) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.E, (Throwable) e5, false, (Ka.a) new com.braze.support.e(str), 4, (Object) null);
                                listK = kotlin.collections.q.k();
                            }
                        }
                        arrayList = kotlin.collections.q.e1(listK);
                    }
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e6, false, (Ka.a) new i0(dataStoreKey), 8, (Object) null);
                    arrayList = new ArrayList();
                }
            }
            return kotlin.collections.q.a1(arrayList);
        } catch (Exception e7) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: b3.f1
                public final Object invoke() {
                    return b3.h();
                }
            }, 4, (Object) null);
            return new HashSet();
        }
    }
}
