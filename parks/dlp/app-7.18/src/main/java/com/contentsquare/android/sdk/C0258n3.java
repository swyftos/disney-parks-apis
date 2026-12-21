package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.http.HttpResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nNetworkCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,32:1\n53#2:33\n55#2:37\n50#3:34\n55#3:36\n107#4:35\n*S KotlinDebug\n*F\n+ 1 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n*L\n19#1:33\n19#1:37\n19#1:34\n19#1:36\n19#1:35\n*E\n"})
public final class C0258n3 implements Q3<C0278p3> {

    @NotNull
    public final a a;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.n3$a */
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
    public static final class a implements Flow<C0278p3> {
        public final /* synthetic */ Flow a;
        public final /* synthetic */ C0258n3 b;

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.n3$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 NetworkCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/NetworkCollector\n*L\n1#1,222:1\n54#2:223\n19#3:224\n*E\n"})
        public static final class C0038a<T> implements FlowCollector {
            public final /* synthetic */ FlowCollector a;
            public final /* synthetic */ C0258n3 b;

            /* JADX INFO: renamed from: com.contentsquare.android.sdk.n3$a$a$a, reason: collision with other inner class name */
            @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.performance.NetworkCollector$special$$inlined$map$1$2", f = "NetworkCollector.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
            public static final class C0039a extends ContinuationImpl {
                public /* synthetic */ Object a;
                public int b;

                public C0039a(Continuation continuation) {
                    super(continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return C0038a.this.emit(null, this);
                }
            }

            public C0038a(FlowCollector flowCollector, C0258n3 c0258n3) {
                this.a = flowCollector;
                this.b = c0258n3;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Nullable
            public final Object emit(Object obj, @NotNull Continuation continuation) {
                C0039a c0039a;
                if (continuation instanceof C0039a) {
                    c0039a = (C0039a) continuation;
                    int i = c0039a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0039a.b = i - Integer.MIN_VALUE;
                    } else {
                        c0039a = new C0039a(continuation);
                    }
                } else {
                    c0039a = new C0039a(continuation);
                }
                Object obj2 = c0039a.a;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0039a.b;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    FlowCollector flowCollector = this.a;
                    HttpResponse httpResponse = (HttpResponse) obj;
                    this.b.getClass();
                    C0278p3 c0278p3 = new C0278p3(httpResponse.getEndpoint(), httpResponse.getDataSentBytes(), httpResponse.getDataReceivedBytes(), httpResponse.getException() != null);
                    c0039a.b = 1;
                    if (flowCollector.emit(c0278p3, c0039a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public a(Flow flow, C0258n3 c0258n3) {
            this.a = flow;
            this.b = c0258n3;
        }

        @Nullable
        public final Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
            Object objCollect = this.a.collect(new C0038a(flowCollector, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public C0258n3(@NotNull Flow<HttpResponse> flow) {
        Intrinsics.checkNotNullParameter(flow, "networkFlow");
        this.a = new a(flow, this);
    }

    @Override // com.contentsquare.android.sdk.Q3
    @NotNull
    public final Flow<C0278p3> a() {
        return this.a;
    }

    @Override // com.contentsquare.android.sdk.Q3
    @NotNull
    public final String getName() {
        return "network";
    }
}
