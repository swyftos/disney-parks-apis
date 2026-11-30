package p008n1;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\u000e\u001a\u00020\n8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\u0013\u001a\u00060\u000fj\u0002`\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"", "d", "()V", "Ln1/y;", "e", "(Ln1/m;I)Ln1/y;", "Ln1/y2;", "c", "(Ln1/m;I)Ln1/y2;", "currentRecomposeScope", "", "a", "(Ln1/m;I)I", "getCurrentCompositeKeyHash$annotations", "currentCompositeKeyHash", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "b", "(Ln1/m;I)J", "currentCompositeKeyHashCode", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,509:1\n1282#2,6:510\n1282#2,6:516\n1282#2,6:522\n1282#2,6:528\n1282#2,6:534\n*S KotlinDebug\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n25#1:510,6\n36#1:516,6\n50#1:522,6\n68#1:528,6\n88#1:534,6\n*E\n"})
public final class h {
    @JvmName(name = "getCurrentCompositeKeyHash")
    public static final int a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(524444915, i6, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:241)");
        }
        int iV = mVar.V();
        if (w.P()) {
            w.X();
        }
        return iV;
    }

    @JvmName(name = "getCurrentCompositeKeyHashCode")
    public static final long b(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-168259424, i6, -1, "androidx.compose.runtime.<get-currentCompositeKeyHashCode> (Composables.kt:257)");
        }
        long compositeKeyHashCode = mVar.getCompositeKeyHashCode();
        if (w.P()) {
            w.X();
        }
        return compositeKeyHashCode;
    }

    @JvmName(name = "getCurrentRecomposeScope")
    @NotNull
    public static final y2 c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(394957799, i6, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:205)");
        }
        y2 y2VarJ = mVar.J();
        if (y2VarJ == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        mVar.M(y2VarJ);
        if (w.P()) {
            w.X();
        }
        return y2VarJ;
    }

    @PublishedApi
    public static final void d() {
        throw new IllegalStateException("Invalid applier");
    }

    @NotNull
    public static final y e(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1165786124, i6, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:505)");
        }
        y yVarR = mVar.r();
        if (w.P()) {
            w.X();
        }
        return yVarR;
    }
}
