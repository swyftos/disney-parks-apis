package yj;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p8 implements bj.d.b {
    public final k5 a;
    public final q7 b;
    public final ExecutorService c;
    public final xi.b d;
    public final bj.d e;
    public final t4 f;
    public final v5 g;
    public final aj.c h;
    public int i;
    public ri j;

    public static final class a extends Lambda implements Function1<JSONObject, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
            p8.this.b(jSONObject);
            return Unit.INSTANCE;
        }
    }

    public p8(k5 k5Var, q7 q7Var, ExecutorService executorService, rc rcVar, xi.b bVar, bj.d dVar, t4 t4Var, v5 v5Var) {
        Intrinsics.checkNotNullParameter(k5Var, "eventStorage");
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(executorService, "threadExecutor");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(t4Var, "eventSendingManager");
        Intrinsics.checkNotNullParameter(v5Var, "eventUrlGenerator");
        this.a = k5Var;
        this.b = q7Var;
        this.c = executorService;
        this.d = bVar;
        this.e = dVar;
        this.f = t4Var;
        this.g = v5Var;
        this.h = new aj.c("EventsProcessor");
        this.i = 100;
        a aVar = new a();
        kotlinx.coroutines.f2 f2Var = rcVar.g;
        if (f2Var != null) {
            kotlinx.coroutines.f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        rcVar.g = null;
        rcVar.g = kotlinx.coroutines.i.d(rcVar.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new td(rcVar, aVar, null), 3, (Object) null);
        dVar.n(this);
        a();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0020, B:6:0x0030, B:15:0x004a, B:17:0x0052, B:18:0x0062, B:11:0x003f), top: B:46:0x0020, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    public static final void d(p8 p8Var, JSONObject jSONObject) {
        Integer numValueOf;
        boolean z;
        ri riVar;
        Intrinsics.checkNotNullParameter(p8Var, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$event");
        p8Var.h.f("processing event: " + jSONObject);
        k5 k5Var = p8Var.a;
        synchronized (k5Var) {
            Intrinsics.checkNotNullParameter(jSONObject, "event");
            k5Var.h();
            if (jSONObject.has("sn")) {
                try {
                    numValueOf = Integer.valueOf(jSONObject.getInt("sn"));
                } catch (JSONException e) {
                    wd.a(k5Var.c, "Error getting the session number 'sn' for a specific event", e);
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            z = true;
            if (numValueOf == null) {
                k5Var.e(jSONObject, k5Var.g, k5Var.f);
                k5Var.h++;
            } else if (numValueOf.intValue() != k5Var.g) {
                k5Var.e(jSONObject, numValueOf.intValue(), k5Var.a(numValueOf.intValue()));
            } else {
                k5Var.e(jSONObject, k5Var.g, k5Var.f);
                k5Var.h++;
            }
        }
        boolean zB = p8Var.e.b(bj.c.LOCAL_LOG_VISUALIZER_MODE, false);
        boolean z2 = p8Var.a.h >= p8Var.i;
        if (jSONObject.has("ea")) {
            try {
                int i = jSONObject.getInt("ea");
                if (i != 24 && i != 2) {
                    z = false;
                }
            } catch (JSONException e2) {
                wd.a(p8Var.h, "Error getting event action 'ea' for a specific event", e2);
            }
        } else {
            z = false;
        }
        if ((zB || z2 || z) && (riVar = p8Var.j) != null) {
            p8Var.a.c();
            Intrinsics.checkNotNullExpressionValue(riVar.a.submit(new ri.a(riVar)), "threadExecutor.submit(DispatchBucketsCallable())");
        }
    }

    public final void a() {
        JsonConfig.ProjectConfiguration projectConfigurationB = this.d.b();
        if (projectConfigurationB != null) {
            this.h.f("Updating the configuration in EventsProcessor with collector endpoint: " + projectConfigurationB.getEndpoint() + " and maxBucketSize: " + projectConfigurationB.getBucketSize());
            String strA = ej.v.a(projectConfigurationB.getEndpoint());
            ri riVar = this.j;
            if (riVar != null) {
                Intrinsics.checkNotNullParameter(strA, "collectorsEndpoint");
                riVar.d = strA;
            }
            if (this.j == null) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
                this.j = new ri(executorServiceNewSingleThreadExecutor, this.a, new zi.a(), strA, this.b, this.e, this.f, this.g);
            }
            this.i = projectConfigurationB.getBucketSize();
        }
    }

    public final void b(final JSONObject jSONObject) {
        this.c.submit(new Runnable() { // from class: yj.o8
            @Override // java.lang.Runnable
            public final void run() {
                p8.d(this.a, jSONObject);
            }
        });
    }

    @Override // bj.d.b
    public final void c(bj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        if (cVar == bj.c.RAW_CONFIGURATION_AS_JSON) {
            a();
        }
    }
}
