package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: DialogOlcScrollableBlurBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Z3 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f53098A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final NestedScrollView f53099B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Space f53100C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f53101D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Barrier f53102w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f53103x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageButton f53104y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RealtimeBlurView f53105z;

    protected Z3(Object obj, View view, int i10, Barrier barrier, LinearLayout linearLayout, ImageButton imageButton, RealtimeBlurView realtimeBlurView, TextView textView, NestedScrollView nestedScrollView, Space space, TextView textView2) {
        super(obj, view, i10);
        this.f53102w = barrier;
        this.f53103x = linearLayout;
        this.f53104y = imageButton;
        this.f53105z = realtimeBlurView;
        this.f53098A = textView;
        this.f53099B = nestedScrollView;
        this.f53100C = space;
        this.f53101D = textView2;
    }

    public static Z3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static Z3 E(LayoutInflater layoutInflater, Object obj) {
        return (Z3) ViewDataBinding.q(layoutInflater, R$layout.dialog_olc_scrollable_blur, null, false, obj);
    }
}
