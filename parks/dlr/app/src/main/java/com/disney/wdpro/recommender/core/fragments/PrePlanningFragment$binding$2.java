package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.FragmentPreplanningBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PrePlanningFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, FragmentPreplanningBinding> {
    public static final PrePlanningFragment$binding$2 INSTANCE = new PrePlanningFragment$binding$2();

    PrePlanningFragment$binding$2() {
        super(1, FragmentPreplanningBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", 0);
    }

    public final FragmentPreplanningBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return FragmentPreplanningBinding.bind(view);
    }
}
