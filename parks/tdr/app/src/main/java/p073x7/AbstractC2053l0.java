package p073x7;

import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoMapBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2053l0 extends ViewDataBinding {
    public final ImageButton w;
    public final ConstraintLayout x;
    public final FragmentContainerView y;
    public final OlcToolbar z;

    protected AbstractC2053l0(Object obj, View view, int i, ImageButton imageButton, ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = constraintLayout;
        this.y = fragmentContainerView;
        this.z = olcToolbar;
    }
}
