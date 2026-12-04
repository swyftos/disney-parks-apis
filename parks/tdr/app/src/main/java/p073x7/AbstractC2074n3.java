package p073x7;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.media3.ui.PlayerView;

/* JADX INFO: renamed from: x7.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomSmartCheckInVideoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2074n3 extends ViewDataBinding {
    public final TextView A;
    public final View B;
    public final FrameLayout w;
    public final ImageView x;
    public final TextView y;
    public final PlayerView z;

    protected AbstractC2074n3(Object obj, View view, int i, FrameLayout frameLayout, ImageView imageView, TextView textView, PlayerView playerView, TextView textView2, View view2) {
        super(obj, view, i);
        this.w = frameLayout;
        this.x = imageView;
        this.y = textView;
        this.z = playerView;
        this.A = textView2;
        this.B = view2;
    }
}
