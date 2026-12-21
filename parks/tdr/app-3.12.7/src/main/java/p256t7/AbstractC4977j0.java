package p256t7;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPhotoKeyBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4977j0 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ImageView f53520A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f53521B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f53522w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f53523x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53524y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CardView f53525z;

    protected AbstractC4977j0(Object obj, View view, int i10, Button button, ConstraintLayout constraintLayout, TextView textView, CardView cardView, ImageView imageView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53522w = button;
        this.f53523x = constraintLayout;
        this.f53524y = textView;
        this.f53525z = cardView;
        this.f53520A = imageView;
        this.f53521B = olcToolbar;
    }
}
