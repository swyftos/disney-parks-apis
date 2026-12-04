package p073x7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.main.loading.LoadingVideoFrameLayout;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.AppearAnimationView;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.ParkSelectImageView;

/* JADX INFO: compiled from: ActivityMainBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class M extends ViewDataBinding {
    public final ConstraintLayout A;
    public final TextView B;
    public final FrameLayout C;
    public final LoadingVideoFrameLayout D;
    public final AppearAnimationView w;
    public final FrameLayout x;
    public final View y;
    public final ParkSelectImageView z;

    protected M(Object obj, View view, int i, AppearAnimationView appearAnimationView, FrameLayout frameLayout, View view2, ParkSelectImageView parkSelectImageView, ConstraintLayout constraintLayout, TextView textView, FrameLayout frameLayout2, LoadingVideoFrameLayout loadingVideoFrameLayout) {
        super(obj, view, i);
        this.w = appearAnimationView;
        this.x = frameLayout;
        this.y = view2;
        this.z = parkSelectImageView;
        this.A = constraintLayout;
        this.B = textView;
        this.C = frameLayout2;
        this.D = loadingVideoFrameLayout;
    }
}
