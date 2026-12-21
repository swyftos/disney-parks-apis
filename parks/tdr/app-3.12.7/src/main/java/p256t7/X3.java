package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: DialogOlcRealtimeBlurBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class X3 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f53021A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Space f53022B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f53023C;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Barrier f53024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LinearLayout f53025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageButton f53026y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RealtimeBlurView f53027z;

    protected X3(Object obj, View view, int i10, Barrier barrier, LinearLayout linearLayout, ImageButton imageButton, RealtimeBlurView realtimeBlurView, TextView textView, Space space, TextView textView2) {
        super(obj, view, i10);
        this.f53024w = barrier;
        this.f53025x = linearLayout;
        this.f53026y = imageButton;
        this.f53027z = realtimeBlurView;
        this.f53021A = textView;
        this.f53022B = space;
        this.f53023C = textView2;
    }

    public static X3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static X3 E(LayoutInflater layoutInflater, Object obj) {
        return (X3) ViewDataBinding.q(layoutInflater, R$layout.dialog_olc_realtime_blur, null, false, obj);
    }
}
