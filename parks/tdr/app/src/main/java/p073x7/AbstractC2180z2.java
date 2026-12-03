package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomRecommendFoodsCardBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2180z2 extends ViewDataBinding {
    public final CardView w;
    public final ConstraintLayout x;
    public final ImageView y;

    protected AbstractC2180z2(Object obj, View view, int i, CardView cardView, ConstraintLayout constraintLayout, ImageView imageView) {
        super(obj, view, i);
        this.w = cardView;
        this.x = constraintLayout;
        this.y = imageView;
    }

    public static AbstractC2180z2 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2180z2 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2180z2) ViewDataBinding.q(layoutInflater, R$layout.custom_recommend_foods_card, viewGroup, z, obj);
    }
}
