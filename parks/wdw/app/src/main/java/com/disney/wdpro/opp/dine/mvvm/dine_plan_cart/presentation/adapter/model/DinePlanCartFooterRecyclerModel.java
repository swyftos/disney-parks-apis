package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model;

import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.DinePlanCartFooterDA;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCouponItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel$Builder;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hasShowWarningMealMessage", "()Z", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getViewType", "()I", "hasDiningPlan", "totalPrice", "I", "getTotalPrice", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCouponItem;", "sortedDinePlanCartFooterItems", "Ljava/util/List;", "getSortedDinePlanCartFooterItems", "()Ljava/util/List;", "showWarningMealMessage", "Z", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", "copyModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartFooterRecyclerModel extends b {
    public static final int $stable = 8;

    @Nullable
    private final DinePlanCartFooterCopyModel copyModel;
    private final boolean showWarningMealMessage;

    @NotNull
    private final List<DinePlanCouponItem> sortedDinePlanCartFooterItems;
    private final int totalPrice;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u000f\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\fJ\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0006\u0010\u001f\u001a\u00020 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "totalPrice", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getTotalPrice", "()I", "setTotalPrice", "(I)V", "dinePlanCouponItems", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCouponItem;", "getDinePlanCouponItems", "()Ljava/util/List;", "setDinePlanCouponItems", "(Ljava/util/List;)V", "showWarningMealMessage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getShowWarningMealMessage", "()Z", "setShowWarningMealMessage", "(Z)V", "copyModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", "setCopyModel", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;)V", "addDinePlanCouponItem", "dinePlanCouponItem", "build", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private DinePlanCartFooterCopyModel copyModel;

        @NotNull
        private List<DinePlanCouponItem> dinePlanCouponItems = new ArrayList();
        private boolean showWarningMealMessage;
        private int totalPrice;

        @NotNull
        public final Builder addDinePlanCouponItem(@NotNull DinePlanCouponItem dinePlanCouponItem) {
            Intrinsics.checkNotNullParameter(dinePlanCouponItem, "dinePlanCouponItem");
            this.dinePlanCouponItems.add(dinePlanCouponItem);
            return this;
        }

        @NotNull
        public final DinePlanCartFooterRecyclerModel build() {
            return new DinePlanCartFooterRecyclerModel(this, null);
        }

        @Nullable
        public final DinePlanCartFooterCopyModel getCopyModel() {
            return this.copyModel;
        }

        @NotNull
        public final List<DinePlanCouponItem> getDinePlanCouponItems() {
            return this.dinePlanCouponItems;
        }

        public final boolean getShowWarningMealMessage() {
            return this.showWarningMealMessage;
        }

        public final int getTotalPrice() {
            return this.totalPrice;
        }

        /* JADX INFO: renamed from: setCopyModel, reason: collision with other method in class */
        public final void m118setCopyModel(@Nullable DinePlanCartFooterCopyModel dinePlanCartFooterCopyModel) {
            this.copyModel = dinePlanCartFooterCopyModel;
        }

        /* JADX INFO: renamed from: setDinePlanCouponItems, reason: collision with other method in class */
        public final void m119setDinePlanCouponItems(@NotNull List<DinePlanCouponItem> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.dinePlanCouponItems = list;
        }

        /* JADX INFO: renamed from: setShowWarningMealMessage, reason: collision with other method in class */
        public final void m120setShowWarningMealMessage(boolean z) {
            this.showWarningMealMessage = z;
        }

        /* JADX INFO: renamed from: setTotalPrice, reason: collision with other method in class */
        public final void m121setTotalPrice(int i) {
            this.totalPrice = i;
        }

        @NotNull
        public final Builder setCopyModel(@Nullable DinePlanCartFooterCopyModel copyModel) {
            this.copyModel = copyModel;
            return this;
        }

        @NotNull
        public final Builder setDinePlanCouponItems(@NotNull List<DinePlanCouponItem> dinePlanCouponItems) {
            Intrinsics.checkNotNullParameter(dinePlanCouponItems, "dinePlanCouponItems");
            this.dinePlanCouponItems = dinePlanCouponItems;
            return this;
        }

        @NotNull
        public final Builder setShowWarningMealMessage(boolean showWarningMealMessage) {
            this.showWarningMealMessage = showWarningMealMessage;
            return this;
        }

        @NotNull
        public final Builder setTotalPrice(int totalPrice) {
            this.totalPrice = totalPrice;
            return this;
        }
    }

    public /* synthetic */ DinePlanCartFooterRecyclerModel(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Nullable
    public final DinePlanCartFooterCopyModel getCopyModel() {
        return this.copyModel;
    }

    @NotNull
    public final List<DinePlanCouponItem> getSortedDinePlanCartFooterItems() {
        return this.sortedDinePlanCartFooterItems;
    }

    public final int getTotalPrice() {
        return this.totalPrice;
    }

    public int getViewType() {
        return DinePlanCartFooterDA.VIEW_TYPE;
    }

    public final boolean hasDiningPlan() {
        return !this.sortedDinePlanCartFooterItems.isEmpty();
    }

    /* JADX INFO: renamed from: hasShowWarningMealMessage, reason: from getter */
    public final boolean getShowWarningMealMessage() {
        return this.showWarningMealMessage;
    }

    private DinePlanCartFooterRecyclerModel(Builder builder) {
        super(false, 1, (DefaultConstructorMarker) null);
        this.totalPrice = builder.getTotalPrice();
        List<DinePlanCouponItem> dinePlanCouponItems = builder.getDinePlanCouponItems();
        this.sortedDinePlanCartFooterItems = dinePlanCouponItems;
        CollectionsKt.sort(dinePlanCouponItems);
        this.showWarningMealMessage = builder.getShowWarningMealMessage();
        this.copyModel = builder.getCopyModel();
    }
}
