package p256t7;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.OlcWebViewErrorView;

/* JADX INFO: compiled from: ActivityNewsDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class X extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ProgressBar f52991A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52992B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f52993C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final OlcToolbar f52994D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f52995w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final OlcWebViewErrorView f52996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final NestedScrollView f52997y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinearLayout f52998z;

    protected X(Object obj, View view, int i10, ConstraintLayout constraintLayout, OlcWebViewErrorView olcWebViewErrorView, NestedScrollView nestedScrollView, LinearLayout linearLayout, ProgressBar progressBar, TextView textView, TextView textView2, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52995w = constraintLayout;
        this.f52996x = olcWebViewErrorView;
        this.f52997y = nestedScrollView;
        this.f52998z = linearLayout;
        this.f52991A = progressBar;
        this.f52992B = textView;
        this.f52993C = textView2;
        this.f52994D = olcToolbar;
    }
}
