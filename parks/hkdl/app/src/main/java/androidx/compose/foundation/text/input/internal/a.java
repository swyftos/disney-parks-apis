package androidx.compose.foundation.text.input.internal;

import a1.n1;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import p009o0.s2;
import y0.h1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "Ly0/h1;", "serviceAdapter", "Lo0/s2;", "legacyTextFieldState", "La1/n1;", "textFieldSelectionManager", "a", "(Landroidx/compose/ui/Modifier;Ly0/h1;Lo0/s2;La1/n1;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    public static final Modifier a(Modifier modifier, h1 h1Var, s2 s2Var, n1 n1Var) {
        return modifier.then(new LegacyAdaptingPlatformTextInputModifier(h1Var, s2Var, n1Var));
    }
}
