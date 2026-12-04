package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInVideoView;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGuideTabLayout;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.key.OnlineCheckInUnlockTutorialView;

/* JADX INFO: renamed from: x7.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentSmartKeyBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2130t6 extends ViewDataBinding {
    public final OnlineCheckInGuideTabLayout A;
    public final LinearLayout B;
    public final OnlineCheckInVideoView C;
    public final OnlineCheckInRoomNumberView D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public final TextView H;
    public final OnlineCheckInGroupToolbar I;
    public final Button J;
    public final View K;
    public final OnlineCheckInUnlockTutorialView L;
    public final Button w;
    public final Button x;
    public final Button y;
    public final ConstraintLayout z;

    protected AbstractC2130t6(Object obj, View view, int i, Button button, Button button2, Button button3, ConstraintLayout constraintLayout, OnlineCheckInGuideTabLayout onlineCheckInGuideTabLayout, LinearLayout linearLayout, OnlineCheckInVideoView onlineCheckInVideoView, OnlineCheckInRoomNumberView onlineCheckInRoomNumberView, TextView textView, TextView textView2, TextView textView3, TextView textView4, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar, Button button4, View view2, OnlineCheckInUnlockTutorialView onlineCheckInUnlockTutorialView) {
        super(obj, view, i);
        this.w = button;
        this.x = button2;
        this.y = button3;
        this.z = constraintLayout;
        this.A = onlineCheckInGuideTabLayout;
        this.B = linearLayout;
        this.C = onlineCheckInVideoView;
        this.D = onlineCheckInRoomNumberView;
        this.E = textView;
        this.F = textView2;
        this.G = textView3;
        this.H = textView4;
        this.I = onlineCheckInGroupToolbar;
        this.J = button4;
        this.K = view2;
        this.L = onlineCheckInUnlockTutorialView;
    }

    public static AbstractC2130t6 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2130t6 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2130t6) ViewDataBinding.q(layoutInflater, R$layout.fragment_smart_key, viewGroup, z, obj);
    }
}
