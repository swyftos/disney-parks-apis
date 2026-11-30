package s1;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.i2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001c"}, d2 = {"", "bits", "slot", "a", "(II)I", "g", "(I)I", "d", "Lk1/i2;", "other", "", "f", "(Lk1/i2;Lk1/i2;)Z", "Landroidx/compose/runtime/Composer;", "composer", "key", "tracked", "", "block", "Ls1/b;", "b", "(Landroidx/compose/runtime/Composer;IZLjava/lang/Object;)Ls1/b;", "c", "(IZLjava/lang/Object;)Ls1/b;", "e", "(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Ls1/b;", "Ljava/lang/Object;", "lambdaKey", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposableLambda.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambda.kt\nandroidx/compose/runtime/internal/ComposableLambdaKt\n+ 2 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1373:1\n31#2:1374\n1282#3,6:1375\n1#4:1381\n*S KotlinDebug\n*F\n+ 1 ComposableLambda.kt\nandroidx/compose/runtime/internal/ComposableLambdaKt\n*L\n1345#1:1374\n1372#1:1375,6\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f21800a = new Object();

    public static final int a(int i6, int i7) {
        return i6 << (((i7 % 10) * 3) + 1);
    }

    public static final b b(Composer composer, int i6, boolean z6, Object obj) {
        u uVar;
        composer.T(Integer.rotateLeft(i6, 1), f21800a);
        Object objO = composer.O();
        if (objO == Composer.INSTANCE.a()) {
            uVar = new u(i6, z6, obj);
            composer.I(uVar);
        } else {
            Intrinsics.checkNotNull(objO, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            uVar = (u) objO;
            uVar.f0(obj);
        }
        composer.Y();
        return uVar;
    }

    public static final b c(int i6, boolean z6, Object obj) {
        return new u(i6, z6, obj);
    }

    public static final int d(int i6) {
        return a(2, i6);
    }

    public static final b e(int i6, boolean z6, Object obj, Composer composer, int i7) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1573003438, i7, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:1371)");
        }
        Object objO = composer.O();
        if (objO == Composer.INSTANCE.a()) {
            objO = new u(i6, z6, obj);
            composer.I(objO);
        }
        u uVar = (u) objO;
        uVar.f0(obj);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return uVar;
    }

    public static final boolean f(i2 i2Var, i2 i2Var2) {
        if (i2Var == null) {
            return true;
        }
        if (!(i2Var instanceof androidx.compose.runtime.p) || !(i2Var2 instanceof androidx.compose.runtime.p)) {
            return false;
        }
        androidx.compose.runtime.p pVar = (androidx.compose.runtime.p) i2Var;
        return !pVar.u() || Intrinsics.areEqual(i2Var, i2Var2) || Intrinsics.areEqual(pVar.getAnchor(), ((androidx.compose.runtime.p) i2Var2).getAnchor());
    }

    public static final int g(int i6) {
        return a(1, i6);
    }
}
