package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageAccessibilityDA;
import com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageDA;
import com.disney.wdpro.opp.dine.launcher.adapter.TutorialInterstitialDA;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnThresholdDetectedListener;
import com.disney.wdpro.opp.dine.ui.adapter.DinePlanBannerDA;
import com.disney.wdpro.opp.dine.ui.adapter.EmptyViewDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartFacilityDetailsAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.LoaderDA;
import com.disney.wdpro.opp.dine.ui.model.CategoryTabInfo;
import com.disney.wdpro.opp.dine.ui.model.DinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.EmptyViewRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FeaturedCategoryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0001>BS\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010\u001bJ+\u0010&\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020,2\u0006\u00100\u001a\u00020,¢\u0006\u0004\b1\u0010/J\r\u00102\u001a\u00020\u0019¢\u0006\u0004\b2\u0010\u001dJ\u0017\u00105\u001a\u00020\u00192\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00192\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuViewAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "menuItemActions", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;", "subCategoryActions", "Lcom/disney/wdpro/opp/dine/ui/adapter/DinePlanBannerDA$DinePlanBannerViewActions;", "dinePlanBannerViewActions", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;", "menuCategoryGridActions", "Lcom/disney/wdpro/opp/dine/launcher/adapter/TutorialInterstitialDA$TutorialActions;", "tutorialActions", "Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;", "menuErrorMessageActions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;Lcom/disney/wdpro/opp/dine/ui/adapter/DinePlanBannerDA$DinePlanBannerViewActions;Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;Lcom/disney/wdpro/opp/dine/launcher/adapter/TutorialInterstitialDA$TutorialActions;Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;", "menu", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setMenuItems", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;)V", "addMenuFooterAdapters", "()V", "setMenu", "setMenuAfterSpecialEventHourView", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "facilityDetailRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "facilityPickUpTimeRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "menuSpecialEventHour", "showSpecialEventHourView", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;", "model", "displayDinePlanBanner", "(Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemAdapterPosition", "getCategoryTabPositionByAdapterPosition", "(I)I", "categoryTabPosition", "getAdapterPositionByCategoryTabPosition", "showLoader", "Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;", "tutorialInterstitialModel", "displayTutorial", "(Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "errorModel", "displayError", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;)V", "getSpecialEventHourDividerRecyclerModelIndex", "()I", "specialEventHourDividerRecyclerModelIndex", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuViewAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,356:1\n1869#2,2:357\n1869#2,2:359\n*S KotlinDebug\n*F\n+ 1 MenuViewAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuViewAdapter\n*L\n84#1:357,2\n166#1:359,2\n*E\n"})
public final class MenuViewAdapter extends com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> implements MenuOnThresholdDetectedListener.CategoryAdapterPosition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FOOTER_DISNEY_CHECK_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.n
        public final int getViewType() {
            return MenuViewAdapter.MENU_FOOTER_DISNEY_CHECK_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FOOTER_ALLERGIES_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.s
        public final int getViewType() {
            return MenuViewAdapter.MENU_FOOTER_ALLERGIES_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.t
        public final int getViewType() {
            return MenuViewAdapter.MERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FOOTER_PLANT_BASED_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.u
        public final int getViewType() {
            return MenuViewAdapter.MENU_FOOTER_PLANT_BASED_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FOOTER_ALCOHOL_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.v
        public final int getViewType() {
            return MenuViewAdapter.MENU_FOOTER_ALCOHOL_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FOOTER_SALES_TAX_NOT_INCLUDED_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.w
        public final int getViewType() {
            return MenuViewAdapter.MENU_FOOTER_SALES_TAX_NOT_INCLUDED_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FOOTER_SALES_TAX_INCLUDED_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.x
        public final int getViewType() {
            return MenuViewAdapter.MENU_FOOTER_SALES_TAX_INCLUDED_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FOOTER_DINE_PLANS_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.y
        public final int getViewType() {
            return MenuViewAdapter.MENU_FOOTER_DINE_PLANS_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MERCHANDISE_MENU_FOOTER_DINE_PLANS_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.o
        public final int getViewType() {
            return MenuViewAdapter.MERCHANDISE_MENU_FOOTER_DINE_PLANS_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_LOADER_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.p
        public final int getViewType() {
            return MenuViewAdapter.MENU_LOADER_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_SPECIAL_EVENT_DIVIDER_VIEW_TYPE = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.q
        public final int getViewType() {
            return MenuViewAdapter.MENU_SPECIAL_EVENT_DIVIDER_VIEW_TYPE$lambda$0();
        }
    };

    @NotNull
    private static final com.disney.wdpro.commons.adapter.g MENU_FACILITY_PICKUP_TIME_DIVIDER = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.r
        public final int getViewType() {
            return MenuViewAdapter.MENU_FACILITY_PICKUP_TIME_DIVIDER$lambda$0();
        }
    };

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuViewAdapter$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Lcom/disney/wdpro/commons/adapter/g;", "MENU_FOOTER_ALLERGIES_VIEW_TYPE", "Lcom/disney/wdpro/commons/adapter/g;", "getMENU_FOOTER_ALLERGIES_VIEW_TYPE", "()Lcom/disney/wdpro/commons/adapter/g;", "MERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE", "getMERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE", "MENU_FOOTER_DISNEY_CHECK_VIEW_TYPE", "MENU_FOOTER_PLANT_BASED_VIEW_TYPE", "MENU_FOOTER_ALCOHOL_VIEW_TYPE", "MENU_FOOTER_SALES_TAX_NOT_INCLUDED_VIEW_TYPE", "MENU_FOOTER_SALES_TAX_INCLUDED_VIEW_TYPE", "MENU_FOOTER_DINE_PLANS_VIEW_TYPE", "MERCHANDISE_MENU_FOOTER_DINE_PLANS_VIEW_TYPE", "MENU_LOADER_VIEW_TYPE", "MENU_SPECIAL_EVENT_DIVIDER_VIEW_TYPE", "MENU_FACILITY_PICKUP_TIME_DIVIDER", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final com.disney.wdpro.commons.adapter.g getMENU_FOOTER_ALLERGIES_VIEW_TYPE() {
            return MenuViewAdapter.MENU_FOOTER_ALLERGIES_VIEW_TYPE;
        }

        @NotNull
        public final com.disney.wdpro.commons.adapter.g getMERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE() {
            return MenuViewAdapter.MERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE;
        }

        private Companion() {
        }
    }

    public MenuViewAdapter(@NotNull Context context, @NotNull com.disney.wdpro.commons.x xVar, @NotNull MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions, @NotNull MenuSubCategoryDA.Actions actions, @Nullable DinePlanBannerDA.DinePlanBannerViewActions dinePlanBannerViewActions, @NotNull MenuCategoryGridDA.Actions actions2, @Nullable TutorialInterstitialDA.TutorialActions tutorialActions, @Nullable MenuErrorMessageDA.MenuErrorMessageActions menuErrorMessageActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(menuItemActions, "menuItemActions");
        Intrinsics.checkNotNullParameter(actions, "subCategoryActions");
        Intrinsics.checkNotNullParameter(actions2, "menuCategoryGridActions");
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(2700, new DinePlanBannerDA(dinePlanBannerViewActions));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2008, CartFacilityDetailsAccessibilityDA.createDecorator());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(FacilityPickUpTimeDA.VIEW_TYPE, FacilityPickUpTimeAccessibilityDA.INSTANCE.createDecorator(xVar));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(100, new com.disney.wdpro.support.recyclerview.a(new MenuProductDA(menuItemActions), new MenuProductAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuFeaturedCategoryDA.VIEW_TYPE, new MenuFeaturedCategoryDA(menuItemActions));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuSubCategoryDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new MenuSubCategoryDA(actions), new MenuSubCategoryAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuCategoryMessageDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new MenuCategoryMessageDA(context), new MenuCategoryMessageAccessibilityDA()));
        addMenuFooterAdapters();
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_LOADER_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_loader));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuCategoryHeaderDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new MenuCategoryHeaderDA(), new MenuCategoryHeaderAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuCategoryGridDA.VIEW_TYPE, new MenuCategoryGridDA(actions2));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuSpecialEventHourDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new MenuSpecialEventHourDA(), new MenuSpecialEventHourAccessibilityDA()));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_SPECIAL_EVENT_DIVIDER_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_special_event_divider_layout));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FACILITY_PICKUP_TIME_DIVIDER.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_facility_pick_up_time_divider));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(2040, new LoaderDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(3000, new TutorialInterstitialDA(tutorialActions));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(500, MenuErrorMessageAccessibilityDA.createDecorator(menuErrorMessageActions));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FACILITY_PICKUP_TIME_DIVIDER$lambda$0() {
        return 2601;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FOOTER_ALCOHOL_VIEW_TYPE$lambda$0() {
        return 306;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FOOTER_ALLERGIES_VIEW_TYPE$lambda$0() {
        return 302;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FOOTER_DINE_PLANS_VIEW_TYPE$lambda$0() {
        return 305;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FOOTER_DISNEY_CHECK_VIEW_TYPE$lambda$0() {
        return 301;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FOOTER_PLANT_BASED_VIEW_TYPE$lambda$0() {
        return 307;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FOOTER_SALES_TAX_INCLUDED_VIEW_TYPE$lambda$0() {
        return 303;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_FOOTER_SALES_TAX_NOT_INCLUDED_VIEW_TYPE$lambda$0() {
        return 308;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_LOADER_VIEW_TYPE$lambda$0() {
        return 400;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MENU_SPECIAL_EVENT_DIVIDER_VIEW_TYPE$lambda$0() {
        return 901;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE$lambda$0() {
        return 309;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MERCHANDISE_MENU_FOOTER_DINE_PLANS_VIEW_TYPE$lambda$0() {
        return 310;
    }

    private final void addMenuFooterAdapters() {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FOOTER_DISNEY_CHECK_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_disney_check));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FOOTER_ALLERGIES_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_allergy_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MERCHANDISE_MENU_FOOTER_ALLERGIES_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_merch_menu_footer_allergy_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FOOTER_PLANT_BASED_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_plant_based_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FOOTER_ALCOHOL_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_alcohol_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FOOTER_DINE_PLANS_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_dine_plans_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MERCHANDISE_MENU_FOOTER_DINE_PLANS_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_merch_menu_footer_dine_plans_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FOOTER_SALES_TAX_NOT_INCLUDED_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_sales_not_included_tax_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MENU_FOOTER_SALES_TAX_INCLUDED_VIEW_TYPE.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_sales_tax_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuDisclaimerDA.VIEW_TYPE, new MenuDisclaimerDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(801, new EmptyViewDA());
    }

    private final int getSpecialEventHourDividerRecyclerModelIndex() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        IntIterator it = CollectionsKt.getIndices(list).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            if (Intrinsics.areEqual(((com.disney.wdpro.commons.adapter.e) this).items.get(iNextInt), MENU_SPECIAL_EVENT_DIVIDER_VIEW_TYPE)) {
                return iNextInt;
            }
        }
        return -1;
    }

    private final void setMenuItems(MenuRecyclerModelWrapper menu) {
        if (menu.showMenuCategoryGrid()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(menu.getMenuCategoriesGrid());
        }
        FeaturedCategoryRecyclerModel featuredCategoryRecyclerModel = menu.getFeaturedCategoryRecyclerModel();
        if (featuredCategoryRecyclerModel != null && featuredCategoryRecyclerModel.hasProducts()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(featuredCategoryRecyclerModel);
        }
        List categoryAndItemsList = menu.getCategoryAndItemsList();
        if (categoryAndItemsList != null && !categoryAndItemsList.isEmpty()) {
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(categoryAndItemsList);
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new EmptyViewRecyclerModel(0, 1, (DefaultConstructorMarker) null));
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        List disclaimers = menu.getDisclaimers();
        Intrinsics.checkNotNullExpressionValue(disclaimers, "getDisclaimers(...)");
        list.addAll(disclaimers);
    }

    public final void displayDinePlanBanner(@Nullable DinePlanBannerRecyclerModel model) {
        if (model != null) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(0, model);
            notifyItemInserted(0);
        }
    }

    public final void displayError(@Nullable MenuErrorRecyclerModel errorModel) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(errorModel);
        notifyDataSetChanged();
    }

    public final void displayTutorial(@Nullable TutorialInterstitialRecyclerModel tutorialInterstitialModel) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(tutorialInterstitialModel);
        notifyDataSetChanged();
    }

    public final int getAdapterPositionByCategoryTabPosition(int categoryTabPosition) {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        IntIterator it = CollectionsKt.getIndices(list).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            CategoryTabInfo categoryTabInfo = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(iNextInt);
            CategoryTabInfo categoryTabInfo2 = categoryTabInfo instanceof CategoryTabInfo ? categoryTabInfo : null;
            if (categoryTabInfo2 != null && categoryTabInfo2.getCategoryTabPosition() == categoryTabPosition) {
                return iNextInt;
            }
        }
        return -1;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnThresholdDetectedListener.CategoryAdapterPosition
    public int getCategoryTabPositionByAdapterPosition(int itemAdapterPosition) {
        if (itemAdapterPosition > -1 && itemAdapterPosition < ((com.disney.wdpro.commons.adapter.e) this).items.size()) {
            while (-1 < itemAdapterPosition) {
                CategoryTabInfo categoryTabInfo = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(itemAdapterPosition);
                if (categoryTabInfo instanceof CategoryTabInfo) {
                    return categoryTabInfo.getCategoryTabPosition();
                }
                itemAdapterPosition--;
            }
        }
        return -1;
    }

    public final void setMenu(@NotNull MenuRecyclerModelWrapper menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(menu.getFacilityDetailRecyclerModel());
        ((com.disney.wdpro.commons.adapter.e) this).items.add(menu.getFacilityPickUpTimeRecyclerModel());
        ((com.disney.wdpro.commons.adapter.e) this).items.add(MENU_FACILITY_PICKUP_TIME_DIVIDER);
        setMenuItems(menu);
        notifyDataSetChanged();
    }

    public final void setMenuAfterSpecialEventHourView(@NotNull MenuRecyclerModelWrapper menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        int specialEventHourDividerRecyclerModelIndex = getSpecialEventHourDividerRecyclerModelIndex();
        if (specialEventHourDividerRecyclerModelIndex != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(specialEventHourDividerRecyclerModelIndex);
            if (((com.disney.wdpro.commons.adapter.e) this).items.size() > specialEventHourDividerRecyclerModelIndex) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(specialEventHourDividerRecyclerModelIndex);
            }
            ((com.disney.wdpro.commons.adapter.e) this).items.add(MENU_FACILITY_PICKUP_TIME_DIVIDER);
            setMenuItems(menu);
            notifyItemRangeChanged(specialEventHourDividerRecyclerModelIndex, ((com.disney.wdpro.commons.adapter.e) this).items.size() - 1);
        }
    }

    public final void showLoader() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(LoaderDA.ITEM);
        notifyDataSetChanged();
    }

    public final void showSpecialEventHourView(@Nullable FacilityDetailRecyclerModel facilityDetailRecyclerModel, @Nullable FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, @Nullable SpecialEventHourRecyclerModel menuSpecialEventHour) {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(facilityDetailRecyclerModel);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(facilityPickUpTimeRecyclerModel);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(MENU_SPECIAL_EVENT_DIVIDER_VIEW_TYPE);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(menuSpecialEventHour);
        notifyDataSetChanged();
    }
}
