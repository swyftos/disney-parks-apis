package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDockedCtasModel;", "", "data", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "ctaAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;Lkotlin/jvm/functions/Function1;)V", "getData", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "getCtaAction", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReviewDetailsDockedCtasModel {
    public static final int $stable = 8;

    @NotNull
    private final Function1<MAReviewDetailCTAAction, Unit> ctaAction;

    @NotNull
    private final MAReviewDetailCTAModel data;

    /* JADX WARN: Multi-variable type inference failed */
    public ReviewDetailsDockedCtasModel(@NotNull MAReviewDetailCTAModel mAReviewDetailCTAModel, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> function1) {
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAModel, "data");
        Intrinsics.checkNotNullParameter(function1, "ctaAction");
        this.data = mAReviewDetailCTAModel;
        this.ctaAction = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewDetailsDockedCtasModel copy$default(ReviewDetailsDockedCtasModel reviewDetailsDockedCtasModel, MAReviewDetailCTAModel mAReviewDetailCTAModel, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            mAReviewDetailCTAModel = reviewDetailsDockedCtasModel.data;
        }
        if ((i & 2) != 0) {
            function1 = reviewDetailsDockedCtasModel.ctaAction;
        }
        return reviewDetailsDockedCtasModel.copy(mAReviewDetailCTAModel, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAReviewDetailCTAModel getData() {
        return this.data;
    }

    @NotNull
    public final Function1<MAReviewDetailCTAAction, Unit> component2() {
        return this.ctaAction;
    }

    @NotNull
    public final ReviewDetailsDockedCtasModel copy(@NotNull MAReviewDetailCTAModel data, @NotNull Function1<? super MAReviewDetailCTAAction, Unit> ctaAction) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
        return new ReviewDetailsDockedCtasModel(data, ctaAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewDetailsDockedCtasModel)) {
            return false;
        }
        ReviewDetailsDockedCtasModel reviewDetailsDockedCtasModel = (ReviewDetailsDockedCtasModel) other;
        return Intrinsics.areEqual(this.data, reviewDetailsDockedCtasModel.data) && Intrinsics.areEqual(this.ctaAction, reviewDetailsDockedCtasModel.ctaAction);
    }

    @NotNull
    public final Function1<MAReviewDetailCTAAction, Unit> getCtaAction() {
        return this.ctaAction;
    }

    @NotNull
    public final MAReviewDetailCTAModel getData() {
        return this.data;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + this.ctaAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewDetailsDockedCtasModel(data=" + this.data + ", ctaAction=" + this.ctaAction + ")";
    }
}
