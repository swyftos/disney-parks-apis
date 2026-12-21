package com.braze.models.response;

import Ua.s;
import com.braze.managers.d1;
import com.braze.managers.h1;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f24356A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Long f24357B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f24358C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f24359D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f24360E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Map f24361F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f24362G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f24363H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set f24365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f24366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f24367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f24372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f24374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f24375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f24376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f24377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f24378o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f24379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f24380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f24381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f24382s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f24383t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f24384u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f24385v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f24386w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f24387x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f24388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f24389z;

    public m() {
        int i10 = b3.f24605f;
        int i11 = b3.f24606g;
        this.f24364a = 0L;
        this.f24365b = null;
        this.f24366c = null;
        this.f24367d = null;
        this.f24368e = -1;
        this.f24369f = -1;
        this.f24370g = -1;
        this.f24371h = false;
        this.f24372i = false;
        this.f24373j = false;
        this.f24374k = -1L;
        this.f24375l = false;
        this.f24376m = false;
        this.f24377n = -1;
        this.f24378o = false;
        this.f24379p = 86400L;
        this.f24380q = true;
        this.f24381r = 30;
        this.f24382s = 30;
        this.f24383t = false;
        this.f24384u = false;
        this.f24385v = -1L;
        this.f24386w = i10;
        this.f24387x = i11;
        this.f24388y = 3;
        this.f24389z = false;
        this.f24356A = null;
        this.f24357B = null;
        this.f24358C = 0L;
        this.f24359D = 0L;
        this.f24360E = 0L;
        this.f24361F = null;
        this.f24362G = false;
        this.f24363H = 0;
    }

    public static final String g() {
        return "Caught error parsing global rate limit config.";
    }

    public static final String k(JSONObject jSONObject) {
        return "sdkDebuggerObject contains invalid values. Disabling SDK debugging. " + jSONObject;
    }

    public final void a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("banners");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f24362G = jSONObjectOptJSONObject.getBoolean("enabled");
                int i10 = jSONObjectOptJSONObject.getInt("max_placements");
                this.f24363H = i10;
                if (!this.f24362G || i10 > 0) {
                    return;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: T2.m
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.models.response.m.a(this.f11287a);
                        }
                    }, 7, (Object) null);
                }
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.n
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.m.a();
                    }
                }, 4, (Object) null);
            }
            this.f24362G = false;
            this.f24363H = 0;
        }
    }

    public final void b(JSONObject jSONObject) {
        m mVar;
        boolean z10;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content_cards");
        if (jSONObjectOptJSONObject != null) {
            try {
                z10 = jSONObjectOptJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e10) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.k
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.m.b();
                    }
                }, 4, (Object) null);
                z10 = false;
            }
            mVar.f24373j = z10;
        }
    }

    public final void c(JSONObject jSONObject) {
        m mVar;
        boolean z10;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dust");
        if (jSONObjectOptJSONObject != null) {
            try {
                z10 = jSONObjectOptJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e10) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.l
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.m.c();
                    }
                }, 4, (Object) null);
                z10 = false;
            }
            mVar.f24383t = z10;
            mVar.f24384u = jSONObjectOptJSONObject.optBoolean("should_block_cc_refresh", false);
        }
    }

    public final void d(JSONObject jSONObject) {
        m mVar;
        boolean z10;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ephemeral_events");
        if (jSONObjectOptJSONObject != null) {
            try {
                z10 = jSONObjectOptJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e10) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.f
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.m.d();
                    }
                }, 4, (Object) null);
                z10 = false;
            }
            mVar.f24375l = z10;
        }
    }

    public final void e(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feature_flags");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f24376m = jSONObjectOptJSONObject.optBoolean("enabled");
                this.f24377n = jSONObjectOptJSONObject.getInt("refresh_rate_limit");
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.j
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.m.e();
                    }
                }, 4, (Object) null);
                this.f24376m = false;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f24364a == mVar.f24364a && C4448t.a(this.f24365b, mVar.f24365b) && C4448t.a(this.f24366c, mVar.f24366c) && C4448t.a(this.f24367d, mVar.f24367d) && this.f24368e == mVar.f24368e && this.f24369f == mVar.f24369f && this.f24370g == mVar.f24370g && this.f24371h == mVar.f24371h && this.f24372i == mVar.f24372i && this.f24373j == mVar.f24373j && this.f24374k == mVar.f24374k && this.f24375l == mVar.f24375l && this.f24376m == mVar.f24376m && this.f24377n == mVar.f24377n && this.f24378o == mVar.f24378o && this.f24379p == mVar.f24379p && this.f24380q == mVar.f24380q && this.f24381r == mVar.f24381r && this.f24382s == mVar.f24382s && this.f24383t == mVar.f24383t && this.f24384u == mVar.f24384u && this.f24385v == mVar.f24385v && this.f24386w == mVar.f24386w && this.f24387x == mVar.f24387x && this.f24388y == mVar.f24388y && this.f24389z == mVar.f24389z && C4448t.a(this.f24356A, mVar.f24356A) && C4448t.a(this.f24357B, mVar.f24357B) && this.f24358C == mVar.f24358C && this.f24359D == mVar.f24359D && this.f24360E == mVar.f24360E && C4448t.a(this.f24361F, mVar.f24361F) && this.f24362G == mVar.f24362G && this.f24363H == mVar.f24363H;
    }

    public final void f(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("geofences");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f24368e = jSONObjectOptJSONObject.getInt("min_time_since_last_request");
                this.f24369f = jSONObjectOptJSONObject.getInt("min_time_since_last_report");
                this.f24372i = jSONObjectOptJSONObject.getBoolean("enabled");
                this.f24371h = true;
                this.f24370g = jSONObjectOptJSONObject.optInt("max_num_to_register", 20);
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.i
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.m.f();
                    }
                }, 4, (Object) null);
                this.f24368e = -1;
                this.f24369f = -1;
                this.f24370g = -1;
                this.f24372i = false;
                this.f24371h = false;
            }
        }
    }

    public final void h(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("global_request_rate_limit");
            if (jSONObjectOptJSONObject != null) {
                if (!jSONObjectOptJSONObject.getBoolean("enabled")) {
                    this.f24380q = false;
                    return;
                }
                int i10 = jSONObjectOptJSONObject.getInt("refill_rate");
                int i11 = jSONObjectOptJSONObject.getInt("capacity");
                if (i11 < 10) {
                    this.f24380q = false;
                } else {
                    if (i10 <= 0) {
                        return;
                    }
                    this.f24380q = true;
                    this.f24382s = i11;
                    this.f24381r = i10;
                    g(jSONObjectOptJSONObject);
                }
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.o
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.response.m.g();
                }
            }, 4, (Object) null);
            this.f24380q = false;
            this.f24361F = null;
        }
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f24364a) * 31;
        Set set = this.f24365b;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Set set2 = this.f24366c;
        int iHashCode3 = (iHashCode2 + (set2 == null ? 0 : set2.hashCode())) * 31;
        Set set3 = this.f24367d;
        int iHashCode4 = (Boolean.hashCode(this.f24389z) + ((Integer.hashCode(this.f24388y) + ((Integer.hashCode(this.f24387x) + ((Integer.hashCode(this.f24386w) + ((Long.hashCode(this.f24385v) + ((Boolean.hashCode(this.f24384u) + ((Boolean.hashCode(this.f24383t) + ((Integer.hashCode(this.f24382s) + ((Integer.hashCode(this.f24381r) + ((Boolean.hashCode(this.f24380q) + ((Long.hashCode(this.f24379p) + ((Boolean.hashCode(this.f24378o) + ((Integer.hashCode(this.f24377n) + ((Boolean.hashCode(this.f24376m) + ((Boolean.hashCode(this.f24375l) + ((Long.hashCode(this.f24374k) + ((Boolean.hashCode(this.f24373j) + ((Boolean.hashCode(this.f24372i) + ((Boolean.hashCode(this.f24371h) + ((Integer.hashCode(this.f24370g) + ((Integer.hashCode(this.f24369f) + ((Integer.hashCode(this.f24368e) + ((iHashCode3 + (set3 == null ? 0 : set3.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f24356A;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Long l10 = this.f24357B;
        int iHashCode6 = (Long.hashCode(this.f24360E) + ((Long.hashCode(this.f24359D) + ((Long.hashCode(this.f24358C) + ((iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31)) * 31)) * 31)) * 31;
        Map map = this.f24361F;
        int iHashCode7 = map != null ? map.hashCode() : 0;
        return Integer.hashCode(this.f24363H) + ((Boolean.hashCode(this.f24362G) + ((iHashCode6 + iHashCode7) * 31)) * 31);
    }

    public final void i(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("push_max");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f24378o = jSONObjectOptJSONObject.optBoolean("enabled");
                this.f24379p = jSONObjectOptJSONObject.optLong("redeliver_buffer", 86400L);
                this.f24385v = jSONObjectOptJSONObject.optLong("redeliver_dedupe_buffer", -1L);
            } catch (JSONException e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.h
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.m.h();
                    }
                }, 4, (Object) null);
                this.f24378o = false;
                this.f24379p = 0L;
                this.f24385v = -1L;
            }
        }
    }

    public final void j(JSONObject jSONObject) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_debugger");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        try {
            d1 d1VarA = h1.f24085k.a(jSONObjectOptJSONObject, false);
            if (d1VarA.f24060a) {
                this.f24389z = true;
                this.f24356A = d1VarA.f24062c;
                Long l10 = d1VarA.f24061b;
                if (l10 != null) {
                    this.f24357B = Long.valueOf(l10.longValue());
                }
                this.f24358C = d1VarA.f24063d;
                this.f24359D = d1VarA.f24064e;
                this.f24360E = d1VarA.f24065f;
            }
            String str = this.f24356A;
            if (str != null && !s.i0(str) && this.f24358C > 0 && this.f24359D > 0 && this.f24360E > 0) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: T2.e
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.response.m.k(jSONObjectOptJSONObject);
                }
            }, 7, (Object) null);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: T2.g
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.response.m.i();
                }
            }, 4, (Object) null);
        }
        this.f24389z = false;
        this.f24356A = null;
        this.f24358C = 0L;
        this.f24359D = 0L;
        this.f24360E = 0L;
    }

    public final String toString() {
        return "ServerConfig(configTime=" + this.f24364a + ", blocklistedEvents=" + this.f24365b + ", blocklistedAttributes=" + this.f24366c + ", blocklistedPurchases=" + this.f24367d + ", minTimeSinceLastRequest=" + this.f24368e + ", minTimeSinceLastReport=" + this.f24369f + ", maxNumToRegister=" + this.f24370g + ", geofencesEnabledSet=" + this.f24371h + ", geofencesEnabled=" + this.f24372i + ", isContentCardsFeatureEnabled=" + this.f24373j + ", messagingSessionTimeout=" + this.f24374k + ", ephemeralEventsEnabled=" + this.f24375l + ", featureFlagsEnabled=" + this.f24376m + ", featureFlagsRefreshRateLimit=" + this.f24377n + ", pushMaxEnabled=" + this.f24378o + ", pushMaxRedeliverBuffer=" + this.f24379p + ", globalRequestRateLimitEnabled=" + this.f24380q + ", globalRequestRateLimitBucketRefillRate=" + this.f24381r + ", globalRequestRateLimitBucketCapacity=" + this.f24382s + ", isDustFeatureEnabled=" + this.f24383t + ", dustShouldBlockCcRefresh=" + this.f24384u + ", pushMaxRedeliverDedupeBuffer=" + this.f24385v + ", defaultBackoffMinSleepMs=" + this.f24386w + ", defaultBackoffMaxSleepMs=" + this.f24387x + ", defaultBackoffScaleFactor=" + this.f24388y + ", sdkDebuggerEnabled=" + this.f24389z + ", sdkDebuggerAuthCode=" + this.f24356A + ", sdkDebuggerExpirationTime=" + this.f24357B + ", sdkDebuggerFlushIntervalBytes=" + this.f24358C + ", sdkDebuggerFlushIntervalSeconds=" + this.f24359D + ", sdkDebuggerMaxPayloadBytes=" + this.f24360E + ", globalRequestRateLimitOverrides=" + this.f24361F + ", bannersEnabled=" + this.f24362G + ", maxBannerPlacements=" + this.f24363H + ")";
    }

    public final void g(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("endpoint_overrides");
        if (jSONObjectOptJSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            C4448t.e(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String destinationSuffix = itKeys.next();
                com.braze.requests.m mVar = com.braze.requests.n.f24519b;
                C4448t.c(destinationSuffix);
                mVar.getClass();
                C4448t.f(destinationSuffix, "destinationSuffix");
                com.braze.requests.n nVar = (com.braze.requests.n) com.braze.requests.n.f24520c.get(destinationSuffix);
                if (nVar != null) {
                    JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(destinationSuffix);
                    int i10 = jSONObject2.getInt("capacity");
                    int i11 = jSONObject2.getInt("refill_rate");
                    if (i10 > 0 && i11 > 0) {
                        linkedHashMap.put(nVar, new j(i10, i11));
                    }
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            this.f24361F = linkedHashMap;
        }
    }

    public static final String b() {
        return "Error getting required content cards fields. Using defaults.";
    }

    public static final String d() {
        return "Error getting required ephemeral events fields. Using defaults.";
    }

    public static final String c() {
        return "Error getting required DUST enabled field. Using default of false.";
    }

    public static final String e() {
        return "Error getting required feature flag fields. Disabling feature flags.";
    }

    public static final String a(m mVar) {
        return "Banners enabled but maxBannerPlacement is " + mVar.f24363H + ". Not enabling banners.";
    }

    public static final String a() {
        return "Error getting required banner configuration fields. Disabling banners.";
    }

    public static HashSet a(JSONObject jSONObject, String str) {
        Iterator it;
        HashSet hashSet = new HashSet();
        if (jSONObject.has(str)) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                it = C4423q.k().iterator();
            } else {
                it = Ta.m.I(Ta.m.y(C4423q.Y(Pa.f.k(0, jSONArrayOptJSONArray.length())), new k(jSONArrayOptJSONArray)), new l(jSONArrayOptJSONArray)).iterator();
            }
            while (it.hasNext()) {
                hashSet.add((String) it.next());
            }
        }
        return hashSet;
    }

    public static final String i() {
        return "Error getting required SDK debugging fields. Disabling SDK debugging.";
    }

    public static final String f() {
        return "Error getting required geofence fields. Using defaults.";
    }

    public static final String h() {
        return "Error getting required push max fields. Disabling push max.";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(JSONObject configJson) {
        this();
        C4448t.f(configJson, "configJson");
        this.f24364a = configJson.optLong("time", 0L);
        this.f24374k = configJson.optLong("messaging_session_timeout", -1L);
        this.f24365b = a(configJson, "events_blacklist");
        this.f24366c = a(configJson, "attributes_blacklist");
        this.f24367d = a(configJson, "purchases_blacklist");
        b(configJson);
        f(configJson);
        d(configJson);
        e(configJson);
        i(configJson);
        h(configJson);
        c(configJson);
        JSONObject jSONObjectOptJSONObject = configJson.optJSONObject("request_backoff");
        if (jSONObjectOptJSONObject != null) {
            this.f24386w = jSONObjectOptJSONObject.optInt("min_sleep_duration_ms", this.f24386w);
            this.f24387x = jSONObjectOptJSONObject.optInt("max_sleep_duration_ms", this.f24387x);
            this.f24388y = jSONObjectOptJSONObject.optInt("scale_factor", this.f24388y);
        }
        j(configJson);
        a(configJson);
    }
}
