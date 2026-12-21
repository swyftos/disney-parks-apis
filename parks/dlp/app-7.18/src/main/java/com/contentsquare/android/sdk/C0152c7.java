package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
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
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nTelemetryEventAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryEventAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/TelemetryEventAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n1#2:101\n1855#3,2:102\n*S KotlinDebug\n*F\n+ 1 TelemetryEventAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/TelemetryEventAgent\n*L\n60#1:102,2\n*E\n"})
public final class C0152c7 implements InterfaceC0132a7 {

    @NotNull
    public final C0172e7 a;

    @NotNull
    public final C0182f7 b;

    @NotNull
    public final EnumC0194h c;

    @NotNull
    public final CoroutineScope d;

    @Nullable
    public Job e;

    @NotNull
    public final LinkedHashMap f;
    public boolean g;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.c7$a */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TelemetryEventAgent", f = "TelemetryEventAgent.kt", i = {0}, l = {57, 59}, m = "collect", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public C0152c7 a;
        public /* synthetic */ Object b;
        public int d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0152c7.this.b(this);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.c7$b */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TelemetryEventAgent$reset$1", f = "TelemetryEventAgent.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C0152c7.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return C0152c7.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0182f7 c0182f7 = C0152c7.this.b;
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

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.c7$c */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TelemetryEventAgent$start$1", f = "TelemetryEventAgent.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.c7$c$a */
        public /* synthetic */ class a extends AdaptedFunctionReference implements Function2<com.contentsquare.android.internal.core.telemetry.event.a, Continuation<? super Unit>, Object>, SuspendFunction {
            public a(InterfaceC0132a7 interfaceC0132a7) {
                super(2, interfaceC0132a7, C0152c7.class, DatabaseConstants.STORE_TABLE_NAME, "store(Lcom/contentsquare/android/internal/core/telemetry/event/TelemetryEvent;)V", 4);
            }

            public final Object invoke(Object obj, Object obj2) {
                com.contentsquare.android.internal.core.telemetry.event.a aVar = (com.contentsquare.android.internal.core.telemetry.event.a) obj;
                C0152c7 c0152c7 = (C0152c7) ((AdaptedFunctionReference) this).receiver;
                com.contentsquare.android.internal.core.telemetry.event.a aVar2 = (com.contentsquare.android.internal.core.telemetry.event.a) c0152c7.f.get(aVar.getKey());
                LinkedHashMap linkedHashMap = c0152c7.f;
                if (aVar2 != null) {
                    linkedHashMap.put(aVar.getKey(), aVar2.a(aVar));
                } else {
                    linkedHashMap.put(aVar.getKey(), aVar);
                }
                return Unit.INSTANCE;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C0152c7.this.new c(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return C0152c7.this.new c((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowOnEach = FlowKt.onEach(C0152c7.this.a.a(), new a(C0152c7.this));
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

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.c7$d */
    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.TelemetryEventAgent", f = "TelemetryEventAgent.kt", i = {0}, l = {79}, m = "stop", n = {"this"}, s = {"L$0"})
    public static final class d extends ContinuationImpl {
        public C0152c7 a;
        public /* synthetic */ Object b;
        public int d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0152c7.this.a(this);
        }
    }

    public C0152c7() {
        throw null;
    }

    public C0152c7(C0172e7 c0172e7, C0182f7 c0182f7) {
        EnumC0194h enumC0194h = EnumC0194h.CUSTOM_EVENT;
        CoroutineDispatcher io = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(c0172e7, "eventCollector");
        Intrinsics.checkNotNullParameter(c0182f7, "eventStorage");
        Intrinsics.checkNotNullParameter(enumC0194h, "agentType");
        Intrinsics.checkNotNullParameter(io, "dispatcher");
        this.a = c0172e7;
        this.b = c0182f7;
        this.c = enumC0194h;
        this.d = CoroutineScopeKt.CoroutineScope(io);
        this.f = new LinkedHashMap();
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
        if (this.g) {
            return;
        }
        this.e = BuildersKt.launch$default(this.d, (CoroutineContext) null, (CoroutineStart) null, new c(null), 3, (Object) null);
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
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Continuation<? super Unit> continuation) {
        C0162d7 c0162d7;
        if (continuation instanceof C0162d7) {
            c0162d7 = (C0162d7) continuation;
            int i = c0162d7.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0162d7.d = i - Integer.MIN_VALUE;
            } else {
                c0162d7 = new C0162d7(this, continuation);
            }
        } else {
            c0162d7 = new C0162d7(this, continuation);
        }
        Object obj = c0162d7.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0162d7.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f.isEmpty()) {
                return Unit.INSTANCE;
            }
            C0182f7 c0182f7 = this.b;
            List<? extends com.contentsquare.android.internal.core.telemetry.event.a> list = CollectionsKt.toList(this.f.values());
            c0162d7.a = this;
            c0162d7.d = 1;
            if (c0182f7.a(list, (Continuation<? super Unit>) c0162d7) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c0162d7.a;
            ResultKt.throwOnFailure(obj);
        }
        this.f.clear();
        return Unit.INSTANCE;
    }
}
