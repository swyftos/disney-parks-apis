package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.ParkSelectorFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ParkSelectorFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, ParkSelectorFragmentBinding> {
    public static final ParkSelectorFragment$binding$2 INSTANCE = new ParkSelectorFragment$binding$2();

    ParkSelectorFragment$binding$2() {
        super(1, ParkSelectorFragmentBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ParkSelectorFragmentBinding;", 0);
    }

    public final ParkSelectorFragmentBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return ParkSelectorFragmentBinding.bind(view);
    }
}
