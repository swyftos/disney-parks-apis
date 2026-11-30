package yj;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class sh implements nf {
    public final si.a a;

    public sh(si.a aVar) {
        this.a = aVar;
    }

    @Override // yj.nf
    public final boolean a(View view, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "thisView");
        Intrinsics.checkNotNullParameter(viewGroup, "withThisParent");
        si.a aVar = this.a;
        if (aVar != null) {
            return aVar.b(viewGroup);
        }
        return false;
    }
}
