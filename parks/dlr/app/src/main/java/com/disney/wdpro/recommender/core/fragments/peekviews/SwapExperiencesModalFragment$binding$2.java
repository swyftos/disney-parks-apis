package com.disney.wdpro.recommender.core.fragments.peekviews;

import android.view.View;
import com.disney.wdpro.recommender.databinding.ItinerarySubmenuSwapExperiencesPopupDialogBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class SwapExperiencesModalFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, ItinerarySubmenuSwapExperiencesPopupDialogBinding> {
    public static final SwapExperiencesModalFragment$binding$2 INSTANCE = new SwapExperiencesModalFragment$binding$2();

    SwapExperiencesModalFragment$binding$2() {
        super(1, ItinerarySubmenuSwapExperiencesPopupDialogBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuSwapExperiencesPopupDialogBinding;", 0);
    }

    public final ItinerarySubmenuSwapExperiencesPopupDialogBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return ItinerarySubmenuSwapExperiencesPopupDialogBinding.bind(view);
    }
}
