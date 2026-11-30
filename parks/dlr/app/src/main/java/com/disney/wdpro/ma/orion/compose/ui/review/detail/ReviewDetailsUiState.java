package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.orion.compose.ui.review.model.OrionReviewDetailsItem;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "", "<init>", "()V", "Loading", "OrderDetailsFetched", "EmptyBasket", "OrderItemRemovalError", "NoContentToDisplay", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$EmptyBasket;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$Loading;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$NoContentToDisplay;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderItemRemovalError;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ReviewDetailsUiState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$EmptyBasket;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "stateDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "dockedCtaModel", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDockedCtasModel;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDockedCtasModel;)V", "getStateDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDockedCtaModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDockedCtasModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EmptyBasket extends ReviewDetailsUiState {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType assetType;

        @NotNull
        private final ReviewDetailsDockedCtasModel dockedCtaModel;

        @NotNull
        private final TextWithAccessibility stateDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyBasket(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull ReviewDetailsDockedCtasModel reviewDetailsDockedCtasModel) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "stateDescription");
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            Intrinsics.checkNotNullParameter(reviewDetailsDockedCtasModel, "dockedCtaModel");
            this.stateDescription = textWithAccessibility;
            this.assetType = mAAssetType;
            this.dockedCtaModel = reviewDetailsDockedCtasModel;
        }

        public static /* synthetic */ EmptyBasket copy$default(EmptyBasket emptyBasket, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, ReviewDetailsDockedCtasModel reviewDetailsDockedCtasModel, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = emptyBasket.stateDescription;
            }
            if ((i & 2) != 0) {
                mAAssetType = emptyBasket.assetType;
            }
            if ((i & 4) != 0) {
                reviewDetailsDockedCtasModel = emptyBasket.dockedCtaModel;
            }
            return emptyBasket.copy(textWithAccessibility, mAAssetType, reviewDetailsDockedCtasModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getStateDescription() {
            return this.stateDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ReviewDetailsDockedCtasModel getDockedCtaModel() {
            return this.dockedCtaModel;
        }

        @NotNull
        public final EmptyBasket copy(@NotNull TextWithAccessibility stateDescription, @NotNull MAAssetType assetType, @NotNull ReviewDetailsDockedCtasModel dockedCtaModel) {
            Intrinsics.checkNotNullParameter(stateDescription, "stateDescription");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            Intrinsics.checkNotNullParameter(dockedCtaModel, "dockedCtaModel");
            return new EmptyBasket(stateDescription, assetType, dockedCtaModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EmptyBasket)) {
                return false;
            }
            EmptyBasket emptyBasket = (EmptyBasket) other;
            return Intrinsics.areEqual(this.stateDescription, emptyBasket.stateDescription) && Intrinsics.areEqual(this.assetType, emptyBasket.assetType) && Intrinsics.areEqual(this.dockedCtaModel, emptyBasket.dockedCtaModel);
        }

        @NotNull
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        public final ReviewDetailsDockedCtasModel getDockedCtaModel() {
            return this.dockedCtaModel;
        }

        @NotNull
        public final TextWithAccessibility getStateDescription() {
            return this.stateDescription;
        }

        public int hashCode() {
            return (((this.stateDescription.hashCode() * 31) + this.assetType.hashCode()) * 31) + this.dockedCtaModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmptyBasket(stateDescription=" + this.stateDescription + ", assetType=" + this.assetType + ", dockedCtaModel=" + this.dockedCtaModel + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$Loading;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Loading extends ReviewDetailsUiState {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(@NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = loading.text;
            }
            return loading.copy(textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final Loading copy(@NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new Loading(text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.areEqual(this.text, ((Loading) other).text);
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(text=" + this.text + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$NoContentToDisplay;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "<init>", "()V", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoContentToDisplay extends ReviewDetailsUiState {
        public static final int $stable = 0;

        @NotNull
        public static final NoContentToDisplay INSTANCE = new NoContentToDisplay();

        private NoContentToDisplay() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderItemRemovalError;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemRemovalErrorModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemRemovalErrorModel;)V", "getModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemRemovalErrorModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItemRemovalError extends ReviewDetailsUiState {
        public static final int $stable = 8;

        @NotNull
        private final OrderItemRemovalErrorModel model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderItemRemovalError(@NotNull OrderItemRemovalErrorModel orderItemRemovalErrorModel) {
            super(null);
            Intrinsics.checkNotNullParameter(orderItemRemovalErrorModel, MMEConstants.ML_MODEL);
            this.model = orderItemRemovalErrorModel;
        }

        public static /* synthetic */ OrderItemRemovalError copy$default(OrderItemRemovalError orderItemRemovalError, OrderItemRemovalErrorModel orderItemRemovalErrorModel, int i, Object obj) {
            if ((i & 1) != 0) {
                orderItemRemovalErrorModel = orderItemRemovalError.model;
            }
            return orderItemRemovalError.copy(orderItemRemovalErrorModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrderItemRemovalErrorModel getModel() {
            return this.model;
        }

        @NotNull
        public final OrderItemRemovalError copy(@NotNull OrderItemRemovalErrorModel model) {
            Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
            return new OrderItemRemovalError(model);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrderItemRemovalError) && Intrinsics.areEqual(this.model, ((OrderItemRemovalError) other).model);
        }

        @NotNull
        public final OrderItemRemovalErrorModel getModel() {
            return this.model;
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderItemRemovalError(model=" + this.model + ")";
        }
    }

    public /* synthetic */ ReviewDetailsUiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ReviewDetailsUiState() {
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState$OrderDetailsFetched;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "scrollableItems", "", "Lcom/disney/wdpro/ma/orion/compose/ui/review/model/OrionReviewDetailsItem;", "dockedCtaModel", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDockedCtasModel;", "hasBasketConflict", "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDockedCtasModel;Z)V", "getScrollableItems", "()Ljava/util/List;", "getDockedCtaModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDockedCtasModel;", "getHasBasketConflict", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderDetailsFetched extends ReviewDetailsUiState {
        public static final int $stable = 8;

        @NotNull
        private final ReviewDetailsDockedCtasModel dockedCtaModel;
        private final boolean hasBasketConflict;

        @NotNull
        private final List<OrionReviewDetailsItem> scrollableItems;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OrderDetailsFetched(@NotNull List<? extends OrionReviewDetailsItem> list, @NotNull ReviewDetailsDockedCtasModel reviewDetailsDockedCtasModel, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "scrollableItems");
            Intrinsics.checkNotNullParameter(reviewDetailsDockedCtasModel, "dockedCtaModel");
            this.scrollableItems = list;
            this.dockedCtaModel = reviewDetailsDockedCtasModel;
            this.hasBasketConflict = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderDetailsFetched copy$default(OrderDetailsFetched orderDetailsFetched, List list, ReviewDetailsDockedCtasModel reviewDetailsDockedCtasModel, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = orderDetailsFetched.scrollableItems;
            }
            if ((i & 2) != 0) {
                reviewDetailsDockedCtasModel = orderDetailsFetched.dockedCtaModel;
            }
            if ((i & 4) != 0) {
                z = orderDetailsFetched.hasBasketConflict;
            }
            return orderDetailsFetched.copy(list, reviewDetailsDockedCtasModel, z);
        }

        @NotNull
        public final List<OrionReviewDetailsItem> component1() {
            return this.scrollableItems;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ReviewDetailsDockedCtasModel getDockedCtaModel() {
            return this.dockedCtaModel;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasBasketConflict() {
            return this.hasBasketConflict;
        }

        @NotNull
        public final OrderDetailsFetched copy(@NotNull List<? extends OrionReviewDetailsItem> scrollableItems, @NotNull ReviewDetailsDockedCtasModel dockedCtaModel, boolean hasBasketConflict) {
            Intrinsics.checkNotNullParameter(scrollableItems, "scrollableItems");
            Intrinsics.checkNotNullParameter(dockedCtaModel, "dockedCtaModel");
            return new OrderDetailsFetched(scrollableItems, dockedCtaModel, hasBasketConflict);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderDetailsFetched)) {
                return false;
            }
            OrderDetailsFetched orderDetailsFetched = (OrderDetailsFetched) other;
            return Intrinsics.areEqual(this.scrollableItems, orderDetailsFetched.scrollableItems) && Intrinsics.areEqual(this.dockedCtaModel, orderDetailsFetched.dockedCtaModel) && this.hasBasketConflict == orderDetailsFetched.hasBasketConflict;
        }

        @NotNull
        public final ReviewDetailsDockedCtasModel getDockedCtaModel() {
            return this.dockedCtaModel;
        }

        public final boolean getHasBasketConflict() {
            return this.hasBasketConflict;
        }

        @NotNull
        public final List<OrionReviewDetailsItem> getScrollableItems() {
            return this.scrollableItems;
        }

        public int hashCode() {
            return (((this.scrollableItems.hashCode() * 31) + this.dockedCtaModel.hashCode()) * 31) + Boolean.hashCode(this.hasBasketConflict);
        }

        @NotNull
        public String toString() {
            return "OrderDetailsFetched(scrollableItems=" + this.scrollableItems + ", dockedCtaModel=" + this.dockedCtaModel + ", hasBasketConflict=" + this.hasBasketConflict + ")";
        }

        public /* synthetic */ OrderDetailsFetched(List list, ReviewDetailsDockedCtasModel reviewDetailsDockedCtasModel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, reviewDetailsDockedCtasModel, (i & 4) != 0 ? false : z);
        }
    }
}
