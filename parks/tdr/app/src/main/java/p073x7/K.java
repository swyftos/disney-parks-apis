package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.UserIdEditLayout;
import jp.tokyodisneyresort.portalapp.ui.common.UserPasswordEditLayout;

/* JADX INFO: compiled from: ActivityLoginBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class K extends ViewDataBinding {
    public final UserIdEditLayout A;
    public final Button B;
    public final UserPasswordEditLayout C;
    public final OlcToolbar D;
    public final ConstraintLayout w;
    public final ImageView x;
    public final Guideline y;
    public final Guideline z;

    protected K(Object obj, View view, int i, ConstraintLayout constraintLayout, ImageView imageView, Guideline guideline, Guideline guideline2, UserIdEditLayout userIdEditLayout, Button button, UserPasswordEditLayout userPasswordEditLayout, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = imageView;
        this.y = guideline;
        this.z = guideline2;
        this.A = userIdEditLayout;
        this.B = button;
        this.C = userPasswordEditLayout;
        this.D = olcToolbar;
    }
}
