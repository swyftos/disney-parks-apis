package p073x7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.NewBadgeView;

/* JADX INFO: renamed from: x7.x7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemMyOnlinePhotoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2167x7 extends ViewDataBinding {
    public final Guideline A;
    public final Guideline B;
    public final ImageView C;
    public final TextView D;
    public final NewBadgeView E;
    public final CardView F;
    public final View G;
    public final Barrier w;
    public final Button x;
    public final Button y;
    public final ConstraintLayout z;

    protected AbstractC2167x7(Object obj, View view, int i, Barrier barrier, Button button, Button button2, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, ImageView imageView, TextView textView, NewBadgeView newBadgeView, CardView cardView, View view2) {
        super(obj, view, i);
        this.w = barrier;
        this.x = button;
        this.y = button2;
        this.z = constraintLayout;
        this.A = guideline;
        this.B = guideline2;
        this.C = imageView;
        this.D = textView;
        this.E = newBadgeView;
        this.F = cardView;
        this.G = view2;
    }
}
