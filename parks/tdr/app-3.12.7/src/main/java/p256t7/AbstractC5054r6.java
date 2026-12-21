package p256t7;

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

/* JADX INFO: renamed from: t7.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentSmartKeyBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5054r6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OnlineCheckInGuideTabLayout f54010A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LinearLayout f54011B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final OnlineCheckInVideoView f54012C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final OnlineCheckInRoomNumberView f54013D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f54014E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f54015F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f54016G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final TextView f54017H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final OnlineCheckInGroupToolbar f54018I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Button f54019J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final View f54020K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final OnlineCheckInUnlockTutorialView f54021L;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f54022w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Button f54023x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Button f54024y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ConstraintLayout f54025z;

    protected AbstractC5054r6(Object obj, View view, int i10, Button button, Button button2, Button button3, ConstraintLayout constraintLayout, OnlineCheckInGuideTabLayout onlineCheckInGuideTabLayout, LinearLayout linearLayout, OnlineCheckInVideoView onlineCheckInVideoView, OnlineCheckInRoomNumberView onlineCheckInRoomNumberView, TextView textView, TextView textView2, TextView textView3, TextView textView4, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar, Button button4, View view2, OnlineCheckInUnlockTutorialView onlineCheckInUnlockTutorialView) {
        super(obj, view, i10);
        this.f54022w = button;
        this.f54023x = button2;
        this.f54024y = button3;
        this.f54025z = constraintLayout;
        this.f54010A = onlineCheckInGuideTabLayout;
        this.f54011B = linearLayout;
        this.f54012C = onlineCheckInVideoView;
        this.f54013D = onlineCheckInRoomNumberView;
        this.f54014E = textView;
        this.f54015F = textView2;
        this.f54016G = textView3;
        this.f54017H = textView4;
        this.f54018I = onlineCheckInGroupToolbar;
        this.f54019J = button4;
        this.f54020K = view2;
        this.f54021L = onlineCheckInUnlockTutorialView;
    }

    public static AbstractC5054r6 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5054r6 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5054r6) ViewDataBinding.q(layoutInflater, R$layout.fragment_smart_key, viewGroup, z10, obj);
    }
}
