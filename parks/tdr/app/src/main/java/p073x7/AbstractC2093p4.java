package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogSortTypeSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2093p4 extends ViewDataBinding {
    public final ImageButton w;
    public final RadioGroup x;
    public final View y;

    protected AbstractC2093p4(Object obj, View view, int i, ImageButton imageButton, RadioGroup radioGroup, View view2) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = radioGroup;
        this.y = view2;
    }

    public static AbstractC2093p4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2093p4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2093p4) ViewDataBinding.q(layoutInflater, R$layout.dialog_sort_type_select, (ViewGroup) null, false, obj);
    }
}
