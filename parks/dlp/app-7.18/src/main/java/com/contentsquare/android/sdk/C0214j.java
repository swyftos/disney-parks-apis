package com.contentsquare.android.sdk;

import com.contentsquare.android.api.Currencies;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nAnalyticsPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,247:1\n21#2:248\n23#2:252\n53#2:253\n55#2:257\n53#2:258\n55#2:262\n53#2:263\n55#2:267\n53#2:268\n55#2:272\n53#2:273\n55#2:277\n53#2:278\n55#2:282\n50#3:249\n55#3:251\n50#3:254\n55#3:256\n50#3:259\n55#3:261\n50#3:264\n55#3:266\n50#3:269\n55#3:271\n50#3:274\n55#3:276\n50#3:279\n55#3:281\n107#4:250\n107#4:255\n107#4:260\n107#4:265\n107#4:270\n107#4:275\n107#4:280\n*S KotlinDebug\n*F\n+ 1 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n70#1:248\n70#1:252\n71#1:253\n71#1:257\n73#1:258\n73#1:262\n75#1:263\n75#1:267\n77#1:268\n77#1:272\n79#1:273\n79#1:277\n82#1:278\n82#1:282\n70#1:249\n70#1:251\n71#1:254\n71#1:256\n73#1:259\n73#1:261\n75#1:264\n75#1:266\n77#1:269\n77#1:271\n79#1:274\n79#1:276\n82#1:279\n82#1:281\n70#1:250\n71#1:255\n73#1:260\n75#1:265\n77#1:270\n79#1:275\n82#1:280\n*E\n"})
public final class C0214j {

    @NotNull
    public final InterfaceC0363y2 a;

    @NotNull
    public final Logger b;

    @NotNull
    public final CoroutineScope c;

    @NotNull
    public final Channel<AbstractC0164e.a<?>> d;

    @NotNull
    public final Flow<JSONObject> e;

    @NotNull
    public final MutableSharedFlow<JSONObject> f;

    @Nullable
    public Job g;

    @Nullable
    public B5 h;
    public boolean i;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.j$a */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$emitActionEventBuilder$1", f = "AnalyticsPipeline.kt", i = {}, l = {Currencies.BIF}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ AbstractC0164e.a<?> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC0164e.a<?> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = aVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C0214j.this.new a(this.c, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return C0214j.this.new a(this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Channel<AbstractC0164e.a<?>> channel = C0214j.this.d;
                AbstractC0164e.a<?> aVar = this.c;
                this.a = 1;
                if (channel.send(aVar, this) == coroutine_suspended) {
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

    @JvmOverloads
    public C0214j(@NotNull C0357x5 c0357x5) {
        Intrinsics.checkNotNullParameter(c0357x5, "trackingState");
        CoroutineDispatcher coroutineDispatcherLimitedParallelism = Dispatchers.getDefault().limitedParallelism(1);
        Intrinsics.checkNotNullParameter(c0357x5, "trackingState");
        Intrinsics.checkNotNullParameter(coroutineDispatcherLimitedParallelism, "coroutineDispatcher");
        this.a = c0357x5;
        this.b = new Logger("AnalyticsPipeline");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(coroutineDispatcherLimitedParallelism));
        this.c = CoroutineScope;
        Channel<AbstractC0164e.a<?>> channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.d = channelChannel$default;
        this.e = FlowKt.filterNotNull(new C0303s(FlowKt.flowOn(FlowKt.filterNotNull(new r(FlowKt.filterNotNull(new C0284q(FlowKt.filterNotNull(new C0274p(FlowKt.filterNotNull(new C0264o(FlowKt.filterNotNull(new C0254n(new C0244m(FlowKt.receiveAsFlow(channelChannel$default), this), this)), this)), this)), this)), this)), Dispatchers.getMain().getImmediate()), this));
        this.f = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this.i = true;
        BuildersKt.launch$default(CoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C0204i(this, null), 3, (Object) null);
    }

    public final void a(@NotNull AbstractC0164e.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "builder");
        BuildersKt.launch$default(this.c, Dispatchers.getMain().getImmediate(), (CoroutineStart) null, new a(aVar, null), 2, (Object) null);
    }
}
