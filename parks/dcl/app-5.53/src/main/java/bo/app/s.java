package bo.app;

import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.BrazeNetworkFailureEvent;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.events.FeedUpdatedEvent;
import com.braze.events.NoMatchingTriggerEvent;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class s {
    public static final a l = new a(null);
    private static final String m = BrazeLogger.getBrazeLogTag(s.class);
    private final a2 a;
    private final j2 b;
    private final i2 c;
    private final i2 d;
    private final p1 e;
    private final z1 f;
    private final l5 g;
    private final a0 h;
    private final y0 i;
    private final g0 j;
    private final Map k;

    public static final class a {

        /* JADX INFO: renamed from: bo.app.s$a$a, reason: collision with other inner class name */
        static final class C0029a extends Lambda implements Function0 {
            final /* synthetic */ Object b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0029a(Object obj) {
                super(0);
                this.b = obj;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Encountered exception while parsing server response for " + this.b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Object obj, Function0 function0) {
            try {
                function0.invoke();
            } catch (Exception e) {
                BrazeLogger.INSTANCE.brazelog(obj, BrazeLogger.Priority.E, e, new C0029a(obj));
            }
        }
    }

    static final class b extends Lambda implements Function0 {
        final /* synthetic */ b5 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(b5 b5Var) {
            super(0);
            this.b = b5Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not parse request parameters for POST request to " + this.b + ", cancelling request.";
        }
    }

    static final class c extends Lambda implements Function0 {
        final /* synthetic */ Exception b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Exception exc) {
            super(0);
            this.b = exc;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Experienced network communication exception processing API response. Sending network error event. " + this.b.getMessage();
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Experienced exception processing API response. Failing task.";
        }
    }

    static final class e extends Lambda implements Function0 {
        final /* synthetic */ z c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(z zVar, String str) {
            super(0);
            this.c = zVar;
            this.d = str;
        }

        public final void a() throws JSONException {
            ContentCardsUpdatedEvent contentCardsUpdatedEventA = s.this.h.a(this.c, this.d);
            if (contentCardsUpdatedEventA != null) {
                s.this.d.a(contentCardsUpdatedEventA, ContentCardsUpdatedEvent.class);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() throws JSONException {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class f extends Lambda implements Function0 {
        final /* synthetic */ JSONArray c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(JSONArray jSONArray) {
            super(0);
            this.c = jSONArray;
        }

        public final void a() {
            s.this.c.a(new k1(this.c), k1.class);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class g extends Lambda implements Function0 {
        final /* synthetic */ JSONArray c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(JSONArray jSONArray, String str) {
            super(0);
            this.c = jSONArray;
            this.d = str;
        }

        public final void a() {
            FeedUpdatedEvent feedUpdatedEventA = s.this.e.a(this.c, this.d);
            if (feedUpdatedEventA != null) {
                s.this.d.a(feedUpdatedEventA, FeedUpdatedEvent.class);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class h extends Lambda implements Function0 {
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(List list) {
            super(0);
            this.c = list;
        }

        public final void a() {
            s.this.c.a(new t1(this.c), t1.class);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class i extends Lambda implements Function0 {
        final /* synthetic */ j5 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(j5 j5Var) {
            super(0);
            this.c = j5Var;
        }

        public final void a() {
            s.this.g.a(this.c);
            s.this.c.a(new k5(this.c), k5.class);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class j extends Lambda implements Function0 {
        final /* synthetic */ IInAppMessage c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(IInAppMessage iInAppMessage, String str) {
            super(0);
            this.c = iInAppMessage;
            this.d = str;
        }

        public final void a() {
            if (s.this.a instanceof a6) {
                this.c.setExpirationTimestamp(((a6) s.this.a).t());
                s.this.c.a(new d3(((a6) s.this.a).u(), ((a6) s.this.a).v(), this.c, this.d), d3.class);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class k extends Lambda implements Function0 {
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(List list) {
            super(0);
            this.c = list;
        }

        public final void a() {
            s.this.c.a(new u6(this.c), u6.class);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    static final class l extends Lambda implements Function0 {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str) {
            super(0);
            this.b = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Processing server response payload for user with id: " + this.b;
        }
    }

    static final class m extends Lambda implements Function0 {
        final /* synthetic */ p2 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(p2 p2Var) {
            super(0);
            this.b = p2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Received server error from request: " + this.b.a();
        }
    }

    static final class n extends Lambda implements Function0 {
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(int i) {
            super(0);
            this.c = i;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Retrying request: " + s.this.a + " after delay of " + this.c + " ms";
        }
    }

    static final class o extends SuspendLambda implements Function2 {
        int b;
        final /* synthetic */ int c;
        final /* synthetic */ s d;

        static final class a extends Lambda implements Function0 {
            final /* synthetic */ s b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s sVar) {
                super(0);
                this.b = sVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "Adding retried request to dispatch: " + this.b.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i, s sVar, Continuation continuation) {
            super(2, continuation);
            this.c = i;
            this.d = sVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new o(this.c, this.d, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.c;
                this.b = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, s.m, BrazeLogger.Priority.V, (Throwable) null, new a(this.d), 4, (Object) null);
            this.d.f.a(this.d.a);
            return Unit.INSTANCE;
        }
    }

    static final class p extends Lambda implements Function0 {
        public static final p b = new p();

        p() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Api response was null, failing task.";
        }
    }

    public s(a2 a2Var, j2 j2Var, i2 i2Var, i2 i2Var2, p1 p1Var, z1 z1Var, l5 l5Var, a0 a0Var, y0 y0Var, g0 g0Var) {
        Intrinsics.checkNotNullParameter(a2Var, "request");
        Intrinsics.checkNotNullParameter(j2Var, "httpConnector");
        Intrinsics.checkNotNullParameter(i2Var, "internalPublisher");
        Intrinsics.checkNotNullParameter(i2Var2, "externalPublisher");
        Intrinsics.checkNotNullParameter(p1Var, "feedStorageProvider");
        Intrinsics.checkNotNullParameter(z1Var, "brazeManager");
        Intrinsics.checkNotNullParameter(l5Var, "serverConfigStorage");
        Intrinsics.checkNotNullParameter(a0Var, "contentCardsStorage");
        Intrinsics.checkNotNullParameter(y0Var, "endpointMetadataProvider");
        Intrinsics.checkNotNullParameter(g0Var, "dataSyncPolicyProvider");
        this.a = a2Var;
        this.b = j2Var;
        this.c = i2Var;
        this.d = i2Var2;
        this.e = p1Var;
        this.f = z1Var;
        this.g = l5Var;
        this.h = a0Var;
        this.i = y0Var;
        this.j = g0Var;
        Map mapA = y4.a();
        this.k = mapA;
        a2Var.a(mapA);
    }

    public final bo.app.d b() {
        try {
            this.a.a(Long.valueOf(DateTimeUtils.nowInSeconds()));
            b5 b5VarI = this.a.i();
            JSONObject jSONObjectE = this.a.e();
            try {
                if (jSONObjectE == null) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new b(b5VarI), 2, (Object) null);
                    return null;
                }
                this.k.put("X-Braze-Last-Req-Ms-Ago", String.valueOf(this.i.a(b5VarI)));
                if (!(this.a instanceof h0) || this.j.c()) {
                    this.k.put("X-Braze-Req-Attempt", String.valueOf(this.i.a(b5VarI, this.a instanceof h0)));
                } else {
                    this.k.put("X-Braze-Req-Attempt", "1");
                }
                return new bo.app.d(this.b.a(b5VarI, this.k, jSONObjectE), this.a, this.f);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        Exception exc = e;
        if (exc instanceof o3) {
            BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, exc, new c(exc));
            this.c.a(new z4(this.a), z4.class);
            this.d.a(new BrazeNetworkFailureEvent(exc, this.a), BrazeNetworkFailureEvent.class);
        }
        BrazeLogger.INSTANCE.brazelog(this, BrazeLogger.Priority.E, exc, d.b);
        return null;
    }

    public final void c() {
        s sVar;
        bo.app.d dVarB = b();
        if (dVarB != null) {
            a(dVarB);
            this.c.a(new a5(this.a), a5.class);
            if (dVarB.c() instanceof e5) {
                this.c.a(new o0(this.a), o0.class);
            } else {
                this.c.a(new q0(this.a), q0.class);
            }
            sVar = this;
        } else {
            sVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, sVar, BrazeLogger.Priority.W, (Throwable) null, p.b, 2, (Object) null);
            p3 p3Var = new p3("An error occurred during request processing, resulting in no valid response being received. Check the error log for more details.", sVar.a);
            sVar.a.a(sVar.c, sVar.d, p3Var);
            sVar.c.a(new o0(sVar.a), o0.class);
            sVar.a(p3Var);
        }
        sVar.a.b(sVar.c);
    }

    public final void a(bo.app.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "apiResponse");
        if (dVar.c() == null) {
            this.i.b(this.a.i(), this.a instanceof h0);
            this.a.a(this.c, this.d, dVar);
        } else {
            a(dVar.c());
            this.a.a(this.c, this.d, dVar.c());
        }
        b(dVar);
    }

    public final void a(p2 p2Var) {
        Intrinsics.checkNotNullParameter(p2Var, "responseError");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, BrazeLogger.Priority.W, (Throwable) null, new m(p2Var), 2, (Object) null);
        this.c.a(new m5(p2Var), m5.class);
        if (this.a.a(p2Var)) {
            int iA = this.a.m().a();
            BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, new n(iA), 3, (Object) null);
            BuildersKt.launch$default(BrazeCoroutineScope.INSTANCE, (CoroutineContext) null, (CoroutineStart) null, new o(iA, this, null), 3, (Object) null);
            return;
        }
        a2 a2Var = this.a;
        if (a2Var instanceof a6) {
            i2 i2Var = this.d;
            String strD = ((a6) a2Var).u().d();
            Intrinsics.checkNotNullExpressionValue(strD, "request.triggerEvent.triggerEventType");
            i2Var.a(new NoMatchingTriggerEvent(strD), NoMatchingTriggerEvent.class);
        }
    }

    private final void a(String str) {
        if (str != null) {
            this.c.a(new u0(str), u0.class);
        }
    }

    private final void a(JSONArray jSONArray, String str) {
        if (jSONArray != null) {
            l.a(jSONArray, new g(jSONArray, str));
        }
    }

    private final void a(z zVar, String str) {
        if (zVar != null) {
            l.a(zVar, new e(zVar, str));
        }
    }

    private final void a(j5 j5Var) {
        if (j5Var != null) {
            l.a(j5Var, new i(j5Var));
        }
    }

    private final void a(List list) {
        if (list != null) {
            l.a(list, new h(list));
        }
    }

    private final void a(JSONArray jSONArray) {
        if (jSONArray != null) {
            l.a(jSONArray, new f(jSONArray));
        }
    }

    private final void a(IInAppMessage iInAppMessage, String str) {
        if (iInAppMessage != null) {
            l.a(iInAppMessage, new j(iInAppMessage, str));
        }
    }

    public final void b(bo.app.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "apiResponse");
        String strA = this.f.a();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new l(strA), 2, (Object) null);
        a(dVar.e(), strA);
        a(dVar.a(), strA);
        a(dVar.i());
        b(dVar.k());
        a(dVar.f());
        a(dVar.d());
        a(dVar.j(), strA);
        a(dVar.b());
    }

    private final void b(List list) {
        if (list != null) {
            l.a(list, new k(list));
        }
    }
}
