package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentPlaceholderBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PlaceholderFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentPlaceholderBinding> {
    public static final PlaceholderFragment$binding$2 INSTANCE = new PlaceholderFragment$binding$2();

    PlaceholderFragment$binding$2() {
        super(1, FragmentPlaceholderBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentPlaceholderBinding;", 0);
    }

    public final FragmentPlaceholderBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentPlaceholderBinding.bind(view);
    }
}
