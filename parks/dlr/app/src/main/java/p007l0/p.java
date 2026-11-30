package p007l0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.n;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ll0/d1;", "state", "", "beyondViewportPageCount", "Lk0/n;", "a", "(Ll0/d1;ILn1/m;I)Lk0/n;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerBeyondBoundsModifier.kt\nandroidx/compose/foundation/pager/PagerBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,62:1\n1282#2,6:63\n*S KotlinDebug\n*F\n+ 1 PagerBeyondBoundsModifier.kt\nandroidx/compose/foundation/pager/PagerBeyondBoundsModifierKt\n*L\n27#1:63,6\n*E\n"})
public final class p {
    @NotNull
    public static final n a(@NotNull d1 d1Var, int i6, @Nullable m mVar, int i7) {
        if (w.P()) {
            w.Y(373558254, i7, -1, "androidx.compose.foundation.pager.rememberPagerBeyondBoundsState (PagerBeyondBoundsModifier.kt:25)");
        }
        boolean z5 = ((((i7 & 14) ^ 6) > 4 && mVar.changed(d1Var)) || (i7 & 6) == 4) | ((((i7 & 112) ^ 48) > 32 && mVar.w(i6)) || (i7 & 48) == 32);
        Object objN = mVar.N();
        if (z5 || objN == m.INSTANCE.a()) {
            objN = new q(d1Var, i6);
            mVar.G(objN);
        }
        q qVar = (q) objN;
        if (w.P()) {
            w.X();
        }
        return qVar;
    }
}
