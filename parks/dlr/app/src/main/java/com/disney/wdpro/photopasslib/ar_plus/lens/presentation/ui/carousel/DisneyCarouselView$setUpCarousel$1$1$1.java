package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.carousel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DisneyCarouselView$setUpCarousel$1$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    DisneyCarouselView$setUpCarousel$1$1$1(Object obj) {
        super(1, obj, DisneyCarouselView.class, "currentIndexItem", "currentIndexItem(I)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((DisneyCarouselView) ((CallableReference) this).receiver).currentIndexItem(i);
    }
}
