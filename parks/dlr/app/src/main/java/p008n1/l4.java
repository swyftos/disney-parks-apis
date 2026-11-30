package p008n1;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\u001aR\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001af\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aj\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0010\"\u0004\u0018\u00010\u00062-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"T", "initialValue", "Lkotlin/Function2;", "Ln1/u2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "producer", "Ln1/v4;", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Ln1/m;I)Ln1/v4;", "key1", "key2", "a", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Ln1/m;I)Ln1/v4;", "", "keys", "c", "(Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Ln1/m;I)Ln1/v4;", "runtime"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension({"SMAP\nProduceState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/SnapshotStateKt__ProduceStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,207:1\n1282#2,6:208\n1282#2,6:214\n1282#2,6:220\n1282#2,6:226\n1282#2,6:232\n1282#2,6:238\n1282#2,6:244\n1282#2,6:250\n1282#2,6:256\n1282#2,6:262\n*S KotlinDebug\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/SnapshotStateKt__ProduceStateKt\n*L\n79#1:208,6\n80#1:214,6\n109#1:220,6\n110#1:226,6\n140#1:232,6\n141#1:238,6\n172#1:244,6\n173#1:250,6\n202#1:256,6\n204#1:262,6\n*E\n"})
final /* synthetic */ class l4 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1", f = "ProduceState.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19657o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f19658p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<u2<T>, Continuation<? super Unit>, Object> f19659q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b2<T> f19660r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, b2<T> b2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19659q = function2;
            this.f19660r = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f19659q, this.f19660r, continuation);
            aVar.f19658p = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f19657o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f19658p;
                Function2<u2<T>, Continuation<? super Unit>, Object> function2 = this.f19659q;
                v2 v2Var = new v2(this.f19660r, p0Var.getCoroutineContext());
                this.f19657o = 1;
                if (function2.invoke(v2Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3$1", f = "ProduceState.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19661o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f19662p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<u2<T>, Continuation<? super Unit>, Object> f19663q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b2<T> f19664r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, b2<T> b2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19663q = function2;
            this.f19664r = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f19663q, this.f19664r, continuation);
            bVar.f19662p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f19661o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f19662p;
                Function2<u2<T>, Continuation<? super Unit>, Object> function2 = this.f19663q;
                v2 v2Var = new v2(this.f19664r, p0Var.getCoroutineContext());
                this.f19661o = 1;
                if (function2.invoke(v2Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5$1", f = "ProduceState.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19665o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f19666p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<u2<T>, Continuation<? super Unit>, Object> f19667q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b2<T> f19668r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, b2<T> b2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f19667q = function2;
            this.f19668r = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f19667q, this.f19668r, continuation);
            cVar.f19666p = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f19665o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.f19666p;
                Function2<u2<T>, Continuation<? super Unit>, Object> function2 = this.f19667q;
                v2 v2Var = new v2(this.f19668r, p0Var.getCoroutineContext());
                this.f19665o = 1;
                if (function2.invoke(v2Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <T> v4<T> a(T t5, @Nullable Object obj, @Nullable Object obj2, @NotNull Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1703169085, i6, -1, "androidx.compose.runtime.produceState (ProduceState.kt:138)");
        }
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            objN = q4.d(t5, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        boolean zP = mVar.P(function2);
        Object objN2 = mVar.N();
        if (zP || objN2 == companion.a()) {
            objN2 = new b(function2, b2Var, null);
            mVar.G(objN2);
        }
        Function0.f(obj, obj2, (Function2) objN2, mVar, (i6 >> 3) & 126);
        if (w.P()) {
            w.X();
        }
        return b2Var;
    }

    @NotNull
    public static final <T> v4<T> b(T t5, @NotNull Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(10454275, i6, -1, "androidx.compose.runtime.produceState (ProduceState.kt:77)");
        }
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            objN = q4.d(t5, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        Unit unit = Unit.INSTANCE;
        boolean zP = mVar.P(function2);
        Object objN2 = mVar.N();
        if (zP || objN2 == companion.a()) {
            objN2 = new a(function2, b2Var, null);
            mVar.G(objN2);
        }
        Function0.g(unit, (Function2) objN2, mVar, 6);
        if (w.P()) {
            w.X();
        }
        return b2Var;
    }

    @NotNull
    public static final <T> v4<T> c(T t5, @NotNull Object[] objArr, @NotNull Function2<? super u2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(490154582, i6, -1, "androidx.compose.runtime.produceState (ProduceState.kt:200)");
        }
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            objN = q4.d(t5, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zP = mVar.P(function2);
        Object objN2 = mVar.N();
        if (zP || objN2 == companion.a()) {
            objN2 = new c(function2, b2Var, null);
            mVar.G(objN2);
        }
        Function0.h(objArrCopyOf, (Function2) objN2, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return b2Var;
    }
}
