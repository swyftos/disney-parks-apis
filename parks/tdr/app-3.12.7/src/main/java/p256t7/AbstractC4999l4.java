package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.l4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogSeatSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4999l4 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f53681w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageButton f53682x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RealtimeBlurView f53683y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53684z;

    protected AbstractC4999l4(Object obj, View view, int i10, LinearLayout linearLayout, ImageButton imageButton, RealtimeBlurView realtimeBlurView, TextView textView) {
        super(obj, view, i10);
        this.f53681w = linearLayout;
        this.f53682x = imageButton;
        this.f53683y = realtimeBlurView;
        this.f53684z = textView;
    }

    public static AbstractC4999l4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4999l4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4999l4) ViewDataBinding.q(layoutInflater, R$layout.dialog_seat_select, null, false, obj);
    }
}
