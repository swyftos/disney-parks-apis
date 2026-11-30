package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/Modifier;", "Le0/m;", "interactionSource", "", "enabled", "a", "(Landroidx/compose/ui/Modifier;Le0/m;Z)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y0 {
    public static final Modifier a(Modifier modifier, e0.m mVar, boolean z6) {
        return modifier.then(z6 ? new HoverableElement(mVar) : Modifier.INSTANCE);
    }

    public static /* synthetic */ Modifier b(Modifier modifier, e0.m mVar, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = true;
        }
        return a(modifier, mVar, z6);
    }
}
