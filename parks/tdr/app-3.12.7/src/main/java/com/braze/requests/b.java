package com.braze.requests;

import com.braze.Braze;
import com.braze.events.BrazeSdkAuthenticationErrorEvent;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class b extends t implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f24424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f24425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f24426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f24428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f24429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.braze.models.outgoing.h f24430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f24431j;

    public /* synthetic */ b(com.braze.requests.util.d dVar, String str, b3 b3Var, int i10) {
        this(dVar, (i10 & 2) != 0 ? null : str, b3Var, c.UNKNOWN);
    }

    public static final String b(b bVar) {
        return ">> API key    : " + bVar.f24428g;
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

    @Override // com.braze.requests.p
    public void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.g apiResponse) {
        C4448t.f(internalPublisher, "internalPublisher");
        C4448t.f(externalPublisher, "externalPublisher");
        C4448t.f(apiResponse, "apiResponse");
        com.braze.models.response.i iVar = apiResponse.f24332e;
        if (iVar != null) {
            ((com.braze.events.d) externalPublisher).b(new BrazeSdkAuthenticationErrorEvent(new com.braze.models.response.h(iVar.f24349a, iVar.f24350b, iVar.f24351c, null)), BrazeSdkAuthenticationErrorEvent.class);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c() == n.SDK_DEBUGGER_LOG, new Ka.a() { // from class: W2.f
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.b.c(this.f12620a);
            }
        }, 3, (Object) null);
    }

    public final com.braze.requests.util.d e() {
        return new com.braze.requests.util.d(Braze.INSTANCE.getApiEndpoint(this.f24542a.f24555b));
    }

    public String toString() {
        return hashCode() + " - " + JsonUtils.getPrettyPrintedString(b()) + "\nto target: " + e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.braze.requests.util.d requestTarget, String str, b3 serverConfigStorageProvider, c requestInitiatedBy) {
        super(requestTarget);
        C4448t.f(requestTarget, "requestTarget");
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(requestInitiatedBy, "requestInitiatedBy");
        this.f24423b = str;
        this.f24424c = serverConfigStorageProvider;
        this.f24425d = requestInitiatedBy;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.braze.models.outgoing.h hVar = this.f24430i;
            if (hVar != null && !hVar.isEmpty()) {
                jSONObject.put("device", hVar.getKey());
            }
            String str = this.f24427f;
            if (str != null) {
                jSONObject.put("device_id", str);
            }
            Long l10 = this.f24426e;
            if (l10 != null) {
                jSONObject.put("time", l10);
            }
            String str2 = this.f24428g;
            if (str2 != null) {
                jSONObject.put("api_key", str2);
            }
            String str3 = this.f24429h;
            if (str3 != null) {
                jSONObject.put("sdk_version", str3);
            }
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: W2.d
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.d();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.p
    public void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.d responseError) {
        C4448t.f(internalPublisher, "internalPublisher");
        C4448t.f(externalPublisher, "externalPublisher");
        C4448t.f(responseError, "responseError");
        final String strA = responseError.a();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.W;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.g
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.requests.b.a(strA);
            }
        }, 6, (Object) null);
        if (responseError instanceof com.braze.models.response.e) {
            ((com.braze.events.d) internalPublisher).b(responseError, com.braze.models.response.e.class);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.h
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.g();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.i
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.h();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.j
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.i();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.k
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.j();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.l
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.k();
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.m
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.b(this.f12622a);
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.n
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.a(this.f12623a);
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: W2.e
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.b.f();
                }
            }, 6, (Object) null);
        }
        if (responseError instanceof com.braze.models.response.h) {
            ((com.braze.events.d) externalPublisher).b(new BrazeSdkAuthenticationErrorEvent((com.braze.models.response.h) responseError), BrazeSdkAuthenticationErrorEvent.class);
        }
    }

    public static final String a(String str) {
        return "Error occurred while executing Braze request: " + str;
    }

    public static final String a(b bVar) {
        return ">> Request Uri: " + bVar.e();
    }

    @Override // com.braze.requests.p
    public void a(com.braze.events.d internalPublisher) {
        C4448t.f(internalPublisher, "internalPublisher");
        internalPublisher.b(new com.braze.events.internal.r(this), com.braze.events.internal.r.class);
    }

    @Override // com.braze.requests.p
    public void a(com.braze.events.e internalPublisher) {
        C4448t.f(internalPublisher, "internalPublisher");
        ((com.braze.events.d) internalPublisher).b(new com.braze.events.internal.q(this), com.braze.events.internal.q.class);
    }

    public void a(HashMap existingHeaders) {
        C4448t.f(existingHeaders, "existingHeaders");
        existingHeaders.put("X-Braze-Api-Key", this.f24428g);
        String str = this.f24431j;
        if (str != null && str.length() != 0) {
            existingHeaders.put("X-Braze-Auth-Signature", this.f24431j);
        }
        c cVar = this.f24425d;
        if (cVar != c.UNKNOWN) {
            existingHeaders.put("X-Braze-Request-Initiated-By", cVar.f24437a);
        }
    }
}
