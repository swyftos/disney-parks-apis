package com.disney.wdpro.ma.orion.compose.ui.review.preview;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentV2;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemDetails;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/preview/MAReviewDetailProductDisplayDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewDetailProductDisplayDataProvider implements w3.a<MAReviewDetailProductDisplayData> {
    public static final int $stable = 8;

    @NotNull
    private final Sequence<MAReviewDetailProductDisplayData> values;

    public MAReviewDetailProductDisplayDataProvider() {
        LocalDate localDateOf = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData = new MAReviewDetailProductDisplayData(new OrderItemDetails("1", OrionGenieLegalDetailsScreenContentV2.MULTIPLE_PARKS, "", localDateOf, "$55.00", "$50.00", 5, "1", "13.0"), new TextWithAccessibility("Disney Genie+ Service", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson", "Margaret Gibson", "Dale Gibson", "Melanie Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), null);
        LocalDate localDateOf2 = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf2, "of(...)");
        MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData2 = new MAReviewDetailProductDisplayData(new OrderItemDetails("2", OrionGenieLegalDetailsScreenContentV2.MULTIPLE_PARKS, "", localDateOf2, "$550.00", "$500.00", 5, "2", "13.0"), new TextWithAccessibility("Disney Genie+ Service for Multiple Parks", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson", "Margaret Gibson", "Dale Gibson", "Melanie Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), null);
        LocalDate localDateOf3 = LocalDate.of(2017, 1, 13);
        Intrinsics.checkNotNullExpressionValue(localDateOf3, "of(...)");
        this.values = SequencesKt.sequenceOf(new MAReviewDetailProductDisplayData[]{mAReviewDetailProductDisplayData, mAReviewDetailProductDisplayData2, new MAReviewDetailProductDisplayData(new OrderItemDetails("3", OrionGenieLegalDetailsScreenContentV2.MULTIPLE_PARKS, "", localDateOf3, "$55.00", "$50.00", 5, "3", "13.0"), new TextWithAccessibility("Disney Genie+ Service for Multiple Parks - Discount Price and some more text", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Valid: Today, Dec 13, 2022", (String) null, 2, (DefaultConstructorMarker) null), CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{"Jeremy Gibson", "Linda Gibson", "Margaret Gibson", "Dale Gibson", "Melanie Gibson"}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null), new TextWithAccessibility("See Important Details", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Remove", (String) null, 2, (DefaultConstructorMarker) null), null)});
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAReviewDetailProductDisplayData> getValues() {
        return this.values;
    }
}
