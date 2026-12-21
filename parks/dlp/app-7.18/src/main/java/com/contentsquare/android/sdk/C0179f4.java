package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nPublicUsageAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublicUsageAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/PublicUsageAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1#2:133\n1855#3,2:134\n*S KotlinDebug\n*F\n+ 1 PublicUsageAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/PublicUsageAgent\n*L\n72#1:134,2\n*E\n"})
public final class C0179f4 implements InterfaceC0132a7 {

    @NotNull
    public final C0172e7 a;

    @NotNull
    public final C0182f7 b;

    @NotNull
    public final PreferencesStore c;

    @NotNull
    public final CoroutineScope d;

    @Nullable
    public Job e;

    @NotNull
    public final LinkedHashMap f;
    public boolean g;

    @NotNull
    public final EnumC0194h h;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f4$a */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PublicUsageAgent", f = "PublicUsageAgent.kt", i = {0}, l = {69, 71}, m = "collect", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public C0179f4 a;
        public /* synthetic */ Object b;
        public int d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0179f4.this.b(this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f4$b */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PublicUsageAgent$reset$1", f = "PublicUsageAgent.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C0179f4.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return C0179f4.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0182f7 c0182f7 = C0179f4.this.b;
                this.a = 1;
                if (c0182f7.clear() == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f4$c */
    public /* synthetic */ class c extends AdaptedFunctionReference implements Function2<com.contentsquare.android.internal.core.telemetry.event.a, Continuation<? super Unit>, Object>, SuspendFunction {
        public c(InterfaceC0132a7 interfaceC0132a7) {
            super(2, interfaceC0132a7, C0179f4.class, DatabaseConstants.STORE_TABLE_NAME, "store(Lcom/contentsquare/android/internal/core/telemetry/event/TelemetryEvent;)V", 4);
        }

        public final Object invoke(Object obj, Object obj2) {
            com.contentsquare.android.internal.core.telemetry.event.a aVar = (com.contentsquare.android.internal.core.telemetry.event.a) obj;
            C0179f4 c0179f4 = (C0179f4) ((AdaptedFunctionReference) this).receiver;
            com.contentsquare.android.internal.core.telemetry.event.a aVar2 = (com.contentsquare.android.internal.core.telemetry.event.a) c0179f4.f.get(aVar.getKey());
            LinkedHashMap linkedHashMap = c0179f4.f;
            if (aVar2 != null) {
                linkedHashMap.put(aVar.getKey(), aVar2.a(aVar));
            } else {
                linkedHashMap.put(aVar.getKey(), aVar);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f4$d */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.PublicUsageAgent", f = "PublicUsageAgent.kt", i = {0}, l = {91}, m = "stop", n = {"this"}, s = {"L$0"})
    public static final class d extends ContinuationImpl {
        public C0179f4 a;
        public /* synthetic */ Object b;
        public int d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0179f4.this.a(this);
        }
    }

    public C0179f4() {
        throw null;
    }

    public C0179f4(C0172e7 c0172e7, C0182f7 c0182f7, PreferencesStore preferencesStore) {
        CoroutineDispatcher io = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(c0172e7, "eventCollector");
        Intrinsics.checkNotNullParameter(c0182f7, "eventStorage");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(io, "dispatcher");
        this.a = c0172e7;
        this.b = c0182f7;
        this.c = preferencesStore;
        this.d = CoroutineScopeKt.CoroutineScope(io);
        this.f = new LinkedHashMap();
        this.h = EnumC0194h.API_USAGE;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final int a() {
        return this.g ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[LOOP:0: B:25:0x0065->B:27:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) {
        a aVar;
        JSONObject jSONObject;
        Iterator it;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                this = aVar.a;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            jSONObject = new JSONObject();
            it = ((List) objA).iterator();
            while (it.hasNext()) {
                ((com.contentsquare.android.internal.core.telemetry.event.a) it.next()).a(jSONObject);
            }
            return jSONObject;
        }
        ResultKt.throwOnFailure(objA);
        if (this.g) {
            aVar.a = this;
            aVar.d = 1;
            if (a(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0182f7 c0182f7 = this.b;
        aVar.a = null;
        aVar.d = 2;
        objA = c0182f7.a(aVar);
        if (objA == coroutine_suspended) {
            return coroutine_suspended;
        }
        jSONObject = new JSONObject();
        it = ((List) objA).iterator();
        while (it.hasNext()) {
            ((com.contentsquare.android.internal.core.telemetry.event.a) it.next()).a(jSONObject);
        }
        return jSONObject;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void c() {
        this.f.clear();
        BuildersKt.launch$default(this.d, (CoroutineContext) null, (CoroutineStart) null, new b(null), 3, (Object) null);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void start() {
        if (this.g || !C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.TELEMETRY_PUBLIC_USAGE)) {
            return;
        }
        PreferencesStore preferencesStore = this.c;
        PreferencesKey preferencesKey = PreferencesKey.TELEMETRY_PUBLIC_USAGE_RATE;
        int iNextInt = preferencesStore.getInt(preferencesKey, -1);
        if (iNextInt == -1) {
            iNextInt = Random.Default.nextInt(100);
            this.c.putInt(preferencesKey, iNextInt);
        }
        if (iNextInt < 0 || iNextInt >= 11) {
            return;
        }
        this.e = FlowKt.launchIn(FlowKt.onEach(this.a.a(), new c(this)), this.d);
        this.g = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.d = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.g) {
                Job job = this.e;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                dVar.a = this;
                dVar.d = 1;
                if (c(dVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = dVar.a;
        ResultKt.throwOnFailure(obj);
        this.g = false;
        return Unit.INSTANCE;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final EnumC0194h b() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Continuation<? super Unit> continuation) {
        C0189g4 c0189g4;
        if (continuation instanceof C0189g4) {
            c0189g4 = (C0189g4) continuation;
            int i = c0189g4.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0189g4.d = i - Integer.MIN_VALUE;
            } else {
                c0189g4 = new C0189g4(this, continuation);
            }
        } else {
            c0189g4 = new C0189g4(this, continuation);
        }
        Object obj = c0189g4.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0189g4.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f.isEmpty()) {
                return Unit.INSTANCE;
            }
            C0182f7 c0182f7 = this.b;
            List<? extends com.contentsquare.android.internal.core.telemetry.event.a> list = CollectionsKt.toList(this.f.values());
            c0189g4.a = this;
            c0189g4.d = 1;
            if (c0182f7.a(list, (Continuation<? super Unit>) c0189g4) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c0189g4.a;
            ResultKt.throwOnFailure(obj);
        }
        this.f.clear();
        return Unit.INSTANCE;
    }
}
