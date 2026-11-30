package com.disney.wdpro.ma.orion.compose.ui.review.model;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.MAReviewDetailProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrderItemDetails;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewSubTotalData;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem;", "", "OrderItem", "SubtotalItem", "Divider", "Spacer", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$Spacer;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$SubtotalItem;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionReviewDetailsItem {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem;", "padding", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)V", "getPadding", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Divider implements OrionReviewDetailsItem {
        public static final int $stable = MAPadding.$stable;

        @NotNull
        private final MAPadding padding;

        /* JADX WARN: Illegal instructions before constructor call */
        public Divider() {
            MAPadding mAPadding = null;
            this(mAPadding, 1, mAPadding);
        }

        public static /* synthetic */ Divider copy$default(Divider divider, MAPadding mAPadding, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPadding = divider.padding;
            }
            return divider.copy(mAPadding);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPadding getPadding() {
            return this.padding;
        }

        @NotNull
        public final Divider copy(@NotNull MAPadding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new Divider(padding);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Divider) && Intrinsics.areEqual(this.padding, ((Divider) other).padding);
        }

        @NotNull
        public final MAPadding getPadding() {
            return this.padding;
        }

        public int hashCode() {
            return this.padding.hashCode();
        }

        @NotNull
        public String toString() {
            return "Divider(padding=" + this.padding + ")";
        }

        public Divider(@NotNull MAPadding mAPadding) {
            Intrinsics.checkNotNullParameter(mAPadding, "padding");
            this.padding = mAPadding;
        }

        public /* synthetic */ Divider(MAPadding mAPadding, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null) : mAPadding);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J?\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem;", "data", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;", "importantDetailsClickHandler", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;", "", "removeClickHandler", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getData", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function1;", "getRemoveClickHandler", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItem implements OrionReviewDetailsItem {
        public static final int $stable = 8;

        @NotNull
        private final MAReviewDetailProductDisplayData data;

        @NotNull
        private final Function1<OrderItemDetails, Unit> importantDetailsClickHandler;

        @NotNull
        private final Function1<OrderItemDetails, Unit> removeClickHandler;

        /* JADX WARN: Multi-variable type inference failed */
        public OrderItem(@NotNull MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, @NotNull Function1<? super OrderItemDetails, Unit> function1, @NotNull Function1<? super OrderItemDetails, Unit> function2) {
            Intrinsics.checkNotNullParameter(mAReviewDetailProductDisplayData, "data");
            Intrinsics.checkNotNullParameter(function1, "importantDetailsClickHandler");
            Intrinsics.checkNotNullParameter(function2, "removeClickHandler");
            this.data = mAReviewDetailProductDisplayData;
            this.importantDetailsClickHandler = function1;
            this.removeClickHandler = function2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, Function1 function1, Function1 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                mAReviewDetailProductDisplayData = orderItem.data;
            }
            if ((i & 2) != 0) {
                function1 = orderItem.importantDetailsClickHandler;
            }
            if ((i & 4) != 0) {
                function2 = orderItem.removeClickHandler;
            }
            return orderItem.copy(mAReviewDetailProductDisplayData, function1, function2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAReviewDetailProductDisplayData getData() {
            return this.data;
        }

        @NotNull
        public final Function1<OrderItemDetails, Unit> component2() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public final Function1<OrderItemDetails, Unit> component3() {
            return this.removeClickHandler;
        }

        @NotNull
        public final OrderItem copy(@NotNull MAReviewDetailProductDisplayData data, @NotNull Function1<? super OrderItemDetails, Unit> importantDetailsClickHandler, @NotNull Function1<? super OrderItemDetails, Unit> removeClickHandler) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(importantDetailsClickHandler, "importantDetailsClickHandler");
            Intrinsics.checkNotNullParameter(removeClickHandler, "removeClickHandler");
            return new OrderItem(data, importantDetailsClickHandler, removeClickHandler);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) other;
            return Intrinsics.areEqual(this.data, orderItem.data) && Intrinsics.areEqual(this.importantDetailsClickHandler, orderItem.importantDetailsClickHandler) && Intrinsics.areEqual(this.removeClickHandler, orderItem.removeClickHandler);
        }

        @NotNull
        public final MAReviewDetailProductDisplayData getData() {
            return this.data;
        }

        @NotNull
        public final Function1<OrderItemDetails, Unit> getImportantDetailsClickHandler() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public final Function1<OrderItemDetails, Unit> getRemoveClickHandler() {
            return this.removeClickHandler;
        }

        public int hashCode() {
            return (((this.data.hashCode() * 31) + this.importantDetailsClickHandler.hashCode()) * 31) + this.removeClickHandler.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderItem(data=" + this.data + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ", removeClickHandler=" + this.removeClickHandler + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$Spacer;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem;", "Lx3/h;", ComposeSessionReplayConstants.CSS.WIDTH, "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-D9Ej5fM", "()F", "component1", "copy-0680j_4", "(F)Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$Spacer;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Spacer implements OrionReviewDetailsItem {
        public static final int $stable = 0;
        private final float width;

        public /* synthetic */ Spacer(float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(f);
        }

        /* JADX INFO: renamed from: copy-0680j_4$default, reason: not valid java name */
        public static /* synthetic */ Spacer m337copy0680j_4$default(Spacer spacer, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = spacer.width;
            }
            return spacer.m339copy0680j_4(f);
        }

        /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
        public final float getWidth() {
            return this.width;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-0680j_4, reason: not valid java name */
        public final Spacer m339copy0680j_4(float width) {
            return new Spacer(width, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Spacer) && h.j(this.width, ((Spacer) other).width);
        }

        /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
        public final float m340getWidthD9Ej5fM() {
            return this.width;
        }

        public int hashCode() {
            return h.k(this.width);
        }

        @NotNull
        public String toString() {
            return "Spacer(width=" + h.l(this.width) + ")";
        }

        private Spacer(float f) {
            this.width = f;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem$SubtotalItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem;", "data", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalData;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalData;)V", "getData", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SubtotalItem implements OrionReviewDetailsItem {
        public static final int $stable = 8;

        @NotNull
        private final ReviewSubTotalData data;

        public SubtotalItem(@NotNull ReviewSubTotalData reviewSubTotalData) {
            Intrinsics.checkNotNullParameter(reviewSubTotalData, "data");
            this.data = reviewSubTotalData;
        }

        public static /* synthetic */ SubtotalItem copy$default(SubtotalItem subtotalItem, ReviewSubTotalData reviewSubTotalData, int i, Object obj) {
            if ((i & 1) != 0) {
                reviewSubTotalData = subtotalItem.data;
            }
            return subtotalItem.copy(reviewSubTotalData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReviewSubTotalData getData() {
            return this.data;
        }

        @NotNull
        public final SubtotalItem copy(@NotNull ReviewSubTotalData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new SubtotalItem(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubtotalItem) && Intrinsics.areEqual(this.data, ((SubtotalItem) other).data);
        }

        @NotNull
        public final ReviewSubTotalData getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubtotalItem(data=" + this.data + ")";
        }
    }
}
