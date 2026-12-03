package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;

/* JADX INFO: compiled from: DialogBeforeLoginBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class T3 extends ViewDataBinding {
    public final Button w;
    public final AppCompatImageView x;
    public final RealtimeBlurView y;
    public final LinkTextView z;

    protected T3(Object obj, View view, int i, Button button, AppCompatImageView appCompatImageView, RealtimeBlurView realtimeBlurView, LinkTextView linkTextView) {
        super(obj, view, i);
        this.w = button;
        this.x = appCompatImageView;
        this.y = realtimeBlurView;
        this.z = linkTextView;
    }

    public static T3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static T3 E(LayoutInflater layoutInflater, Object obj) {
        return (T3) ViewDataBinding.q(layoutInflater, R$layout.dialog_before_login, (ViewGroup) null, false, obj);
    }
}
