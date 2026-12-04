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
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f14878A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Long f14879B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f14880C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f14881D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f14882E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Map f14883F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f14884G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f14885H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set f14887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f14888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f14889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f14896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14897l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f14901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14904s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f14905t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14906u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f14907v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f14908w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f14909x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f14910y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f14911z;

    public m() {
        int i5 = b3.f15127f;
        int i6 = b3.f15128g;
        this.f14886a = 0L;
        this.f14887b = null;
        this.f14888c = null;
        this.f14889d = null;
        this.f14890e = -1;
        this.f14891f = -1;
        this.f14892g = -1;
        this.f14893h = false;
        this.f14894i = false;
        this.f14895j = false;
        this.f14896k = -1L;
        this.f14897l = false;
        this.f14898m = false;
        this.f14899n = -1;
        this.f14900o = false;
        this.f14901p = 86400L;
        this.f14902q = true;
        this.f14903r = 30;
        this.f14904s = 30;
        this.f14905t = false;
        this.f14906u = false;
        this.f14907v = -1L;
        this.f14908w = i5;
        this.f14909x = i6;
        this.f14910y = 3;
        this.f14911z = false;
        this.f14878A = null;
        this.f14879B = null;
        this.f14880C = 0L;
        this.f14881D = 0L;
        this.f14882E = 0L;
        this.f14883F = null;
        this.f14884G = false;
        this.f14885H = 0;
    }

    public static final String g() {
        return "Caught error parsing global rate limit config.";
    }

    public static final String k(JSONObject jSONObject) {
        return "sdkDebuggerObject contains invalid values. Disabling SDK debugging. " + jSONObject;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("banners");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f14884G = jSONObjectOptJSONObject.getBoolean("enabled");
                int i5 = jSONObjectOptJSONObject.getInt("max_placements");
                this.f14885H = i5;
                if (!this.f14884G || i5 > 0) {
                    return;
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: U2.m
                        public final Object invoke() {
                            return com.braze.models.response.m.a(this.f4493a);
                        }
                    }, 7, (Object) null);
                }
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.n
                    public final Object invoke() {
                        return com.braze.models.response.m.a();
                    }
                }, 4, (Object) null);
            }
            this.f14884G = false;
            this.f14885H = 0;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        m mVar;
        boolean z4;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content_cards");
        if (jSONObjectOptJSONObject != null) {
            try {
                z4 = jSONObjectOptJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e5) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.k
                    public final Object invoke() {
                        return com.braze.models.response.m.b();
                    }
                }, 4, (Object) null);
                z4 = false;
            }
            mVar.f14895j = z4;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        m mVar;
        boolean z4;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dust");
        if (jSONObjectOptJSONObject != null) {
            try {
                z4 = jSONObjectOptJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e5) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.l
                    public final Object invoke() {
                        return com.braze.models.response.m.c();
                    }
                }, 4, (Object) null);
                z4 = false;
            }
            mVar.f14905t = z4;
            mVar.f14906u = jSONObjectOptJSONObject.optBoolean("should_block_cc_refresh", false);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        m mVar;
        boolean z4;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ephemeral_events");
        if (jSONObjectOptJSONObject != null) {
            try {
                z4 = jSONObjectOptJSONObject.getBoolean("enabled");
                mVar = this;
            } catch (JSONException e5) {
                mVar = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) mVar, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.f
                    public final Object invoke() {
                        return com.braze.models.response.m.d();
                    }
                }, 4, (Object) null);
                z4 = false;
            }
            mVar.f14897l = z4;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feature_flags");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f14898m = jSONObjectOptJSONObject.optBoolean("enabled");
                this.f14899n = jSONObjectOptJSONObject.getInt("refresh_rate_limit");
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.j
                    public final Object invoke() {
                        return com.braze.models.response.m.e();
                    }
                }, 4, (Object) null);
                this.f14898m = false;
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
        return this.f14886a == mVar.f14886a && t.a(this.f14887b, mVar.f14887b) && t.a(this.f14888c, mVar.f14888c) && t.a(this.f14889d, mVar.f14889d) && this.f14890e == mVar.f14890e && this.f14891f == mVar.f14891f && this.f14892g == mVar.f14892g && this.f14893h == mVar.f14893h && this.f14894i == mVar.f14894i && this.f14895j == mVar.f14895j && this.f14896k == mVar.f14896k && this.f14897l == mVar.f14897l && this.f14898m == mVar.f14898m && this.f14899n == mVar.f14899n && this.f14900o == mVar.f14900o && this.f14901p == mVar.f14901p && this.f14902q == mVar.f14902q && this.f14903r == mVar.f14903r && this.f14904s == mVar.f14904s && this.f14905t == mVar.f14905t && this.f14906u == mVar.f14906u && this.f14907v == mVar.f14907v && this.f14908w == mVar.f14908w && this.f14909x == mVar.f14909x && this.f14910y == mVar.f14910y && this.f14911z == mVar.f14911z && t.a(this.f14878A, mVar.f14878A) && t.a(this.f14879B, mVar.f14879B) && this.f14880C == mVar.f14880C && this.f14881D == mVar.f14881D && this.f14882E == mVar.f14882E && t.a(this.f14883F, mVar.f14883F) && this.f14884G == mVar.f14884G && this.f14885H == mVar.f14885H;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void f(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("geofences");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f14890e = jSONObjectOptJSONObject.getInt("min_time_since_last_request");
                this.f14891f = jSONObjectOptJSONObject.getInt("min_time_since_last_report");
                this.f14894i = jSONObjectOptJSONObject.getBoolean("enabled");
                this.f14893h = true;
                this.f14892g = jSONObjectOptJSONObject.optInt("max_num_to_register", 20);
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.i
                    public final Object invoke() {
                        return com.braze.models.response.m.f();
                    }
                }, 4, (Object) null);
                this.f14890e = -1;
                this.f14891f = -1;
                this.f14892g = -1;
                this.f14894i = false;
                this.f14893h = false;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("global_request_rate_limit");
            if (jSONObjectOptJSONObject != null) {
                if (!jSONObjectOptJSONObject.getBoolean("enabled")) {
                    this.f14902q = false;
                    return;
                }
                int i5 = jSONObjectOptJSONObject.getInt("refill_rate");
                int i6 = jSONObjectOptJSONObject.getInt("capacity");
                if (i6 < 10) {
                    this.f14902q = false;
                } else {
                    if (i5 <= 0) {
                        return;
                    }
                    this.f14902q = true;
                    this.f14904s = i6;
                    this.f14903r = i5;
                    g(jSONObjectOptJSONObject);
                }
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.o
                public final Object invoke() {
                    return com.braze.models.response.m.g();
                }
            }, 4, (Object) null);
            this.f14902q = false;
            this.f14883F = null;
        }
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f14886a) * 31;
        Set set = this.f14887b;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Set set2 = this.f14888c;
        int iHashCode3 = (iHashCode2 + (set2 == null ? 0 : set2.hashCode())) * 31;
        Set set3 = this.f14889d;
        int iHashCode4 = (Boolean.hashCode(this.f14911z) + ((Integer.hashCode(this.f14910y) + ((Integer.hashCode(this.f14909x) + ((Integer.hashCode(this.f14908w) + ((Long.hashCode(this.f14907v) + ((Boolean.hashCode(this.f14906u) + ((Boolean.hashCode(this.f14905t) + ((Integer.hashCode(this.f14904s) + ((Integer.hashCode(this.f14903r) + ((Boolean.hashCode(this.f14902q) + ((Long.hashCode(this.f14901p) + ((Boolean.hashCode(this.f14900o) + ((Integer.hashCode(this.f14899n) + ((Boolean.hashCode(this.f14898m) + ((Boolean.hashCode(this.f14897l) + ((Long.hashCode(this.f14896k) + ((Boolean.hashCode(this.f14895j) + ((Boolean.hashCode(this.f14894i) + ((Boolean.hashCode(this.f14893h) + ((Integer.hashCode(this.f14892g) + ((Integer.hashCode(this.f14891f) + ((Integer.hashCode(this.f14890e) + ((iHashCode3 + (set3 == null ? 0 : set3.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f14878A;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Long l5 = this.f14879B;
        int iHashCode6 = (Long.hashCode(this.f14882E) + ((Long.hashCode(this.f14881D) + ((Long.hashCode(this.f14880C) + ((iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31)) * 31)) * 31)) * 31;
        Map map = this.f14883F;
        int iHashCode7 = map != null ? map.hashCode() : 0;
        return Integer.hashCode(this.f14885H) + ((Boolean.hashCode(this.f14884G) + ((iHashCode6 + iHashCode7) * 31)) * 31);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("push_max");
        if (jSONObjectOptJSONObject != null) {
            try {
                this.f14900o = jSONObjectOptJSONObject.optBoolean("enabled");
                this.f14901p = jSONObjectOptJSONObject.optLong("redeliver_buffer", 86400L);
                this.f14907v = jSONObjectOptJSONObject.optLong("redeliver_dedupe_buffer", -1L);
            } catch (JSONException e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.h
                    public final Object invoke() {
                        return com.braze.models.response.m.h();
                    }
                }, 4, (Object) null);
                this.f14900o = false;
                this.f14901p = 0L;
                this.f14907v = -1L;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void j(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_debugger");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        try {
            d1 d1VarA = h1.f14607k.a(jSONObjectOptJSONObject, false);
            if (d1VarA.f14582a) {
                this.f14911z = true;
                this.f14878A = d1VarA.f14584c;
                Long l5 = d1VarA.f14583b;
                if (l5 != null) {
                    this.f14879B = Long.valueOf(l5.longValue());
                }
                this.f14880C = d1VarA.f14585d;
                this.f14881D = d1VarA.f14586e;
                this.f14882E = d1VarA.f14587f;
            }
            String str = this.f14878A;
            if (str != null && !s.i0(str) && this.f14880C > 0 && this.f14881D > 0 && this.f14882E > 0) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: U2.e
                public final Object invoke() {
                    return com.braze.models.response.m.k(jSONObjectOptJSONObject);
                }
            }, 7, (Object) null);
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: U2.g
                public final Object invoke() {
                    return com.braze.models.response.m.i();
                }
            }, 4, (Object) null);
        }
        this.f14911z = false;
        this.f14878A = null;
        this.f14880C = 0L;
        this.f14881D = 0L;
        this.f14882E = 0L;
    }

    public final String toString() {
        return "ServerConfig(configTime=" + this.f14886a + ", blocklistedEvents=" + this.f14887b + ", blocklistedAttributes=" + this.f14888c + ", blocklistedPurchases=" + this.f14889d + ", minTimeSinceLastRequest=" + this.f14890e + ", minTimeSinceLastReport=" + this.f14891f + ", maxNumToRegister=" + this.f14892g + ", geofencesEnabledSet=" + this.f14893h + ", geofencesEnabled=" + this.f14894i + ", isContentCardsFeatureEnabled=" + this.f14895j + ", messagingSessionTimeout=" + this.f14896k + ", ephemeralEventsEnabled=" + this.f14897l + ", featureFlagsEnabled=" + this.f14898m + ", featureFlagsRefreshRateLimit=" + this.f14899n + ", pushMaxEnabled=" + this.f14900o + ", pushMaxRedeliverBuffer=" + this.f14901p + ", globalRequestRateLimitEnabled=" + this.f14902q + ", globalRequestRateLimitBucketRefillRate=" + this.f14903r + ", globalRequestRateLimitBucketCapacity=" + this.f14904s + ", isDustFeatureEnabled=" + this.f14905t + ", dustShouldBlockCcRefresh=" + this.f14906u + ", pushMaxRedeliverDedupeBuffer=" + this.f14907v + ", defaultBackoffMinSleepMs=" + this.f14908w + ", defaultBackoffMaxSleepMs=" + this.f14909x + ", defaultBackoffScaleFactor=" + this.f14910y + ", sdkDebuggerEnabled=" + this.f14911z + ", sdkDebuggerAuthCode=" + this.f14878A + ", sdkDebuggerExpirationTime=" + this.f14879B + ", sdkDebuggerFlushIntervalBytes=" + this.f14880C + ", sdkDebuggerFlushIntervalSeconds=" + this.f14881D + ", sdkDebuggerMaxPayloadBytes=" + this.f14882E + ", globalRequestRateLimitOverrides=" + this.f14883F + ", bannersEnabled=" + this.f14884G + ", maxBannerPlacements=" + this.f14885H + ")";
    }

    public final void g(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("endpoint_overrides");
        if (jSONObjectOptJSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            t.e(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                com.braze.requests.m mVar = com.braze.requests.n.f15041b;
                t.c(next);
                mVar.getClass();
                t.f(next, "destinationSuffix");
                com.braze.requests.n nVar = (com.braze.requests.n) com.braze.requests.n.f15042c.get(next);
                if (nVar != null) {
                    JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONObject(next);
                    int i5 = jSONObject2.getInt("capacity");
                    int i6 = jSONObject2.getInt("refill_rate");
                    if (i5 > 0 && i6 > 0) {
                        linkedHashMap.put(nVar, new j(i5, i6));
                    }
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            this.f14883F = linkedHashMap;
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
        return "Banners enabled but maxBannerPlacement is " + mVar.f14885H + ". Not enabling banners.";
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
                it = q.k().iterator();
            } else {
                it = Ta.m.I(Ta.m.y(q.Y(Pa.f.k(0, jSONArrayOptJSONArray.length())), new k(jSONArrayOptJSONArray)), new l(jSONArrayOptJSONArray)).iterator();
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        this();
        t.f(jSONObject, "configJson");
        this.f14886a = jSONObject.optLong("time", 0L);
        this.f14896k = jSONObject.optLong("messaging_session_timeout", -1L);
        this.f14887b = a(jSONObject, "events_blacklist");
        this.f14888c = a(jSONObject, "attributes_blacklist");
        this.f14889d = a(jSONObject, "purchases_blacklist");
        b(jSONObject);
        f(jSONObject);
        d(jSONObject);
        e(jSONObject);
        i(jSONObject);
        h(jSONObject);
        c(jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("request_backoff");
        if (jSONObjectOptJSONObject != null) {
            this.f14908w = jSONObjectOptJSONObject.optInt("min_sleep_duration_ms", this.f14908w);
            this.f14909x = jSONObjectOptJSONObject.optInt("max_sleep_duration_ms", this.f14909x);
            this.f14910y = jSONObjectOptJSONObject.optInt("scale_factor", this.f14910y);
        }
        j(jSONObject);
        a(jSONObject);
    }
}
