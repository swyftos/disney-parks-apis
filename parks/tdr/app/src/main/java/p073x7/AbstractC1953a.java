package p073x7;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityAvatarSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1953a extends ViewDataBinding {
    public final ConstraintLayout w;
    public final RecyclerView x;
    public final OlcToolbar y;

    protected AbstractC1953a(Object obj, View view, int i, ConstraintLayout constraintLayout, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = recyclerView;
        this.y = olcToolbar;
    }
}
