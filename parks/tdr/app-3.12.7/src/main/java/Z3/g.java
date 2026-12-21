package Z3;

import U3.C1869d;
import com.disney.id.android.c0;
import com.disney.id.android.tracker.TrackerEventKey;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import p221qb.D;
import p221qb.E;
import p221qb.w;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"LZ3/g;", "Lqb/w;", "<init>", "()V", "Lqb/B;", "request", "Lqb/D;", "response", "e", "(Lqb/B;Lqb/D;)Lqb/D;", "", "keyErrorCategory", "Lorg/json/JSONArray;", "errors", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;Lorg/json/JSONArray;)Lorg/json/JSONObject;", "Lqb/w$a;", "chain", "a", "(Lqb/w$a;)Lqb/D;", "La4/n;", "La4/n;", "c", "()La4/n;", "setTracker$OneID_release", "(La4/n;)V", "tracker", "LY6/a;", "Lcom/disney/id/android/c0;", "b", "LY6/a;", "()LY6/a;", "setSession$OneID_release", "(LY6/a;)V", "session", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class g implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public n tracker;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public Y6.a<c0> session;

    public g() {
        C1869d.a().D(this);
    }

    private final JSONObject d(String keyErrorCategory, JSONArray errors) throws JSONException {
        if (errors != null) {
            int length = errors.length();
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = errors.get(i10);
                C4448t.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (C4448t.a(com.disney.id.android.extensions.a.c(jSONObject, "category"), keyErrorCategory)) {
                    return jSONObject;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[Catch: JSONException -> 0x00a7, TryCatch #0 {JSONException -> 0x00a7, blocks: (B:10:0x002b, B:12:0x0038, B:14:0x0040, B:16:0x0048, B:18:0x0054, B:20:0x005c, B:22:0x0064, B:24:0x006c, B:26:0x0074, B:28:0x008d, B:30:0x0093), top: B:38:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    private final D e(B request, D response) throws IOException {
        E body;
        String strC;
        String eventId;
        String strC2;
        String actionName;
        if (response.getBody() == null || ((body = response.getBody()) != null && body.getF50544b() == 0)) {
            E body2 = response.getBody();
            return response.U().b(E.create(body2 != null ? body2.getF50543a() : null, "{}")).c();
        }
        E eW = response.W(Long.MAX_VALUE);
        C4448t.e(eW, "response.peekBody(Long.MAX_VALUE)");
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(eW.string()).optJSONObject("error");
            if (jSONObjectOptJSONObject != null && (strC = com.disney.id.android.extensions.a.c(jSONObjectOptJSONObject, "keyCategory")) != null) {
                if (C4448t.a(strC, "GUEST_BLOCKED")) {
                    eventId = request.d("replaceWithConversationId");
                    if (eventId != null || (actionName = request.d("deleteMe")) == null) {
                        strC2 = null;
                    } else {
                        n nVarC = c();
                        C4448t.e(eventId, "eventId");
                        C4448t.e(actionName, "actionName");
                        p005a4.k kVarH = nVarC.h(new TrackerEventKey(eventId, actionName));
                        if (kVarH != null) {
                            strC2 = kVarH.c();
                        } else {
                            strC2 = null;
                        }
                    }
                    c0 c0Var = b().get();
                    C4448t.e(c0Var, "session.get()");
                    c0.a.a(c0Var, null, strC2, 1, null);
                } else {
                    JSONObject jSONObjectD = d(strC, jSONObjectOptJSONObject.optJSONArray("errors"));
                    if (C4448t.a(jSONObjectD != null ? com.disney.id.android.extensions.a.c(jSONObjectD, "code") : null, "AUTHORIZATION_INVALID_REFRESH_TOKEN")) {
                        eventId = request.d("replaceWithConversationId");
                        if (eventId != null) {
                            strC2 = null;
                        } else {
                            strC2 = null;
                        }
                        c0 c0Var2 = b().get();
                        C4448t.e(c0Var2, "session.get()");
                        c0.a.a(c0Var2, null, strC2, 1, null);
                    }
                }
            }
            return response;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // p221qb.w
    public D a(w.a chain) throws InterruptedException, IOException {
        C4448t.f(chain, "chain");
        B request = chain.request();
        D response = chain.b(request);
        for (int i10 = 0; i10 < 3; i10++) {
            C4448t.e(request, "request");
            C4448t.e(response, "response");
            D dE = e(request, response);
            if (dE != null) {
                return dE;
            }
            Thread.sleep(2000L);
            response = chain.b(request);
        }
        C4448t.e(response, "response");
        return response;
    }

    public final Y6.a<c0> b() {
        Y6.a<c0> aVar = this.session;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("session");
        return null;
    }

    public final n c() {
        n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        C4448t.w("tracker");
        return null;
    }
}
