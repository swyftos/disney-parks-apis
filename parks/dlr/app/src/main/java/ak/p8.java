package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class p8 implements dj.d.b {

    @NotNull
    public final k5 a;

    @NotNull
    public final q7 b;

    @NotNull
    public final ExecutorService c;

    @NotNull
    public final zi.b d;

    @NotNull
    public final dj.d e;

    @NotNull
    public final t4 f;

    @NotNull
    public final v5 g;

    @NotNull
    public final cj.c h;
    public int i;

    @Nullable
    public ri j;

    public static final class a extends Lambda implements Function1<JSONObject, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            p8.this.c(jSONObject);
            return Unit.INSTANCE;
        }
    }

    public p8(@NotNull k5 k5Var, @NotNull q7 q7Var, @NotNull ExecutorService executorService, @NotNull rc rcVar, @NotNull zi.b bVar, @NotNull dj.d dVar, @NotNull t4 t4Var, @NotNull v5 v5Var) {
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
        this.h = new cj.c("EventsProcessor");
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

    /* JADX WARN: Code duplicated, block: B:18:0x0065 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0021, B:6:0x0032, B:15:0x004d, B:17:0x0055, B:18:0x0065, B:11:0x0042), top: B:48:0x0021, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    public static final void b(p8 p8Var, JSONObject jSONObject) {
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
        boolean zB = p8Var.e.b(dj.c.LOCAL_LOG_VISUALIZER_MODE, false);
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
            String strA = gj.v.a(projectConfigurationB.getEndpoint());
            ri riVar = this.j;
            if (riVar != null) {
                Intrinsics.checkNotNullParameter(strA, "collectorsEndpoint");
                riVar.d = strA;
            }
            if (this.j == null) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
                this.j = new ri(executorServiceNewSingleThreadExecutor, this.a, new bj.a(), strA, this.b, this.e, this.f, this.g);
            }
            this.i = projectConfigurationB.getBucketSize();
        }
    }

    public final void c(final JSONObject jSONObject) {
        this.c.submit(new Runnable() { // from class: ak.o8
            @Override // java.lang.Runnable
            public final void run() {
                p8.b(this.a, jSONObject);
            }
        });
    }

    @Override // dj.d.b
    public final void l(@NotNull dj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        if (cVar == dj.c.RAW_CONFIGURATION_AS_JSON) {
            a();
        }
    }
}
