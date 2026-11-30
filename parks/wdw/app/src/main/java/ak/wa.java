package ak;

import android.app.Activity;
import android.app.Application;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class wa {

    @NotNull
    public final Application a;

    @NotNull
    public final dj.a b;

    @NotNull
    public final rc c;

    @NotNull
    public final zi.b d;

    @NotNull
    public final p8 e;

    @NotNull
    public final p7 f;

    @NotNull
    public final dj.d g;

    @NotNull
    public final cj.c h;
    public boolean i;

    @Nullable
    public t6 j;

    @NotNull
    public final wj.b k;

    @NotNull
    public final f5 l;

    public wa(@NotNull Application application, @NotNull dj.a aVar, @NotNull rc rcVar, @NotNull zi.b bVar, @NotNull p8 p8Var, @NotNull p7 p7Var, @NotNull dj.d dVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(aVar, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(p8Var, "eventsProcessor");
        Intrinsics.checkNotNullParameter(p7Var, "componentListener");
        Intrinsics.checkNotNullParameter(dVar, "preferenceStore");
        this.a = application;
        this.b = aVar;
        this.c = rcVar;
        this.d = bVar;
        this.e = p8Var;
        this.f = p7Var;
        this.g = dVar;
        this.h = new cj.c("LegacyComponentsHolder");
        wj.b bVarJ = wj.b.j(application);
        Intrinsics.checkNotNullExpressionValue(bVarJ, "getInstance(application)");
        this.k = bVarJ;
        this.l = new f5(bVarJ, rcVar, bVar);
    }

    public final void a() {
        this.h.f("SDK started tracking...");
        if (this.i) {
            this.h.f("SDK was already tracking, moving along...");
        } else {
            if (this.b.a()) {
                String strG = this.b.g();
                if (strG != null) {
                    try {
                        this.h.f("sending hide event");
                        JSONObject jSONObject = new JSONObject(strG);
                        rc rcVar = this.c;
                        rcVar.getClass();
                        Intrinsics.checkNotNullParameter(jSONObject, "json");
                        kotlinx.coroutines.i.d(rcVar.c, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new rd(rcVar, jSONObject, null), 3, (Object) null);
                        this.h.f("hide event pending flag removed");
                    } catch (JSONException e) {
                        wd.a(this.h, "The serialized hide event failed to be parsed into JSON ", e);
                        Unit unit = Unit.INSTANCE;
                    }
                }
                this.b.c();
                this.b.d();
            }
            this.h.f("sending start event");
            rc rcVar2 = this.c;
            q7 q7VarD = this.k.d();
            Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
            rcVar2.a(q7.b(q7VarD, 0));
            if (this.j == null) {
                this.j = wj.c.d(this.a).b();
            }
            this.h.f("the session was validated, attaching listeners");
            t6 t6Var = this.j;
            if (t6Var != null) {
                Application application = this.a;
                Intrinsics.checkNotNullParameter(application, "application");
                application.registerActivityLifecycleCallbacks(t6Var);
                Activity activity = t6Var.i.a.get();
                if (activity != null) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    t6.d(activity, t6Var.q, t6Var.d);
                }
                ((rm) t6Var.g).i = true;
            }
            this.a.registerComponentCallbacks(this.f);
        }
        this.i = true;
    }

    public final void b() {
        if (this.i) {
            t6 t6Var = this.j;
            if (t6Var != null) {
                Application application = this.a;
                Intrinsics.checkNotNullParameter(application, "application");
                application.unregisterActivityLifecycleCallbacks(t6Var);
                rm rmVar = (rm) t6Var.g;
                rmVar.i = false;
                Activity activity = t6Var.m;
                if (activity != null) {
                    rmVar.b(activity);
                    t6Var.k.d(activity);
                }
                t6Var.m = null;
            }
            this.a.unregisterComponentCallbacks(this.f);
            this.j = null;
        } else {
            this.h.f("SDK was already stopped, moving along...");
        }
        this.i = false;
    }
}
