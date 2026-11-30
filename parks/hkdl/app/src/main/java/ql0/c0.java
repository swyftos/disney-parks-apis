package ql0;

import android.content.Context;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public abstract class c0 {
    private static final v[] k = {v.RegisterInstall, v.RegisterOpen, v.ContentEvent, v.TrackStandardEvent, v.TrackCustomEvent};
    protected long a;
    protected String b;
    private JSONObject c;
    final v d;
    protected final y e;
    private long f;
    private final Context g;
    private final Set<b> h;
    public boolean i;
    public int j;

    public enum a {
        V1,
        V1_LATD,
        V2
    }

    public enum b {
        SDK_INIT_WAIT_LOCK,
        GAID_FETCH_WAIT_LOCK,
        INTENT_PENDING_WAIT_LOCK,
        USER_SET_WAIT_LOCK,
        INSTALL_REFERRER_FETCH_WAIT_LOCK,
        USER_AGENT_STRING_LOCK
    }

    public c0(Context context, v vVar) {
        this(vVar, new JSONObject(), context);
    }

    private void A(JSONObject jSONObject) {
        jSONObject.remove(u.partner.getKey());
        jSONObject.remove(u.campaign.getKey());
        jSONObject.remove(t.GooglePlayInstallReferrer.getKey());
    }

    private void C() {
        try {
            l0.g gVarC = w.d().c();
            this.c.put(t.HardwareID.getKey(), gVarC.a());
            this.c.put(t.IsHardwareIDReal.getKey(), gVarC.b());
            JSONObject jSONObject = this.c;
            t tVar = t.UserData;
            if (jSONObject.has(tVar.getKey())) {
                JSONObject jSONObject2 = this.c.getJSONObject(tVar.getKey());
                t tVar2 = t.AndroidID;
                if (jSONObject2.has(tVar2.getKey())) {
                    jSONObject2.put(tVar2.getKey(), gVarC.a());
                }
            }
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
    }

    private void H(String str) {
        String key;
        try {
            if (l0.C()) {
                key = t.FireAdId.getKey();
            } else {
                key = l0.F(c.P().F()) ? t.OpenAdvertisingID.getKey() : t.AAID.getKey();
            }
            this.c.put(t.AdvertisingIDs.getKey(), new JSONObject().put(key, str));
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
    }

    private void I() {
        JSONObject jSONObjectOptJSONObject;
        if (i() != a.V2 || (jSONObjectOptJSONObject = this.c.optJSONObject(t.UserData.getKey())) == null) {
            return;
        }
        try {
            jSONObjectOptJSONObject.put(t.DeveloperIdentity.getKey(), this.e.x());
            jSONObjectOptJSONObject.put(t.RandomizedDeviceToken.getKey(), this.e.N());
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
    }

    private void J() {
        boolean zE;
        JSONObject jSONObjectOptJSONObject = i() == a.V1 ? this.c : this.c.optJSONObject(t.UserData.getKey());
        if (jSONObjectOptJSONObject == null || !(zE = this.e.e())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(t.DisableAdNetworkCallouts.getKey(), Boolean.valueOf(zE));
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
    }

    private void M() {
        boolean zD0;
        JSONObject jSONObjectOptJSONObject = i() == a.V1 ? this.c : this.c.optJSONObject(t.UserData.getKey());
        if (jSONObjectOptJSONObject == null || !(zD0 = this.e.d0())) {
            return;
        }
        try {
            jSONObjectOptJSONObject.putOpt(t.limitFacebookTracking.getKey(), Boolean.valueOf(zD0));
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
    }

    private void N() {
        try {
            JSONObject jSONObject = new JSONObject();
            Iterator<String> itKeys = this.e.S().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, this.e.S().get(next));
            }
            JSONObject jSONObjectOptJSONObject = this.c.optJSONObject(t.Metadata.getKey());
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject.put(next2, jSONObjectOptJSONObject.get(next2));
                }
            }
            if ((this instanceof h0) && this.e.A().length() > 0) {
                Iterator<String> itKeys3 = this.e.A().keys();
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    this.c.putOpt(next3, this.e.A().get(next3));
                }
            }
            this.c.put(t.Metadata.getKey(), jSONObject);
        } catch (JSONException e) {
            j.m("Caught JSONException. Could not merge metadata, ignoring user metadata. " + e.getMessage());
        }
    }

    private void a() {
        if (this.e != null) {
            try {
                this.c.put(t.Branch_Sdk_Request_Creation_Time_Stamp.getKey(), this.a);
                this.c.put(t.Branch_Sdk_Request_Uuid.getKey(), this.b);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void b() {
        if (this.e.e0()) {
            try {
                if (i() == a.V1) {
                    this.c.put(t.Consumer_Protection_Attribution_Level.getKey(), this.e.r().toString());
                    return;
                }
                JSONObject jSONObjectOptJSONObject = this.c.optJSONObject(t.UserData.getKey());
                if (jSONObjectOptJSONObject != null) {
                    jSONObjectOptJSONObject.put(t.Consumer_Protection_Attribution_Level.getKey(), this.e.r().toString());
                }
            } catch (JSONException e) {
                j.a(e.getMessage());
            }
        }
    }

    private String h(long j) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("-yyyyMMddHH", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(Long.valueOf(j));
    }

    private String o(String str) {
        return UUID.randomUUID().toString() + str;
    }

    private boolean w(JSONObject jSONObject) {
        return jSONObject.has(t.AndroidID.getKey()) || jSONObject.has(t.RandomizedDeviceToken.getKey());
    }

    private boolean z(JSONObject jSONObject) {
        return c.f0() && jSONObject.has(t.LinkIdentifier.getKey());
    }

    public void B(b bVar) {
        this.h.remove(bVar);
    }

    protected void D(JSONObject jSONObject) throws JSONException {
        j.l("setPost " + jSONObject);
        this.c = jSONObject;
        if (i() == a.V1) {
            w.d().j(this, this.c);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            this.c.put(t.UserData.getKey(), jSONObject2);
            w.d().k(this, this.e, jSONObject2);
        }
        this.c.put(t.Debug.getKey(), c.b0());
    }

    protected boolean E() {
        return false;
    }

    public boolean F() {
        return false;
    }

    protected boolean G() {
        return false;
    }

    protected void K(Context context, JSONObject jSONObject) {
        try {
            String key = (w.d().h() ? t.NativeApp : t.InstantApp).getKey();
            if (i() != a.V2) {
                jSONObject.put(t.Environment.getKey(), key);
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(t.UserData.getKey());
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put(t.Environment.getKey(), key);
            }
        } catch (Exception e) {
            j.a(e.getMessage());
        }
    }

    void L() {
        a aVarI = i();
        int iP = w.d().f().p();
        String strE = w.d().f().e();
        if (!TextUtils.isEmpty(strE) && (this.e.r() == q.FULL || !this.e.e0())) {
            H(strE);
            C();
        }
        try {
            if (aVarI == a.V1) {
                this.c.put(t.LATVal.getKey(), iP);
                if (!TextUtils.isEmpty(strE)) {
                    if (!l0.F(this.g) && (this.e.r() == q.FULL || !this.e.e0())) {
                        this.c.put(t.GoogleAdvertisingID.getKey(), strE);
                    }
                    this.c.remove(t.UnidentifiedDevice.getKey());
                    return;
                }
                if (w(this.c)) {
                    return;
                }
                JSONObject jSONObject = this.c;
                t tVar = t.UnidentifiedDevice;
                if (jSONObject.optBoolean(tVar.getKey())) {
                    return;
                }
                this.c.put(tVar.getKey(), true);
                return;
            }
            JSONObject jSONObjectOptJSONObject = this.c.optJSONObject(t.UserData.getKey());
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put(t.LimitedAdTracking.getKey(), iP);
                if (!TextUtils.isEmpty(strE)) {
                    if (!l0.F(this.g) && (this.e.r() == q.FULL || !this.e.e0())) {
                        jSONObjectOptJSONObject.put(t.AAID.getKey(), strE);
                    }
                    jSONObjectOptJSONObject.remove(t.UnidentifiedDevice.getKey());
                    return;
                }
                if (w(jSONObjectOptJSONObject)) {
                    return;
                }
                t tVar2 = t.UnidentifiedDevice;
                if (jSONObjectOptJSONObject.optBoolean(tVar2.getKey())) {
                    return;
                }
                jSONObjectOptJSONObject.put(tVar2.getKey(), true);
            }
        } catch (JSONException e) {
            j.m("Caught JSONException " + e.getMessage());
        }
    }

    void c() {
        if (this.e.f0()) {
            try {
                if (i() == a.V1) {
                    this.c.put(t.DMA_EEA.getKey(), this.e.t());
                    this.c.put(t.DMA_Ad_Personalization.getKey(), this.e.f());
                    this.c.put(t.DMA_Ad_User_Data.getKey(), this.e.g());
                } else {
                    JSONObject jSONObjectOptJSONObject = this.c.optJSONObject(t.UserData.getKey());
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put(t.DMA_EEA.getKey(), this.e.t());
                        jSONObjectOptJSONObject.put(t.DMA_Ad_Personalization.getKey(), this.e.f());
                        jSONObjectOptJSONObject.put(t.DMA_Ad_User_Data.getKey(), this.e.g());
                    }
                }
            } catch (JSONException e) {
                j.a(e.getMessage());
            }
        }
    }

    public void d(b bVar) {
        if (bVar != null) {
            this.h.add(bVar);
        }
    }

    public abstract void e();

    void f() {
        j.l("doFinalUpdateOnBackgroundThread");
        if (this instanceof f0) {
            ((f0) this).Q();
            if (z(this.c)) {
                A(this.c);
            }
        }
        I();
        J();
        if (q()) {
            L();
        }
    }

    void g() {
        j.l("doFinalUpdateOnMainThread");
        N();
        if (G()) {
            M();
        }
        if (E()) {
            c();
        }
        b();
        a();
    }

    public a i() {
        return a.V1;
    }

    public JSONObject j() {
        return this.c;
    }

    public JSONObject k() {
        return this.c;
    }

    public JSONObject l(ConcurrentHashMap<String, String> concurrentHashMap) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                if (this.c != null) {
                    JSONObject jSONObject2 = this.c;
                    JSONObject jSONObject3 = new JSONObject(jSONObject2 == null ? jSONObject2.toString() : JSONObjectInstrumentation.toString(jSONObject2));
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject3.get(next));
                    }
                }
                if (concurrentHashMap.size() <= 0) {
                    return jSONObject;
                }
                JSONObject jSONObject4 = new JSONObject();
                try {
                    for (String str : concurrentHashMap.keySet()) {
                        jSONObject4.put(str, concurrentHashMap.get(str));
                        concurrentHashMap.remove(str);
                    }
                    jSONObject.put(t.Branch_Instrumentation.getKey(), jSONObject4);
                    return jSONObject;
                } catch (JSONException e) {
                    j.m("Caught JSONException " + e.getMessage());
                    return jSONObject;
                }
            } catch (JSONException e2) {
                j.a(e2.getMessage());
                return jSONObject;
            }
        } catch (ConcurrentModificationException unused) {
            return this.c;
        } catch (Exception e3) {
            j.l("ServerRequest " + this + " getPostWithInstrumentationValues caught exception: " + e3.getMessage());
            return jSONObject;
        }
    }

    public final String m() {
        return this.d.getPath();
    }

    public String n() {
        return this.e.d() + this.d.getPath();
    }

    public abstract void p(int i, String str);

    public boolean q() {
        return true;
    }

    public abstract boolean r();

    boolean s() {
        for (v vVar : k) {
            if (vVar.equals(this.d)) {
                return true;
            }
        }
        return false;
    }

    public boolean t() {
        return this.h.size() > 0;
    }

    public void u() {
        j.l("onPreExecute " + this);
        if (this instanceof i0) {
            try {
                b0 b0Var = new b0(this.e);
                b0Var.h(this.e.v());
                if (this.e.r() == q.FULL || !this.e.e0()) {
                    JSONObject jSONObjectF = b0Var.f(this);
                    Iterator<String> itKeys = jSONObjectF.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        this.c.put(next, jSONObjectF.get(next));
                    }
                }
            } catch (Exception e) {
                j.b("Caught exception in onPreExecute: " + e.getMessage() + " stacktrace " + j.j(e));
            }
        }
    }

    public abstract void v(j0 j0Var, c cVar);

    protected boolean x() {
        return false;
    }

    public String y() {
        return Arrays.toString(this.h.toArray());
    }

    protected c0(v vVar, JSONObject jSONObject, Context context) {
        this.a = 0L;
        this.f = 0L;
        this.i = false;
        this.j = 0;
        j.l("ServerRequest constructor");
        this.g = context;
        this.d = vVar;
        this.c = jSONObject;
        this.e = y.D(context);
        this.h = new HashSet();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a = jCurrentTimeMillis;
        this.b = o(h(jCurrentTimeMillis));
    }
}
