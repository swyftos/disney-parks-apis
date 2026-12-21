package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.CircleProgressView;

/* JADX INFO: renamed from: t7.d4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogPhotoDownloadBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4927d4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final FrameLayout f53297A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53298B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f53299w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final CircleProgressView f53300x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RealtimeBlurView f53301y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f53302z;

    protected AbstractC4927d4(Object obj, View view, int i10, Button button, CircleProgressView circleProgressView, RealtimeBlurView realtimeBlurView, ImageView imageView, FrameLayout frameLayout, TextView textView) {
        super(obj, view, i10);
        this.f53299w = button;
        this.f53300x = circleProgressView;
        this.f53301y = realtimeBlurView;
        this.f53302z = imageView;
        this.f53297A = frameLayout;
        this.f53298B = textView;
    }

    public static AbstractC4927d4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4927d4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4927d4) ViewDataBinding.q(layoutInflater, R$layout.dialog_photo_download, null, false, obj);
    }
}
