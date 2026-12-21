package p256t7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f52009A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52010B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final OnlineCheckInGroupToolbar f52011C;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f52012w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f52013x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final OnlineCheckInVideoView f52014y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52015z;

    protected D4(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, OnlineCheckInVideoView onlineCheckInVideoView, TextView textView, TextView textView2, TextView textView3, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar) {
        super(obj, view, i10);
        this.f52012w = button;
        this.f52013x = constraintLayout;
        this.f52014y = onlineCheckInVideoView;
        this.f52015z = textView;
        this.f52009A = textView2;
        this.f52010B = textView3;
        this.f52011C = onlineCheckInGroupToolbar;
    }

    public static D4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static D4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (D4) ViewDataBinding.q(layoutInflater, R$layout.fragment_check_in, viewGroup, z10, obj);
    }
}
