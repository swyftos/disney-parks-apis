package com.contentsquare.android.sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
public final class C0273s implements Flow<JSONObject> {
    public final /* synthetic */ Flow a;
    public final /* synthetic */ C0184j b;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.s$a */
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n54#2:223\n82#3:224\n*E\n"})
    public static final class a<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector a;
        public final /* synthetic */ C0184j b;

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.s$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$map$6$2", f = "AnalyticsPipeline.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0047a extends ContinuationImpl {
            public /* synthetic */ Object a;
            public int b;

            public C0047a(Continuation continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(FlowCollector flowCollector, C0184j c0184j) {
            this.a = flowCollector;
            this.b = c0184j;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object emit(Object obj, @NotNull Continuation continuation) {
            C0047a c0047a;
            JSONObject jSONObjectB;
            if (continuation instanceof C0047a) {
                c0047a = (C0047a) continuation;
                int i = c0047a.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0047a.b = i - Integer.MIN_VALUE;
                } else {
                    c0047a = new C0047a(continuation);
                }
            } else {
                c0047a = new C0047a(continuation);
            }
            Object obj2 = c0047a.a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0047a.b;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                FlowCollector flowCollector = this.a;
                AbstractC0134e abstractC0134e = (AbstractC0134e) obj;
                C0184j c0184j = this.b;
                c0184j.getClass();
                try {
                    jSONObjectB = E2.b(abstractC0134e);
                    if (jSONObjectB != null) {
                        abstractC0134e.a();
                        c0184j.b.d("Pushing event: [ " + jSONObjectB + " ] through the stream");
                    } else {
                        jSONObjectB = null;
                    }
                } catch (Throwable th) {
                    c0184j.b.e(th, "Pipeline processing of an action event builder failed!");
                }
                c0047a.b = 1;
                if (flowCollector.emit(jSONObjectB, c0047a) == coroutine_suspended) {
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

    public C0273s(Flow flow, C0184j c0184j) {
        this.a = flow;
        this.b = c0184j;
    }

    @Nullable
    public final Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        Object objCollect = this.a.collect(new a(flowCollector, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
