package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.fragment.app.FragmentContainerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityBrazeContentCardsBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4913c extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f53207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FragmentContainerView f53208x;

    protected AbstractC4913c(Object obj, View view, int i10, ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        super(obj, view, i10);
        this.f53207w = constraintLayout;
        this.f53208x = fragmentContainerView;
    }

    public static AbstractC4913c D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4913c E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4913c) ViewDataBinding.q(layoutInflater, R$layout.activity_braze_content_cards, null, false, obj);
    }
}
