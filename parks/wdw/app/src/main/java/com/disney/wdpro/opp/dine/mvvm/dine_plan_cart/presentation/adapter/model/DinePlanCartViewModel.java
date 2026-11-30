package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model;

import com.disney.wdpro.fnb.commons.adapter.b;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.CartCardRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartEmptyRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u00011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010,\u001a\u00020)2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020$R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u00062"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "builder", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel$Builder;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel$Builder;)V", "facilityDetailRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "getFacilityDetailRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "productCards", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CartCardRecyclerModelWrapper;", "getProductCards", "()Ljava/util/List;", "includedWithDinePlanCards", "getIncludedWithDinePlanCards", "cartFooterRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "getCartFooterRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "cartWarningRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "getCartWarningRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "cartEmptyRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "getCartEmptyRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "cartUpsellRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "getCartUpsellRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "setCartUpsellRecyclerModel", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;)V", "isInEditMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "()Z", "setInEditMode", "(Z)V", "totalCartSize", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getTotalCartSize", "()I", "getSize", "items", "enableEditMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hasToShowWarningBanner", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlanCartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlanCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1869#2:153\n1869#2,2:154\n1870#2:156\n1869#2:157\n1869#2,2:158\n1870#2:160\n*S KotlinDebug\n*F\n+ 1 DinePlanCartViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel\n*L\n73#1:153\n74#1:154,2\n73#1:156\n79#1:157\n80#1:158,2\n79#1:160\n*E\n"})
public final class DinePlanCartViewModel {
    public static final int $stable = 8;

    @Nullable
    private final DinePlanCartEmptyRecyclerModel cartEmptyRecyclerModel;

    @Nullable
    private final DinePlanCartFooterRecyclerModel cartFooterRecyclerModel;

    @Nullable
    private CartUpsellRecyclerModel cartUpsellRecyclerModel;

    @Nullable
    private final DinePlanCartWarningRecyclerModel cartWarningRecyclerModel;

    @Nullable
    private final FacilityDetailRecyclerModel facilityDetailRecyclerModel;

    @NotNull
    private final List<CartCardRecyclerModelWrapper> includedWithDinePlanCards;
    private boolean isInEditMode;

    @NotNull
    private final List<CartCardRecyclerModelWrapper> productCards;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u000f\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0013\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u001e\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\u001bJ\u0010\u00103\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010!J\u0010\u00104\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010'J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-J\u0006\u00105\u001a\u000206R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00067"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "facilityDetailRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "getFacilityDetailRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "setFacilityDetailRecyclerModel", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;)V", "productCards", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/CartCardRecyclerModelWrapper;", "getProductCards", "()Ljava/util/List;", "setProductCards", "(Ljava/util/List;)V", "includedWithDinePlanCards", "getIncludedWithDinePlanCards", "setIncludedWithDinePlanCards", "cartUpsellRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "getCartUpsellRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "setCartUpsellRecyclerModel", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;)V", "cartEmptyRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "getCartEmptyRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;", "setCartEmptyRecyclerModel", "(Lcom/disney/wdpro/opp/dine/ui/model/DinePlanCartEmptyRecyclerModel;)V", "cartFooterRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "getCartFooterRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "setCartFooterRecyclerModel", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;)V", "cartWarningRecyclerModel", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "getCartWarningRecyclerModel", "()Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "setCartWarningRecyclerModel", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;)V", "editMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getEditMode", "()Z", "setEditMode", "(Z)V", "dinePlanCartEmptyRecyclerModel", "setDinePlanCartFooterRecyclerModel", "setMissOutBanner", "build", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartViewModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private DinePlanCartEmptyRecyclerModel cartEmptyRecyclerModel;

        @Nullable
        private DinePlanCartFooterRecyclerModel cartFooterRecyclerModel;

        @Nullable
        private CartUpsellRecyclerModel cartUpsellRecyclerModel;

        @Nullable
        private DinePlanCartWarningRecyclerModel cartWarningRecyclerModel;

        @Nullable
        private FacilityDetailRecyclerModel facilityDetailRecyclerModel;

        @NotNull
        private List<CartCardRecyclerModelWrapper> productCards = new ArrayList();

        @NotNull
        private List<CartCardRecyclerModelWrapper> includedWithDinePlanCards = new ArrayList();
        private boolean editMode = true;

        @NotNull
        public final DinePlanCartViewModel build() {
            return new DinePlanCartViewModel(this, null);
        }

        @NotNull
        public final Builder editMode(boolean editMode) {
            this.editMode = editMode;
            return this;
        }

        @Nullable
        public final DinePlanCartEmptyRecyclerModel getCartEmptyRecyclerModel() {
            return this.cartEmptyRecyclerModel;
        }

        @Nullable
        public final DinePlanCartFooterRecyclerModel getCartFooterRecyclerModel() {
            return this.cartFooterRecyclerModel;
        }

        @Nullable
        public final CartUpsellRecyclerModel getCartUpsellRecyclerModel() {
            return this.cartUpsellRecyclerModel;
        }

        @Nullable
        public final DinePlanCartWarningRecyclerModel getCartWarningRecyclerModel() {
            return this.cartWarningRecyclerModel;
        }

        public final boolean getEditMode() {
            return this.editMode;
        }

        @Nullable
        public final FacilityDetailRecyclerModel getFacilityDetailRecyclerModel() {
            return this.facilityDetailRecyclerModel;
        }

        @NotNull
        public final List<CartCardRecyclerModelWrapper> getIncludedWithDinePlanCards() {
            return this.includedWithDinePlanCards;
        }

        @NotNull
        public final List<CartCardRecyclerModelWrapper> getProductCards() {
            return this.productCards;
        }

        /* JADX INFO: renamed from: setCartEmptyRecyclerModel, reason: collision with other method in class */
        public final void m122setCartEmptyRecyclerModel(@Nullable DinePlanCartEmptyRecyclerModel dinePlanCartEmptyRecyclerModel) {
            this.cartEmptyRecyclerModel = dinePlanCartEmptyRecyclerModel;
        }

        public final void setCartFooterRecyclerModel(@Nullable DinePlanCartFooterRecyclerModel dinePlanCartFooterRecyclerModel) {
            this.cartFooterRecyclerModel = dinePlanCartFooterRecyclerModel;
        }

        /* JADX INFO: renamed from: setCartUpsellRecyclerModel, reason: collision with other method in class */
        public final void m123setCartUpsellRecyclerModel(@Nullable CartUpsellRecyclerModel cartUpsellRecyclerModel) {
            this.cartUpsellRecyclerModel = cartUpsellRecyclerModel;
        }

        public final void setCartWarningRecyclerModel(@Nullable DinePlanCartWarningRecyclerModel dinePlanCartWarningRecyclerModel) {
            this.cartWarningRecyclerModel = dinePlanCartWarningRecyclerModel;
        }

        @NotNull
        public final Builder setDinePlanCartFooterRecyclerModel(@Nullable DinePlanCartFooterRecyclerModel cartFooterRecyclerModel) {
            this.cartFooterRecyclerModel = cartFooterRecyclerModel;
            return this;
        }

        public final void setEditMode(boolean z) {
            this.editMode = z;
        }

        /* JADX INFO: renamed from: setFacilityDetailRecyclerModel, reason: collision with other method in class */
        public final void m124setFacilityDetailRecyclerModel(@Nullable FacilityDetailRecyclerModel facilityDetailRecyclerModel) {
            this.facilityDetailRecyclerModel = facilityDetailRecyclerModel;
        }

        /* JADX INFO: renamed from: setIncludedWithDinePlanCards, reason: collision with other method in class */
        public final void m125setIncludedWithDinePlanCards(@NotNull List<CartCardRecyclerModelWrapper> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.includedWithDinePlanCards = list;
        }

        @NotNull
        public final Builder setMissOutBanner(@Nullable DinePlanCartWarningRecyclerModel cartWarningRecyclerModel) {
            this.cartWarningRecyclerModel = cartWarningRecyclerModel;
            return this;
        }

        /* JADX INFO: renamed from: setProductCards, reason: collision with other method in class */
        public final void m126setProductCards(@NotNull List<CartCardRecyclerModelWrapper> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.productCards = list;
        }

        @NotNull
        public final Builder setCartEmptyRecyclerModel(@Nullable DinePlanCartEmptyRecyclerModel dinePlanCartEmptyRecyclerModel) {
            this.cartEmptyRecyclerModel = dinePlanCartEmptyRecyclerModel;
            return this;
        }

        @NotNull
        public final Builder setCartUpsellRecyclerModel(@Nullable CartUpsellRecyclerModel cartUpsellRecyclerModel) {
            this.cartUpsellRecyclerModel = cartUpsellRecyclerModel;
            return this;
        }

        @NotNull
        public final Builder setFacilityDetailRecyclerModel(@Nullable FacilityDetailRecyclerModel facilityDetailRecyclerModel) {
            this.facilityDetailRecyclerModel = facilityDetailRecyclerModel;
            return this;
        }

        @NotNull
        public final Builder setIncludedWithDinePlanCards(@NotNull List<CartCardRecyclerModelWrapper> includedWithDinePlanCards) {
            Intrinsics.checkNotNullParameter(includedWithDinePlanCards, "includedWithDinePlanCards");
            this.includedWithDinePlanCards = includedWithDinePlanCards;
            return this;
        }

        @NotNull
        public final Builder setProductCards(@NotNull List<CartCardRecyclerModelWrapper> productCards) {
            Intrinsics.checkNotNullParameter(productCards, "productCards");
            this.productCards = productCards;
            return this;
        }
    }

    public /* synthetic */ DinePlanCartViewModel(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private final int getSize(List<CartCardRecyclerModelWrapper> items) {
        List<CartCardRecyclerModelWrapper> list = items;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return items.size();
    }

    public final void enableEditMode() {
        Iterator<T> it = this.productCards.iterator();
        while (it.hasNext()) {
            List cardDetails = ((CartCardRecyclerModelWrapper) it.next()).getCardDetails();
            Intrinsics.checkNotNullExpressionValue(cardDetails, "getCardDetails(...)");
            Iterator it2 = cardDetails.iterator();
            while (it2.hasNext()) {
                ((b) it2.next()).setEnabled(true);
            }
        }
        Iterator<T> it3 = this.includedWithDinePlanCards.iterator();
        while (it3.hasNext()) {
            List cardDetails2 = ((CartCardRecyclerModelWrapper) it3.next()).getCardDetails();
            Intrinsics.checkNotNullExpressionValue(cardDetails2, "getCardDetails(...)");
            Iterator it4 = cardDetails2.iterator();
            while (it4.hasNext()) {
                ((b) it4.next()).setEnabled(true);
            }
        }
        DinePlanCartFooterRecyclerModel dinePlanCartFooterRecyclerModel = this.cartFooterRecyclerModel;
        if (dinePlanCartFooterRecyclerModel != null) {
            dinePlanCartFooterRecyclerModel.setEnabled(true);
        }
    }

    @Nullable
    public final DinePlanCartEmptyRecyclerModel getCartEmptyRecyclerModel() {
        return this.cartEmptyRecyclerModel;
    }

    @Nullable
    public final DinePlanCartFooterRecyclerModel getCartFooterRecyclerModel() {
        return this.cartFooterRecyclerModel;
    }

    @Nullable
    public final CartUpsellRecyclerModel getCartUpsellRecyclerModel() {
        return this.cartUpsellRecyclerModel;
    }

    @Nullable
    public final DinePlanCartWarningRecyclerModel getCartWarningRecyclerModel() {
        return this.cartWarningRecyclerModel;
    }

    @Nullable
    public final FacilityDetailRecyclerModel getFacilityDetailRecyclerModel() {
        return this.facilityDetailRecyclerModel;
    }

    @NotNull
    public final List<CartCardRecyclerModelWrapper> getIncludedWithDinePlanCards() {
        return this.includedWithDinePlanCards;
    }

    @NotNull
    public final List<CartCardRecyclerModelWrapper> getProductCards() {
        return this.productCards;
    }

    public final int getTotalCartSize() {
        return getSize(this.productCards) + getSize(this.includedWithDinePlanCards);
    }

    public final boolean hasToShowWarningBanner() {
        return this.cartWarningRecyclerModel != null;
    }

    /* JADX INFO: renamed from: isInEditMode, reason: from getter */
    public final boolean getIsInEditMode() {
        return this.isInEditMode;
    }

    public final void setCartUpsellRecyclerModel(@Nullable CartUpsellRecyclerModel cartUpsellRecyclerModel) {
        this.cartUpsellRecyclerModel = cartUpsellRecyclerModel;
    }

    public final void setInEditMode(boolean z) {
        this.isInEditMode = z;
    }

    private DinePlanCartViewModel(Builder builder) {
        this.isInEditMode = true;
        this.facilityDetailRecyclerModel = builder.getFacilityDetailRecyclerModel();
        List<CartCardRecyclerModelWrapper> productCards = builder.getProductCards();
        this.productCards = productCards;
        CollectionsKt.sort(productCards);
        List<CartCardRecyclerModelWrapper> includedWithDinePlanCards = builder.getIncludedWithDinePlanCards();
        this.includedWithDinePlanCards = includedWithDinePlanCards;
        CollectionsKt.sort(includedWithDinePlanCards);
        this.cartUpsellRecyclerModel = builder.getCartUpsellRecyclerModel();
        this.cartFooterRecyclerModel = builder.getCartFooterRecyclerModel();
        this.cartWarningRecyclerModel = builder.getCartWarningRecyclerModel();
        this.cartEmptyRecyclerModel = builder.getCartEmptyRecyclerModel();
        this.isInEditMode = builder.getEditMode();
    }
}
