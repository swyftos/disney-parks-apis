package bo.app;

import com.braze.support.BrazeLogger;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class l4 extends r {
    public static final a x = new a(null);
    private final List t;
    private final boolean u;
    private final boolean v;
    private final w1 w;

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
            return "PushDeliverySendRequest failed.";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ long b;
        final /* synthetic */ l4 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j, l4 l4Var) {
            super(0);
            this.b = j;
            this.c = l4Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Scheduling a retry of PushDeliverySendRequest after a delay of " + this.b + " ms. " + this.c;
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "PushDeliverySendRequest executed successfully.";
        }
    }

    static final class e extends Lambda implements Function0 {
        public static final e b = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Experienced JSONException while creating PushDeliverySendRequest. Returning null.";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(l5 l5Var, String str, String str2, List list) {
        super(new b5(str + "push/delivery_events"), str2, l5Var);
        Intrinsics.checkNotNullParameter(l5Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        Intrinsics.checkNotNullParameter(list, "pushDeliveryEvents");
        this.t = list;
        this.w = new i1(l5Var.j() * 2, 0, l5Var.k(), l5Var.l(), 2, null);
    }

    @Override // bo.app.n2
    public void a(i2 i2Var, i2 i2Var2, bo.app.d dVar) {
        Intrinsics.checkNotNullParameter(i2Var, "internalPublisher");
        Intrinsics.checkNotNullParameter(i2Var2, "externalPublisher");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, d.b, 3, (Object) null);
    }

    @Override // bo.app.r, bo.app.a2
    public boolean c() {
        return this.u;
    }

    @Override // bo.app.r, bo.app.a2
    public JSONObject e() {
        JSONObject jSONObjectE = super.e();
        if (jSONObjectE == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (j4 j4Var : this.t) {
                j4Var.a(a());
                jSONArray.put(j4Var.forJsonPut());
            }
            String strA = a();
            if (strA != null && !StringsKt.isBlank(strA)) {
                jSONObjectE.put("user_id", a());
            }
            jSONObjectE.put("events", jSONArray);
            return jSONObjectE;
        } catch (JSONException e2) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.W, e2, e.b);
            return null;
        }
    }

    @Override // bo.app.r, bo.app.a2
    public boolean h() {
        return this.v;
    }

    @Override // bo.app.r, bo.app.n2
    public w1 m() {
        return this.w;
    }

    public final List t() {
        return this.t;
    }

    @Override // bo.app.r, bo.app.n2
    public void a(i2 i2Var, i2 i2Var2, p2 p2Var) {
        Intrinsics.checkNotNullParameter(i2Var, "internalPublisher");
        Intrinsics.checkNotNullParameter(i2Var2, "externalPublisher");
        Intrinsics.checkNotNullParameter(p2Var, "responseError");
        super.a(i2Var, i2Var2, p2Var);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, BrazeLogger.Priority.W, (Throwable) null, b.b, 2, (Object) null);
        if ((p2Var instanceof p3) || (p2Var instanceof e5)) {
            long jA = m().a();
            BrazeLogger.brazelog$default(brazeLogger, this, BrazeLogger.Priority.I, (Throwable) null, new c(jA, this), 2, (Object) null);
            i2Var.a(new d5(jA), d5.class);
        }
    }
}
