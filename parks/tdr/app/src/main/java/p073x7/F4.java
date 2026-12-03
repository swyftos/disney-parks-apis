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
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;

/* JADX INFO: compiled from: FragmentCheckInBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class F4 extends ViewDataBinding {
    public final TextView A;
    public final TextView B;
    public final OnlineCheckInGroupToolbar C;
    public final Button w;
    public final ConstraintLayout x;
    public final OnlineCheckInVideoView y;
    public final TextView z;

    protected F4(Object obj, View view, int i, Button button, ConstraintLayout constraintLayout, OnlineCheckInVideoView onlineCheckInVideoView, TextView textView, TextView textView2, TextView textView3, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar) {
        super(obj, view, i);
        this.w = button;
        this.x = constraintLayout;
        this.y = onlineCheckInVideoView;
        this.z = textView;
        this.A = textView2;
        this.B = textView3;
        this.C = onlineCheckInGroupToolbar;
    }

    public static F4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static F4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (F4) ViewDataBinding.q(layoutInflater, R$layout.fragment_check_in, viewGroup, z, obj);
    }
}
