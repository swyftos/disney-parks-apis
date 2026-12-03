package p073x7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;

/* JADX INFO: renamed from: x7.f7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareRoomKeySelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2006f7 extends ViewDataBinding {
    public final OlcCheckBox w;
    public final ConstraintLayout x;
    public final ImageView y;
    public final TextView z;

    protected AbstractC2006f7(Object obj, View view, int i, OlcCheckBox olcCheckBox, ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        super(obj, view, i);
        this.w = olcCheckBox;
        this.x = constraintLayout;
        this.y = imageView;
        this.z = textView;
    }
}
