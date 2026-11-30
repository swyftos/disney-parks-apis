package u1;

import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import p008k1.l3;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001ac\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a]\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aE\u0010\u0015\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00110\u0004\"\u0004\b\u0000\u0010\u00012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"", "T", "", "inputs", "Lu1/z;", "saver", "", "key", "Lkotlin/Function0;", "init", "h", "([Ljava/lang/Object;Lu1/z;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "g", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "i", "([Ljava/lang/Object;Lu1/z;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "stateSaver", "Lk1/o1;", "j", "([Ljava/lang/Object;Lu1/z;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lk1/o1;", "inner", "e", "(Lu1/z;)Lu1/z;", "Lu1/t;", "value", "", "l", "(Lu1/t;Ljava/lang/Object;)V", "d", "(Ljava/lang/Object;)Ljava/lang/String;", "", "a", "I", "MaxSupportedRadix", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n+ 2 CompositeKeyHashCode.jvm.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n28#2:392\n75#3:393\n1282#4,3:394\n1285#4,3:398\n1282#4,6:401\n1#5:397\n*S KotlinDebug\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n*L\n87#1:392\n91#1:393\n93#1:394,3\n93#1:398,3\n101#1:401,6\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f22047a = 36;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a<T> implements Function1<o1<Object>, o1<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z<T, Object> f22048a;

        a(z<T, Object> zVar) {
            this.f22048a = zVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o1<T> invoke(o1<Object> o1Var) {
            T tA;
            if (!(o1Var instanceof v1.n)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            v1.n nVar = (v1.n) o1Var;
            if (nVar.getValue() != null) {
                z<T, Object> zVar = this.f22048a;
                T value = nVar.getValue();
                Intrinsics.checkNotNull(value);
                tA = zVar.a(value);
            } else {
                tA = null;
            }
            l3<T> l3VarB = nVar.b();
            Intrinsics.checkNotNull(l3VarB, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>");
            o1<T> o1VarH = androidx.compose.runtime.d0.h(tA, l3VarB);
            Intrinsics.checkNotNull(o1VarH, "null cannot be cast to non-null type androidx.compose.runtime.MutableState<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver>");
            return o1VarH;
        }
    }

    public static final String d(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final <T> z<o1<T>, o1<Object>> e(final z<T, ? extends Object> zVar) {
        Intrinsics.checkNotNull(zVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        return c0.e(new Function2() { // from class: u1.g
            public final Object invoke(Object obj, Object obj2) {
                return h.f(zVar, (d0) obj, (o1) obj2);
            }
        }, new a(zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 f(z zVar, d0 d0Var, o1 o1Var) {
        if (!(o1Var instanceof v1.n)) {
            throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
        }
        v1.n nVar = (v1.n) o1Var;
        Object objB = zVar.b(d0Var, nVar.getValue());
        if (objB == null) {
            return null;
        }
        l3 l3VarB = nVar.b();
        Intrinsics.checkNotNull(l3VarB, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
        return androidx.compose.runtime.d0.h(objB, l3VarB);
    }

    public static final <T> T g(Object[] objArr, Function0<? extends T> function0, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1564532345, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:135)");
        }
        T t6 = (T) h(Arrays.copyOf(objArr, objArr.length), c0.f(), null, function0, composer, ((i6 << 6) & 7168) | 384, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return t6;
    }

    @Deprecated(message = " 'rememberSaveable' with a custom 'key' is no longer supported. It bypasses positional scoping, leading to state bugs and inconsistent behavior (e.g., unintentional state sharing or loss, issues in nested LazyLayouts). Please remove the 'key' parameter to use positional scoping for consistent, locally-scoped state. See https://r.android.com/3610053 for details.")
    public static final <T> T h(Object[] objArr, z<T, ? extends Object> zVar, String str, Function0<? extends T> function0, Composer composer, int i6, int i7) {
        Object[] objArr2;
        final T t6;
        Object objF;
        if ((i7 & 2) != 0) {
            zVar = c0.f();
        }
        final z<T, ? extends Object> zVar2 = zVar;
        int i8 = i7 & 4;
        Object objInvoke = null;
        if (i8 != 0) {
            str = null;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(441892779, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)");
        }
        long jB = p008k1.g.b(composer, 0);
        if (str == null || str.length() == 0) {
            str = Long.toString(jB, CharsKt.checkRadix(f22047a));
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        final String str2 = str;
        Intrinsics.checkNotNull(zVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final t tVar = (t) composer.p(w.g());
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            if (tVar != null && (objF = tVar.f(str2)) != null) {
                objInvoke = zVar2.a(objF);
            }
            if (objInvoke == null) {
                objInvoke = function0.invoke();
            }
            objArr2 = objArr;
            Object jVar = new j(zVar2, tVar, str2, objInvoke, objArr2);
            composer.I(jVar);
            objO = jVar;
        } else {
            objArr2 = objArr;
        }
        final j jVar2 = (j) objO;
        Object objF2 = jVar2.f(objArr2);
        if (objF2 == null) {
            objF2 = function0.invoke();
        }
        boolean zR = composer.R(jVar2) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.R(zVar2)) || (i6 & 48) == 32) | composer.R(tVar) | composer.changed(str2) | composer.R(objF2) | composer.R(objArr2);
        Object objO2 = composer.O();
        if (zR || objO2 == companion.a()) {
            final Object[] objArr3 = objArr2;
            t6 = (T) objF2;
            Object obj = new Function0() { // from class: u1.f
                public final Object invoke() {
                    return h.k(jVar2, zVar2, tVar, str2, t6, objArr3);
                }
            };
            composer.I(obj);
            objO2 = obj;
        } else {
            t6 = (T) objF2;
        }
        p008k1.Function0.i((Function0) objO2, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return t6;
    }

    public static final <T> T i(Object[] objArr, z<T, ? extends Object> zVar, Function0<? extends T> function0, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(674689872, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:180)");
        }
        T t6 = (T) h(Arrays.copyOf(objArr, objArr.length), zVar, null, function0, composer, (i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 384 | ((i6 << 3) & 7168), 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return t6;
    }

    public static final <T> o1<T> j(Object[] objArr, z<T, ? extends Object> zVar, Function0<? extends o1<T>> function0, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-746165481, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:208)");
        }
        o1<T> o1Var = (o1) h(Arrays.copyOf(objArr, objArr.length), e(zVar), null, function0, composer, ((i6 << 3) & 7168) | 384, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return o1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(j jVar, z zVar, t tVar, String str, Object obj, Object[] objArr) {
        jVar.h(zVar, tVar, str, obj, objArr);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(t tVar, Object obj) {
        String strD;
        if (obj == null || tVar.a(obj)) {
            return;
        }
        if (obj instanceof v1.n) {
            v1.n nVar = (v1.n) obj;
            if (nVar.b() == androidx.compose.runtime.d0.j() || nVar.b() == androidx.compose.runtime.d0.q() || nVar.b() == androidx.compose.runtime.d0.n()) {
                strD = "MutableState containing " + nVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strD = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strD = d(obj);
        }
        throw new IllegalArgumentException(strD);
    }
}
