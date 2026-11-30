package cj;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import ej.g;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R(\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u0015\u0010\nR\u0014\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u0006\""}, d2 = {"Lcj/e;", "Lbj/d$b;", "Lbj/d;", "preferencesStore", "Lti/c;", "logMonitor", "<init>", "(Lbj/d;Lti/c;)V", "", "a", "()Ljava/lang/String;", com.baidu.mapsdkplatform.comapi.d.a, "Lbj/c;", "key", "", "c", "(Lbj/c;)V", "userId", "g", "(Ljava/lang/String;)V", "Lbj/d;", "b", "Lti/c;", "Laj/c;", "Laj/c;", "logger", "<set-?>", "Ljava/lang/String;", "", "e", "()Z", "isUserIdRemovedFromStorage", "f", "isUserOptedOut", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class e implements bj.d.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final bj.d preferencesStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ti.c logMonitor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final aj.c logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String userId;

    public e(bj.d dVar, ti.c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(cVar, "logMonitor");
        this.preferencesStore = dVar;
        this.logMonitor = cVar;
        this.logger = new aj.c("UserIdHelper");
        dVar.n(this);
    }

    private final String a() throws JSONException {
        String strD = d();
        if (strD != null && strD.length() != 0) {
            return strD;
        }
        String string = UUID.randomUUID().toString();
        g(string);
        return string;
    }

    private final boolean e() {
        return !this.preferencesStore.a(bj.c.USER_ID);
    }

    private final boolean f() {
        return this.preferencesStore.b(bj.c.IS_OPT_OUT, false);
    }

    public final String b() {
        if (f()) {
            this.userId = null;
        } else if (this.userId == null) {
            this.userId = a();
        }
        return this.userId;
    }

    @Override // bj.d.b
    public void c(bj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key == bj.c.USER_ID && e()) {
            this.userId = null;
        }
    }

    public final String d() {
        this.logger.l("Retrieving last USER ID config from preferences");
        bj.d dVar = this.preferencesStore;
        bj.c cVar = bj.c.USER_ID;
        String strF = dVar.f(cVar, null);
        if (strF == null || strF.length() == 0) {
            this.logger.l("last USER ID config is null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strF);
            if (System.currentTimeMillis() - jSONObject.getLong("timestamp") > 33696000000L) {
                this.logger.l("last USER ID is outdated, returning null");
                this.preferencesStore.o(cVar, bj.c.SESSION_ID, bj.c.SCREEN_NUMBER, bj.c.LAST_SEGMENT, bj.c.IS_TRACKABLE);
                return null;
            }
            String string = jSONObject.getString("uid");
            this.logger.l("last USER ID is valid, returning USER ID from preferences " + string);
            return string;
        } catch (JSONException e) {
            this.logger.i(e, "Failed to deserialize last USER ID config with an exception");
            ti.c cVar2 = this.logMonitor;
            String name = e.getClass().getName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ti.c.a.b(cVar2, "Failed to deserialize last USER ID config with an exception", name, message, g.b(e, 0, 1, null), null, 16, null);
            return null;
        }
    }

    public final void g(String userId) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uid", userId);
        jSONObject.put("timestamp", System.currentTimeMillis());
        try {
            this.preferencesStore.l(bj.c.USER_ID, JSONObjectInstrumentation.toString(jSONObject));
            this.logger.f("Saving USER ID config to sharedPrefs.");
        } catch (JSONException e) {
            this.logger.i(e, "Failed to serialize and store the USER ID config.");
            ti.c cVar = this.logMonitor;
            String name = e.getClass().getName();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            ti.c.a.b(cVar, "Failed to serialize and store the USER ID config.", name, message, g.b(e, 0, 1, null), null, 16, null);
        }
    }
}
