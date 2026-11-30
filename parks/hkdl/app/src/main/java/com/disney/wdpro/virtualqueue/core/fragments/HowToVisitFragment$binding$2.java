package com.disney.wdpro.virtualqueue.core.fragments;

import android.view.View;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentHowToVisitBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class HowToVisitFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, VqFragmentHowToVisitBinding> {
    public static final HowToVisitFragment$binding$2 INSTANCE = new HowToVisitFragment$binding$2();

    HowToVisitFragment$binding$2() {
        super(1, VqFragmentHowToVisitBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentHowToVisitBinding;", 0);
    }

    public final VqFragmentHowToVisitBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return VqFragmentHowToVisitBinding.bind(view);
    }
}
