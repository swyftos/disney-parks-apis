package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.models.response.m;
import com.braze.support.BrazeLogger;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class p1 {
    public static final int f = (int) TimeUnit.SECONDS.toMillis(10);
    public static final int g = (int) TimeUnit.MINUTES.toMillis(5);
    public final com.braze.events.d a;
    public final SharedPreferences b;
    public final ReentrantLock c;
    public final wo0.a d;
    public m e;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public p1(Context context, String str, com.braze.events.d dVar) throws NoWhenBranchMatchedException {
        p1 p1Var;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "apiKey");
        Intrinsics.checkNotNullParameter(dVar, "internalEventPublisher");
        this.a = dVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences(m1.a(str), 0);
        this.b = sharedPreferences;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.c = reentrantLock;
        this.d = wo0.g.b(false, 1, (Object) null);
        final String string = sharedPreferences.getString("last_accessed_sdk_version", ResidentOffersDataFactory.EMPTY_STRING);
        final String str2 = "40.0.2";
        if (Intrinsics.areEqual("40.0.2", string)) {
            p1Var = this;
        } else {
            p1Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) p1Var, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.x3
                public final Object invoke() {
                    return com.braze.storage.p1.a(string, str2);
                }
            }, 6, (Object) null);
            sharedPreferences.edit().putLong("config_time", 0L).putString("last_accessed_sdk_version", "40.0.2").apply();
        }
        m mVar = new m();
        mVar.c = p1Var.e();
        mVar.b = p1Var.f();
        mVar.d = p1Var.g();
        mVar.a = p1Var.i();
        mVar.k = p1Var.r();
        mVar.e = p1Var.t();
        mVar.f = p1Var.s();
        mVar.g = p1Var.q();
        mVar.i = p1Var.H();
        mVar.h = p1Var.I();
        mVar.j = p1Var.D();
        mVar.l = p1Var.F();
        mVar.m = p1Var.G();
        mVar.n = p1Var.m();
        mVar.o = p1Var.K();
        mVar.p = p1Var.u();
        mVar.t = p1Var.E();
        mVar.q = p1Var.J();
        mVar.r = p1Var.o();
        mVar.s = p1Var.n();
        mVar.u = p1Var.v();
        mVar.x = p1Var.l();
        mVar.v = p1Var.k();
        mVar.w = p1Var.j();
        mVar.y = p1Var.L();
        mVar.z = p1Var.y();
        mVar.B = p1Var.A();
        mVar.C = p1Var.B();
        mVar.D = p1Var.C();
        mVar.A = Long.valueOf(p1Var.z());
        reentrantLock.lock();
        try {
            m mVar2 = p1Var.e;
            Map mapW = (mVar2 == null || (mapW = mVar2.E) == null) ? p1Var.w() : mapW;
            reentrantLock.unlock();
            mVar.E = mapW;
            mVar.F = p1Var.d();
            mVar.G = p1Var.p();
            reentrantLock.lock();
            try {
                p1Var.e = mVar;
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String N() {
        return "Attempting to unlock server config info";
    }

    public static final String O() {
        return "Unlocking config info lock.";
    }

    public static final String P() {
        return "Tried to unlock server config info when not locked.";
    }

    public static final String Q() {
        return "Could not persist server config to shared preferences.";
    }

    public static final String R() {
        return "Could not persist server config to shared preferences.";
    }

    public static final String S() {
        return "Server config is older than previous config time. Not sending out ConfigChangeEvent.";
    }

    public static final String a(String str, String str2) {
        return "Detected SDK update from '" + str + "' -> '" + str2 + "'. Clearing config update time.";
    }

    public static final String b(m mVar) {
        return "Finishing updating server config to " + mVar;
    }

    public static final String c() {
        return "Not allowing server config info unlock. Returning null.";
    }

    public static final String h() {
        return "Experienced exception retrieving blocklisted strings from local storage. Returning null.";
    }

    public static final String x() {
        return "Failed to parse endpoint override from storage";
    }

    public final long A() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.B : this.b.getLong("sdk_debugger_flush_interval_bytes", 0L);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long B() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.C : this.b.getLong("sdk_debugger_flush_interval_seconds", 0L);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long C() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.D : this.b.getLong("sdk_debugger_max_payload_bytes", 0L);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean D() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.j : this.b.getBoolean("content_cards_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean E() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.t : this.b.getBoolean("dust_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean F() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.l : this.b.getBoolean("ephemeral_events_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean G() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.m : this.b.getBoolean("feature_flags_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean H() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.i : this.b.getBoolean("geofences_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean I() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.h : this.b.getBoolean("geofences_enabled_set", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean J() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.q : this.b.getBoolean("global_req_rate_limit_enabled", true);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean K() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.o : this.b.getBoolean("push_max_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean L() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.y : this.b.getBoolean("sdk_debugger_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void M() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.q3
            public final Object invoke() {
                return com.braze.storage.p1.N();
            }
        }, 6, (Object) null);
        if (this.d.n()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.r3
                public final Object invoke() {
                    return com.braze.storage.p1.O();
                }
            }, 7, (Object) null);
            try {
                wo0.a.a.c(this.d, (Object) null, 1, (Object) null);
            } catch (IllegalStateException e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.s3
                    public final Object invoke() {
                        return com.braze.storage.p1.P();
                    }
                }, 4, (Object) null);
            }
        }
    }

    public final boolean d() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.F : this.b.getBoolean("banners_enabled", false);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set e() {
        Set setA;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            if (mVar == null || (setA = mVar.c) == null) {
                setA = a("blacklisted_attributes");
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set f() {
        Set setA;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            if (mVar == null || (setA = mVar.b) == null) {
                setA = a("blacklisted_events");
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Set g() {
        Set setA;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            if (mVar == null || (setA = mVar.d) == null) {
                setA = a("blacklisted_purchases");
            }
            return setA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long i() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.a : this.b.getLong("config_time", 0L);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int j() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.w : this.b.getInt("default_backoff_max_sleep_duration_ms", g);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int k() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.v : this.b.getInt("default_backoff_min_sleep_duration__ms", f);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int l() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.x : this.b.getInt("default_backoff_scale_factor", 3);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int m() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.n : this.b.getInt("feature_flags_refresh_rate_limit", -1);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int n() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.s : this.b.getInt("global_req_rate_capacity", 30);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int o() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.r : this.b.getInt("global_req_rate_refill_rate", 30);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int p() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.G : this.b.getInt("max_banner_placements", 0);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int q() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.g : this.b.getInt("geofences_max_num_to_register", -1);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long r() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.k : this.b.getLong("messaging_session_timeout", -1L);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int s() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.f : this.b.getInt("geofences_min_time_since_last_report", -1);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int t() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.e : this.b.getInt("geofences_min_time_since_last_request", -1);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long u() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.p : this.b.getLong("push_max_redeliver_buffer", 86400L);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long v() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return mVar != null ? mVar.u : this.b.getLong("push_max_redeliver_dedupe_buffer", -1L);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final LinkedHashMap w() throws NoWhenBranchMatchedException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String string = this.b.getString("global_req_rate_limit_endpoint_overrides", ResidentOffersDataFactory.EMPTY_STRING);
            if (string != null && string.length() != 0) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    com.braze.requests.l lVar = com.braze.requests.m.b;
                    Intrinsics.checkNotNull(next);
                    com.braze.requests.m mVarA = lVar.a(next);
                    if (mVarA != null) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        linkedHashMap.put(mVarA, new com.braze.models.response.j(jSONObject2.getInt("capacity"), jSONObject2.getInt("refill")));
                    }
                }
            }
            return linkedHashMap;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.z3
                public final Object invoke() {
                    return com.braze.storage.p1.x();
                }
            }, 4, (Object) null);
            return linkedHashMap;
        }
    }

    public final String y() {
        String string;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            if (mVar == null || (string = mVar.z) == null) {
                string = this.b.getString("sdk_debugger_authorization_code", null);
            }
            return string;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long z() {
        Long l;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            return (mVar == null || (l = mVar.A) == null) ? this.b.getLong("sdk_debugger_expiration_time", -1L) : l.longValue();
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String b() {
        return "Attempting to acquire server config lock";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final m mVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mVar, "serverConfig");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar2 = this.e;
            this.e = mVar;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            try {
                SharedPreferences.Editor editorEdit = this.b.edit();
                Set set = mVar.b;
                if (set != null) {
                    editorEdit.putString("blacklisted_events", JSONArrayInstrumentation.toString(new JSONArray((Collection) set)));
                }
                Set set2 = mVar.c;
                if (set2 != null) {
                    editorEdit.putString("blacklisted_attributes", JSONArrayInstrumentation.toString(new JSONArray((Collection) set2)));
                }
                Set set3 = mVar.d;
                if (set3 != null) {
                    editorEdit.putString("blacklisted_purchases", JSONArrayInstrumentation.toString(new JSONArray((Collection) set3)));
                }
                Map map = mVar.E;
                if (map != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (com.braze.requests.m mVar3 : map.keySet()) {
                        com.braze.models.response.j jVar = (com.braze.models.response.j) map.get(mVar3);
                        if (jVar != null) {
                            jSONObject.put(mVar3.name(), new JSONObject().put("refill", jVar.b).put("capacity", jVar.a));
                        }
                    }
                    editorEdit.putString("global_req_rate_limit_endpoint_overrides", JSONObjectInstrumentation.toString(jSONObject));
                }
                editorEdit.putLong("config_time", mVar.a).putInt("geofences_min_time_since_last_request", mVar.e).putInt("geofences_min_time_since_last_report", mVar.f).putInt("geofences_max_num_to_register", mVar.g).putBoolean("geofences_enabled", mVar.i).putBoolean("geofences_enabled_set", mVar.h).putLong("messaging_session_timeout", mVar.k).putBoolean("ephemeral_events_enabled", mVar.l).putBoolean("feature_flags_enabled", mVar.m).putInt("feature_flags_refresh_rate_limit", mVar.n).putBoolean("content_cards_enabled", mVar.j).putBoolean("push_max_enabled", mVar.o).putLong("push_max_redeliver_buffer", mVar.p).putBoolean("dust_enabled", mVar.t).putBoolean("global_req_rate_limit_enabled", mVar.q).putInt("global_req_rate_capacity", mVar.s).putInt("global_req_rate_refill_rate", mVar.r).putLong("push_max_redeliver_dedupe_buffer", mVar.u).putInt("default_backoff_scale_factor", mVar.x).putInt("default_backoff_min_sleep_duration__ms", mVar.v).putInt("default_backoff_max_sleep_duration_ms", mVar.w).putBoolean("sdk_debugger_enabled", mVar.y).putString("sdk_debugger_authorization_code", mVar.z).putLong("sdk_debugger_flush_interval_bytes", mVar.B).putLong("sdk_debugger_flush_interval_seconds", mVar.C).putLong("sdk_debugger_max_payload_bytes", mVar.D).putBoolean("banners_enabled", mVar.F).putInt("max_banner_placements", mVar.G);
                Long l = mVar.A;
                if (l != null) {
                    editorEdit.putLong("sdk_debugger_expiration_time", l.longValue());
                }
                editorEdit.apply();
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.p3
                    public final Object invoke() {
                        return com.braze.storage.p1.R();
                    }
                }, 4, (Object) null);
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.t3
                public final Object invoke() {
                    return com.braze.storage.p1.b(mVar);
                }
            }, 6, (Object) null);
            if (mVar2 != null) {
                if (mVar.a > mVar2.a) {
                    this.a.b(new com.braze.events.internal.d(mVar2, mVar), com.braze.events.internal.d.class);
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.u3
                        public final Object invoke() {
                            return com.braze.storage.p1.S();
                        }
                    }, 7, (Object) null);
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.managers.y0 y0Var) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(y0Var, "sdkDebugConfig");
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            m mVar = this.e;
            if (mVar != null) {
                mVar.y = y0Var.a;
            }
            if (mVar != null) {
                mVar.B = y0Var.d;
            }
            if (mVar != null) {
                mVar.C = y0Var.e;
            }
            if (mVar != null) {
                mVar.D = y0Var.f;
            }
            String str = y0Var.c;
            if (str != null && mVar != null) {
                mVar.z = str;
            }
            Long l = y0Var.b;
            if (l != null) {
                long jLongValue = l.longValue();
                m mVar2 = this.e;
                if (mVar2 != null) {
                    mVar2.A = Long.valueOf(jLongValue);
                }
                Unit unit = Unit.INSTANCE;
            }
            reentrantLock.unlock();
            try {
                m mVar3 = this.e;
                if (mVar3 != null) {
                    SharedPreferences.Editor editorEdit = this.b.edit();
                    editorEdit.putBoolean("sdk_debugger_enabled", mVar3.y).putString("sdk_debugger_authorization_code", mVar3.z).putLong("sdk_debugger_flush_interval_bytes", mVar3.B).putLong("sdk_debugger_flush_interval_seconds", mVar3.C).putLong("sdk_debugger_max_payload_bytes", mVar3.D);
                    Long l2 = mVar3.A;
                    if (l2 != null) {
                        editorEdit.putLong("sdk_debugger_expiration_time", l2.longValue());
                    }
                    editorEdit.apply();
                }
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.a4
                    public final Object invoke() {
                        return com.braze.storage.p1.Q();
                    }
                }, 4, (Object) null);
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: ag.b4
                public final Object invoke() {
                    return com.braze.storage.p1.a(this.a);
                }
            }, 6, (Object) null);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String a(p1 p1Var) {
        return "Finishing updating server config to " + p1Var.e;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Pair a() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: ag.v3
            public final Object invoke() {
                return com.braze.storage.p1.b();
            }
        }, 6, (Object) null);
        if (!wo0.a.a.b(this.d, (Object) null, 1, (Object) null)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: ag.w3
                public final Object invoke() {
                    return com.braze.storage.p1.c();
                }
            }, 6, (Object) null);
            return null;
        }
        return new Pair(Long.valueOf(i()), Boolean.valueOf(i() <= 0));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final HashSet a(String str) throws NoWhenBranchMatchedException {
        try {
            String string = this.b.getString(str, ResidentOffersDataFactory.EMPTY_STRING);
            HashSet hashSet = new HashSet();
            if (string != null && !StringsKt.isBlank(string)) {
                JSONArray jSONArray = new JSONArray(string);
                Iterator it = SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(RangesKt.until(0, jSONArray.length())), new n1(jSONArray)), new o1(jSONArray)).iterator();
                while (it.hasNext()) {
                    hashSet.add((String) it.next());
                }
            }
            return hashSet;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.y3
                public final Object invoke() {
                    return com.braze.storage.p1.h();
                }
            }, 4, (Object) null);
            return new HashSet();
        }
    }
}
