package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.ExperiencesNotFoundMenuFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ExperiencesNotFoundMenuFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, ExperiencesNotFoundMenuFragmentBinding> {
    public static final ExperiencesNotFoundMenuFragment$binding$2 INSTANCE = new ExperiencesNotFoundMenuFragment$binding$2();

    ExperiencesNotFoundMenuFragment$binding$2() {
        super(1, ExperiencesNotFoundMenuFragmentBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ExperiencesNotFoundMenuFragmentBinding;", 0);
    }

    public final ExperiencesNotFoundMenuFragmentBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return ExperiencesNotFoundMenuFragmentBinding.bind(view);
    }
}
