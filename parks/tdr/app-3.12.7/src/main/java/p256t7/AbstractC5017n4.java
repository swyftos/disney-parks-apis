package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.n4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogSortTypeSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5017n4 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageButton f53789w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RadioGroup f53790x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f53791y;

    protected AbstractC5017n4(Object obj, View view, int i10, ImageButton imageButton, RadioGroup radioGroup, View view2) {
        super(obj, view, i10);
        this.f53789w = imageButton;
        this.f53790x = radioGroup;
        this.f53791y = view2;
    }

    public static AbstractC5017n4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5017n4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5017n4) ViewDataBinding.q(layoutInflater, R$layout.dialog_sort_type_select, null, false, obj);
    }
}
