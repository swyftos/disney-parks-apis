package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.media3.ui.PlayerView;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverPalpaloozaBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5052r4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ConstraintLayout f53982A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53983B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Guideline f53984C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Guideline f53985D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final View f53986E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f53987F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final PlayerView f53988G;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f53989w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final CardView f53990x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f53991y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RealtimeBlurView f53992z;

    protected AbstractC5052r4(Object obj, View view, int i10, TextView textView, CardView cardView, ImageView imageView, RealtimeBlurView realtimeBlurView, ConstraintLayout constraintLayout, TextView textView2, Guideline guideline, Guideline guideline2, View view2, TextView textView3, PlayerView playerView) {
        super(obj, view, i10);
        this.f53989w = textView;
        this.f53990x = cardView;
        this.f53991y = imageView;
        this.f53992z = realtimeBlurView;
        this.f53982A = constraintLayout;
        this.f53983B = textView2;
        this.f53984C = guideline;
        this.f53985D = guideline2;
        this.f53986E = view2;
        this.f53987F = textView3;
        this.f53988G = playerView;
    }

    public static AbstractC5052r4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5052r4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5052r4) ViewDataBinding.q(layoutInflater, R$layout.dialog_take_over_palpalooza, null, false, obj);
    }
}
