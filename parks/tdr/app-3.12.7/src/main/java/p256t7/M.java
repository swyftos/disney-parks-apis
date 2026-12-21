package p256t7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.AppearAnimationView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.ParkSelectImageView;

/* JADX INFO: compiled from: ActivityMainBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class M extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ConstraintLayout f52400A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52401B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final FrameLayout f52402C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final LoadingVideoFrameLayout f52403D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AppearAnimationView f52404w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout f52405x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final View f52406y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ParkSelectImageView f52407z;

    protected M(Object obj, View view, int i10, AppearAnimationView appearAnimationView, FrameLayout frameLayout, View view2, ParkSelectImageView parkSelectImageView, ConstraintLayout constraintLayout, TextView textView, FrameLayout frameLayout2, LoadingVideoFrameLayout loadingVideoFrameLayout) {
        super(obj, view, i10);
        this.f52404w = appearAnimationView;
        this.f52405x = frameLayout;
        this.f52406y = view2;
        this.f52407z = parkSelectImageView;
        this.f52400A = constraintLayout;
        this.f52401B = textView;
        this.f52402C = frameLayout2;
        this.f52403D = loadingVideoFrameLayout;
    }
}
