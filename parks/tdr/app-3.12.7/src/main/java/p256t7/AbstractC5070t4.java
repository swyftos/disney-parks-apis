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
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;

/* JADX INFO: renamed from: t7.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAssignBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5070t4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OnlineCheckInGroupToolbar f54112A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f54113w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f54114x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f54115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f54116z;

    protected AbstractC5070t4(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, TextView textView, TextView textView2, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar) {
        super(obj, view, i10);
        this.f54113w = button;
        this.f54114x = constraintLayout;
        this.f54115y = textView;
        this.f54116z = textView2;
        this.f54112A = onlineCheckInGroupToolbar;
    }

    public static AbstractC5070t4 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5070t4 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5070t4) ViewDataBinding.q(layoutInflater, R$layout.fragment_assign, viewGroup, z10, obj);
    }
}
