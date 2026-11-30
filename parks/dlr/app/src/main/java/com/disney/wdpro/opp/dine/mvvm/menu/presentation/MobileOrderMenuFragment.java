package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.launcher.adapter.MenuErrorMessageDA;
import com.disney.wdpro.opp.dine.launcher.adapter.TutorialInterstitialDA;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.DinePlanBalanceNavigationListener;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryGridDA;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuSubCategoryDA;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuViewAdapter;
import com.disney.wdpro.opp.dine.mvvm.menu.di.MobileOrderMenuSubComponent;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuLinearSmoothScroller;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnScrollListener;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnThresholdDetectedListener;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabModel;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView;
import com.disney.wdpro.opp.dine.ui.SnowballPreviousFlowAnimation;
import com.disney.wdpro.opp.dine.ui.adapter.DinePlanBannerDA;
import com.disney.wdpro.opp.dine.ui.model.DinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ¶\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0004·\u0001¶\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\nJ\u001d\u0010'\u001a\u00020\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\nJ\u000f\u0010/\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u0010\nJ\u000f\u00100\u001a\u00020\rH\u0003¢\u0006\u0004\b0\u0010\nJ\u0017\u00103\u001a\u00020\r2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u00105\u001a\u000201H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020\u001eH\u0002¢\u0006\u0004\b>\u0010!J-\u0010E\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010?2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ#\u0010I\u001a\u00020\r2\b\u0010G\u001a\u0004\u0018\u00010\u001e2\b\u0010H\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bI\u0010JJ!\u0010N\u001a\u00020\r2\u0006\u0010K\u001a\u00020\u001e2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bN\u0010OJ#\u0010R\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010P2\b\u0010Q\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u0019\u0010Z\u001a\u00020\r2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\rH\u0016¢\u0006\u0004\b\\\u0010\nJ\u000f\u0010]\u001a\u00020\rH\u0016¢\u0006\u0004\b]\u0010\nJ\u000f\u0010^\u001a\u00020\rH\u0016¢\u0006\u0004\b^\u0010\nJ!\u0010a\u001a\u00020\r2\u0006\u0010`\u001a\u00020_2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\ba\u0010bJ\r\u0010c\u001a\u00020\r¢\u0006\u0004\bc\u0010\nJ\u001f\u0010e\u001a\u00020\r2\u0006\u00102\u001a\u0002012\u0006\u0010d\u001a\u00020\u001eH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\rH\u0016¢\u0006\u0004\bg\u0010\nJ-\u0010i\u001a\u00020\r2\b\u0010=\u001a\u0004\u0018\u00010\u001e2\b\u0010d\u001a\u0004\u0018\u00010\u001e2\b\u0010h\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bi\u0010jJ-\u0010k\u001a\u00020\r2\b\u0010=\u001a\u0004\u0018\u00010\u001e2\b\u0010d\u001a\u0004\u0018\u00010\u001e2\b\u0010h\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bk\u0010jJ\u001f\u0010l\u001a\u00020\r2\u0006\u00105\u001a\u0002012\u0006\u0010d\u001a\u00020\u001eH\u0016¢\u0006\u0004\bl\u0010fJ\u0017\u0010m\u001a\u00020\r2\u0006\u0010d\u001a\u00020\u001eH\u0016¢\u0006\u0004\bm\u0010!J\u000f\u0010n\u001a\u00020\rH\u0016¢\u0006\u0004\bn\u0010\nJ\u000f\u0010o\u001a\u00020\rH\u0016¢\u0006\u0004\bo\u0010\nJ\u001f\u0010r\u001a\u00020\r2\u0006\u0010p\u001a\u0002012\u0006\u0010q\u001a\u000201H\u0016¢\u0006\u0004\br\u0010sJ'\u0010u\u001a\u00020\r2\u0006\u0010h\u001a\u00020\u001e2\u0006\u0010d\u001a\u00020\u001e2\u0006\u0010t\u001a\u00020\u001eH\u0016¢\u0006\u0004\bu\u0010jJ\u0017\u0010w\u001a\u00020\r2\u0006\u0010v\u001a\u000201H\u0016¢\u0006\u0004\bw\u00104J\u000f\u0010x\u001a\u00020\rH\u0016¢\u0006\u0004\bx\u0010\nJ\u000f\u0010y\u001a\u00020\rH\u0016¢\u0006\u0004\by\u0010\nJ\u000f\u0010z\u001a\u00020\rH\u0016¢\u0006\u0004\bz\u0010\nJ\u000f\u0010{\u001a\u00020\rH\u0016¢\u0006\u0004\b{\u0010\nJ\u000f\u0010|\u001a\u00020\rH\u0016¢\u0006\u0004\b|\u0010\nR\u0018\u0010~\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R1\u0010\u0085\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0083\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R!\u0010\u0096\u0001\u001a\u00030\u0084\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001b\u0010¨\u0001\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001b\u0010°\u0001\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0018\u0010µ\u0001\u001a\u00030²\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010´\u0001¨\u0006¸\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment;", "Lcom/disney/wdpro/opp/dine/ui/adapter/DinePlanBannerDA$DinePlanBannerViewActions;", "Lcom/disney/wdpro/opp/dine/launcher/adapter/MenuErrorMessageDA$MenuErrorMessageActions;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener$MenuCategoryListener;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabsView$MenuTabsListener;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryGridDA$Actions;", "Lcom/disney/wdpro/opp/dine/launcher/adapter/TutorialInterstitialDA$TutorialActions;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "prevent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "preventBackPress", "(Z)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;", "state", "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowMenu;", "stateShowMenu", "showMenu", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowMenu;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;)V", "revealTabs", "hideTabs", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "showHeader", "(Ljava/lang/String;)V", "navigateToDinePlanBalanceScreen", "enableConfirmPanelForArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", "menuTabModels", "displayMenuTabs", "(Ljava/util/List;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;", "menu", "displayMenu", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;)V", "displayMenuAfterSpecialEventHourView", "changeRecyclerViewMenuBackgroundColor", "performPostDisplayMenuActions", "disableThresholdDetection", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryTabPosition", "scrollMenuListToCategory", "(I)V", "categoryPosition", "Landroidx/recyclerview/widget/RecyclerView$v;", "updateAccessibilityMenuScrollListenerWithNewPosition", "(I)Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;", "model", "displayDinePlanBanner", "(Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;)V", "url", "openUrlWebPage", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "facilityDetailRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "facilityPickUpTimeRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "menuSpecialEventHour", "showSpecialEventHourView", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;)V", "facilityName", "warningErrorMessageText", "showArrivalWindowTimesUpScreen", "(Ljava/lang/String;Ljava/lang/String;)V", "tutorialHeaderTitle", "Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;", "tutorialInterstitialRecyclerModel", "showTutorial", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "headerTitle", "displayErrorMessage", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "setupRecycler", "categoryName", "onCategoryGridClicked", "(ILjava/lang/String;)V", "onSeeAllCategoriesButtonClicked", "categoryId", "onCategoryGridIconLoadError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onCategoryIconLoadError", "onTabClicked", "onCategoryScrolledChanged", "onCategoryReveal", "onCategoryLeave", "prevCategoryTabPosition", "currentCategoryTabPosition", "onCategoryChange", "(II)V", "parentCategoryName", "onSubCategoryItemClick", "errorType", "onErrorAction", "onBannerClicked", "prepareToShowLoader", "onStartOrderClick", "onResume", "onPause", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderMenuSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderMenuSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel;", "viewModelFactoryMenu", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactoryMenu", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactoryMenu", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuViewAdapter;", "menuViewAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuViewAdapter;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "menuListLinearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener;", "thresholdDetectionListener", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuOnThresholdDetectedListener;", "accessibilityMenuScrollListener", "Landroidx/recyclerview/widget/RecyclerView$v;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuLinearSmoothScroller;", "linearSmoothScroller", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/scroll/MenuLinearSmoothScroller;", "Landroid/view/View$OnTouchListener;", "menuListOnTouchListener", "Landroid/view/View$OnTouchListener;", "specialEventHourCTAContainer", "Landroid/view/View;", "Landroid/widget/Button;", "specialEventHourLinkBtn", "Landroid/widget/Button;", "Landroid/animation/ValueAnimator;", "specialEventHourCTAContainerAnimator", "Landroid/animation/ValueAnimator;", "recyclerViewStateBundle", "Landroid/os/Bundle;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "getBaseViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "baseViewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMenuFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMenuFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 5 BundleExt.kt\ncom/disney/wdpro/fnb/commons/util/BundleExtKt\n*L\n1#1,693:1\n65#2,2:694\n50#2:696\n67#2:697\n65#2,2:698\n50#2:700\n67#2:701\n34#2,3:703\n37#2:707\n1#3:702\n34#4:706\n16#5,4:708\n*S KotlinDebug\n*F\n+ 1 MobileOrderMenuFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuFragment\n*L\n171#1:694,2\n171#1:696\n171#1:697\n172#1:698,2\n172#1:700\n172#1:701\n85#1:703,3\n85#1:707\n85#1:706\n341#1:708,4\n*E\n"})
public final class MobileOrderMenuFragment extends MobileOrderMenuBaseFragment implements DinePlanBannerDA.DinePlanBannerViewActions, MenuErrorMessageDA.MenuErrorMessageActions, MenuOnThresholdDetectedListener.MenuCategoryListener, MenuSubCategoryDA.Actions, MenuTabsView.MenuTabsListener, MenuCategoryGridDA.Actions, TutorialInterstitialDA.TutorialActions {

    @NotNull
    private static final String BUNDLE_RECYCLER_LAYOUT = "menu.fragment.recycler.layout";

    @NotNull
    public static final String TAG = "MobileOrderMenuFragmentTag";

    @Nullable
    private RecyclerView.v accessibilityMenuScrollListener;

    @Nullable
    private MobileOrderMenuSubComponent component;

    @Nullable
    private MenuLinearSmoothScroller linearSmoothScroller;

    @Nullable
    private Listener listener;

    @Nullable
    private LinearLayoutManager menuListLinearLayoutManager;

    @Nullable
    private MenuViewAdapter menuViewAdapter;

    @Nullable
    private Bundle recyclerViewStateBundle;

    @Nullable
    private View specialEventHourCTAContainer;

    @Nullable
    private ValueAnimator specialEventHourCTAContainerAnimator;

    @Nullable
    private Button specialEventHourLinkBtn;

    @Nullable
    private MenuOnThresholdDetectedListener thresholdDetectionListener;

    @Inject
    public x time;

    @Inject
    public k<MobileOrderMenuViewModel> viewModelFactoryMenu;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.g
        public final Object invoke() {
            return MobileOrderMenuFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final View.OnTouchListener menuListOnTouchListener = new View.OnTouchListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment$menuListOnTouchListener$1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View v, MotionEvent event) {
            MenuOnThresholdDetectedListener menuOnThresholdDetectedListener;
            if (this.this$0.thresholdDetectionListener != null && (menuOnThresholdDetectedListener = this.this$0.thresholdDetectionListener) != null) {
                menuOnThresholdDetectedListener.enableDetection();
            }
            this.this$0.getRecyclerView().setOnTouchListener(null);
            return false;
        }
    };

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "createNavigationEntryFadeIn", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "createNavigationEntryStepRight", "createNavigationEntryPrevious", "TAG", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "BUNDLE_RECYCLER_LAYOUT", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final FragmentNavigationEntry createNavigationEntryFadeIn() {
            return new FragmentNavigationEntry.b(new MobileOrderMenuFragment()).withAnimations(new NavigationEntry.b(R.anim.opp_dine_fade_in, R.anim.do_nothing)).m().p(MobileOrderMenuFragment.TAG).k();
        }

        @Nullable
        public final FragmentNavigationEntry createNavigationEntryPrevious() {
            return new FragmentNavigationEntry.b(new MobileOrderMenuFragment()).withAnimations(new SnowballPreviousFlowAnimation()).l().m().p(MobileOrderMenuFragment.TAG).k();
        }

        @JvmStatic
        @Nullable
        public final FragmentNavigationEntry createNavigationEntryStepRight() {
            return new FragmentNavigationEntry.b(new MobileOrderMenuFragment()).withAnimations(new com.disney.wdpro.support.anim.e()).m().p(MobileOrderMenuFragment.TAG).k();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u001c\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH&J\u001c\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH&R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseFragment$Listener;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/DinePlanBalanceNavigationListener;", "mobileOrderMenuSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderMenuSubComponent;", "getMobileOrderMenuSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/di/MobileOrderMenuSubComponent;", "enableConfirmPanelForArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "openWebPage", "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "goToSubMenuScreen", "categoryId", "parentCategoryName", "showArrivalWindowTimesUpScreen", "warningErrorMessageText", "facilityName", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener extends MobileOrderMenuBaseFragment.Listener, DinePlanBalanceNavigationListener {
        void enableConfirmPanelForArrivalWindows();

        @Nullable
        MobileOrderMenuSubComponent getMobileOrderMenuSubComponent();

        void goToSubMenuScreen(@Nullable String categoryId, @Nullable String parentCategoryName);

        void openWebPage(@Nullable String url);

        void showArrivalWindowTimesUpScreen(@Nullable String warningErrorMessageText, @Nullable String facilityName);
    }

    private final void changeRecyclerViewMenuBackgroundColor() {
        getRecyclerView().setBackgroundColor(androidx.core.content.a.getColor(requireContext(), R.color.opp_dine_menu_bg));
    }

    @JvmStatic
    @Nullable
    public static final FragmentNavigationEntry createNavigationEntryFadeIn() {
        return INSTANCE.createNavigationEntryFadeIn();
    }

    @JvmStatic
    @Nullable
    public static final FragmentNavigationEntry createNavigationEntryStepRight() {
        return INSTANCE.createNavigationEntryStepRight();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void disableThresholdDetection() {
        MenuOnThresholdDetectedListener menuOnThresholdDetectedListener = this.thresholdDetectionListener;
        if (menuOnThresholdDetectedListener != null) {
            if (menuOnThresholdDetectedListener != null) {
                menuOnThresholdDetectedListener.disableDetection();
            }
            getRecyclerView().setOnTouchListener(this.menuListOnTouchListener);
        }
    }

    private final void displayDinePlanBanner(DinePlanBannerRecyclerModel model) {
        MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
        if (menuViewAdapter != null) {
            menuViewAdapter.displayDinePlanBanner(model);
        }
    }

    private final void displayErrorMessage(MenuErrorRecyclerModel model, String headerTitle) {
        super.prepareToShowLoader();
        MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
        if (menuViewAdapter != null) {
            menuViewAdapter.displayError(model);
        }
    }

    private final void displayMenu(MenuRecyclerModelWrapper menu) {
        changeRecyclerViewMenuBackgroundColor();
        MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
        if (menuViewAdapter != null) {
            menuViewAdapter.setMenu(menu);
        }
        performPostDisplayMenuActions();
    }

    private final void displayMenuAfterSpecialEventHourView(MenuRecyclerModelWrapper menu) {
        MenuViewAdapter menuViewAdapter;
        ValueAnimator valueAnimatorFadeOutAnimator = AnimUtils.fadeOutAnimator(this.specialEventHourCTAContainer, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment.displayMenuAfterSpecialEventHourView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view = MobileOrderMenuFragment.this.specialEventHourCTAContainer;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        });
        this.specialEventHourCTAContainerAnimator = valueAnimatorFadeOutAnimator;
        if (valueAnimatorFadeOutAnimator != null) {
            valueAnimatorFadeOutAnimator.start();
        }
        changeRecyclerViewMenuBackgroundColor();
        if (menu != null && (menuViewAdapter = this.menuViewAdapter) != null) {
            menuViewAdapter.setMenuAfterSpecialEventHourView(menu);
        }
        performPostDisplayMenuActions();
    }

    private final void displayMenuTabs(List<MenuTabModel> menuTabModels) {
        getMenuTabsView().setTabs(menuTabModels);
    }

    private final void enableConfirmPanelForArrivalWindows() {
        Listener listener = this.listener;
        if (listener != null) {
            listener.enableConfirmPanelForArrivalWindows();
        }
    }

    private final MobileOrderMenuViewModel getViewModel() {
        return (MobileOrderMenuViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderMenuViewModel.MobileOrderMenuEvent event) {
        if (event instanceof MobileOrderMenuViewModel.MobileOrderMenuEvent.ShowTabs) {
            if (((MobileOrderMenuViewModel.MobileOrderMenuEvent.ShowTabs) event).getVisible()) {
                revealTabs();
                return;
            } else {
                hideTabs();
                return;
            }
        }
        if (event instanceof MobileOrderMenuViewModel.MobileOrderMenuEvent.DisplayLoader) {
            if (((MobileOrderMenuViewModel.MobileOrderMenuEvent.DisplayLoader) event).getShow()) {
                prepareToShowLoader();
                return;
            } else {
                hideLoader();
                return;
            }
        }
        if (event instanceof MobileOrderMenuViewModel.MobileOrderMenuEvent.OpenUrl) {
            openUrlWebPage(((MobileOrderMenuViewModel.MobileOrderMenuEvent.OpenUrl) event).getUrl());
            return;
        }
        if (event instanceof MobileOrderMenuViewModel.MobileOrderMenuEvent.NavigateToDinePlanBalance) {
            navigateToDinePlanBalanceScreen();
        } else if (event instanceof MobileOrderMenuViewModel.MobileOrderMenuEvent.ShowArrivalWindowTimesUpScreen) {
            MobileOrderMenuViewModel.MobileOrderMenuEvent.ShowArrivalWindowTimesUpScreen showArrivalWindowTimesUpScreen = (MobileOrderMenuViewModel.MobileOrderMenuEvent.ShowArrivalWindowTimesUpScreen) event;
            showArrivalWindowTimesUpScreen(showArrivalWindowTimesUpScreen.getFacilityName(), showArrivalWindowTimesUpScreen.getErrorMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderMenuViewModel.MobileOrderMenuState state) {
        if (state instanceof MobileOrderMenuViewModel.MobileOrderMenuState.ShowMenu) {
            showMenu((MobileOrderMenuViewModel.MobileOrderMenuState.ShowMenu) state);
            return;
        }
        if (state instanceof MobileOrderMenuViewModel.MobileOrderMenuState.ShowSpecialEventHour) {
            MobileOrderMenuViewModel.MobileOrderMenuState.ShowSpecialEventHour showSpecialEventHour = (MobileOrderMenuViewModel.MobileOrderMenuState.ShowSpecialEventHour) state;
            showSpecialEventHourView(showSpecialEventHour.getFacilityDetailRecyclerModel(), showSpecialEventHour.getFacilityPickUpTimeRecyclerModel(), showSpecialEventHour.getMenuSpecialEventHour());
            showHeader(showSpecialEventHour.getHeader());
            if (showSpecialEventHour.getEnableConfirmPanelForArrivalWindows()) {
                enableConfirmPanelForArrivalWindows();
                return;
            }
            return;
        }
        if (state instanceof MobileOrderMenuViewModel.MobileOrderMenuState.DisplayErrorMessage) {
            hideLoader();
            MobileOrderMenuViewModel.MobileOrderMenuState.DisplayErrorMessage displayErrorMessage = (MobileOrderMenuViewModel.MobileOrderMenuState.DisplayErrorMessage) state;
            displayErrorMessage(displayErrorMessage.getErrorModel(), displayErrorMessage.getHeader());
        } else if (state instanceof MobileOrderMenuViewModel.MobileOrderMenuState.ShowTutorial) {
            hideLoader();
            MobileOrderMenuViewModel.MobileOrderMenuState.ShowTutorial showTutorial = (MobileOrderMenuViewModel.MobileOrderMenuState.ShowTutorial) state;
            showTutorial(showTutorial.getTutorialHeaderTitle(), showTutorial.getTutorialInterstitialRecyclerModel());
        }
    }

    private final void hideTabs() {
        getMenuTabsView().hideTabs();
    }

    private final void navigateToDinePlanBalanceScreen() {
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToDinePlanBalanceScreen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(MobileOrderMenuFragment mobileOrderMenuFragment, View view) {
        mobileOrderMenuFragment.getViewModel().onSpecialHourEventContinueCTAClick();
        mobileOrderMenuFragment.getBuyFlowActions().displayCartHeaderButton();
    }

    private final void openUrlWebPage(String url) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.openWebPage(url);
        }
    }

    private final void performPostDisplayMenuActions() {
        getBuyFlowActions().enableCartHeaderButton();
        getViewModel().analyticsTrackStateMenu();
    }

    private final void preventBackPress(boolean prevent) {
        getBuyFlowActions().preventBackPress(prevent);
    }

    private final void revealTabs() {
        getMenuTabsView().revealTabs();
    }

    private final void scrollMenuListToCategory(int categoryTabPosition) {
        MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
        int adapterPositionByCategoryTabPosition = menuViewAdapter != null ? menuViewAdapter.getAdapterPositionByCategoryTabPosition(categoryTabPosition) : -1;
        if (adapterPositionByCategoryTabPosition == -1) {
            return;
        }
        getRecyclerView().setImportantForAccessibility(4);
        RecyclerView.v vVarUpdateAccessibilityMenuScrollListenerWithNewPosition = updateAccessibilityMenuScrollListenerWithNewPosition(adapterPositionByCategoryTabPosition);
        if (vVarUpdateAccessibilityMenuScrollListenerWithNewPosition != null) {
            getRecyclerView().addOnScrollListener(vVarUpdateAccessibilityMenuScrollListenerWithNewPosition);
        }
        MenuLinearSmoothScroller menuLinearSmoothScroller = this.linearSmoothScroller;
        if (menuLinearSmoothScroller != null) {
            if (menuLinearSmoothScroller != null) {
                menuLinearSmoothScroller.setTargetPosition(adapterPositionByCategoryTabPosition);
            }
            LinearLayoutManager linearLayoutManager = this.menuListLinearLayoutManager;
            if (linearLayoutManager != null) {
                linearLayoutManager.startSmoothScroll(this.linearSmoothScroller);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupRecycler$lambda$1(MobileOrderMenuFragment mobileOrderMenuFragment) {
        if (mobileOrderMenuFragment.recyclerViewStateBundle == null || mobileOrderMenuFragment.getRecyclerView().getLayoutManager() == null) {
            return;
        }
        Bundle bundle = mobileOrderMenuFragment.recyclerViewStateBundle;
        Parcelable parcelable = null;
        if (bundle != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) bundle.getParcelable(BUNDLE_RECYCLER_LAYOUT, Parcelable.class);
            } else {
                Parcelable parcelable2 = bundle.getParcelable(BUNDLE_RECYCLER_LAYOUT);
                if (parcelable2 != null) {
                    parcelable = parcelable2;
                }
            }
        }
        RecyclerView.q layoutManager = mobileOrderMenuFragment.getRecyclerView().getLayoutManager();
        if (layoutManager != null) {
            layoutManager.onRestoreInstanceState(parcelable);
        }
    }

    private final void showArrivalWindowTimesUpScreen(String facilityName, String warningErrorMessageText) {
        Listener listener = this.listener;
        if (listener != null) {
            listener.showArrivalWindowTimesUpScreen(warningErrorMessageText, facilityName);
        }
    }

    private final void showHeader(String header) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(header);
        }
    }

    private final void showMenu(MobileOrderMenuViewModel.MobileOrderMenuState.ShowMenu stateShowMenu) {
        List<MenuTabModel> menuTabModels = stateShowMenu.getMenuTabModels();
        if (menuTabModels != null) {
            displayMenuTabs(menuTabModels);
        }
        if (stateShowMenu.getDisplayAfterSpecialEventHour()) {
            displayMenuAfterSpecialEventHourView(stateShowMenu.getMenuRecyclerModelWrapper());
        } else {
            displayMenu(stateShowMenu.getMenuRecyclerModelWrapper());
        }
        DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel = stateShowMenu.getDinePlanBannerRecyclerModel();
        if (dinePlanBannerRecyclerModel != null) {
            displayDinePlanBanner(dinePlanBannerRecyclerModel);
        }
        showHeader(stateShowMenu.getHeader());
        if (stateShowMenu.getEnableConfirmPanelForArrivalWindows()) {
            enableConfirmPanelForArrivalWindows();
        }
    }

    private final void showSpecialEventHourView(FacilityDetailRecyclerModel facilityDetailRecyclerModel, FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, final SpecialEventHourRecyclerModel menuSpecialEventHour) {
        getBuyFlowActions().disableCartHeaderButton();
        View view = this.specialEventHourCTAContainer;
        if (view != null) {
            ViewExtKt.j(view);
        }
        if (menuSpecialEventHour != null) {
            String cta = menuSpecialEventHour.getCta();
            if (menuSpecialEventHour.isShowCta()) {
                com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(getContext()).f(cta);
                Button button = this.specialEventHourLinkBtn;
                if (button != null) {
                    button.setContentDescription(dVarF.p());
                }
                Button button2 = this.specialEventHourLinkBtn;
                if (button2 != null) {
                    button2.setText(cta);
                }
                Button button3 = this.specialEventHourLinkBtn;
                if (button3 != null) {
                    button3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            MobileOrderMenuFragment.showSpecialEventHourView$lambda$0(this.a, menuSpecialEventHour, view2);
                        }
                    });
                }
                Button button4 = this.specialEventHourLinkBtn;
                if (button4 != null) {
                    ViewExtKt.j(button4);
                }
            }
            MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
            if (menuViewAdapter != null) {
                menuViewAdapter.showSpecialEventHourView(facilityDetailRecyclerModel, facilityPickUpTimeRecyclerModel, menuSpecialEventHour);
            }
            getBuyFlowActions().hideCartHeaderButton();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSpecialEventHourView$lambda$0(MobileOrderMenuFragment mobileOrderMenuFragment, SpecialEventHourRecyclerModel specialEventHourRecyclerModel, View view) {
        mobileOrderMenuFragment.getViewModel().onSpecialHourEventSecondaryCTAClick(specialEventHourRecyclerModel);
    }

    private final void showTutorial(String tutorialHeaderTitle, TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
        super.prepareToShowLoader();
        getBuyFlowActions().hideCartHeaderButton();
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(tutorialHeaderTitle);
        }
        MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
        if (menuViewAdapter != null) {
            menuViewAdapter.displayTutorial(tutorialInterstitialRecyclerModel);
        }
    }

    private final RecyclerView.v updateAccessibilityMenuScrollListenerWithNewPosition(final int categoryPosition) {
        RecyclerView.v vVar = this.accessibilityMenuScrollListener;
        if (vVar != null) {
            getRecyclerView().removeOnScrollListener(vVar);
        }
        RecyclerView.v vVar2 = new RecyclerView.v() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment.updateAccessibilityMenuScrollListenerWithNewPosition.2
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    RecyclerView.v vVar3 = MobileOrderMenuFragment.this.accessibilityMenuScrollListener;
                    if (vVar3 != null) {
                        recyclerView.removeOnScrollListener(vVar3);
                    }
                    recyclerView.setImportantForAccessibility(1);
                    LinearLayoutManager linearLayoutManager = MobileOrderMenuFragment.this.menuListLinearLayoutManager;
                    View viewFindViewByPosition = linearLayoutManager != null ? linearLayoutManager.findViewByPosition(categoryPosition) : null;
                    if (viewFindViewByPosition != null) {
                        viewFindViewByPosition.sendAccessibilityEvent(8);
                    }
                }
            }
        };
        this.accessibilityMenuScrollListener = vVar2;
        return vVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderMenuViewModel viewModel_delegate$lambda$0(MobileOrderMenuFragment mobileOrderMenuFragment) {
        return (MobileOrderMenuViewModel) v1.d(mobileOrderMenuFragment, mobileOrderMenuFragment.getViewModelFactoryMenu()).a(MobileOrderMenuViewModel.class);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment
    @NotNull
    public MobileOrderMenuBaseViewModel getBaseViewModel() {
        return getViewModel();
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final k<MobileOrderMenuViewModel> getViewModelFactoryMenu() {
        k<MobileOrderMenuViewModel> kVar = this.viewModelFactoryMenu;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactoryMenu");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment, com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBuyFlowFragment, com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement MenuFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    public void onBannerClicked() {
        getViewModel().onDinePlanBalanceClick();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnThresholdDetectedListener.MenuCategoryListener
    public void onCategoryChange(int prevCategoryTabPosition, int currentCategoryTabPosition) {
        getMenuTabsView().changeSelectedCategory(prevCategoryTabPosition, currentCategoryTabPosition);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryGridDA.Actions
    public void onCategoryGridClicked(final int categoryTabPosition, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        disableThresholdDetection();
        scrollMenuListToCategory(categoryTabPosition);
        getRecyclerView().postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.onCategoryChange(-1, categoryTabPosition);
            }
        }, 300L);
        getViewModel().onCategoryGridClicked(categoryName);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryGridDA.Actions
    public void onCategoryGridIconLoadError(@Nullable String url, @Nullable String categoryName, @Nullable String categoryId) {
        getViewModel().recordCategoryIconLoadError(url, categoryName, categoryId);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView.MenuTabsListener
    public void onCategoryIconLoadError(@Nullable String url, @Nullable String categoryName, @Nullable String categoryId) {
        getViewModel().recordCategoryIconLoadError(url, categoryName, categoryId);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnThresholdDetectedListener.MenuCategoryListener
    public void onCategoryLeave() {
        getViewModel().onTabCategoryLeave();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.scroll.MenuOnThresholdDetectedListener.MenuCategoryListener
    public void onCategoryReveal() {
        getViewModel().onTabCategoryReveal();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView.MenuTabsListener
    public void onCategoryScrolledChanged(@NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        getViewModel().onCategoryScrolledChanged(categoryName);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderMenuSubComponent mobileOrderMenuSubComponent = listener != null ? listener.getMobileOrderMenuSubComponent() : null;
        this.component = mobileOrderMenuSubComponent;
        if (mobileOrderMenuSubComponent != null) {
            mobileOrderMenuSubComponent.inject(this);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.menuViewAdapter = new MenuViewAdapter(contextRequireContext, getTime(), this, this, this, this, this, this);
    }

    public void onDestroy() {
        super.onDestroy();
        ValueAnimator valueAnimator = this.specialEventHourCTAContainerAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
    }

    public void onErrorAction(int errorType) {
        getViewModel().trackActionMenuError(errorType);
        if (errorType == 4) {
            getViewModel().refreshMenu();
            return;
        }
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.disableConfirmPanel();
        }
        Listener listener = this.listener;
        if (listener != null) {
            listener.navigateToFacilitiesScreenAndCloseCurrent();
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onPause() {
        super.onPause();
        preventBackPress(false);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResume() {
        super.onResume();
        preventBackPress(true);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryGridDA.Actions
    public void onSeeAllCategoriesButtonClicked() {
        getViewModel().onSeeAllCategoriesButtonClicked();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onStart() {
        super.onStart();
        setupRecycler();
    }

    public void onStartOrderClick() {
        getBuyFlowActions().enableCartHeaderButton();
        getViewModel().startOrderFromTutorial();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onStop() {
        super.onStop();
        if (getRecyclerView().getLayoutManager() != null) {
            Bundle bundle = new Bundle();
            this.recyclerViewStateBundle = bundle;
            RecyclerView.q layoutManager = getRecyclerView().getLayoutManager();
            bundle.putParcelable(BUNDLE_RECYCLER_LAYOUT, layoutManager != null ? layoutManager.onSaveInstanceState() : null);
        }
        ViewExtensionKt.clear(getRecyclerView());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuSubCategoryDA.Actions
    public void onSubCategoryItemClick(@NotNull String categoryId, @NotNull String categoryName, @NotNull String parentCategoryName) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(parentCategoryName, "parentCategoryName");
        getViewModel().onSubCategoryItemClick(categoryName, parentCategoryName);
        Listener listener = this.listener;
        if (listener != null) {
            listener.goToSubMenuScreen(categoryId, parentCategoryName);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabsView.MenuTabsListener
    public void onTabClicked(int categoryPosition, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        disableThresholdDetection();
        onCategoryChange(-1, categoryPosition);
        scrollMenuListToCategory(categoryPosition);
        getViewModel().onTabClicked(categoryName);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0<MobileOrderMenuViewModel.MobileOrderMenuState> menuState = getViewModel().getMenuState();
        ViewModelExtKt.a(this, menuState);
        menuState.observe(this, new MobileOrderMenuFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderMenuViewModel.MobileOrderMenuState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m228invoke((MobileOrderMenuViewModel.MobileOrderMenuState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m228invoke(MobileOrderMenuViewModel.MobileOrderMenuState mobileOrderMenuState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderMenuState);
            }
        }));
        m0<MobileOrderMenuViewModel.MobileOrderMenuEvent> menuEvents = getViewModel().getMenuEvents();
        ViewModelExtKt.a(this, menuEvents);
        menuEvents.observe(this, new MobileOrderMenuFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderMenuViewModel.MobileOrderMenuEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment$onViewCreated$$inlined$reObserve$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m229invoke((MobileOrderMenuViewModel.MobileOrderMenuEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m229invoke(MobileOrderMenuViewModel.MobileOrderMenuEvent mobileOrderMenuEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderMenuEvent);
            }
        }));
        View view2 = getView();
        y itemAnimator = getRecyclerView().getItemAnimator();
        y yVar = itemAnimator instanceof y ? itemAnimator : null;
        if (yVar != null) {
            yVar.setSupportsChangeAnimations(false);
        }
        this.specialEventHourCTAContainer = view2 != null ? view2.findViewById(R.id.opp_dine_special_event_cta_container) : null;
        Button button = view2 != null ? (Button) view2.findViewById(R.id.special_event_continue_cta) : null;
        this.specialEventHourLinkBtn = view2 != null ? (Button) view2.findViewById(R.id.special_event_secondary_cta) : null;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    MobileOrderMenuFragment.onViewCreated$lambda$1(this.a, view3);
                }
            });
        }
        getMenuTabsView().setMenuTabsListener(this);
        getMenuTabsView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuFragment.onViewCreated.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (MobileOrderMenuFragment.this.getMenuTabsView().getMeasuredHeight() > 0) {
                    MobileOrderMenuFragment.this.getMenuTabsView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    MobileOrderMenuFragment mobileOrderMenuFragment = MobileOrderMenuFragment.this;
                    int measuredHeight = MobileOrderMenuFragment.this.getMenuTabsView().getMeasuredHeight();
                    Context contextRequireContext = MobileOrderMenuFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    mobileOrderMenuFragment.linearSmoothScroller = new MenuLinearSmoothScroller(measuredHeight, contextRequireContext);
                }
            }
        });
        getViewModel().startMenuWithRefreshCheck(false);
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.enableConfirmPanel();
        }
        enableScreenNavigationActions();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseFragment
    public void prepareToShowLoader() {
        super.prepareToShowLoader();
        MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
        if (menuViewAdapter != null) {
            menuViewAdapter.showLoader();
        }
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactoryMenu(@NotNull k<MobileOrderMenuViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactoryMenu = kVar;
    }

    public final void setupRecycler() {
        getRecyclerView().setAdapter(this.menuViewAdapter);
        this.menuListLinearLayoutManager = new LinearLayoutManager(getContext());
        getRecyclerView().setLayoutManager(this.menuListLinearLayoutManager);
        MenuViewAdapter menuViewAdapter = this.menuViewAdapter;
        if (menuViewAdapter != null) {
            this.thresholdDetectionListener = new MenuOnThresholdDetectedListener(menuViewAdapter, this);
        }
        LinearLayoutManager linearLayoutManager = this.menuListLinearLayoutManager;
        MenuOnThresholdDetectedListener menuOnThresholdDetectedListener = this.thresholdDetectionListener;
        if (linearLayoutManager != null && menuOnThresholdDetectedListener != null) {
            getRecyclerView().addOnScrollListener(new MenuOnScrollListener(linearLayoutManager, menuOnThresholdDetectedListener, 540.0f));
        }
        getRecyclerView().postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.presentation.e
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderMenuFragment.setupRecycler$lambda$1(this.a);
            }
        }, 100L);
    }
}
