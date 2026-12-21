package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: DialogContentSelectionConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class T3 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RealtimeBlurView f52849A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52850B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ScrollView f52851C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f52852D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f52853w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Button f52854x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Button f52855y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LinearLayout f52856z;

    protected T3(Object obj, View view, int i10, LinearLayout linearLayout, Button button, Button button2, LinearLayout linearLayout2, RealtimeBlurView realtimeBlurView, TextView textView, ScrollView scrollView, TextView textView2) {
        super(obj, view, i10);
        this.f52853w = linearLayout;
        this.f52854x = button;
        this.f52855y = button2;
        this.f52856z = linearLayout2;
        this.f52849A = realtimeBlurView;
        this.f52850B = textView;
        this.f52851C = scrollView;
        this.f52852D = textView2;
    }

    public static T3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static T3 E(LayoutInflater layoutInflater, Object obj) {
        return (T3) ViewDataBinding.q(layoutInflater, R$layout.dialog_content_selection_confirm, null, false, obj);
    }
}
