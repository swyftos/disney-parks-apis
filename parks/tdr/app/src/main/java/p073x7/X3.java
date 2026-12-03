package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LoadingAnimationView;

/* JADX INFO: compiled from: DialogLoadingBlurBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class X3 extends ViewDataBinding {
    public final RealtimeBlurView w;
    public final LoadingAnimationView x;

    protected X3(Object obj, View view, int i, RealtimeBlurView realtimeBlurView, LoadingAnimationView loadingAnimationView) {
        super(obj, view, i);
        this.w = realtimeBlurView;
        this.x = loadingAnimationView;
    }

    public static X3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static X3 E(LayoutInflater layoutInflater, Object obj) {
        return (X3) ViewDataBinding.q(layoutInflater, R$layout.dialog_loading_blur, (ViewGroup) null, false, obj);
    }
}
