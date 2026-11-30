package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.DismissFlowAnalyticsData;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.SubMenuProductModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderSubMenuUseCases;
import com.disney.wdpro.opp.dine.ui.model.ZeroMenuProductsRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001)B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020 0%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderSubMenuUseCases;", "subMenuUseCases", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderSubMenuUseCases;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuCategory;", "getCategory", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuCategory;", "parentCategoryName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "displayCategoryDetails", "(Ljava/lang/String;Ljava/lang/String;)V", "productId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "findProduct", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "onFindAnotherRestaurantClicked", "()V", "onCartHeaderButtonClicked", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderSubMenuUseCases;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel$MobileOrderSubMenuState;", "subMenuMutableState", "Landroidx/lifecycle/r0;", "Ljava/lang/String;", "categoryName", "Landroidx/lifecycle/m0;", "getSubMenuState", "()Landroidx/lifecycle/m0;", "subMenuState", "MobileOrderSubMenuState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderSubMenuViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderSubMenuViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1869#2,2:137\n*S KotlinDebug\n*F\n+ 1 MobileOrderSubMenuViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel\n*L\n93#1:137,2\n*E\n"})
public final class MobileOrderSubMenuViewModel extends MobileOrderMenuBaseViewModel {
    public static final int $stable = 8;
    private String categoryId;

    @Nullable
    private String categoryName;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppSession oppSession;
    private String parentCategoryName;

    @NotNull
    private final r0<MobileOrderSubMenuState> subMenuMutableState;

    @NotNull
    private final MobileOrderSubMenuUseCases subMenuUseCases;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel$MobileOrderSubMenuState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "DisplaySubMenu", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel$MobileOrderSubMenuState$DisplaySubMenu;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderSubMenuState {
        public static final int $stable = 0;

        public /* synthetic */ MobileOrderSubMenuState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderSubMenuState() {
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel$MobileOrderSubMenuState$DisplaySubMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderSubMenuViewModel$MobileOrderSubMenuState;", "subMenuModelWrapper", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;", "zeroMenuProductsRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;Ljava/lang/String;)V", "getSubMenuModelWrapper", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/SubMenuProductModelWrapper;", "getZeroMenuProductsRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplaySubMenu extends MobileOrderSubMenuState {
            public static final int $stable = 8;

            @Nullable
            private final String header;

            @Nullable
            private final SubMenuProductModelWrapper subMenuModelWrapper;

            @Nullable
            private final ZeroMenuProductsRecyclerModel zeroMenuProductsRecyclerModel;

            public DisplaySubMenu(@Nullable SubMenuProductModelWrapper subMenuProductModelWrapper, @Nullable ZeroMenuProductsRecyclerModel zeroMenuProductsRecyclerModel, @Nullable String str) {
                super(null);
                this.subMenuModelWrapper = subMenuProductModelWrapper;
                this.zeroMenuProductsRecyclerModel = zeroMenuProductsRecyclerModel;
                this.header = str;
            }

            @Nullable
            public final String getHeader() {
                return this.header;
            }

            @Nullable
            public final SubMenuProductModelWrapper getSubMenuModelWrapper() {
                return this.subMenuModelWrapper;
            }

            @Nullable
            public final ZeroMenuProductsRecyclerModel getZeroMenuProductsRecyclerModel() {
                return this.zeroMenuProductsRecyclerModel;
            }

            public /* synthetic */ DisplaySubMenu(SubMenuProductModelWrapper subMenuProductModelWrapper, ZeroMenuProductsRecyclerModel zeroMenuProductsRecyclerModel, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : subMenuProductModelWrapper, (i & 2) != 0 ? null : zeroMenuProductsRecyclerModel, str);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileOrderSubMenuViewModel(@NotNull OppSession oppSession, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, @NotNull MobileOrderSubMenuUseCases mobileOrderSubMenuUseCases) {
        super(oppSession, oppAnalyticsHelper, mobileOrderMenuEventRecorder);
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mobileOrderMenuEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderSubMenuUseCases, "subMenuUseCases");
        this.oppSession = oppSession;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.subMenuUseCases = mobileOrderSubMenuUseCases;
        this.subMenuMutableState = new r0<>();
    }

    private final MenuCategory getCategory(String categoryId) {
        MenuCategory menuCategory;
        List menuCategories = this.oppSession.getFacility().getFacilityMenu().getMenuCategories();
        Intrinsics.checkNotNullExpressionValue(menuCategories, "getMenuCategories(...)");
        Iterator it = CollectionsKt.toList(menuCategories).iterator();
        do {
            menuCategory = null;
            if (!it.hasNext()) {
                break;
            }
            Map subCategoryMap = ((MenuCategory) it.next()).getSubCategoryMap();
            if (subCategoryMap != null) {
                menuCategory = (MenuCategory) subCategoryMap.get(categoryId);
            }
        } while (menuCategory == null);
        return menuCategory;
    }

    public final void displayCategoryDetails(@NotNull String categoryId, @NotNull String parentCategoryName) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(parentCategoryName, "parentCategoryName");
        this.categoryId = categoryId;
        this.parentCategoryName = parentCategoryName;
        MenuCategory category = getCategory(categoryId);
        if (category == null) {
            return;
        }
        this.categoryName = category.getName();
        int size = category.getProductList().size();
        this.oppAnalyticsHelper.trackStateSubMenu(this.oppSession, this.categoryName, parentCategoryName, size);
        if (size == 0) {
            this.subMenuMutableState.postValue(new MobileOrderSubMenuState.DisplaySubMenu(null, this.subMenuUseCases.getGetZeroMenuProductsRecyclerModelUseCase().invoke(category), this.categoryName, 1, null));
        } else {
            this.subMenuMutableState.postValue(new MobileOrderSubMenuState.DisplaySubMenu(this.subMenuUseCases.getGetSubMenuProductModelWrapperUseCase().invoke(categoryId, parentCategoryName, category), null, this.categoryName, 2, null));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    @Nullable
    public MenuProduct findProduct(@NotNull String productId) {
        MenuProduct menuProduct;
        Intrinsics.checkNotNullParameter(productId, "productId");
        String str = this.categoryId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryId");
            str = null;
        }
        MenuCategory category = getCategory(str);
        if (category == null) {
            return null;
        }
        Map productMap = category.getProductMap();
        Intrinsics.checkNotNullExpressionValue(productMap, "getProductMap(...)");
        if (productMap.isEmpty() || (menuProduct = (MenuProduct) productMap.get(productId)) == null) {
            return null;
        }
        return menuProduct;
    }

    @NotNull
    public final m0<MobileOrderSubMenuState> getSubMenuState() {
        return this.subMenuMutableState;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public void onCartHeaderButtonClicked() {
        Facility facility = this.oppSession.getFacility();
        OppAnalyticsHelper oppAnalyticsHelper = this.oppAnalyticsHelper;
        String str = this.categoryName;
        String str2 = this.parentCategoryName;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentCategoryName");
            str2 = null;
        }
        oppAnalyticsHelper.trackActionCartSubMenu(facility, str, str2);
        navigateToCartScreen();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public final void onFindAnotherRestaurantClicked() {
        OppSession oppSession = this.oppSession;
        String str = this.parentCategoryName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentCategoryName");
            str = null;
        }
        oppSession.setDismissFlowAnalyticsData(new DismissFlowAnalyticsData(str, this.categoryName));
        this.oppAnalyticsHelper.trackActionSelectAnotherRestaurantClicked(this.oppSession);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
