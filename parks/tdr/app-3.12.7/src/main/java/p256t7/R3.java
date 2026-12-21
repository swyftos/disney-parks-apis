package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;

/* JADX INFO: compiled from: DialogBeforeLoginBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class R3 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f52774w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AppCompatImageView f52775x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RealtimeBlurView f52776y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinkTextView f52777z;

    protected R3(Object obj, View view, int i10, Button button, AppCompatImageView appCompatImageView, RealtimeBlurView realtimeBlurView, LinkTextView linkTextView) {
        super(obj, view, i10);
        this.f52774w = button;
        this.f52775x = appCompatImageView;
        this.f52776y = realtimeBlurView;
        this.f52777z = linkTextView;
    }

    public static R3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static R3 E(LayoutInflater layoutInflater, Object obj) {
        return (R3) ViewDataBinding.q(layoutInflater, R$layout.dialog_before_login, null, false, obj);
    }
}
