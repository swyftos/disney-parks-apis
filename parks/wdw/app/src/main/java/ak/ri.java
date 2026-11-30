package ak;

import android.net.Uri;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class ri {

    @NotNull
    public final ExecutorService a;

    @NotNull
    public final k5 b;

    @NotNull
    public final bj.a c;

    @NotNull
    public String d;

    @NotNull
    public final q7 e;

    @NotNull
    public final dj.d f;

    @NotNull
    public final t4 g;

    @NotNull
    public final v5 h;

    @NotNull
    public final cj.c i;

    public interface b {
        void a();
    }

    public interface c {
        void a();
    }

    public ri(@NotNull ExecutorService executorService, @NotNull k5 k5Var, @NotNull bj.a aVar, @NotNull String str, @NotNull q7 q7Var, @NotNull dj.d dVar, @NotNull t4 t4Var, @NotNull v5 v5Var) {
        Intrinsics.checkNotNullParameter(executorService, "threadExecutor");
        Intrinsics.checkNotNullParameter(k5Var, "eventStorageManager");
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(str, "eventsEndpoint");
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(t4Var, "eventSendingManager");
        Intrinsics.checkNotNullParameter(v5Var, "eventUrlGenerator");
        this.a = executorService;
        this.b = k5Var;
        this.c = aVar;
        this.d = str;
        this.e = q7Var;
        this.f = dVar;
        this.g = t4Var;
        this.h = v5Var;
        this.i = new cj.c("BucketsDispatcher");
    }

    @Instrumented
    public final class a implements Callable<Pair<? extends Boolean, ? extends String>> {

        @NotNull
        public final c a;

        @NotNull
        public final b b;
        public final /* synthetic */ ri c;

        public a(ri riVar, @NotNull c cVar, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(cVar, "onSuccess");
            Intrinsics.checkNotNullParameter(bVar, "onError");
            this.c = riVar;
            this.a = cVar;
            this.b = bVar;
        }

        public static final void a() {
        }

        public static final void b() {
        }

        public final boolean c() {
            LinkedList<Pair> linkedList;
            boolean z;
            k5 k5Var = this.c.b;
            synchronized (k5Var) {
                try {
                    k5Var.h();
                    linkedList = new LinkedList();
                    String str = k5Var.d + File.separator + "evts";
                    Iterator it = CollectionsKt.sorted(k5Var.b(str)).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (iIntValue >= 0) {
                            String str2 = str + File.separator + iIntValue;
                            if (k5Var.a.l(str2)) {
                                List<Integer> listB = k5Var.b(str2);
                                Iterator it2 = (iIntValue == k5Var.g ? CollectionsKt.dropLast(CollectionsKt.sorted(listB), 1) : CollectionsKt.sorted(listB)).iterator();
                                while (it2.hasNext()) {
                                    linkedList.add(new Pair(Integer.valueOf(iIntValue), Integer.valueOf(((Number) it2.next()).intValue())));
                                }
                            } else {
                                k5Var.c.h("Failed getting a writable folder at path " + iIntValue);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (Pair pair : linkedList) {
                int iIntValue2 = ((Number) pair.getFirst()).intValue();
                int iIntValue3 = ((Number) pair.getSecond()).intValue();
                Pair<String, List<JSONObject>> pairF = this.c.b.f(iIntValue2, iIntValue3);
                String str3 = (String) pairF.component1();
                List list = (List) pairF.component2();
                if (list.isEmpty()) {
                    this.c.i.f("Skipping the bucket: " + iIntValue3 + " for session: " + iIntValue2 + " because it was empty.");
                    this.c.b.d(iIntValue2, iIntValue3);
                } else {
                    t4 t4Var = this.c.g;
                    Intrinsics.checkNotNullParameter(list, "events");
                    if (list.isEmpty()) {
                        z = false;
                        break;
                    }
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z = false;
                            break;
                        }
                        JSONObject jSONObject = (JSONObject) it3.next();
                        try {
                            if (jSONObject.has("ea") && jSONObject.getInt("ea") == 24) {
                                z = true;
                                break;
                            }
                        } catch (JSONException e) {
                            wd.a(t4Var.a, "Error getting the event action 'ea' for a specific event", e);
                        }
                    }
                    q7 q7Var = this.c.e;
                    d8.a aVar = new d8.a(q7Var.a);
                    JsonConfig.ProjectConfiguration projectConfigurationB = q7Var.c.b();
                    aVar.l = projectConfigurationB != null ? projectConfigurationB.getCsProjectId() : 0;
                    aVar.k = q7Var.b.getUserId();
                    Intrinsics.checkNotNullParameter(list, "payload");
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        aVar.i.put((JSONObject) it4.next());
                    }
                    if (str3 != null) {
                        aVar.k = str3;
                    }
                    d8 d8Var = new d8(aVar);
                    cj.c cVar = r7.a;
                    Intrinsics.checkNotNullParameter(d8Var, "events");
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("pid", d8Var.b);
                        jSONObject2.put("uid", d8Var.a);
                        jSONObject2.put("dt", d8Var.c.getValue());
                        jSONObject2.put("os", d8Var.d);
                        jSONObject2.put("l", d8Var.e);
                        jSONObject2.put("tz", d8Var.h);
                        jSONObject2.put("to", d8Var.i);
                        jSONObject2.put("r", d8Var.j);
                        jSONObject2.put("pl", d8Var.k);
                        jSONObject2.put("now", d8Var.l);
                        jSONObject2.put("dmo", d8Var.f);
                        jSONObject2.put("dma", d8Var.g);
                    } catch (JSONException e2) {
                        wd.a(r7.a, "[EventsBundle] Error in json proxy", e2);
                    }
                    this.c.i.f("Calling HTTP request for bucket of " + list.size() + " items");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (this.c.f.b(dj.c.LOCAL_LOG_VISUALIZER_MODE, false)) {
                        linkedHashMap.put("cs-log-request", "true");
                    }
                    ri riVar = this.c;
                    v5 v5Var = riVar.h;
                    String str4 = riVar.d;
                    String str5 = aVar.k;
                    Intrinsics.checkNotNullParameter(str4, "eventsEndpoint");
                    Intrinsics.checkNotNullParameter(list, "bucketContent");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    JsonConfig.ProjectConfiguration projectConfigurationB2 = v5Var.a.b();
                    if (projectConfigurationB2 != null) {
                        linkedHashMap2.put("pid", String.valueOf(projectConfigurationB2.getCsProjectId()));
                    }
                    if (str5 != null) {
                        linkedHashMap2.put("uu", str5);
                    }
                    JSONObject jSONObject3 = (JSONObject) CollectionsKt.firstOrNull(list);
                    if (jSONObject3 != null) {
                        int iOptInt = jSONObject3.optInt("sn", -1);
                        Integer numValueOf = Integer.valueOf(iOptInt);
                        if (iOptInt == -1) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            linkedHashMap2.put("sn", String.valueOf(numValueOf.intValue()));
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("vo");
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("sv", ResidentOffersDataFactory.EMPTY_STRING);
                            Intrinsics.checkNotNullExpressionValue(strOptString, "sv");
                            if (strOptString.length() <= 0) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                linkedHashMap2.put("sv", strOptString);
                            }
                            String strOptString2 = jSONObjectOptJSONObject.optString("av", ResidentOffersDataFactory.EMPTY_STRING);
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "av");
                            if (strOptString2.length() <= 0) {
                                strOptString2 = null;
                            }
                            if (strOptString2 != null) {
                                linkedHashMap2.put("av", strOptString2);
                            }
                        }
                    }
                    if (zi.c.a(pi.a.INSTANCE.a(), "endofscreenview_event")) {
                        linkedHashMap2.put("hlm", String.valueOf(z));
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(str4).buildUpon();
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    String string = builderBuildUpon.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
                    bj.a aVar2 = this.c.c;
                    String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(string2, "jsonData.toString()");
                    if (!aVar2.f(string, string2, linkedHashMap).p()) {
                        this.c.i.h("Could not send the bucket: " + iIntValue3 + " for session " + iIntValue2 + " with payload: " + list + ". Breaking the chain in order to retry later.");
                        return false;
                    }
                    this.c.i.f("The bucket: " + iIntValue3 + " for session: " + iIntValue2 + " with size " + list.size() + " was successfully sent.");
                    this.c.b.d(iIntValue2, iIntValue3);
                }
            }
            return true;
        }

        @Override // java.util.concurrent.Callable
        public final Pair<? extends Boolean, ? extends String> call() {
            try {
                this.c.i.f("Fetching the unsent buckets...");
                if (c()) {
                    this.a.a();
                    return new Pair<>(Boolean.TRUE, "All buckets were processed");
                }
                this.b.a();
                return new Pair<>(Boolean.FALSE, "The process was interrupted due to a problem in the chain");
            } catch (Exception e) {
                wd.a(this.c.i, "An exception was thrown while trying to send the buckets", e);
                this.b.a();
                Boolean bool = Boolean.FALSE;
                String message = e.getMessage();
                if (message == null) {
                    message = ResidentOffersDataFactory.EMPTY_STRING;
                }
                return new Pair<>(bool, message);
            }
        }

        public /* synthetic */ a(ri riVar) {
            this(riVar, new c() { // from class: ak.pi
                @Override // ak.ri.c
                public final void a() {
                    ri.a.a();
                }
            }, new b() { // from class: ak.qi
                @Override // ak.ri.b
                public final void a() {
                    ri.a.b();
                }
            });
        }
    }
}
