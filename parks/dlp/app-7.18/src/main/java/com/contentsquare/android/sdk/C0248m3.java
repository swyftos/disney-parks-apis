package com.contentsquare.android.sdk;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.net.SyslogConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0248m3 implements InterfaceC0132a7 {

    @NotNull
    public final Q3<C0278p3> a;

    @NotNull
    public final PreferencesStore b;

    @NotNull
    public final LinkedHashMap c;

    @NotNull
    public final CoroutineScope d;

    @Nullable
    public Job e;
    public boolean f;

    @NotNull
    public final Lazy g;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.m3$a */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.NetworkAgent$start$1", f = "NetworkAgent.kt", i = {}, l = {SyslogConstants.LOG_AUTHPRIV}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.m3$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0036a extends AdaptedFunctionReference implements Function2<C0278p3, Continuation<? super Unit>, Object>, SuspendFunction {
            public C0036a(InterfaceC0132a7 interfaceC0132a7) {
                super(2, interfaceC0132a7, C0248m3.class, DatabaseConstants.STORE_TABLE_NAME, "store(Lcom/contentsquare/android/internal/core/telemetry/event/NetworkMetric;)V", 4);
            }

            public final Object invoke(Object obj, Object obj2) {
                C0278p3 c0278p3 = (C0278p3) obj;
                C0248m3 c0248m3 = (C0248m3) ((AdaptedFunctionReference) this).receiver;
                C0248m3.a(c0248m3.c, StringsKt.substringBefore$default(c0278p3.d, CallerData.NA, (String) null, 2, (Object) null) + ".upload", c0278p3.a);
                C0248m3.a(c0248m3.c, StringsKt.substringBefore$default(c0278p3.d, CallerData.NA, (String) null, 2, (Object) null) + ".download", c0278p3.b);
                if (c0278p3.c) {
                    C0248m3.a(c0248m3.c, StringsKt.substringBefore$default(c0278p3.d, CallerData.NA, (String) null, 2, (Object) null) + ".failure", 1L);
                } else {
                    C0248m3.a(c0248m3.c, StringsKt.substringBefore$default(c0278p3.d, CallerData.NA, (String) null, 2, (Object) null) + ".success", 1L);
                }
                return Unit.INSTANCE;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C0248m3.this.new a(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return C0248m3.this.new a((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowOnEach = FlowKt.onEach(C0248m3.this.a.a(), new C0036a(C0248m3.this));
                this.a = 1;
                if (FlowKt.collect(flowOnEach, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public C0248m3() {
        throw null;
    }

    public C0248m3(C0258n3 c0258n3, PreferencesStore preferencesStore) {
        CoroutineDispatcher io = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(c0258n3, "networkMetricProvider");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(io, "dispatcher");
        this.a = c0258n3;
        this.b = preferencesStore;
        this.c = new LinkedHashMap();
        this.d = CoroutineScopeKt.CoroutineScope(io);
        this.g = LazyKt.lazy(C0238l3.a);
    }

    public static void a(Map map, String str, long j) {
        if (j <= 0) {
            return;
        }
        Long l = (Long) map.get(str);
        map.put(str, Long.valueOf((l != null ? l.longValue() : 0L) + j));
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String name = this.a.getName();
        LinkedHashMap linkedHashMap = this.c;
        Intrinsics.checkNotNull(linkedHashMap, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        JSONObject jSONObjectPut = jSONObject.put(name, new JSONObject(linkedHashMap));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(network…ct(storage as Map<*, *>))");
        return jSONObjectPut;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void c() {
        if (this.f) {
            this.c.clear();
        }
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void start() {
        if (this.f || !C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.TELEMETRY_NETWORK)) {
            return;
        }
        PreferencesStore preferencesStore = this.b;
        PreferencesKey preferencesKey = PreferencesKey.TELEMETRY_NETWORK_MONITORING_RATE;
        int iNextInt = preferencesStore.getInt(preferencesKey, -1);
        if (iNextInt == -1) {
            iNextInt = Random.Default.nextInt(100);
            this.b.putInt(preferencesKey, iNextInt);
        }
        if (iNextInt < 0 || iNextInt >= 11) {
            return;
        }
        ((Logger) this.g.getValue()).d("Start collecting Network Metrics");
        this.e = BuildersKt.launch$default(this.d, (CoroutineContext) null, (CoroutineStart) null, new a(null), 3, (Object) null);
        this.f = true;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final int a() {
        return this.f ? 1 : 2;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final EnumC0194h b() {
        return EnumC0194h.NETWORK;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        if (this.f) {
            Job job = this.e;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.f = false;
            ((Logger) this.g.getValue()).d("Stop collecting Network Metrics");
        }
        return Unit.INSTANCE;
    }
}
