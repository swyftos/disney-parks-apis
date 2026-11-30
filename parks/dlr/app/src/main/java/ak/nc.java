package ak;

import android.app.Application;
import com.contentsquare.android.internal.core.telemetry.event.CustomEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTelemetryManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1855#2,2:280\n766#2:282\n857#2,2:283\n1855#2,2:285\n1855#2,2:287\n1855#2,2:289\n1855#2,2:291\n*S KotlinDebug\n*F\n+ 1 TelemetryManager.kt\ncom/contentsquare/android/internal/core/telemetry/processing/TelemetryManager\n*L\n214#1:280,2\n220#1:282\n220#1:283,2\n220#1:285,2\n264#1:287,2\n268#1:289,2\n272#1:291,2\n*E\n"})
public final class nc implements dj.d.b {

    @NotNull
    public final rg a;

    @NotNull
    public final androidx.view.e0 b;

    @NotNull
    public final qe c;

    @NotNull
    public final ie d;

    @NotNull
    public final ea e;

    @NotNull
    public final i f;

    @NotNull
    public final p0 g;

    @NotNull
    public final h h;

    @NotNull
    public final cj.c i;

    @NotNull
    public final ArrayList j;

    @NotNull
    public final ArrayList k;
    public long l;

    @Nullable
    public Long m;

    @NotNull
    public final kotlinx.coroutines.p0 n;
    public boolean o;

    @NotNull
    public final uj.a p;

    @NotNull
    public int q;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dj.c.values().length];
            try {
                iArr[dj.c.RAW_CONFIGURATION_AS_JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dj.c.FORGET_ME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public nc(Application application, dj.d dVar, androidx.view.e0 e0Var, qe qeVar, ie ieVar, h hVar, fj.e eVar, zi.b bVar) {
        rg rgVar = new rg();
        ea eaVar = new ea();
        i iVar = new i();
        p0 p0Var = new p0(0);
        bj.a aVar = new bj.a();
        gj.h hVar2 = new gj.h();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(rgVar, "telemetryReportProcessor");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(qeVar, "telemetryPolicy");
        Intrinsics.checkNotNullParameter(ieVar, "customEventCollector");
        Intrinsics.checkNotNullParameter(eaVar, "apiUsageCollector");
        Intrinsics.checkNotNullParameter(iVar, "timeCollector");
        Intrinsics.checkNotNullParameter(p0Var, "appLifeCycleEventCollector");
        Intrinsics.checkNotNullParameter(hVar, "staticCollector");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(hVar2, "fileStorageUtil");
        this.a = rgVar;
        this.b = e0Var;
        this.c = qeVar;
        this.d = ieVar;
        this.e = eaVar;
        this.f = iVar;
        this.g = p0Var;
        this.h = hVar;
        this.i = new cj.c("TelemetryManager");
        this.j = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = System.currentTimeMillis();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.n = kotlinx.coroutines.q0.a(kotlinx.coroutines.v1.c(executorServiceNewSingleThreadExecutor));
        this.o = true;
        this.p = new uj.a(this);
        this.q = 2;
        try {
            dVar.n(this);
            c(new r(hVar));
            c(new r1(new e2(bj.a.INSTANCE.a()), dVar));
            c(new tc(ieVar, new ob(hVar2, application, "custom")));
            c(new mm(iVar, new ak(hVar2, application)));
            c(new ak.a(p0Var, new ob(hVar2, application, "life_cycle")));
            c(new o2(eaVar, new ob(hVar2, application, "api_usage"), dVar));
            t9 t9Var = new t9(aVar, eVar, bVar);
            Intrinsics.checkNotNullParameter(t9Var, "subscriber");
            if (arrayList.contains(t9Var)) {
                return;
            }
            arrayList.add(t9Var);
        } catch (Throwable th2) {
            wd.a(this.i, "Failed to initialize Telemetry service", th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1 A[LOOP:1: B:35:0x00cb->B:37:0x00d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:45:0x0119 A[LOOP:3: B:43:0x0113->B:45:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0145 A[LOOP:4: B:48:0x013f->B:50:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x017c A[LOOP:5: B:52:0x0176->B:54:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0194 A[LOOP:6: B:56:0x018e->B:58:0x0194, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(nc ncVar, String str, ContinuationImpl continuationImpl) throws JSONException {
        pd pdVar;
        nc ncVar2;
        Iterator it;
        String str2;
        String str3;
        Long l;
        long jCurrentTimeMillis;
        rf rfVar;
        rg rgVar;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ArrayList arrayList;
        JSONObject jSONObject3;
        ArrayList arrayList2;
        Iterator<String> itKeys;
        Iterator it2;
        Iterator it3;
        Iterator<String> itKeys2;
        Iterator<String> itKeys3;
        ncVar.getClass();
        if (continuationImpl instanceof pd) {
            pdVar = (pd) continuationImpl;
            int i = pdVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                pdVar.t = i - Integer.MIN_VALUE;
            } else {
                pdVar = new pd(ncVar, continuationImpl);
            }
        } else {
            pdVar = new pd(ncVar, continuationImpl);
        }
        Object obj = pdVar.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = pdVar.t;
        if (i2 != 0) {
            if (i2 == 1) {
                it = pdVar.q;
                String str4 = pdVar.p;
                nc ncVar3 = pdVar.o;
                ResultKt.throwOnFailure(obj);
                str2 = str4;
                ncVar2 = ncVar3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str5 = pdVar.p;
                ncVar2 = pdVar.o;
                ResultKt.throwOnFailure(obj);
                str3 = str5;
            }
            l = ncVar2.m;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            long j = jCurrentTimeMillis;
            rgVar = ncVar2.a;
            rgVar.getClass();
            jSONObject = new JSONObject();
            jSONObject2 = new JSONObject();
            ArrayList<JSONObject> arrayList3 = rgVar.a;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (JSONObject jSONObject4 : arrayList3) {
                itKeys3 = jSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "event.keys()");
                while (itKeys3.hasNext()) {
                    String next = itKeys3.next();
                    jSONObject2.put(next, jSONObject4.get(next));
                }
                arrayList.add(Unit.INSTANCE);
            }
            Unit unit = Unit.INSTANCE;
            jSONObject.put("properties", jSONObject2);
            jSONObject3 = new JSONObject();
            ArrayList<JSONObject> arrayList4 = rgVar.b;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            for (JSONObject jSONObject5 : arrayList4) {
                itKeys2 = jSONObject5.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "event.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject3.put(next2, jSONObject5.get(next2));
                }
                arrayList2.add(Unit.INSTANCE);
            }
            Unit unit2 = Unit.INSTANCE;
            jSONObject.put("performance", jSONObject3);
            itKeys = rgVar.c.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "networkEvent.keys()");
            while (itKeys.hasNext()) {
                String next3 = itKeys.next();
                jSONObject.put(next3, rgVar.c.get(next3));
            }
            jSONObject.put("time", rgVar.d);
            jSONObject.put("lifecycle", rgVar.e);
            jSONObject.put("public", rgVar.f);
            rfVar = new rf(jSONObject, ncVar2.l, j, str3);
            it2 = ncVar2.k.iterator();
            while (it2.hasNext()) {
                ((mi) it2.next()).b(rfVar);
            }
            ncVar2.l = j;
            it3 = ncVar2.j.iterator();
            while (it3.hasNext()) {
                ((g9) it3.next()).c();
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        ncVar2 = ncVar;
        it = ncVar.j.iterator();
        str2 = str;
        while (it.hasNext()) {
            g9 g9Var = (g9) it.next();
            pdVar.o = ncVar2;
            pdVar.p = str2;
            pdVar.q = it;
            pdVar.t = 1;
            if (g9Var.a(pdVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        rg rgVar2 = ncVar2.a;
        ArrayList arrayList5 = ncVar2.j;
        pdVar.o = ncVar2;
        pdVar.p = str2;
        pdVar.q = null;
        pdVar.t = 2;
        if (rgVar2.a(arrayList5, pdVar) != coroutine_suspended) {
            str3 = str2;
            l = ncVar2.m;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            long j2 = jCurrentTimeMillis;
            rgVar = ncVar2.a;
            rgVar.getClass();
            jSONObject = new JSONObject();
            jSONObject2 = new JSONObject();
            ArrayList<JSONObject> arrayList6 = rgVar.a;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            while (r0.hasNext()) {
                itKeys3 = jSONObject4.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "event.keys()");
                while (itKeys3.hasNext()) {
                    String next4 = itKeys3.next();
                    jSONObject2.put(next4, jSONObject4.get(next4));
                }
                arrayList.add(Unit.INSTANCE);
            }
            Unit unit3 = Unit.INSTANCE;
            jSONObject.put("properties", jSONObject2);
            jSONObject3 = new JSONObject();
            ArrayList<JSONObject> arrayList7 = rgVar.b;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
            while (r0.hasNext()) {
                itKeys2 = jSONObject5.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "event.keys()");
                while (itKeys2.hasNext()) {
                    String next5 = itKeys2.next();
                    jSONObject3.put(next5, jSONObject5.get(next5));
                }
                arrayList2.add(Unit.INSTANCE);
            }
            Unit unit4 = Unit.INSTANCE;
            jSONObject.put("performance", jSONObject3);
            itKeys = rgVar.c.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "networkEvent.keys()");
            while (itKeys.hasNext()) {
                String next6 = itKeys.next();
                jSONObject.put(next6, rgVar.c.get(next6));
            }
            jSONObject.put("time", rgVar.d);
            jSONObject.put("lifecycle", rgVar.e);
            jSONObject.put("public", rgVar.f);
            rfVar = new rf(jSONObject, ncVar2.l, j2, str3);
            it2 = ncVar2.k.iterator();
            while (it2.hasNext()) {
                ((mi) it2.next()).b(rfVar);
            }
            ncVar2.l = j2;
            it3 = ncVar2.j.iterator();
            while (it3.hasNext()) {
                ((g9) it3.next()).c();
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final void b() {
        try {
            if (((nl) this.c.d.getValue()).b()) {
                e();
                return;
            }
            this.m = Long.valueOf(System.currentTimeMillis());
            this.q = 2;
            rg rgVar = this.a;
            rgVar.a.clear();
            rgVar.b.clear();
            rgVar.c = new JSONObject();
            rgVar.d = new JSONObject();
            rgVar.e = new JSONObject();
            rgVar.f = new JSONObject();
            kotlinx.coroutines.i.d(this.n, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new be(this, null), 3, (Object) null);
            this.i.f("Telemetry service stopped");
        } catch (Throwable th2) {
            wd.a(this.i, "Failed to start Telemetry service", th2);
        }
    }

    public final void c(@NotNull g9 g9Var) {
        Intrinsics.checkNotNullParameter(g9Var, "collectorAgent");
        if (this.j.contains(g9Var)) {
            return;
        }
        this.j.add(g9Var);
    }

    public final <T> void d(@NotNull String str, @NotNull T t) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        ie ieVar = this.d;
        String string = t.toString();
        CustomEvent customEvent = new CustomEvent(str, string);
        ieVar.getClass();
        Intrinsics.checkNotNullParameter(customEvent, "event");
        ieVar.b.put(str, customEvent);
        ieVar.a.f("Telemetry collected custom event: " + str + " with value: " + string);
    }

    public final void e() {
        if (this.q == 2) {
            this.q = 1;
            this.l = System.currentTimeMillis();
            this.m = null;
            this.i.f("Telemetry service started");
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                ((g9) it.next()).start();
            }
            this.b.getLifecycle().a(this.p);
            return;
        }
        ArrayList arrayList = this.j;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((g9) obj).a() == 2) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((g9) it2.next()).start();
        }
    }

    @Override // dj.d.b
    public final void l(@NotNull dj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        int i = a.a[cVar.ordinal()];
        if (i == 1 || i == 2) {
            b();
        }
    }
}
