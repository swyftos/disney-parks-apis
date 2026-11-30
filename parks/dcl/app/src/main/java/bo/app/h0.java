package bo.app;

import com.braze.support.BrazeLogger;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends r {
    public static final a v = new a(null);
    private y3 t;
    private final boolean u;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements Function0 {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "DataSyncRequest executed successfully.";
        }
    }

    static final class c extends Lambda implements Function0 {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Experienced JSONException while retrieving parameters. Returning null.";
        }
    }

    public /* synthetic */ h0(l5 l5Var, String str, y3 y3Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l5Var, str, (i & 4) != 0 ? new y3.a(null, null, null, null, 15, null).a() : y3Var);
    }

    @Override // bo.app.n2
    public void a(i2 internalPublisher, i2 externalPublisher, d dVar) {
        Intrinsics.checkNotNullParameter(internalPublisher, "internalPublisher");
        Intrinsics.checkNotNullParameter(externalPublisher, "externalPublisher");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, b.b, 3, (Object) null);
    }

    @Override // bo.app.r, bo.app.a2
    public boolean c() {
        y3 y3VarF = f();
        return y3VarF != null && y3VarF.isEmpty() && super.c();
    }

    @Override // bo.app.r, bo.app.a2
    public JSONObject e() {
        JSONObject jSONObjectE = super.e();
        if (jSONObjectE == null) {
            return null;
        }
        try {
            y3 y3VarF = f();
            jSONObjectE.put("respond_with", y3VarF != null ? y3VarF.getJsonKey() : null);
            return jSONObjectE;
        } catch (JSONException e) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e, c.b);
            return null;
        }
    }

    @Override // bo.app.r, bo.app.a2
    public y3 f() {
        return this.t;
    }

    @Override // bo.app.r, bo.app.a2
    public boolean h() {
        return this.u;
    }

    @Override // bo.app.r, bo.app.a2
    public void a(Map existingHeaders) {
        boolean z;
        Intrinsics.checkNotNullParameter(existingHeaders, "existingHeaders");
        super.a(existingHeaders);
        y3 y3VarF = f();
        boolean z2 = true;
        if (y3VarF == null || !y3VarF.isEmpty()) {
            y3 y3VarF2 = f();
            if (y3VarF2 == null || !y3VarF2.w()) {
                z = false;
            } else {
                existingHeaders.put("X-Braze-FeedRequest", "true");
                z = true;
            }
            y3 y3VarF3 = f();
            if (y3VarF3 == null || !y3VarF3.x()) {
                z2 = z;
            } else {
                existingHeaders.put("X-Braze-TriggersRequest", "true");
            }
            if (z2) {
                existingHeaders.put("X-Braze-DataRequest", "true");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(l5 serverConfigStorageProvider, String urlBase, y3 y3Var) {
        super(new b5(urlBase + "data"), null, serverConfigStorageProvider, 2, null);
        Intrinsics.checkNotNullParameter(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(urlBase, "urlBase");
        this.t = y3Var;
        this.u = true;
    }
}
