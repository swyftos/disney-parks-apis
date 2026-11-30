package z;

import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import z.q0.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0007*\u00020\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e*\u00020\u00022\u0006\u0010\b\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "label", "Lz/q0;", "g", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lz/q0;", "T", "Lz/s;", "V", "initialValue", "targetValue", "Lz/v2;", "typeConverter", "Lz/o0;", "animationSpec", "Lk1/n3;", "d", "(Lz/q0;Ljava/lang/Object;Ljava/lang/Object;Lz/v2;Lz/o0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "", "c", "(Lz/q0;FFLz/o0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,345:1\n1282#2,6:346\n1282#2,6:352\n1282#2,6:358\n1282#2,6:364\n66#3,5:370\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n46#1:346,6\n247#1:352,6\n251#1:358,6\n264#1:364,6\n266#1:370,5\n*E\n"})
public final class v0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z/v0$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransitionKt\n*L\n1#1,69:1\n266#2:70\n*E\n"})
    public static final class a implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0 f24431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q0.a f24432b;

        public a(q0 q0Var, q0.a aVar) {
            this.f24431a = q0Var;
            this.f24432b = aVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f24431a.k(this.f24432b);
        }
    }

    public static final p008k1.n3<Float> c(q0 q0Var, float f6, float f7, o0<Float> o0Var, String str, Composer composer, int i6, int i7) {
        if ((i7 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-644770905, i6, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)");
        }
        int i8 = i6 << 3;
        p008k1.n3<Float> n3VarD = d(q0Var, Float.valueOf(f6), Float.valueOf(f7), p3.O(FloatCompanionObject.INSTANCE), o0Var, str2, composer, (i6 & 1022) | (57344 & i8) | (i8 & 458752), 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarD;
    }

    public static final <T, V extends s> p008k1.n3<T> d(q0 q0Var, T t6, T t7, v2<T, V> v2Var, o0<T> o0Var, String str, Composer composer, int i6, int i7) {
        final q0 q0Var2;
        final Object obj;
        final Object obj2;
        final o0<T> o0Var2;
        if ((i7 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1062847727, i6, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            q0Var2 = q0Var;
            obj = t6;
            obj2 = t7;
            o0Var2 = o0Var;
            q0.a aVar = q0Var2.new a(obj, obj2, v2Var, o0Var2, str2);
            composer.I(aVar);
            objO = aVar;
        } else {
            q0Var2 = q0Var;
            obj = t6;
            obj2 = t7;
            o0Var2 = o0Var;
        }
        final q0.a aVar2 = (q0.a) objO;
        boolean z6 = true;
        boolean z7 = ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.R(obj)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && composer.R(obj2)) || (i6 & 384) == 256);
        if ((((57344 & i6) ^ 24576) <= 16384 || !composer.R(o0Var2)) && (i6 & 24576) != 16384) {
            z6 = false;
        }
        boolean z8 = z7 | z6;
        Object objO2 = composer.O();
        if (z8 || objO2 == companion.a()) {
            objO2 = new Function0() { // from class: z.t0
                public final Object invoke() {
                    return v0.e(obj, aVar2, obj2, o0Var2);
                }
            };
            composer.I(objO2);
        }
        p008k1.Function0.i((Function0) objO2, composer, 0);
        boolean zR = composer.R(q0Var2);
        Object objO3 = composer.O();
        if (zR || objO3 == companion.a()) {
            objO3 = new Function1() { // from class: z.u0
                public final Object invoke(Object obj3) {
                    return v0.f(q0Var2, aVar2, (p008k1.n0) obj3);
                }
            };
            composer.I(objO3);
        }
        p008k1.Function0.c(aVar2, (Function1) objO3, composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Object obj, q0.a aVar, Object obj2, o0 o0Var) {
        if (!Intrinsics.areEqual(obj, aVar.f()) || !Intrinsics.areEqual(obj2, aVar.i())) {
            aVar.C(obj, obj2, o0Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 f(q0 q0Var, q0.a aVar, p008k1.n0 n0Var) {
        q0Var.g(aVar);
        return new a(q0Var, aVar);
    }

    public static final q0 g(String str, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1013651573, i6, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objO = composer.O();
        if (objO == Composer.INSTANCE.a()) {
            objO = new q0(str);
            composer.I(objO);
        }
        q0 q0Var = (q0) objO;
        q0Var.l(composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return q0Var;
    }
}
