package x1;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.i4;
import p008n1.j4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001ac\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001aU\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a]\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00000\u0002\"\u0004\u0018\u00010\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aE\u0010\u0015\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00110\u0004\"\u0004\b\u0000\u0010\u00012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"", "T", "", "inputs", "Lx1/z;", "saver", "", "key", "Lkotlin/Function0;", "init", "h", "([Ljava/lang/Object;Lx1/z;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)Ljava/lang/Object;", "g", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Ln1/m;I)Ljava/lang/Object;", "i", "([Ljava/lang/Object;Lx1/z;Lkotlin/jvm/functions/Function0;Ln1/m;I)Ljava/lang/Object;", "stateSaver", "Ln1/b2;", "j", "([Ljava/lang/Object;Lx1/z;Lkotlin/jvm/functions/Function0;Ln1/m;I)Ln1/b2;", "inner", "e", "(Lx1/z;)Lx1/z;", "Lx1/t;", "value", "", "l", "(Lx1/t;Ljava/lang/Object;)V", "d", "(Ljava/lang/Object;)Ljava/lang/String;", "", "a", "I", "MaxSupportedRadix", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberSaveable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n+ 2 CompositeKeyHashCode.jvm.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n28#2:392\n75#3:393\n1282#4,3:394\n1285#4,3:398\n1282#4,6:401\n1#5:397\n*S KotlinDebug\n*F\n+ 1 RememberSaveable.kt\nandroidx/compose/runtime/saveable/RememberSaveableKt\n*L\n87#1:392\n91#1:393\n93#1:394,3\n93#1:398,3\n101#1:401,6\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f22681a = 36;

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a<T> implements Function1<b2<Object>, b2<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z<T, Object> f22682a;

        a(z<T, Object> zVar) {
            this.f22682a = zVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b2<T> invoke(b2<Object> b2Var) {
            T tA;
            if (!(b2Var instanceof y1.n)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            y1.n nVar = (y1.n) b2Var;
            if (nVar.getValue() != null) {
                z<T, Object> zVar = this.f22682a;
                T value = nVar.getValue();
                Intrinsics.checkNotNull(value);
                tA = zVar.a(value);
            } else {
                tA = null;
            }
            i4<T> i4VarB = nVar.b();
            Intrinsics.checkNotNull(i4VarB, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver?>");
            b2<T> b2VarH = j4.h(tA, i4VarB);
            Intrinsics.checkNotNull(b2VarH, "null cannot be cast to non-null type androidx.compose.runtime.MutableState<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver>");
            return b2VarH;
        }
    }

    @NotNull
    public static final String d(@NotNull Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    @NotNull
    public static final <T> z<b2<T>, b2<Object>> e(@NotNull final z<T, ? extends Object> zVar) {
        Intrinsics.checkNotNull(zVar, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>");
        return c0.e(new Function2() { // from class: x1.g
            public final Object invoke(Object obj, Object obj2) {
                return h.f(zVar, (d0) obj, (b2) obj2);
            }
        }, new a(zVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 f(z zVar, d0 d0Var, b2 b2Var) {
        if (!(b2Var instanceof y1.n)) {
            throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
        }
        y1.n nVar = (y1.n) b2Var;
        Object objB = zVar.b(d0Var, nVar.getValue());
        if (objB == null) {
            return null;
        }
        i4 i4VarB = nVar.b();
        Intrinsics.checkNotNull(i4VarB, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
        return j4.h(objB, i4VarB);
    }

    @NotNull
    public static final <T> T g(@NotNull Object[] objArr, @NotNull Function0<? extends T> function0, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(1564532345, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:135)");
        }
        T t5 = (T) h(Arrays.copyOf(objArr, objArr.length), c0.f(), null, function0, mVar, ((i6 << 6) & 7168) | 384, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return t5;
    }

    @Deprecated(message = " 'rememberSaveable' with a custom 'key' is no longer supported. It bypasses positional scoping, leading to state bugs and inconsistent behavior (e.g., unintentional state sharing or loss, issues in nested LazyLayouts). Please remove the 'key' parameter to use positional scoping for consistent, locally-scoped state. See https://r.android.com/3610053 for details.")
    @NotNull
    public static final <T> T h(@NotNull Object[] objArr, @Nullable z<T, ? extends Object> zVar, @Nullable String str, @NotNull Function0<? extends T> function0, @Nullable p008n1.m mVar, int i6, int i7) {
        Object[] objArr2;
        final T t5;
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
        if (p008n1.w.P()) {
            p008n1.w.Y(441892779, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:79)");
        }
        long jB = p008n1.h.b(mVar, 0);
        if (str == null || str.length() == 0) {
            str = Long.toString(jB, CharsKt.checkRadix(f22681a));
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        final String str2 = str;
        Intrinsics.checkNotNull(zVar2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        final t tVar = (t) mVar.l(w.g());
        Object objN = mVar.N();
        p008n1.m.Companion companion = p008n1.m.INSTANCE;
        if (objN == companion.a()) {
            if (tVar != null && (objF = tVar.f(str2)) != null) {
                objInvoke = zVar2.a(objF);
            }
            if (objInvoke == null) {
                objInvoke = function0.invoke();
            }
            objArr2 = objArr;
            Object jVar = new j(zVar2, tVar, str2, objInvoke, objArr2);
            mVar.G(jVar);
            objN = jVar;
        } else {
            objArr2 = objArr;
        }
        final j jVar2 = (j) objN;
        Object objC = jVar2.c(objArr2);
        if (objC == null) {
            objC = function0.invoke();
        }
        boolean zP = mVar.P(jVar2) | ((((i6 & 112) ^ 48) > 32 && mVar.P(zVar2)) || (i6 & 48) == 32) | mVar.P(tVar) | mVar.changed(str2) | mVar.P(objC) | mVar.P(objArr2);
        Object objN2 = mVar.N();
        if (zP || objN2 == companion.a()) {
            final Object[] objArr3 = objArr2;
            t5 = (T) objC;
            Object obj = new Function0() { // from class: x1.f
                public final Object invoke() {
                    return h.k(jVar2, zVar2, tVar, str2, t5, objArr3);
                }
            };
            mVar.G(obj);
            objN2 = obj;
        } else {
            t5 = (T) objC;
        }
        p008n1.Function0.i((Function0) objN2, mVar, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return t5;
    }

    @NotNull
    public static final <T> T i(@NotNull Object[] objArr, @NotNull z<T, ? extends Object> zVar, @NotNull Function0<? extends T> function0, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(674689872, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:180)");
        }
        T t5 = (T) h(Arrays.copyOf(objArr, objArr.length), zVar, null, function0, mVar, (i6 & 112) | 384 | ((i6 << 3) & 7168), 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return t5;
    }

    @NotNull
    public static final <T> b2<T> j(@NotNull Object[] objArr, @NotNull z<T, ? extends Object> zVar, @NotNull Function0<? extends b2<T>> function0, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-746165481, i6, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:208)");
        }
        b2<T> b2Var = (b2) h(Arrays.copyOf(objArr, objArr.length), e(zVar), null, function0, mVar, ((i6 << 3) & 7168) | 384, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return b2Var;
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
        if (obj instanceof y1.n) {
            y1.n nVar = (y1.n) obj;
            if (nVar.b() == j4.j() || nVar.b() == j4.q() || nVar.b() == j4.n()) {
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
