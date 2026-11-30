package ej;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import gj.g;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000  2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R(\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\nR\u0014\u0010\u001f\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001eR\u0014\u0010!\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001e¨\u0006\""}, d2 = {"Lej/e;", "Ldj/d$b;", "Ldj/d;", "preferencesStore", "Lvi/c;", "logMonitor", "<init>", "(Ldj/d;Lvi/c;)V", ResidentOffersDataFactory.EMPTY_STRING, "a", "()Ljava/lang/String;", "c", "Ldj/c;", "key", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Ldj/c;)V", "userId", "f", "(Ljava/lang/String;)V", "Ldj/d;", "b", "Lvi/c;", "Lcj/c;", "Lcj/c;", "logger", "<set-?>", "d", "Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "()Z", "isUserIdRemovedFromStorage", "e", "isUserOptedOut", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class e implements dj.d.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final dj.d preferencesStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final vi.c logMonitor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private String userId;

    public e(dj.d dVar, vi.c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(cVar, "logMonitor");
        this.preferencesStore = dVar;
        this.logMonitor = cVar;
        this.logger = new cj.c("UserIdHelper");
        dVar.n(this);
    }

    private final String a() throws JSONException {
        String strC = c();
        if (strC != null && strC.length() != 0) {
            return strC;
        }
        String string = UUID.randomUUID().toString();
        f(string);
        return string;
    }

    private final boolean d() {
        return !this.preferencesStore.a(dj.c.USER_ID);
    }

    private final boolean e() {
        return this.preferencesStore.b(dj.c.IS_OPT_OUT, false);
    }

    @Nullable
    public final String b() {
        if (e()) {
            this.userId = null;
        } else if (this.userId == null) {
            this.userId = a();
        }
        return this.userId;
    }

    @Nullable
    public final String c() {
        this.logger.l("Retrieving last USER ID config from preferences");
        dj.d dVar = this.preferencesStore;
        dj.c cVar = dj.c.USER_ID;
        String strF = dVar.f(cVar, null);
        if (strF == null || strF.length() == 0) {
            this.logger.l("last USER ID config is null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strF);
            if (System.currentTimeMillis() - jSONObject.getLong("timestamp") > 33696000000L) {
                this.logger.l("last USER ID is outdated, returning null");
                this.preferencesStore.o(cVar, dj.c.SESSION_ID, dj.c.SCREEN_NUMBER, dj.c.LAST_SEGMENT, dj.c.IS_TRACKABLE);
                return null;
            }
            String string = jSONObject.getString("uid");
            this.logger.l("last USER ID is valid, returning USER ID from preferences " + string);
            return string;
        } catch (JSONException e) {
            this.logger.i(e, "Failed to deserialize last USER ID config with an exception");
            vi.c cVar2 = this.logMonitor;
            String name = e.getClass().getName();
            String message = e.getMessage();
            if (message == null) {
                message = ResidentOffersDataFactory.EMPTY_STRING;
            }
            vi.c.a.b(cVar2, "Failed to deserialize last USER ID config with an exception", name, message, g.b(e, 0, 1, null), null, 16, null);
            return null;
        }
    }

    public final void f(String userId) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uid", userId);
        jSONObject.put("timestamp", System.currentTimeMillis());
        try {
            this.preferencesStore.l(dj.c.USER_ID, JSONObjectInstrumentation.toString(jSONObject));
            this.logger.f("Saving USER ID config to sharedPrefs.");
        } catch (JSONException e) {
            this.logger.i(e, "Failed to serialize and store the USER ID config.");
            vi.c cVar = this.logMonitor;
            String name = e.getClass().getName();
            String message = e.getMessage();
            if (message == null) {
                message = ResidentOffersDataFactory.EMPTY_STRING;
            }
            vi.c.a.b(cVar, "Failed to serialize and store the USER ID config.", name, message, g.b(e, 0, 1, null), null, 16, null);
        }
    }

    @Override // dj.d.b
    public void l(dj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key == dj.c.USER_ID && d()) {
            this.userId = null;
        }
    }
}
