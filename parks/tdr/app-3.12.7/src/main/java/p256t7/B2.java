package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomRecommendGoodsCardBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class B2 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CardView f51940w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f51941x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f51942y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f51943z;

    protected B2(Object obj, View view, int i10, CardView cardView, ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        super(obj, view, i10);
        this.f51940w = cardView;
        this.f51941x = constraintLayout;
        this.f51942y = imageView;
        this.f51943z = textView;
    }

    public static B2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static B2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (B2) ViewDataBinding.q(layoutInflater, R$layout.custom_recommend_goods_card, viewGroup, z10, obj);
    }
}
