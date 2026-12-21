package com.contentsquare.android.sdk;

import android.net.Uri;
import com.amplitude.android.TrackingOptions;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.http.HttpConnection;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.ConstantsKt;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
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

/* JADX INFO: renamed from: com.contentsquare.android.sdk.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0225k0 {

    @NotNull
    public final ExecutorService a;

    @NotNull
    public final C0371z1 b;

    @NotNull
    public final HttpConnection c;

    @NotNull
    public String d;

    @NotNull
    public final E1 e;

    @NotNull
    public final PreferencesStore f;

    @NotNull
    public final C0362y1 g;

    @NotNull
    public final A1 h;

    @NotNull
    public final Logger i;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.k0$a */
    public final class a implements Callable<Pair<? extends Boolean, ? extends String>> {

        @NotNull
        public final c a;

        @NotNull
        public final b b;
        public final /* synthetic */ C0225k0 c;

        public /* synthetic */ a(C0225k0 c0225k0) {
            this(c0225k0, new c() { // from class: com.contentsquare.android.sdk.k0$a$$ExternalSyntheticLambda0
                @Override // com.contentsquare.android.sdk.C0225k0.c
                public final void a() {
                    C0225k0.a.a();
                }
            }, new b() { // from class: com.contentsquare.android.sdk.k0$a$$ExternalSyntheticLambda1
                @Override // com.contentsquare.android.sdk.C0225k0.b
                public final void a() {
                    C0225k0.a.b();
                }
            });
        }

        public static final void a() {
        }

        public static final void b() {
        }

        public final boolean c() {
            LinkedList<Pair> linkedList;
            boolean z;
            C0225k0 c0225k0;
            C0371z1 c0371z1 = this.c.b;
            synchronized (c0371z1) {
                try {
                    c0371z1.b();
                    linkedList = new LinkedList();
                    String str = c0371z1.e + File.separator + "evts";
                    Iterator it = CollectionsKt.sorted(c0371z1.a(str)).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (iIntValue >= 0) {
                            String str2 = str + File.separator + iIntValue;
                            if (c0371z1.a.isFolderWritable(str2)) {
                                List<Integer> listA = c0371z1.a(str2);
                                Iterator it2 = (iIntValue == c0371z1.h ? CollectionsKt.dropLast(CollectionsKt.sorted(listA), 1) : CollectionsKt.sorted(listA)).iterator();
                                while (it2.hasNext()) {
                                    linkedList.add(new Pair(Integer.valueOf(iIntValue), Integer.valueOf(((Number) it2.next()).intValue())));
                                }
                            } else {
                                c0371z1.d.e("Failed getting a writable folder at path " + iIntValue);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (Pair pair : linkedList) {
                int iIntValue2 = ((Number) pair.getFirst()).intValue();
                int iIntValue3 = ((Number) pair.getSecond()).intValue();
                Pair<String, List<JSONObject>> pairB = this.c.b.b(iIntValue2, iIntValue3);
                String str3 = (String) pairB.component1();
                List list = (List) pairB.component2();
                if (list.isEmpty()) {
                    this.c.i.d("Skipping the bucket: " + iIntValue3 + " for session: " + iIntValue2 + " because it was empty.");
                    c0225k0 = this.c;
                } else {
                    C0362y1 c0362y1 = this.c.g;
                    c0362y1.getClass();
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
                            Q2.a(c0362y1.a, "Error getting the event action for the event " + jSONObject, e);
                        }
                    }
                    E1 e1 = this.c.e;
                    F1.a aVar = new F1.a(e1.a);
                    JsonConfig.ProjectConfiguration projectConfig = e1.d.getProjectConfig();
                    aVar.l = projectConfig != null ? projectConfig.getCsProjectId() : 0;
                    aVar.k = e1.c.a();
                    Intrinsics.checkNotNullParameter(list, "payload");
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        aVar.i.put((JSONObject) it4.next());
                    }
                    if (str3 != null) {
                        aVar.k = str3;
                    }
                    F1 f1 = new F1(aVar);
                    Logger logger = E2.a;
                    Intrinsics.checkNotNullParameter(f1, "events");
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("pid", f1.b);
                        jSONObject2.put("uid", f1.a);
                        jSONObject2.put("dt", f1.c.getValue());
                        jSONObject2.put("os", f1.d);
                        jSONObject2.put("l", f1.e);
                        jSONObject2.put("tz", f1.h);
                        jSONObject2.put("to", f1.i);
                        jSONObject2.put("r", f1.j);
                        jSONObject2.put("pl", f1.k);
                        jSONObject2.put("now", f1.l);
                        jSONObject2.put("dmo", f1.f);
                        jSONObject2.put(TrackingOptions.AMP_TRACKING_OPTION_DMA, f1.g);
                    } catch (JSONException e2) {
                        C0215j0.a(e2, new StringBuilder("[EventsBundle] Error in json proxy : "), E2.a, e2);
                    }
                    this.c.i.d("Calling HTTP request for bucket of " + list.size() + " items");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (this.c.f.getBoolean(PreferencesKey.LOCAL_LOG_VISUALIZER_MODE, false)) {
                        linkedHashMap.put("cs-log-request", "true");
                    }
                    C0225k0 c0225k1 = this.c;
                    A1 a1 = c0225k1.h;
                    String str4 = c0225k1.d;
                    String str5 = aVar.k;
                    a1.getClass();
                    Intrinsics.checkNotNullParameter(str4, "eventsEndpoint");
                    Intrinsics.checkNotNullParameter(list, "bucketContent");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    JsonConfig.ProjectConfiguration projectConfig2 = a1.a.getProjectConfig();
                    if (projectConfig2 != null) {
                        linkedHashMap2.put("pid", String.valueOf(projectConfig2.getCsProjectId()));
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
                            String strOptString = jSONObjectOptJSONObject.optString(DeviceInfo.LABEL_SDK_VERSION, "");
                            Intrinsics.checkNotNullExpressionValue(strOptString, DeviceInfo.LABEL_SDK_VERSION);
                            if (strOptString.length() <= 0) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                linkedHashMap2.put(DeviceInfo.LABEL_SDK_VERSION, strOptString);
                            }
                            String strOptString2 = jSONObjectOptJSONObject.optString(DeviceInfo.LABEL_APP_VERSION, "");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, DeviceInfo.LABEL_APP_VERSION);
                            if (strOptString2.length() <= 0) {
                                strOptString2 = null;
                            }
                            if (strOptString2 != null) {
                                linkedHashMap2.put(DeviceInfo.LABEL_APP_VERSION, strOptString2);
                            }
                        }
                    }
                    if (C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.END_OF_SCREEN_VIEW)) {
                        linkedHashMap2.put(ConstantsKt.QUERY_PARAM_HAS_LAST_MESSAGE, String.valueOf(z));
                    }
                    Uri.Builder builderBuildUpon = Uri.parse(str4).buildUpon();
                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                        builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                    }
                    String string = builderBuildUpon.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
                    HttpConnection httpConnection = this.c.c;
                    String string2 = jSONObject2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "jsonData.toString()");
                    if (!httpConnection.performPostWithJson(string, string2, linkedHashMap).success()) {
                        this.c.i.e("Could not send the bucket: " + iIntValue3 + " for session " + iIntValue2 + " with payload: " + list + ". Breaking the chain in order to retry later.");
                        return false;
                    }
                    this.c.i.d("The bucket: " + iIntValue3 + " for session: " + iIntValue2 + " with size " + list.size() + " was successfully sent.");
                    c0225k0 = this.c;
                }
                c0225k0.b.a(iIntValue2, iIntValue3);
            }
            return true;
        }

        @Override // java.util.concurrent.Callable
        public final Pair<? extends Boolean, ? extends String> call() {
            Pair<? extends Boolean, ? extends String> pair;
            try {
                this.c.i.d("Fetching the unsent buckets...");
                if (c()) {
                    this.a.a();
                    pair = new Pair<>(Boolean.TRUE, "All buckets were processed");
                } else {
                    this.b.a();
                    pair = new Pair<>(Boolean.FALSE, "The process was interrupted due to a problem in the chain");
                }
                return pair;
            } catch (Exception e) {
                Q2.a(this.c.i, "An exception was thrown while trying to send the buckets", e);
                this.b.a();
                Boolean bool = Boolean.FALSE;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                return new Pair<>(bool, message);
            }
        }

        public a(C0225k0 c0225k0, @NotNull c cVar, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(cVar, "onSuccess");
            Intrinsics.checkNotNullParameter(bVar, "onError");
            this.c = c0225k0;
            this.a = cVar;
            this.b = bVar;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.k0$b */
    public interface b {
        void a();
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.k0$c */
    public interface c {
        void a();
    }

    public C0225k0(@NotNull ExecutorService executorService, @NotNull C0371z1 c0371z1, @NotNull HttpConnection httpConnection, @NotNull String str, @NotNull E1 e1, @NotNull PreferencesStore preferencesStore, @NotNull C0362y1 c0362y1, @NotNull A1 a1) {
        Intrinsics.checkNotNullParameter(executorService, "threadExecutor");
        Intrinsics.checkNotNullParameter(c0371z1, "eventStorageManager");
        Intrinsics.checkNotNullParameter(httpConnection, "httpConnection");
        Intrinsics.checkNotNullParameter(str, "eventsEndpoint");
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(c0362y1, "eventSendingManager");
        Intrinsics.checkNotNullParameter(a1, "eventUrlGenerator");
        this.a = executorService;
        this.b = c0371z1;
        this.c = httpConnection;
        this.d = str;
        this.e = e1;
        this.f = preferencesStore;
        this.g = c0362y1;
        this.h = a1;
        this.i = new Logger("BucketsDispatcher");
    }
}
