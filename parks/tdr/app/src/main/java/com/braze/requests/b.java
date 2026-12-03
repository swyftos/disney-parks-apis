package com.braze.requests;

import com.braze.Braze;
import com.braze.events.BrazeSdkAuthenticationErrorEvent;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class b extends t implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f14946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f14947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f14948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f14949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f14951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.braze.models.outgoing.h f14952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f14953j;

    public /* synthetic */ b(com.braze.requests.util.d dVar, String str, b3 b3Var, int i5) {
        this(dVar, (i5 & 2) != 0 ? null : str, b3Var, c.UNKNOWN);
    }

    public static final String b(b bVar) {
        return ">> API key    : " + bVar.f14950g;
    }

    public static final String c(b bVar) {
        return bVar + " for " + bVar.c() + " executed successfully.";
    }

    public static final String d() {
        return "Experienced JSONException while retrieving parameters. Returning null.";
    }

    public static final String f() {
        return "******************************************************************";
    }

    public static final String g() {
        return "******************************************************************";
    }

    public static final String h() {
        return "**                        !! WARNING !!                         **";
    }

    public static final String i() {
        return "**  The current API key/endpoint combination is invalid. This   **";
    }

    public static final String j() {
        return "** is potentially an integration error. Please ensure that your **";
    }

    public static final String k() {
        return "**     API key AND custom endpoint information are correct.     **";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.p
    public void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.g gVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalPublisher");
        kotlin.jvm.internal.t.f(gVar, "apiResponse");
        com.braze.models.response.i iVar = gVar.f14854e;
        if (iVar != null) {
            ((com.braze.events.d) eVar2).b(new BrazeSdkAuthenticationErrorEvent(new com.braze.models.response.h(iVar.f14871a, iVar.f14872b, iVar.f14873c, null)), BrazeSdkAuthenticationErrorEvent.class);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c() == n.SDK_DEBUGGER_LOG, new Ka.a() { // from class: X2.f
            public final Object invoke() {
                return com.braze.requests.b.c(this.f5125a);
            }
        }, 3, (Object) null);
    }

    public final com.braze.requests.util.d e() {
        return new com.braze.requests.util.d(Braze.INSTANCE.getApiEndpoint(this.f15064a.f15077b));
    }

    public String toString() {
        return hashCode() + " - " + JsonUtils.getPrettyPrintedString(b()) + "\nto target: " + e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.braze.requests.util.d dVar, String str, b3 b3Var, c cVar) {
        super(dVar);
        kotlin.jvm.internal.t.f(dVar, "requestTarget");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(cVar, "requestInitiatedBy");
        this.f14945b = str;
        this.f14946c = b3Var;
        this.f14947d = cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public JSONObject b() throws NoWhenBranchMatchedException {
        JSONObject jSONObject = new JSONObject();
        try {
            com.braze.models.outgoing.h hVar = this.f14952i;
            if (hVar != null && !hVar.isEmpty()) {
                jSONObject.put("device", hVar.getJsonObject());
            }
            String str = this.f14949f;
            if (str != null) {
                jSONObject.put("device_id", str);
            }
            Long l5 = this.f14948e;
            if (l5 != null) {
                jSONObject.put("time", l5);
            }
            String str2 = this.f14950g;
            if (str2 != null) {
                jSONObject.put("api_key", str2);
            }
            String str3 = this.f14951h;
            if (str3 != null) {
                jSONObject.put("sdk_version", str3);
            }
            return jSONObject;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.d
                public final Object invoke() {
                    return com.braze.requests.b.d();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.p
    public void a(com.braze.events.e eVar, com.braze.events.e eVar2, com.braze.models.response.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalPublisher");
        kotlin.jvm.internal.t.f(dVar, "responseError");
        final String strA = dVar.a();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.g
            public final Object invoke() {
                return com.braze.requests.b.a(strA);
            }
        }, 6, (Object) null);
        if (dVar instanceof com.braze.models.response.e) {
            ((com.braze.events.d) eVar).b(dVar, com.braze.models.response.e.class);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.h
                public final Object invoke() {
                    return com.braze.requests.b.g();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.i
                public final Object invoke() {
                    return com.braze.requests.b.h();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.j
                public final Object invoke() {
                    return com.braze.requests.b.i();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.k
                public final Object invoke() {
                    return com.braze.requests.b.j();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.l
                public final Object invoke() {
                    return com.braze.requests.b.k();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.m
                public final Object invoke() {
                    return com.braze.requests.b.b(this.f5127a);
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.n
                public final Object invoke() {
                    return com.braze.requests.b.a(this.f5128a);
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: X2.e
                public final Object invoke() {
                    return com.braze.requests.b.f();
                }
            }, 6, (Object) null);
        }
        if (dVar instanceof com.braze.models.response.h) {
            ((com.braze.events.d) eVar2).b(new BrazeSdkAuthenticationErrorEvent((com.braze.models.response.h) dVar), BrazeSdkAuthenticationErrorEvent.class);
        }
    }

    public static final String a(String str) {
        return "Error occurred while executing Braze request: " + str;
    }

    public static final String a(b bVar) {
        return ">> Request Uri: " + bVar.e();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.p
    public void a(com.braze.events.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(dVar, "internalPublisher");
        dVar.b(new com.braze.events.internal.r(this), com.braze.events.internal.r.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.p
    public void a(com.braze.events.e eVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        ((com.braze.events.d) eVar).b(new com.braze.events.internal.q(this), com.braze.events.internal.q.class);
    }

    public void a(HashMap map) {
        kotlin.jvm.internal.t.f(map, "existingHeaders");
        map.put("X-Braze-Api-Key", this.f14950g);
        String str = this.f14953j;
        if (str != null && str.length() != 0) {
            map.put("X-Braze-Auth-Signature", this.f14953j);
        }
        c cVar = this.f14947d;
        if (cVar != c.UNKNOWN) {
            map.put("X-Braze-Request-Initiated-By", cVar.f14959a);
        }
    }
}
