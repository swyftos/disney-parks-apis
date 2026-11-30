package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentItineraryBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ItineraryFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentItineraryBinding> {
    public static final ItineraryFragment$binding$2 INSTANCE = new ItineraryFragment$binding$2();

    ItineraryFragment$binding$2() {
        super(1, FragmentItineraryBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentItineraryBinding;", 0);
    }

    public final FragmentItineraryBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentItineraryBinding.bind(view);
    }
}
