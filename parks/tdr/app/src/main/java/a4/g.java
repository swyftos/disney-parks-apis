package a4;

import V3.C0717d;
import b4.n;
import com.disney.id.android.c0;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qb.B;
import qb.D;
import qb.E;
import qb.w;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"La4/g;", "Lqb/w;", "<init>", "()V", "Lqb/B;", "request", "Lqb/D;", "response", "e", "(Lqb/B;Lqb/D;)Lqb/D;", "", "keyErrorCategory", "Lorg/json/JSONArray;", "errors", "Lorg/json/JSONObject;", "d", "(Ljava/lang/String;Lorg/json/JSONArray;)Lorg/json/JSONObject;", "Lqb/w$a;", "chain", "a", "(Lqb/w$a;)Lqb/D;", "Lb4/n;", "Lb4/n;", "c", "()Lb4/n;", "setTracker$OneID_release", "(Lb4/n;)V", "tracker", "Lc7/a;", "Lcom/disney/id/android/c0;", "b", "Lc7/a;", "()Lc7/a;", "setSession$OneID_release", "(Lc7/a;)V", "session", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class g implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public n tracker;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public c7.a<c0> session;

    public g() {
        C0717d.a().C(this);
    }

    private final JSONObject d(String keyErrorCategory, JSONArray errors) throws JSONException {
        if (errors != null) {
            int length = errors.length();
            for (int i5 = 0; i5 < length; i5++) {
                Object obj = errors.get(i5);
                t.d(obj, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) obj;
                if (t.a(com.disney.id.android.extensions.a.c(jSONObject, "category"), keyErrorCategory)) {
                    return jSONObject;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[Catch: JSONException -> 0x00a7, TryCatch #0 {JSONException -> 0x00a7, blocks: (B:10:0x002b, B:12:0x0038, B:14:0x0040, B:16:0x0048, B:18:0x0054, B:20:0x005c, B:22:0x0064, B:24:0x006c, B:26:0x0074, B:28:0x008d, B:30:0x0093), top: B:38:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    private final D e(B request, D response) {
        E eA;
        String strC;
        String strD;
        String strC2;
        String strD2;
        if (response.a() == null || ((eA = response.a()) != null && eA.contentLength() == 0)) {
            E eA2 = response.a();
            return response.U().b(E.create(eA2 != null ? eA2.contentType() : null, "{}")).c();
        }
        E eY = response.Y(Long.MAX_VALUE);
        t.e(eY, "response.peekBody(Long.MAX_VALUE)");
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(eY.string()).optJSONObject("error");
            if (jSONObjectOptJSONObject != null && (strC = com.disney.id.android.extensions.a.c(jSONObjectOptJSONObject, "keyCategory")) != null) {
                if (t.a(strC, "GUEST_BLOCKED")) {
                    strD = request.d("replaceWithConversationId");
                    if (strD != null || (strD2 = request.d("deleteMe")) == null) {
                        strC2 = null;
                    } else {
                        n nVarC = c();
                        t.e(strD, "eventId");
                        t.e(strD2, "actionName");
                        b4.k kVarH = nVarC.h(new TrackerEventKey(strD, strD2));
                        if (kVarH != null) {
                            strC2 = kVarH.c();
                        } else {
                            strC2 = null;
                        }
                    }
                    Object obj = b().get();
                    t.e(obj, "session.get()");
                    c0.a.a((c0) obj, null, strC2, 1, null);
                } else {
                    JSONObject jSONObjectD = d(strC, jSONObjectOptJSONObject.optJSONArray("errors"));
                    if (t.a(jSONObjectD != null ? com.disney.id.android.extensions.a.c(jSONObjectD, "code") : null, "AUTHORIZATION_INVALID_REFRESH_TOKEN")) {
                        strD = request.d("replaceWithConversationId");
                        if (strD != null) {
                            strC2 = null;
                        } else {
                            strC2 = null;
                        }
                        Object obj2 = b().get();
                        t.e(obj2, "session.get()");
                        c0.a.a((c0) obj2, null, strC2, 1, null);
                    }
                }
            }
            return response;
        } catch (JSONException unused) {
            return null;
        }
    }

    public D a(w.a chain) throws InterruptedException {
        t.f(chain, "chain");
        B bRequest = chain.request();
        D dB = chain.b(bRequest);
        for (int i5 = 0; i5 < 3; i5++) {
            t.e(bRequest, "request");
            t.e(dB, "response");
            D dE = e(bRequest, dB);
            if (dE != null) {
                return dE;
            }
            Thread.sleep(2000L);
            dB = chain.b(bRequest);
        }
        t.e(dB, "response");
        return dB;
    }

    public final c7.a<c0> b() {
        c7.a<c0> aVar = this.session;
        if (aVar != null) {
            return aVar;
        }
        t.w("session");
        return null;
    }

    public final n c() {
        n nVar = this.tracker;
        if (nVar != null) {
            return nVar;
        }
        t.w("tracker");
        return null;
    }
}
