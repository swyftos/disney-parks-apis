package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.TrackTimeAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 62\u00020\u00012\u00020\u0002:\u000276B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\rJ\r\u0010!\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\rJ\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\rJ+\u0010&\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u00172\b\u0010$\u001a\u0004\u0018\u00010\u00172\b\u0010%\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020,028F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "eventRecorder", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "checkAndSetViewMyOrderButtonVisibility", "()V", "Landroid/os/Bundle;", "session", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onRestore", "Landroidx/lifecycle/e0;", "owner", "onResume", "(Landroidx/lifecycle/e0;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "findProduct", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "menuProductRecyclerModel", "onMenuProductSelected", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;)V", "onCartHeaderButtonClicked", "navigateToCartScreen", "analyticsTrackActionCheckout", "url", "name", "id", "recordProductImageLoadFailure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent;", "baseMenuMutableEvents", "Landroidx/lifecycle/r0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "showedViewMyOrderBtnAnim", "Z", "Landroidx/lifecycle/m0;", "getBaseMenuEvents", "()Landroidx/lifecycle/m0;", "baseMenuEvents", "Companion", "MobileOrderMenuBaseEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MobileOrderMenuBaseViewModel extends r1 implements DefaultLifecycleObserver {

    @NotNull
    private static final String STATE_SHOWED_VIEW_MY_ORDER_BTN_ANIM = "STATE_SHOWED_VIEW_MY_ORDER_BTN_ANIM";

    @NotNull
    private final r0<MobileOrderMenuBaseEvent> baseMenuMutableEvents;

    @NotNull
    private final MobileOrderMenuEventRecorder eventRecorder;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppSession oppSession;
    private boolean showedViewMyOrderBtnAnim;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "NavigateToProductDetail", "NavigateToCartScreen", "DisplayMyOrderButton", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent$DisplayMyOrderButton;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent$NavigateToCartScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent$NavigateToProductDetail;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderMenuBaseEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent$DisplayMyOrderButton;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent;", "showButton", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withAnimation", "<init>", "(ZZ)V", "getShowButton", "()Z", "getWithAnimation", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayMyOrderButton extends MobileOrderMenuBaseEvent {
            public static final int $stable = 0;
            private final boolean showButton;
            private final boolean withAnimation;

            public DisplayMyOrderButton(boolean z, boolean z2) {
                super(null);
                this.showButton = z;
                this.withAnimation = z2;
            }

            public final boolean getShowButton() {
                return this.showButton;
            }

            public final boolean getWithAnimation() {
                return this.withAnimation;
            }

            public /* synthetic */ DisplayMyOrderButton(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, (i & 2) != 0 ? false : z2);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent$NavigateToCartScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToCartScreen extends MobileOrderMenuBaseEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToCartScreen INSTANCE = new NavigateToCartScreen();

            private NavigateToCartScreen() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent$NavigateToProductDetail;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel$MobileOrderMenuBaseEvent;", "menuProductWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;)V", "getMenuProductWrapper", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToProductDetail extends MobileOrderMenuBaseEvent {
            public static final int $stable = 8;

            @NotNull
            private final MenuProductWrapper menuProductWrapper;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToProductDetail(@NotNull MenuProductWrapper menuProductWrapper) {
                super(null);
                Intrinsics.checkNotNullParameter(menuProductWrapper, "menuProductWrapper");
                this.menuProductWrapper = menuProductWrapper;
            }

            @NotNull
            public final MenuProductWrapper getMenuProductWrapper() {
                return this.menuProductWrapper;
            }
        }

        public /* synthetic */ MobileOrderMenuBaseEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderMenuBaseEvent() {
        }
    }

    public MobileOrderMenuBaseViewModel(@NotNull OppSession oppSession, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mobileOrderMenuEventRecorder, "eventRecorder");
        this.oppSession = oppSession;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.eventRecorder = mobileOrderMenuEventRecorder;
        this.baseMenuMutableEvents = new com.disney.wdpro.commons.livedata.b();
    }

    private final void checkAndSetViewMyOrderButtonVisibility() {
        int totalItemCount = this.oppSession.getCart().getTotalItemCount();
        boolean z = false;
        if (totalItemCount <= 0) {
            this.baseMenuMutableEvents.postValue(new MobileOrderMenuBaseEvent.DisplayMyOrderButton(z, z, 2, null));
            this.showedViewMyOrderBtnAnim = false;
            return;
        }
        r0<MobileOrderMenuBaseEvent> r0Var = this.baseMenuMutableEvents;
        if (totalItemCount == 1 && !this.showedViewMyOrderBtnAnim) {
            z = true;
        }
        r0Var.postValue(new MobileOrderMenuBaseEvent.DisplayMyOrderButton(true, z));
        this.showedViewMyOrderBtnAnim = true;
    }

    public final void analyticsTrackActionCheckout() {
        this.oppAnalyticsHelper.trackActionCheckoutOnMenu();
        this.oppAnalyticsHelper.startTimeTrackingAction(TrackTimeAction.viewOrder);
    }

    @Nullable
    public abstract MenuProduct findProduct(@NotNull String productId);

    @NotNull
    public final m0<MobileOrderMenuBaseEvent> getBaseMenuEvents() {
        return this.baseMenuMutableEvents;
    }

    public final void navigateToCartScreen() {
        this.baseMenuMutableEvents.postValue(MobileOrderMenuBaseEvent.NavigateToCartScreen.INSTANCE);
    }

    public void onCartHeaderButtonClicked() {
        Facility facility = this.oppSession.getFacility();
        if (facility != null) {
            this.oppAnalyticsHelper.trackActionCartMenu(facility);
        }
        navigateToCartScreen();
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public final void onMenuProductSelected(@NotNull MenuProductBaseRecyclerModel menuProductRecyclerModel) {
        Intrinsics.checkNotNullParameter(menuProductRecyclerModel, "menuProductRecyclerModel");
        String id = menuProductRecyclerModel.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        MenuProduct menuProductFindProduct = findProduct(id);
        if (menuProductFindProduct != null) {
            this.oppAnalyticsHelper.trackOnMenuProductSelected(menuProductRecyclerModel, menuProductFindProduct, this.oppSession.getFacility());
            this.baseMenuMutableEvents.postValue(new MobileOrderMenuBaseEvent.NavigateToProductDetail(new MenuProductWrapper.Builder(menuProductFindProduct).categoryName(menuProductRecyclerModel.getParentCategoryName()).subCategoryName(menuProductRecyclerModel.getCategoryName()).categoryId(menuProductRecyclerModel.getCategoryId()).featuredItem(menuProductRecyclerModel.isFeatured()).build()));
        }
    }

    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public final void onRestore(@Nullable Bundle session) {
        if (session == null || !session.containsKey(STATE_SHOWED_VIEW_MY_ORDER_BTN_ANIM)) {
            return;
        }
        this.showedViewMyOrderBtnAnim = session.getBoolean(STATE_SHOWED_VIEW_MY_ORDER_BTN_ANIM);
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        checkAndSetViewMyOrderButtonVisibility();
    }

    public final void onSaveInstanceState(@NotNull Bundle session) {
        Intrinsics.checkNotNullParameter(session, "session");
        session.putBoolean(STATE_SHOWED_VIEW_MY_ORDER_BTN_ANIM, this.showedViewMyOrderBtnAnim);
    }

    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void recordProductImageLoadFailure(@Nullable String url, @Nullable String name, @Nullable String id) {
        this.eventRecorder.loadImage(new MobileOrderMenuEventRecorder.LoadImageParams.Failure((xq.c) null, (xq.e) null, (MobileOrderMenuEventRecorder.ErrorType) null, name, id, url, this.oppSession.getFacility().getId(), 7, (DefaultConstructorMarker) null));
    }
}
