package h9;

import androidx.coroutines.f0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"R", "Landroidx/room/f0;", "db", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Lq9/b;", "block", "Lzm0/i;", "a", "(Landroidx/room/f0;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lzm0/i;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "FlowUtil")
@SourceDebugExtension({"SMAP\nFlowBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,40:1\n49#2:41\n51#2:45\n46#3:42\n51#3:44\n105#4:43\n*S KotlinDebug\n*F\n+ 1 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n*L\n37#1:41\n37#1:45\n37#1:42\n37#1:44\n37#1:43\n*E\n"})
public final class k {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n47#2,5:112\n*E\n"})
    public static final class a<R> implements zm0.i<R> {
        final /* synthetic */ zm0.i a;
        final /* synthetic */ f0 b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Function1 d;

        /* JADX INFO: renamed from: h9.k$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n*L\n1#1,218:1\n50#2:219\n38#3:220\n*E\n"})
        public static final class C0218a<T> implements zm0.j {
            final /* synthetic */ zm0.j a;
            final /* synthetic */ f0 b;
            final /* synthetic */ boolean c;
            final /* synthetic */ Function1 d;

            /* JADX INFO: renamed from: h9.k$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", f = "FlowBuilder.kt", i = {}, l = {220, 219}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
            public static final class C0219a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;
                Object q;

                public C0219a(Continuation continuation) {
                    super(continuation);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return C0218a.this.emit(null, this);
                }
            }

            public C0218a(zm0.j jVar, f0 f0Var, boolean z, Function1 function1) {
                this.a = jVar;
                this.b = f0Var;
                this.c = z;
                this.d = function1;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
            
                if (r6.emit(r8, r0) == r1) goto L22;
             */
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, @NotNull Continuation continuation) {
                C0219a c0219a;
                zm0.j jVar;
                if (continuation instanceof C0219a) {
                    c0219a = (C0219a) continuation;
                    int i = c0219a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0219a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0219a = new C0219a(continuation);
                    }
                } else {
                    c0219a = new C0219a(continuation);
                }
                Object obj2 = c0219a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0219a.p;
                if (i2 != 0) {
                    if (i2 == 1) {
                        jVar = (zm0.j) c0219a.q;
                        ResultKt.throwOnFailure(obj2);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj2);
                zm0.j jVar2 = this.a;
                f0 f0Var = this.b;
                boolean z = this.c;
                Function1 function1 = this.d;
                c0219a.q = jVar2;
                c0219a.p = 1;
                Object objG = m9.c.g(f0Var, true, z, function1, c0219a);
                if (objG != coroutine_suspended) {
                    obj2 = objG;
                    jVar = jVar2;
                }
                return coroutine_suspended;
                c0219a.q = null;
                c0219a.p = 2;
            }
        }

        public a(zm0.i iVar, f0 f0Var, boolean z, Function1 function1) {
            this.a = iVar;
            this.b = f0Var;
            this.c = z;
            this.d = function1;
        }

        @Nullable
        public Object collect(@NotNull zm0.j jVar, @NotNull Continuation continuation) {
            Object objCollect = this.a.collect(new C0218a(jVar, this.b, this.c, this.d), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @NotNull
    public static final <R> zm0.i<R> a(@NotNull f0 f0Var, boolean z, @NotNull String[] strArr, @NotNull Function1<? super q9.b, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(f0Var, "db");
        Intrinsics.checkNotNullParameter(strArr, "tableNames");
        Intrinsics.checkNotNullParameter(function1, "block");
        return new a(zm0.k.q(f0Var.getInvalidationTracker().l((String[]) Arrays.copyOf(strArr, strArr.length), true)), f0Var, z, function1);
    }
}
