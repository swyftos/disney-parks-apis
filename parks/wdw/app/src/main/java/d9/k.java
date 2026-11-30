package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\u0005R(\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0013"}, d2 = {"Ld9/k;", ResidentOffersDataFactory.EMPTY_STRING, "T", "initialValue", "<init>", "(Ljava/lang/Object;)V", "data", ResidentOffersDataFactory.EMPTY_STRING, "b", "Lpo0/d0;", "Lkotlin/Pair;", ResidentOffersDataFactory.EMPTY_STRING, "a", "Lpo0/d0;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "Lpo0/i;", "Lpo0/i;", "()Lpo0/i;", "flow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflatedEventBus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedEventBus.kt\nandroidx/paging/ConflatedEventBus\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,36:1\n60#2:37\n63#2:41\n50#3:38\n55#3:40\n107#4:39\n*S KotlinDebug\n*F\n+ 1 ConflatedEventBus.kt\nandroidx/paging/ConflatedEventBus\n*L\n30#1:37\n30#1:41\n30#1:38\n30#1:40\n30#1:39\n*E\n"})
public final class k<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final po0.d0<Pair<Integer, T>> state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final po0.i<T> flow;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", ResidentOffersDataFactory.EMPTY_STRING, "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
    public static final class a implements po0.i<T> {
        final /* synthetic */ po0.i a;

        /* JADX INFO: renamed from: d9.k$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", ResidentOffersDataFactory.EMPTY_STRING, "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ConflatedEventBus.kt\nandroidx/paging/ConflatedEventBus\n*L\n1#1,222:1\n61#2:223\n62#2:225\n30#3:224\n*E\n"})
        public static final class C0160a<T> implements po0.j {
            final /* synthetic */ po0.j a;

            /* JADX INFO: renamed from: d9.k$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2", f = "ConflatedEventBus.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
            public static final class C0161a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0161a(Continuation continuation) {
                    super(continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return C0160a.this.emit(null, this);
                }
            }

            public C0160a(po0.j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Nullable
            public final Object emit(Object obj, @NotNull Continuation continuation) {
                C0161a c0161a;
                if (continuation instanceof C0161a) {
                    c0161a = (C0161a) continuation;
                    int i = c0161a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0161a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0161a = new C0161a(continuation);
                    }
                } else {
                    c0161a = new C0161a(continuation);
                }
                Object obj2 = c0161a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0161a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.a;
                    Object second = ((Pair) obj).getSecond();
                    if (second != null) {
                        c0161a.p = 1;
                        if (jVar.emit(second, c0161a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public a(po0.i iVar) {
            this.a = iVar;
        }

        @Nullable
        public Object collect(@NotNull po0.j jVar, @NotNull Continuation continuation) {
            Object objCollect = this.a.collect(new C0160a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public k(@Nullable T t) {
        po0.d0<Pair<Integer, T>> d0VarA = po0.s0.a(new Pair(Integer.MIN_VALUE, t));
        this.state = d0VarA;
        this.flow = new a(d0VarA);
    }

    @NotNull
    public final po0.i<T> a() {
        return this.flow;
    }

    public final void b(@NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        po0.d0<Pair<Integer, T>> d0Var = this.state;
        d0Var.setValue(new Pair(Integer.valueOf(((Number) ((Pair) d0Var.getValue()).getFirst()).intValue() + 1), data));
    }

    public /* synthetic */ k(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj);
    }
}
