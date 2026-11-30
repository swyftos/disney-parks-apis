package a0;

import a0.q0.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0007*\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "label", "La0/q0;", "g", "(Ljava/lang/String;Ln1/m;II)La0/q0;", "T", "La0/s;", "V", "initialValue", "targetValue", "La0/w2;", "typeConverter", "La0/o0;", "animationSpec", "Ln1/v4;", "d", "(La0/q0;Ljava/lang/Object;Ljava/lang/Object;La0/w2;La0/o0;Ljava/lang/String;Ln1/m;II)Ln1/v4;", "", "c", "(La0/q0;FFLa0/o0;Ljava/lang/String;Ln1/m;II)Ln1/v4;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,345:1\n1282#2,6:346\n1282#2,6:352\n1282#2,6:358\n1282#2,6:364\n66#3,5:370\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n46#1:346,6\n247#1:352,6\n251#1:358,6\n264#1:364,6\n266#1:370,5\n*E\n"})
public final class v0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"a0/v0$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n1#1,69:1\n266#2:70\n*E\n"})
    public static final class a implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0 f404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q0.a f405b;

        public a(q0 q0Var, q0.a aVar) {
            this.f404a = q0Var;
            this.f405b = aVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f404a.k(this.f405b);
        }
    }

    @NotNull
    public static final v4<Float> c(@NotNull q0 q0Var, float f6, float f7, @NotNull o0<Float> o0Var, @Nullable String str, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (p008n1.w.P()) {
            p008n1.w.Y(-644770905, i6, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)");
        }
        int i8 = i6 << 3;
        v4<Float> v4VarD = d(q0Var, Float.valueOf(f6), Float.valueOf(f7), q3.O(FloatCompanionObject.INSTANCE), o0Var, str2, mVar, (i6 & 1022) | (57344 & i8) | (i8 & 458752), 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return v4VarD;
    }

    @NotNull
    public static final <T, V extends s> v4<T> d(@NotNull q0 q0Var, T t5, T t6, @NotNull w2<T, V> w2Var, @NotNull o0<T> o0Var, @Nullable String str, @Nullable p008n1.m mVar, int i6, int i7) {
        final q0 q0Var2;
        final Object obj;
        final Object obj2;
        final o0<T> o0Var2;
        if ((i7 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (p008n1.w.P()) {
            p008n1.w.Y(-1062847727, i6, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)");
        }
        Object objN = mVar.N();
        p008n1.m.Companion companion = p008n1.m.INSTANCE;
        if (objN == companion.a()) {
            q0Var2 = q0Var;
            obj = t5;
            obj2 = t6;
            o0Var2 = o0Var;
            q0.a aVar = q0Var2.new a(obj, obj2, w2Var, o0Var2, str2);
            mVar.G(aVar);
            objN = aVar;
        } else {
            q0Var2 = q0Var;
            obj = t5;
            obj2 = t6;
            o0Var2 = o0Var;
        }
        final q0.a aVar2 = (q0.a) objN;
        boolean z5 = true;
        boolean z6 = ((((i6 & 112) ^ 48) > 32 && mVar.P(obj)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && mVar.P(obj2)) || (i6 & 384) == 256);
        if ((((57344 & i6) ^ 24576) <= 16384 || !mVar.P(o0Var2)) && (i6 & 24576) != 16384) {
            z5 = false;
        }
        boolean z7 = z6 | z5;
        Object objN2 = mVar.N();
        if (z7 || objN2 == companion.a()) {
            objN2 = new Function0() { // from class: a0.t0
                public final Object invoke() {
                    return v0.e(obj, aVar2, obj2, o0Var2);
                }
            };
            mVar.G(objN2);
        }
        p008n1.Function0.i((Function0) objN2, mVar, 0);
        boolean zP = mVar.P(q0Var2);
        Object objN3 = mVar.N();
        if (zP || objN3 == companion.a()) {
            objN3 = new Function1() { // from class: a0.u0
                public final Object invoke(Object obj3) {
                    return v0.f(q0Var2, aVar2, (p008n1.w0) obj3);
                }
            };
            mVar.G(objN3);
        }
        p008n1.Function0.c(aVar2, (Function1) objN3, mVar, 6);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Object obj, q0.a aVar, Object obj2, o0 o0Var) {
        if (!Intrinsics.areEqual(obj, aVar.k()) || !Intrinsics.areEqual(obj2, aVar.n())) {
            aVar.C(obj, obj2, o0Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 f(q0 q0Var, q0.a aVar, p008n1.w0 w0Var) {
        q0Var.g(aVar);
        return new a(q0Var, aVar);
    }

    @NotNull
    public static final q0 g(@Nullable String str, @Nullable p008n1.m mVar, int i6, int i7) {
        if ((i7 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (p008n1.w.P()) {
            p008n1.w.Y(1013651573, i6, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objN = mVar.N();
        if (objN == p008n1.m.INSTANCE.a()) {
            objN = new q0(str);
            mVar.G(objN);
        }
        q0 q0Var = (q0) objN;
        q0Var.l(mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return q0Var;
    }
}
