package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.DateParkSelectorFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DateParkSelectorFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, DateParkSelectorFragmentBinding> {
    public static final DateParkSelectorFragment$binding$2 INSTANCE = new DateParkSelectorFragment$binding$2();

    DateParkSelectorFragment$binding$2() {
        super(1, DateParkSelectorFragmentBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/DateParkSelectorFragmentBinding;", 0);
    }

    public final DateParkSelectorFragmentBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return DateParkSelectorFragmentBinding.bind(view);
    }
}
