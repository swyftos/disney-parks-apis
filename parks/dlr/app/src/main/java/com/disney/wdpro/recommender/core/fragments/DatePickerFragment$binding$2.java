package com.disney.wdpro.recommender.core.fragments;

import android.view.View;
import com.disney.wdpro.recommender.databinding.DatePickerFragmentBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DatePickerFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, DatePickerFragmentBinding> {
    public static final DatePickerFragment$binding$2 INSTANCE = new DatePickerFragment$binding$2();

    DatePickerFragment$binding$2() {
        super(1, DatePickerFragmentBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/DatePickerFragmentBinding;", 0);
    }

    public final DatePickerFragmentBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return DatePickerFragmentBinding.bind(view);
    }
}
