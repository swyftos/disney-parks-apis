package com.disney.wdpro.recommender.core.fragments.peekviews;

import android.view.View;
import com.disney.wdpro.recommender.databinding.ItinerarySubmenuPopupDialogBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PeekViewSelectParkFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, ItinerarySubmenuPopupDialogBinding> {
    public static final PeekViewSelectParkFragment$binding$2 INSTANCE = new PeekViewSelectParkFragment$binding$2();

    PeekViewSelectParkFragment$binding$2() {
        super(1, ItinerarySubmenuPopupDialogBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ItinerarySubmenuPopupDialogBinding;", 0);
    }

    public final ItinerarySubmenuPopupDialogBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return ItinerarySubmenuPopupDialogBinding.bind(view);
    }
}
