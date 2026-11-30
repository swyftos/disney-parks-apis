package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "Le0/m;", "interactionSource", "a", "(Landroidx/compose/ui/Modifier;ZLe0/m;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q0 {
    public static final Modifier a(Modifier modifier, boolean z6, e0.m mVar) {
        return modifier.then(z6 ? new FocusableElement(mVar) : Modifier.INSTANCE);
    }

    public static /* synthetic */ Modifier b(Modifier modifier, boolean z6, e0.m mVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            mVar = null;
        }
        return a(modifier, z6, mVar);
    }
}
