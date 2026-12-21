package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LoadingAnimationView;

/* JADX INFO: compiled from: DialogLoadingBlurBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class V3 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RealtimeBlurView f52937w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LoadingAnimationView f52938x;

    protected V3(Object obj, View view, int i10, RealtimeBlurView realtimeBlurView, LoadingAnimationView loadingAnimationView) {
        super(obj, view, i10);
        this.f52937w = realtimeBlurView;
        this.f52938x = loadingAnimationView;
    }

    public static V3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static V3 E(LayoutInflater layoutInflater, Object obj) {
        return (V3) ViewDataBinding.q(layoutInflater, R$layout.dialog_loading_blur, null, false, obj);
    }
}
