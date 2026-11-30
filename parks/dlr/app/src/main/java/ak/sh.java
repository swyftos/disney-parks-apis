package ak;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class sh implements nf {

    @Nullable
    public final ui.a a;

    public sh(@Nullable ui.a aVar) {
        this.a = aVar;
    }

    @Override // ak.nf
    public final boolean a(@NotNull View view, @NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        ui.a aVar = this.a;
        if (aVar != null) {
            return aVar.b(viewGroup);
        }
        return false;
    }
}
