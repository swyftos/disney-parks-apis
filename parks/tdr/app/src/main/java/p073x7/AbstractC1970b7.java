package p073x7;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: renamed from: x7.b7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListItemExperienceShareGroupMemberBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1970b7 extends ViewDataBinding {
    public final TextView A;
    public final CheckBox w;
    public final ConstraintLayout x;
    public final ImageView y;
    public final TextView z;

    protected AbstractC1970b7(Object obj, View view, int i, CheckBox checkBox, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = checkBox;
        this.x = constraintLayout;
        this.y = imageView;
        this.z = textView;
        this.A = textView2;
    }
}
