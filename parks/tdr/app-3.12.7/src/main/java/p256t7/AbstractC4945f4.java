package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogRideShotAutoLinkConfirmationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4945f4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Button f53384A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f53385B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f53386w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Button f53387x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RealtimeBlurView f53388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53389z;

    protected AbstractC4945f4(Object obj, View view, int i10, Button button, Button button2, RealtimeBlurView realtimeBlurView, TextView textView, Button button3, TextView textView2) {
        super(obj, view, i10);
        this.f53386w = button;
        this.f53387x = button2;
        this.f53388y = realtimeBlurView;
        this.f53389z = textView;
        this.f53384A = button3;
        this.f53385B = textView2;
    }

    public static AbstractC4945f4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4945f4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4945f4) ViewDataBinding.q(layoutInflater, R$layout.dialog_ride_shot_auto_link_confirmation, null, false, obj);
    }
}
