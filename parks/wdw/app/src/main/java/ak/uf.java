package ak;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
public final class uf implements po0.i<ti.a> {
    public final /* synthetic */ po0.i a;
    public final /* synthetic */ rc b;

    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 AnalyticsPipeline.kt\ncom/contentsquare/android/analytics/internal/pipeline/AnalyticsPipeline\n*L\n1#1,222:1\n54#2:223\n78#3:224\n*E\n"})
    public static final class a<T> implements po0.j {
        public final /* synthetic */ po0.j a;
        public final /* synthetic */ rc b;

        /* JADX INFO: renamed from: ak.uf$a$a, reason: collision with other inner class name */
        @DebugMetadata(c = "com.contentsquare.android.analytics.internal.pipeline.AnalyticsPipeline$special$$inlined$map$3$2", f = "AnalyticsPipeline.kt", i = {}, l = {224, 223}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        public static final class C0016a extends ContinuationImpl {
            public /* synthetic */ Object o;
            public int p;
            public po0.j q;

            public C0016a(Continuation continuation) {
                super(continuation);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(po0.j jVar, rc rcVar) {
            this.a = jVar;
            this.b = rcVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        
            if (r6.emit(r8, r0) == r1) goto L22;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof ak.uf.a.C0016a
                if (r0 == 0) goto L13
                r0 = r8
                ak.uf$a$a r0 = (ak.uf.a.C0016a) r0
                int r1 = r0.p
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.p = r1
                goto L18
            L13:
                ak.uf$a$a r0 = new ak.uf$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.o
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.p
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5d
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                po0.j r6 = r0.q
                kotlin.ResultKt.throwOnFailure(r8)
                goto L51
            L3a:
                kotlin.ResultKt.throwOnFailure(r8)
                po0.j r8 = r6.a
                ti.a r7 = (ti.a) r7
                ak.rc r6 = r6.b
                r0.q = r8
                r0.p = r4
                java.lang.Object r6 = ak.rc.c(r6, r7, r0)
                if (r6 != r1) goto L4e
                goto L5c
            L4e:
                r5 = r8
                r8 = r6
                r6 = r5
            L51:
                r7 = 0
                r0.q = r7
                r0.p = r3
                java.lang.Object r6 = r6.emit(r8, r0)
                if (r6 != r1) goto L5d
            L5c:
                return r1
            L5d:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ak.uf.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public uf(po0.i iVar, rc rcVar) {
        this.a = iVar;
        this.b = rcVar;
    }

    @Nullable
    public final Object collect(@NotNull po0.j jVar, @NotNull Continuation continuation) {
        Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
