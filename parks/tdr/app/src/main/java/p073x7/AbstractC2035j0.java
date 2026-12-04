package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoKeyBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2035j0 extends ViewDataBinding {
    public final ImageView A;
    public final OlcToolbar B;
    public final Button w;
    public final ConstraintLayout x;
    public final TextView y;
    public final CardView z;

    protected AbstractC2035j0(Object obj, View view, int i, Button button, ConstraintLayout constraintLayout, TextView textView, CardView cardView, ImageView imageView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = button;
        this.x = constraintLayout;
        this.y = textView;
        this.z = cardView;
        this.A = imageView;
        this.B = olcToolbar;
    }
}
