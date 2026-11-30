package com.disney.wdpro.recommender.core.fragments.peekviews;

import android.view.View;
import com.disney.wdpro.recommender.databinding.ItineraryCalendarPopupMenuBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class PeekViewDatePickerFragment$binding$2 extends FunctionReferenceImpl implements Function1<View, ItineraryCalendarPopupMenuBinding> {
    public static final PeekViewDatePickerFragment$binding$2 INSTANCE = new PeekViewDatePickerFragment$binding$2();

    PeekViewDatePickerFragment$binding$2() {
        super(1, ItineraryCalendarPopupMenuBinding.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/ItineraryCalendarPopupMenuBinding;", 0);
    }

    public final ItineraryCalendarPopupMenuBinding invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return ItineraryCalendarPopupMenuBinding.bind(view);
    }
}
