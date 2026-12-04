package p073x7;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: x7.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRefactoredFastpassBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2160x0 extends ViewDataBinding {
    public final ConstraintLayout w;
    public final FragmentContainerView x;

    protected AbstractC2160x0(Object obj, View view, int i, ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = fragmentContainerView;
    }
}
