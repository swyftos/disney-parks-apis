package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityBrazeContentCardsBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1971c extends ViewDataBinding {
    public final ConstraintLayout w;
    public final FragmentContainerView x;

    protected AbstractC1971c(Object obj, View view, int i, ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = fragmentContainerView;
    }

    public static AbstractC1971c D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC1971c E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC1971c) ViewDataBinding.q(layoutInflater, R$layout.activity_braze_content_cards, (ViewGroup) null, false, obj);
    }
}
