package androidx.compose.runtime;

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
import p008k1.Function0;
import p008k1.f2;
import p008k1.n3;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\u001aR\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001af\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aj\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0010\"\u0004\u0018\u00010\u00062-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"T", "initialValue", "Lkotlin/Function2;", "Lk1/f2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "producer", "Lk1/n3;", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "key1", "key2", "a", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "", "keys", "c", "(Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "runtime"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension({"SMAP\nProduceState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/SnapshotStateKt__ProduceStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,207:1\n1282#2,6:208\n1282#2,6:214\n1282#2,6:220\n1282#2,6:226\n1282#2,6:232\n1282#2,6:238\n1282#2,6:244\n1282#2,6:250\n1282#2,6:256\n1282#2,6:262\n*S KotlinDebug\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/SnapshotStateKt__ProduceStateKt\n*L\n79#1:208,6\n80#1:214,6\n109#1:220,6\n110#1:226,6\n140#1:232,6\n141#1:238,6\n172#1:244,6\n173#1:250,6\n202#1:256,6\n204#1:262,6\n*E\n"})
final /* synthetic */ class f0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1", f = "ProduceState.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4609j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f4610k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<f2<T>, Continuation<? super Unit>, Object> f4611l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ o1<T> f4612m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, o1<T> o1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f4611l = function2;
            this.f4612m = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f4611l, this.f4612m, continuation);
            aVar.f4610k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4609j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f4610k;
                Function2<f2<T>, Continuation<? super Unit>, Object> function2 = this.f4611l;
                o oVar = new o(this.f4612m, p0Var.getCoroutineContext());
                this.f4609j = 1;
                if (function2.invoke(oVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3$1", f = "ProduceState.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4613j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f4614k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<f2<T>, Continuation<? super Unit>, Object> f4615l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ o1<T> f4616m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, o1<T> o1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4615l = function2;
            this.f4616m = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f4615l, this.f4616m, continuation);
            bVar.f4614k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4613j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f4614k;
                Function2<f2<T>, Continuation<? super Unit>, Object> function2 = this.f4615l;
                o oVar = new o(this.f4616m, p0Var.getCoroutineContext());
                this.f4613j = 1;
                if (function2.invoke(oVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5$1", f = "ProduceState.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4617j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f4618k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<f2<T>, Continuation<? super Unit>, Object> f4619l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ o1<T> f4620m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, o1<T> o1Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4619l = function2;
            this.f4620m = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f4619l, this.f4620m, continuation);
            cVar.f4618k = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4617j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f4618k;
                Function2<f2<T>, Continuation<? super Unit>, Object> function2 = this.f4619l;
                o oVar = new o(this.f4620m, p0Var.getCoroutineContext());
                this.f4617j = 1;
                if (function2.invoke(oVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final <T> n3<T> a(T t6, Object obj, Object obj2, Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1703169085, i6, -1, "androidx.compose.runtime.produceState (ProduceState.kt:138)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = k0.d(t6, null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        boolean zR = composer.R(function2);
        Object objO2 = composer.O();
        if (zR || objO2 == companion.a()) {
            objO2 = new b(function2, o1Var, null);
            composer.I(objO2);
        }
        Function0.f(obj, obj2, (Function2) objO2, composer, (i6 >> 3) & 126);
        if (d.P()) {
            d.X();
        }
        return o1Var;
    }

    public static final <T> n3<T> b(T t6, Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        if (d.P()) {
            d.Y(10454275, i6, -1, "androidx.compose.runtime.produceState (ProduceState.kt:77)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = k0.d(t6, null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        Unit unit = Unit.INSTANCE;
        boolean zR = composer.R(function2);
        Object objO2 = composer.O();
        if (zR || objO2 == companion.a()) {
            objO2 = new a(function2, o1Var, null);
            composer.I(objO2);
        }
        Function0.g(unit, (Function2) objO2, composer, 6);
        if (d.P()) {
            d.X();
        }
        return o1Var;
    }

    public static final <T> n3<T> c(T t6, Object[] objArr, Function2<? super f2<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        if (d.P()) {
            d.Y(490154582, i6, -1, "androidx.compose.runtime.produceState (ProduceState.kt:200)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = k0.d(t6, null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zR = composer.R(function2);
        Object objO2 = composer.O();
        if (zR || objO2 == companion.a()) {
            objO2 = new c(function2, o1Var, null);
            composer.I(objO2);
        }
        Function0.h(objArrCopyOf, (Function2) objO2, composer, 0);
        if (d.P()) {
            d.X();
        }
        return o1Var;
    }
}
