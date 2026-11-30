package p009p0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class y0 implements Function2<m, Integer, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j3 f21036a;

    public y0(j3 j3Var) {
        this.f21036a = j3Var;
    }

    public final String a(m mVar, int i6) {
        mVar.s(-1744780674);
        if (w.P()) {
            w.Y(-1744780674, i6, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (ContextMenu.android.kt:202)");
        }
        String strResolvedString = this.f21036a.resolvedString(mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return strResolvedString;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((m) obj, ((Number) obj2).intValue());
    }
}
