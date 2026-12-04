package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;

/* JADX INFO: renamed from: x7.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAssignBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2146v4 extends ViewDataBinding {
    public final OnlineCheckInGroupToolbar A;
    public final Button w;
    public final ConstraintLayout x;
    public final TextView y;
    public final TextView z;

    protected AbstractC2146v4(Object obj, View view, int i, Button button, ConstraintLayout constraintLayout, TextView textView, TextView textView2, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar) {
        super(obj, view, i);
        this.w = button;
        this.x = constraintLayout;
        this.y = textView;
        this.z = textView2;
        this.A = onlineCheckInGroupToolbar;
    }

    public static AbstractC2146v4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2146v4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2146v4) ViewDataBinding.q(layoutInflater, R$layout.fragment_assign, viewGroup, z, obj);
    }
}
