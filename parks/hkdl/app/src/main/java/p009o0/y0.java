package p009o0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class y0 implements Function2<Composer, Integer, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j3 f20540a;

    public y0(j3 j3Var) {
        this.f20540a = j3Var;
    }

    public final String a(Composer composer, int i6) {
        composer.v(-1744780674);
        if (d.P()) {
            d.Y(-1744780674, i6, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (ContextMenu.android.kt:202)");
        }
        String strResolvedString = this.f20540a.resolvedString(composer, 0);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return strResolvedString;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((Composer) obj, ((Number) obj2).intValue());
    }
}
