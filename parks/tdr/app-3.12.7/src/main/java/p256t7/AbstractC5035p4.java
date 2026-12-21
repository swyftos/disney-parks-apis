package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.github.mmin18.widget.RealtimeBlurView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogTakeOverBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5035p4 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Guideline f53893A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Guideline f53894B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ImageView f53895C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ConstraintLayout f53896D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f53897E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f53898w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ImageView f53899x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RealtimeBlurView f53900y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53901z;

    protected AbstractC5035p4(Object obj, View view, int i10, TextView textView, ImageView imageView, RealtimeBlurView realtimeBlurView, TextView textView2, Guideline guideline, Guideline guideline2, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView3) {
        super(obj, view, i10);
        this.f53898w = textView;
        this.f53899x = imageView;
        this.f53900y = realtimeBlurView;
        this.f53901z = textView2;
        this.f53893A = guideline;
        this.f53894B = guideline2;
        this.f53895C = imageView2;
        this.f53896D = constraintLayout;
        this.f53897E = textView3;
    }

    public static AbstractC5035p4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5035p4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5035p4) ViewDataBinding.q(layoutInflater, R$layout.dialog_take_over, null, false, obj);
    }
}
