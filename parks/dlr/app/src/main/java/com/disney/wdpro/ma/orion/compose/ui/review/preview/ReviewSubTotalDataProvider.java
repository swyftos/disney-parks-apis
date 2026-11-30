package com.disney.wdpro.ma.orion.compose.ui.review.preview;

import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewSubTotalData;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/preview/ReviewSubTotalDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalData;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewSubTotalDataProvider implements w3.a<ReviewSubTotalData> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<ReviewSubTotalData> values = SequencesKt.sequenceOf(new ReviewSubTotalData(new TextWithAccessibility("Prices in US Dollars (USD). Tax not included. Total calculated at checkout. Pricing reflects admission type.", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Subtotal", (String) null, 2, (DefaultConstructorMarker) null), "$45.78"));

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<ReviewSubTotalData> getValues() {
        return this.values;
    }
}
