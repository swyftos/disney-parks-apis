package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.e;
import b1.n1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p009p0.s2;
import z0.h1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "Lz0/h1;", "serviceAdapter", "Lp0/s2;", "legacyTextFieldState", "Lb1/n1;", "textFieldSelectionManager", "a", "(Landroidx/compose/ui/e;Lz0/h1;Lp0/s2;Lb1/n1;)Landroidx/compose/ui/e;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @NotNull
    public static final e a(@NotNull e eVar, @NotNull h1 h1Var, @NotNull s2 s2Var, @NotNull n1 n1Var) {
        return eVar.then(new LegacyAdaptingPlatformTextInputModifier(h1Var, s2Var, n1Var));
    }
}
