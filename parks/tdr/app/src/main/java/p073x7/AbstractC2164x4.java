package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;

/* JADX INFO: renamed from: x7.x4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAttentionBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2164x4 extends ViewDataBinding {
    public final OlcToolbar A;
    public final ConstraintLayout w;
    public final OnlineCheckInVideoView x;
    public final TextView y;
    public final TextView z;

    protected AbstractC2164x4(Object obj, View view, int i, ConstraintLayout constraintLayout, OnlineCheckInVideoView onlineCheckInVideoView, TextView textView, TextView textView2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = onlineCheckInVideoView;
        this.y = textView;
        this.z = textView2;
        this.A = olcToolbar;
    }

    public static AbstractC2164x4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2164x4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2164x4) ViewDataBinding.q(layoutInflater, R$layout.fragment_attention, viewGroup, z, obj);
    }
}
