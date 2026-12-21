package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomRecommendFoodsCardBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5104x2 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CardView f54308w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f54309x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f54310y;

    protected AbstractC5104x2(Object obj, View view, int i10, CardView cardView, ConstraintLayout constraintLayout, ImageView imageView) {
        super(obj, view, i10);
        this.f54308w = cardView;
        this.f54309x = constraintLayout;
        this.f54310y = imageView;
    }

    public static AbstractC5104x2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5104x2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5104x2) ViewDataBinding.q(layoutInflater, R$layout.custom_recommend_foods_card, viewGroup, z10, obj);
    }
}
