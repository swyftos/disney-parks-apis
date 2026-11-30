package com.disney.wdpro.ma.orion.compose.ui.review.detail.preview;

import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailCTAModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/preview/MAReviewDetailCTADataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "<init>", "()V", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "Companion", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewDetailCTADataProvider implements a<MAReviewDetailCTAModel> {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final MAReviewDetailCTAModel ctaModel = new MAReviewDetailCTAModel(new TextWithAccessibility("Continue", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Add Another", (String) null, 2, (DefaultConstructorMarker) null), false, false, 12, null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/preview/MAReviewDetailCTADataProvider$Companion;", "", "<init>", "()V", "ctaModel", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "getCtaModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MAReviewDetailCTAModel getCtaModel() {
            return MAReviewDetailCTADataProvider.ctaModel;
        }

        private Companion() {
        }
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<MAReviewDetailCTAModel> getValues() {
        return SequencesKt.sequenceOf(ctaModel);
    }
}
