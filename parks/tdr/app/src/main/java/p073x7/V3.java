package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: DialogContentSelectionConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class V3 extends ViewDataBinding {
    public final RealtimeBlurView A;
    public final TextView B;
    public final ScrollView C;
    public final TextView D;
    public final LinearLayout w;
    public final Button x;
    public final Button y;
    public final LinearLayout z;

    protected V3(Object obj, View view, int i, LinearLayout linearLayout, Button button, Button button2, LinearLayout linearLayout2, RealtimeBlurView realtimeBlurView, TextView textView, ScrollView scrollView, TextView textView2) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = button;
        this.y = button2;
        this.z = linearLayout2;
        this.A = realtimeBlurView;
        this.B = textView;
        this.C = scrollView;
        this.D = textView2;
    }

    public static V3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static V3 E(LayoutInflater layoutInflater, Object obj) {
        return (V3) ViewDataBinding.q(layoutInflater, R$layout.dialog_content_selection_confirm, (ViewGroup) null, false, obj);
    }
}
