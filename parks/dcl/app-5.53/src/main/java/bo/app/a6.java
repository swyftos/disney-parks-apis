package bo.app;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class a6 extends r {
    public static final a D = new a(null);
    private y3 A;
    private final w1 B;
    private final boolean C;
    private final b6 t;
    private final u2 u;
    private final String v;
    private final long w;
    private final long x;
    private final long y;
    private final z2 z;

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

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Experienced JSONException while retrieving parameters. Returning null.";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j) {
            super(0);
            this.b = j;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Template request has not yet expired. It expires at time: " + this.b + ". Proceeding with retry.";
        }
    }

    static final class d extends Lambda implements Function0 {
        final /* synthetic */ long b;
        final /* synthetic */ a6 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j, a6 a6Var) {
            super(0);
            this.b = j;
            this.c = a6Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Template request expired at time: " + this.b + " and is not eligible for a response retry. Not retrying or performing any fallback triggers. " + this.c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(l5 l5Var, String str, b6 b6Var, u2 u2Var, String str2) {
        super(new b5(str + MessagingConstants.ContentCard.UIKeys.TEMPLATE), str2, l5Var);
        Intrinsics.checkNotNullParameter(l5Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        Intrinsics.checkNotNullParameter(b6Var, "templatedTriggeredAction");
        Intrinsics.checkNotNullParameter(u2Var, "triggerEvent");
        this.t = b6Var;
        this.u = u2Var;
        this.v = b6Var.z();
        long jA = a(b6Var.n());
        this.w = jA;
        long jMin = Math.min(jA, TimeUnit.MINUTES.toMillis(1L));
        this.x = jMin;
        this.y = b6Var.A();
        this.z = b6Var;
        this.A = new y3.a(null, null, null, null, 15, null).b(str2).a();
        this.B = new i1((int) jMin, 0, l5Var.k(), l5Var.l(), 2, null);
    }

    @Override // bo.app.n2
    public void a(i2 i2Var, i2 i2Var2, bo.app.d dVar) {
        Intrinsics.checkNotNullParameter(i2Var, "internalPublisher");
        Intrinsics.checkNotNullParameter(i2Var2, "externalPublisher");
        m().b();
        if ((dVar != null ? dVar.j() : null) != null) {
            dVar.j().setLocalPrefetchedAssetPaths(this.t.y());
        }
    }

    @Override // bo.app.r, bo.app.a2
    public boolean c() {
        return this.C;
    }

    @Override // bo.app.r, bo.app.a2
    public JSONObject e() {
        JSONObject jSONObjectE = super.e();
        if (jSONObjectE == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trigger_id", this.v);
            jSONObject.put("trigger_event_type", this.u.d());
            x1 x1VarA = this.u.a();
            jSONObject.put("data", x1VarA != null ? (JSONObject) x1VarA.forJsonPut() : null);
            jSONObjectE.put(MessagingConstants.ContentCard.UIKeys.TEMPLATE, jSONObject);
            y3 y3VarF = f();
            if (y3VarF != null && y3VarF.y()) {
                y3 y3VarF2 = f();
                jSONObjectE.put("respond_with", y3VarF2 != null ? y3VarF2.forJsonPut() : null);
            }
            return jSONObjectE;
        } catch (JSONException e) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e, b.b);
            return null;
        }
    }

    @Override // bo.app.r, bo.app.a2
    public y3 f() {
        return this.A;
    }

    @Override // bo.app.r, bo.app.n2
    public w1 m() {
        return this.B;
    }

    public final long t() {
        return this.y;
    }

    public final u2 u() {
        return this.u;
    }

    public final z2 v() {
        return this.z;
    }

    @Override // bo.app.r, bo.app.n2
    public void a(i2 i2Var, i2 i2Var2, p2 p2Var) {
        Intrinsics.checkNotNullParameter(i2Var, "internalPublisher");
        Intrinsics.checkNotNullParameter(i2Var2, "externalPublisher");
        Intrinsics.checkNotNullParameter(p2Var, "responseError");
        super.a(i2Var, i2Var2, p2Var);
        if (p2Var instanceof g) {
            i2Var.a(new s6(this.u, this.t), s6.class);
        }
    }

    @Override // bo.app.r, bo.app.n2
    public boolean a(p2 p2Var) {
        Intrinsics.checkNotNullParameter(p2Var, "responseError");
        if (!(p2Var instanceof p3) && !(p2Var instanceof e5)) {
            return false;
        }
        long jE = this.u.e() + this.w;
        if (DateTimeUtils.nowInMilliseconds() < jE) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new c(jE), 2, (Object) null);
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new d(jE, this), 3, (Object) null);
        return false;
    }

    private final long a(q2 q2Var) {
        if (q2Var.k() == -1) {
            return TimeUnit.SECONDS.toMillis(q2Var.o() + 30);
        }
        return q2Var.k();
    }
}
