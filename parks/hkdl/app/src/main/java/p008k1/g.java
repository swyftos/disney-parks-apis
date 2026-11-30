package p008k1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\u000e\u001a\u00020\n8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\u0013\u001a\u00060\u000fj\u0002`\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"", "d", "()V", "Lk1/t;", "e", "(Landroidx/compose/runtime/Composer;I)Lk1/t;", "Lk1/i2;", "c", "(Landroidx/compose/runtime/Composer;I)Lk1/i2;", "currentRecomposeScope", "", "a", "(Landroidx/compose/runtime/Composer;I)I", "getCurrentCompositeKeyHash$annotations", "currentCompositeKeyHash", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "b", "(Landroidx/compose/runtime/Composer;I)J", "currentCompositeKeyHashCode", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,509:1\n1282#2,6:510\n1282#2,6:516\n1282#2,6:522\n1282#2,6:528\n1282#2,6:534\n*S KotlinDebug\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n25#1:510,6\n36#1:516,6\n50#1:522,6\n68#1:528,6\n88#1:534,6\n*E\n"})
public final class g {
    @JvmName(name = "getCurrentCompositeKeyHash")
    public static final int a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(524444915, i6, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:241)");
        }
        int iX = composer.X();
        if (d.P()) {
            d.X();
        }
        return iX;
    }

    @JvmName(name = "getCurrentCompositeKeyHashCode")
    public static final long b(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-168259424, i6, -1, "androidx.compose.runtime.<get-currentCompositeKeyHashCode> (Composables.kt:257)");
        }
        long compositeKeyHashCode = composer.getCompositeKeyHashCode();
        if (d.P()) {
            d.X();
        }
        return compositeKeyHashCode;
    }

    @JvmName(name = "getCurrentRecomposeScope")
    public static final i2 c(Composer composer, int i6) {
        if (d.P()) {
            d.Y(394957799, i6, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:205)");
        }
        i2 i2VarL = composer.L();
        if (i2VarL == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        composer.P(i2VarL);
        if (d.P()) {
            d.X();
        }
        return i2VarL;
    }

    @PublishedApi
    public static final void d() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final t e(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1165786124, i6, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:505)");
        }
        t tVarU = composer.u();
        if (d.P()) {
            d.X();
        }
        return tVarU;
    }
}
