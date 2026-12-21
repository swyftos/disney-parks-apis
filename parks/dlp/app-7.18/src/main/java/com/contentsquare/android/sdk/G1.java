package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.http.HttpConnection;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.utils.UriBuilder;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class G1 implements PreferencesStore.PreferencesStoreListener {

    @NotNull
    public final C0371z1 a;

    @NotNull
    public final E1 b;

    @NotNull
    public final ExecutorService c;

    @NotNull
    public final Configuration d;

    @NotNull
    public final PreferencesStore e;

    @NotNull
    public final C0362y1 f;

    @NotNull
    public final A1 g;

    @NotNull
    public final Logger h;
    public int i;

    @Nullable
    public C0225k0 j;

    public static final class a extends Lambda implements Function1<JSONObject, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            JSONObject jSONObject = (JSONObject) obj;
            Intrinsics.checkNotNullParameter(jSONObject, "json");
            G1.this.a(jSONObject);
            return Unit.INSTANCE;
        }
    }

    public G1(@NotNull C0371z1 c0371z1, @NotNull E1 e1, @NotNull ExecutorService executorService, @NotNull C0214j c0214j, @NotNull Configuration configuration, @NotNull PreferencesStore preferencesStore, @NotNull C0362y1 c0362y1, @NotNull A1 a1) {
        Intrinsics.checkNotNullParameter(c0371z1, "eventStorage");
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(executorService, "threadExecutor");
        Intrinsics.checkNotNullParameter(c0214j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(c0362y1, "eventSendingManager");
        Intrinsics.checkNotNullParameter(a1, "eventUrlGenerator");
        this.a = c0371z1;
        this.b = e1;
        this.c = executorService;
        this.d = configuration;
        this.e = preferencesStore;
        this.f = c0362y1;
        this.g = a1;
        this.h = new Logger("EventsProcessor");
        this.i = 100;
        a aVar = new a();
        Job job = c0214j.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        c0214j.g = null;
        c0214j.g = BuildersKt.launch$default(c0214j.c, (CoroutineContext) null, (CoroutineStart) null, new C0234l(c0214j, aVar, null), 3, (Object) null);
        preferencesStore.registerOnChangedListener(this);
        b();
    }

    public final void a() {
        C0225k0 c0225k0 = this.j;
        if (c0225k0 != null) {
            this.a.a();
            Intrinsics.checkNotNullExpressionValue(c0225k0.a.submit(new C0225k0.a(c0225k0)), "threadExecutor.submit(DispatchBucketsCallable())");
        }
    }

    public final void b() {
        JsonConfig.ProjectConfiguration projectConfig = this.d.getProjectConfig();
        if (projectConfig != null) {
            this.h.d("Updating the configuration in EventsProcessor with collector endpoint: " + projectConfig.getEndpoint() + " and maxBucketSize: " + projectConfig.getBucketSize());
            String strBuildEventsUrl = UriBuilder.buildEventsUrl(projectConfig.getEndpoint());
            C0225k0 c0225k0 = this.j;
            if (c0225k0 != null) {
                Intrinsics.checkNotNullParameter(strBuildEventsUrl, "collectorsEndpoint");
                c0225k0.d = strBuildEventsUrl;
            }
            if (this.j == null) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
                this.j = new C0225k0(executorServiceNewSingleThreadExecutor, this.a, new HttpConnection(), strBuildEventsUrl, this.b, this.e, this.f, this.g);
            }
            this.i = projectConfig.getBucketSize();
        }
    }

    @Override // com.contentsquare.android.core.features.preferences.PreferencesStore.PreferencesStoreListener
    public final void onPreferenceChanged(@NotNull PreferencesKey preferencesKey) {
        Intrinsics.checkNotNullParameter(preferencesKey, "key");
        if (preferencesKey == PreferencesKey.RAW_CONFIGURATION_AS_JSON) {
            b();
        }
    }

    public final void a(final JSONObject jSONObject) {
        this.c.submit(new Runnable() { // from class: com.contentsquare.android.sdk.G1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                G1.a(this.f$0, jSONObject);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0071 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0021, B:6:0x0032, B:15:0x0059, B:17:0x0061, B:18:0x0071, B:11:0x0042), top: B:45:0x0021, inners: #0 }] */
    public static final void a(G1 g1, JSONObject jSONObject) {
        Integer numValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(g1, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$event");
        g1.h.d("processing event: " + jSONObject);
        C0371z1 c0371z1 = g1.a;
        synchronized (c0371z1) {
            Intrinsics.checkNotNullParameter(jSONObject, DatabaseConstants.EVENT_FIELD);
            c0371z1.b();
            if (jSONObject.has("sn")) {
                try {
                    numValueOf = Integer.valueOf(jSONObject.getInt("sn"));
                } catch (JSONException e) {
                    Q2.a(c0371z1.d, "Error getting the session number for the event = " + jSONObject, e);
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() != c0371z1.h) {
                    c0371z1.a(jSONObject, numValueOf.intValue(), c0371z1.a(numValueOf.intValue()));
                } else {
                    c0371z1.a(jSONObject, c0371z1.h, c0371z1.g);
                    c0371z1.i++;
                }
            } else {
                c0371z1.a(jSONObject, c0371z1.h, c0371z1.g);
                c0371z1.i++;
            }
        }
        boolean z2 = g1.e.getBoolean(PreferencesKey.LOCAL_LOG_VISUALIZER_MODE, false);
        boolean z3 = g1.a.i >= g1.i;
        try {
            z = jSONObject.has("ea") && jSONObject.getInt("ea") == 24;
        } catch (JSONException e2) {
            Q2.a(g1.h, "Error getting event action for the event " + jSONObject, e2);
        }
        if (z2 || z3 || z) {
            g1.a();
        }
    }
}
