package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import p002c0.j1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lj0/n;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lj0/k;", "beyondBoundsInfo", "", "reverseLayout", "Lc0/j1;", "orientation", "b", "(Landroidx/compose/ui/Modifier;Lj0/n;Lj0/k;ZLc0/j1;)Landroidx/compose/ui/Modifier;", "", "c", "()Ljava/lang/Void;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {
    public static final Modifier b(Modifier modifier, p006j0.n nVar, p006j0.k kVar, boolean z6, j1 j1Var) {
        return modifier.then(new LazyLayoutBeyondBoundsModifierElement(nVar, kVar, z6, j1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void c() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }
}
