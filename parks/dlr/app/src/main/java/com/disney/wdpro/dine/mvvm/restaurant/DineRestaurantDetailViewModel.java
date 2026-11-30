package com.disney.wdpro.dine.mvvm.restaurant;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.model.FinderItemUtils;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel;
import com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModelExtKt;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManagerImpl;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DineUtils;
import com.disney.wdpro.dine.util.FacilityFacetHelper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facilityui.manager.n;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.google.common.base.p;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  \u00012\u00020\u0001:\u0004¡\u0001 \u0001Bq\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J#\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020*2\u0006\u0010.\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020*H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010=\u001a\u00020<2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020C2\b\u0010B\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bI\u0010JJ\u0017\u0010O\u001a\u00020*2\u0006\u0010L\u001a\u00020KH\u0010¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020*2\u0006\u0010L\u001a\u00020KH\u0010¢\u0006\u0004\bP\u0010NJ\u0017\u0010T\u001a\u00020*2\u0006\u0010S\u001a\u00020RH\u0007¢\u0006\u0004\bT\u0010UJ\u001f\u0010X\u001a\u00020*2\u0006\u0010W\u001a\u00020V2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\bZ\u00100J\r\u0010[\u001a\u00020*¢\u0006\u0004\b[\u00109J\r\u0010\\\u001a\u00020*¢\u0006\u0004\b\\\u00109J\r\u0010]\u001a\u00020*¢\u0006\u0004\b]\u00109J\r\u0010^\u001a\u00020*¢\u0006\u0004\b^\u00109J\r\u0010_\u001a\u00020*¢\u0006\u0004\b_\u00109J\r\u0010`\u001a\u00020*¢\u0006\u0004\b`\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010eR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010gR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010hR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010iR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010jR\"\u0010l\u001a\u00020k8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR \u0010t\u001a\b\u0012\u0004\u0012\u00020s0r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001d\u0010}\u001a\u0004\u0018\u00010x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010~R+\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R+\u0010\u0086\u0001\u001a\u0004\u0018\u00010V8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R+\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0092\u0001\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0005\b\u0096\u0001\u0010,R'\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001e\u0010\u009e\u0001\u001a\t\u0012\u0004\u0012\u00020-0\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "dineFacilityManager", "Lcom/disney/wdpro/dine/util/FacilityFacetHelper;", "dineFacilityFacetHelper", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreatorOrchestrator", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;", "navigator", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "modifySessionProvider", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;Lcom/disney/wdpro/dine/util/FacilityFacetHelper;Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;Lcom/google/common/base/p;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "restaurantDetailModel", "Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "createFacilityModel", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;)Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "facets", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineFacilityFacetModel;", "mapToDineFacilityFacetModels", "(Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "product", "", "executeCreateDineOrder", "(Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;)V", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "status", "onCreateOrderFinished", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;)V", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;", TrackActions.SUCCESS, "createDineOrderSuccess", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;)V", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;", "handleConflictReservation", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;)V", "handleAgeVerificationFail", "()V", "", "eventThrowable", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getErrorMessage", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "", "getFacilityNameOrEmpty", "()Ljava/lang/String;", "facilityId", "", "isPrepaymentRequired", "(Ljava/lang/String;)Z", "Lro/x;", "getFacilityFinderItem", "()Lro/x;", "startFlow", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;)V", "Landroid/os/Bundle;", "bundle", "onSaveInstance$dine_ui_release", "(Landroid/os/Bundle;)V", "onSaveInstance", "onRestore$dine_ui_release", "onRestore", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager$ListMealPeriodRetrieveEvent;", "event", "onListMealPeriodRetrieveEvent", "(Lcom/disney/wdpro/dine/service/manager/DineFacilityManager$ListMealPeriodRetrieveEvent;)V", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultTimeModel", "onTimeSliderClick", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;)V", "logErrorAndNotifyErrorState", "onServiceErrorRetry", "onShowMap", "onViewMenu", "onLoginSuccess", "onWayFinding", "onViewAvailableOptionsSelected", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailResourceWrapper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "Lcom/disney/wdpro/dine/util/FacilityFacetHelper;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailNavigator;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;", "state", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;", "getState$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;", "setState$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;)V", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "stateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "getStateLiveData$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession$delegate", "Lkotlin/Lazy;", "getModifySession", "()Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;", "restaurantDetailModelWrapper", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;", "getRestaurantDetailModelWrapper$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;", "setRestaurantDetailModelWrapper$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;)V", "selectedResultTime", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "getSelectedResultTime$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "setSelectedResultTime$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;)V", "facilityModel", "Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "getFacilityModel$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "setFacilityModel$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;)V", "selectedProduct", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "getSelectedProduct$dine_ui_release", "()Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "setSelectedProduct$dine_ui_release", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createOrderRequestLiveData", "Landroidx/lifecycle/r0;", "getCreateOrderRequestLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "createOrderLiveData", "Landroidx/lifecycle/m0;", "Companion", "State", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineRestaurantDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineRestaurantDetailViewModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,359:1\n1586#2:360\n1661#2,3:361\n1586#2:364\n1661#2,3:365\n1#3:368\n*S KotlinDebug\n*F\n+ 1 DineRestaurantDetailViewModel.kt\ncom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel\n*L\n128#1:360\n128#1:361,3\n188#1:364\n188#1:365,3\n*E\n"})
public final class DineRestaurantDetailViewModel extends BaseViewModel {

    @NotNull
    private static final String KEY_RESTAURANT_DETAIL_MODEL = "KEY_RESTAURANT_DETAIL_MODEL";

    @NotNull
    private static final String KEY_SELECTED_RESULT_TIME = "KEY_SELECTED_RESULT_TIME";

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final BookingErrorMessageHandler bookingErrorMessageHandler;

    @NotNull
    private final m0<CreateOrderState> createOrderLiveData;

    @NotNull
    private final r0<CreateDineOrderModel> createOrderRequestLiveData;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final FacilityFacetHelper dineFacilityFacetHelper;

    @NotNull
    private final DineFacilityManager dineFacilityManager;

    @Nullable
    private FacilityModel facilityModel;

    /* JADX INFO: renamed from: modifySession$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modifySession;

    @NotNull
    private final RestaurantDetailNavigator navigator;

    @NotNull
    private final OrderCreatorOrchestrator orderCreatorOrchestrator;

    @NotNull
    private final RestaurantDetailResourceWrapper resourceWrapper;
    private RestaurantDetailModel restaurantDetailModel;

    @Nullable
    private RestaurantDetailModelWrapper restaurantDetailModelWrapper;

    @Nullable
    private ExplorerDiningProduct selectedProduct;

    @Nullable
    private SearchResultTimeModel selectedResultTime;

    @NotNull
    private State state;

    @NotNull
    private final SingleLiveEventMediator<RestaurantDetailState> stateLiveData;

    @NotNull
    private final n syncFacilityManager;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;", "", "<init>", "()V", "Starting", "Started", "LoginSuccess", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State$LoginSuccess;", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State$Started;", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State$Starting;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class State {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State$LoginSuccess;", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoginSuccess extends State {

            @NotNull
            public static final LoginSuccess INSTANCE = new LoginSuccess();

            private LoginSuccess() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State$Started;", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Started extends State {

            @NotNull
            public static final Started INSTANCE = new Started();

            private Started() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State$Starting;", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel$State;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Starting extends State {

            @NotNull
            public static final Starting INSTANCE = new Starting();

            private Starting() {
                super(null);
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DineRestaurantDetailViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull RestaurantDetailResourceWrapper restaurantDetailResourceWrapper, @NotNull x xVar, @NotNull DineFacilityManager dineFacilityManager, @NotNull FacilityFacetHelper facilityFacetHelper, @NotNull OrderCreatorOrchestrator orderCreatorOrchestrator, @NotNull RestaurantDetailNavigator restaurantDetailNavigator, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull n nVar, @NotNull BookingErrorMessageHandler bookingErrorMessageHandler, @NotNull final p<ModifySession.ModifySessionProvider> pVar) {
        super(stickyEventBus, null, 2, null);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(restaurantDetailResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(dineFacilityManager, "dineFacilityManager");
        Intrinsics.checkNotNullParameter(facilityFacetHelper, "dineFacilityFacetHelper");
        Intrinsics.checkNotNullParameter(orderCreatorOrchestrator, "orderCreatorOrchestrator");
        Intrinsics.checkNotNullParameter(restaurantDetailNavigator, "navigator");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(nVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "bookingErrorMessageHandler");
        Intrinsics.checkNotNullParameter(pVar, "modifySessionProvider");
        this.resourceWrapper = restaurantDetailResourceWrapper;
        this.time = xVar;
        this.dineFacilityManager = dineFacilityManager;
        this.dineFacilityFacetHelper = facilityFacetHelper;
        this.orderCreatorOrchestrator = orderCreatorOrchestrator;
        this.navigator = restaurantDetailNavigator;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.authenticationManager = fVar;
        this.syncFacilityManager = nVar;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        this.state = State.Starting.INSTANCE;
        SingleLiveEventMediator<RestaurantDetailState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.stateLiveData = singleLiveEventMediator;
        this.modifySession = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.a
            public final Object invoke() {
                return DineRestaurantDetailViewModel.modifySession_delegate$lambda$0(pVar);
            }
        });
        r0<CreateDineOrderModel> r0Var = new r0<>();
        this.createOrderRequestLiveData = r0Var;
        m0<CreateOrderState> m0VarC = com.disney.wdpro.commons.livedata.k.c(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.restaurant.b
            public final Object invoke(Object obj) {
                return DineRestaurantDetailViewModel.createOrderLiveData$lambda$0(this.a, (CreateDineOrderModel) obj);
            }
        });
        this.createOrderLiveData = m0VarC;
        singleLiveEventMediator.addSource(m0VarC, new DineRestaurantDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.restaurant.c
            public final Object invoke(Object obj) {
                return DineRestaurantDetailViewModel._init_$lambda$0(this.a, (CreateOrderState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(DineRestaurantDetailViewModel dineRestaurantDetailViewModel, CreateOrderState createOrderState) {
        dineRestaurantDetailViewModel.onCreateOrderFinished(createOrderState);
        return Unit.INSTANCE;
    }

    private final void createDineOrderSuccess(CreateOrderState.Success success) {
        this.navigator.toConfirm(success.getModel(), false);
        this.stateLiveData.setValue(RestaurantDetailState.CreateOrderSuccess.INSTANCE);
    }

    private final FacilityModel createFacilityModel(RestaurantDetailModel restaurantDetailModel) {
        String ancestorParkOrEmpty;
        String ancestorLandOrEmpty;
        String name = restaurantDetailModel.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String strY = restaurantDetailModel.getFinderItem().Y();
        Intrinsics.checkNotNullExpressionValue(strY, "getLargeImageUrl(...)");
        ro.x childFinderItem = restaurantDetailModel.getChildFinderItem();
        if (childFinderItem == null || (ancestorParkOrEmpty = FinderItemUtils.getAncestorParkOrEmpty(childFinderItem)) == null) {
            ancestorParkOrEmpty = FinderItemUtils.getAncestorParkOrEmpty(restaurantDetailModel.getFinderItem());
        }
        String str = ancestorParkOrEmpty;
        ro.x childFinderItem2 = restaurantDetailModel.getChildFinderItem();
        if (childFinderItem2 == null || (ancestorLandOrEmpty = FinderItemUtils.getAncestorLandOrEmpty(childFinderItem2)) == null) {
            ancestorLandOrEmpty = FinderItemUtils.getAncestorLandOrEmpty(restaurantDetailModel.getFinderItem());
        }
        String str2 = ancestorLandOrEmpty;
        String description = restaurantDetailModel.getFinderItem().getDescription();
        Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
        return new FacilityModel(name, str, str2, strY, description, this.dineFacilityFacetHelper.getDisplayPriceRange(restaurantDetailModel.getFinderItem()), this.dineFacilityFacetHelper.getDisplaySymbolPriceRange(restaurantDetailModel.getFinderItem()), this.dineFacilityFacetHelper.getDiningExperienceFacetString(restaurantDetailModel.getFinderItem()), this.dineFacilityFacetHelper.getCuisineTypesString(restaurantDetailModel.getFinderItem()), this.dineFacilityFacetHelper.getAddOnsFacet(restaurantDetailModel.getFinderItem()), this.dineFacilityFacetHelper.hasPriceRangeFacet(restaurantDetailModel.getFinderItem()), mapToDineFacilityFacetModels(this.dineFacilityFacetHelper.getAnnualDiscountFacets(restaurantDetailModel.getFinderItem())), mapToDineFacilityFacetModels(this.dineFacilityFacetHelper.getAccessibilityFacets(restaurantDetailModel.getFinderItem())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 createOrderLiveData$lambda$0(DineRestaurantDetailViewModel dineRestaurantDetailViewModel, CreateDineOrderModel createDineOrderModel) {
        OrderCreatorOrchestrator orderCreatorOrchestrator = dineRestaurantDetailViewModel.orderCreatorOrchestrator;
        Intrinsics.checkNotNull(createDineOrderModel);
        return orderCreatorOrchestrator.createOrder(createDineOrderModel);
    }

    private final void executeCreateDineOrder(ExplorerDiningProduct product) {
        ModifyFlowAddOnsModel addOnsModel;
        String id;
        RestaurantDetailModel restaurantDetailModel = this.restaurantDetailModel;
        RestaurantDetailModel restaurantDetailModel2 = null;
        if (restaurantDetailModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel = null;
        }
        String id2 = restaurantDetailModel.getFinderItem().getId();
        if (id2 != null && StringsKt.contains((CharSequence) id2, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            RestaurantDetailNavigator restaurantDetailNavigator = this.navigator;
            RestaurantDetailModel restaurantDetailModel3 = this.restaurantDetailModel;
            if (restaurantDetailModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel3 = null;
            }
            ro.x finderItem = restaurantDetailModel3.getFinderItem();
            RestaurantDetailModel restaurantDetailModel4 = this.restaurantDetailModel;
            if (restaurantDetailModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel4 = null;
            }
            if (restaurantDetailModel4.getChildFinderItem() != null) {
                RestaurantDetailModel restaurantDetailModel5 = this.restaurantDetailModel;
                if (restaurantDetailModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                    restaurantDetailModel5 = null;
                }
                id = restaurantDetailModel5.getFinderItem().getId();
            } else {
                id = null;
            }
            x xVar = this.time;
            RestaurantDetailModel restaurantDetailModel6 = this.restaurantDetailModel;
            if (restaurantDetailModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel6 = null;
            }
            Calendar selectedCalendar = restaurantDetailModel6.getSelectedCalendar();
            SearchResultTimeModel searchResultTimeModel = this.selectedResultTime;
            Intrinsics.checkNotNull(searchResultTimeModel);
            int hours = searchResultTimeModel.getHours();
            SearchResultTimeModel searchResultTimeModel2 = this.selectedResultTime;
            Intrinsics.checkNotNull(searchResultTimeModel2);
            Calendar calendarBuildDateTimeCalendar = TimeExtensionsUtil.buildDateTimeCalendar(xVar, selectedCalendar, hours, searchResultTimeModel2.getMinutes());
            RestaurantDetailModel restaurantDetailModel7 = this.restaurantDetailModel;
            if (restaurantDetailModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel7 = null;
            }
            int partySize = restaurantDetailModel7.getPartySize();
            RestaurantDetailModel restaurantDetailModel8 = this.restaurantDetailModel;
            if (restaurantDetailModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel8 = null;
            }
            String farthestReservationId = restaurantDetailModel8.getFarthestReservationId();
            RestaurantDetailModel restaurantDetailModel9 = this.restaurantDetailModel;
            if (restaurantDetailModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel9 = null;
            }
            boolean zIsPrepaymentRequired = isPrepaymentRequired(restaurantDetailModel9.getFinderItem().getId());
            RestaurantDetailModel restaurantDetailModel10 = this.restaurantDetailModel;
            if (restaurantDetailModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel10 = null;
            }
            String completionDeepLink = restaurantDetailModel10.getCompletionDeepLink();
            RestaurantDetailModel restaurantDetailModel11 = this.restaurantDetailModel;
            if (restaurantDetailModel11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel11 = null;
            }
            Boolean isSignLanguageRequested = restaurantDetailModel11.getIsSignLanguageRequested();
            RestaurantDetailModel restaurantDetailModel12 = this.restaurantDetailModel;
            if (restaurantDetailModel12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel12 = null;
            }
            Boolean isWheelchairRequested = restaurantDetailModel12.getIsWheelchairRequested();
            RestaurantDetailModel restaurantDetailModel13 = this.restaurantDetailModel;
            if (restaurantDetailModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            } else {
                restaurantDetailModel2 = restaurantDetailModel13;
            }
            restaurantDetailNavigator.toConfirm(new DineConfirmModel(null, finderItem, id, partySize, calendarBuildDateTimeCalendar, DineFacilityManagerImpl.MEAL_TYPE_DINNER, null, farthestReservationId, null, Boolean.valueOf(zIsPrepaymentRequired), null, completionDeepLink, isSignLanguageRequested, isWheelchairRequested, restaurantDetailModel2.getCategoryMap(), this.selectedProduct, 1345, null), false);
            return;
        }
        SearchResultTimeModel searchResultTimeModel3 = this.selectedResultTime;
        if (searchResultTimeModel3 != null) {
            RestaurantDetailModel restaurantDetailModel14 = this.restaurantDetailModel;
            if (restaurantDetailModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel14 = null;
            }
            ro.x finderItem2 = restaurantDetailModel14.getFinderItem();
            RestaurantDetailModel restaurantDetailModel15 = this.restaurantDetailModel;
            if (restaurantDetailModel15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel15 = null;
            }
            ro.x childFinderItem = restaurantDetailModel15.getChildFinderItem();
            RestaurantDetailModel restaurantDetailModel16 = this.restaurantDetailModel;
            if (restaurantDetailModel16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel16 = null;
            }
            int partySize2 = restaurantDetailModel16.getPartySize();
            x xVar2 = this.time;
            RestaurantDetailModel restaurantDetailModel17 = this.restaurantDetailModel;
            if (restaurantDetailModel17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel17 = null;
            }
            Calendar calendarBuildDateTimeCalendar2 = TimeExtensionsUtil.buildDateTimeCalendar(xVar2, restaurantDetailModel17.getSelectedCalendar(), searchResultTimeModel3.getHours(), searchResultTimeModel3.getMinutes());
            RestaurantDetailModel restaurantDetailModel18 = this.restaurantDetailModel;
            if (restaurantDetailModel18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel18 = null;
            }
            String farthestReservationId2 = restaurantDetailModel18.getFarthestReservationId();
            RestaurantDetailModel restaurantDetailModel19 = this.restaurantDetailModel;
            if (restaurantDetailModel19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel19 = null;
            }
            Calendar originalReservationDateTime = restaurantDetailModel19.getOriginalReservationDateTime();
            RestaurantDetailModel restaurantDetailModel20 = this.restaurantDetailModel;
            if (restaurantDetailModel20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel20 = null;
            }
            String originalConfirmationNumber = restaurantDetailModel20.getOriginalConfirmationNumber();
            RestaurantDetailModel restaurantDetailModel21 = this.restaurantDetailModel;
            if (restaurantDetailModel21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel21 = null;
            }
            Boolean isPrepaymentRequired = restaurantDetailModel21.getIsPrepaymentRequired();
            RestaurantDetailModel restaurantDetailModel22 = this.restaurantDetailModel;
            if (restaurantDetailModel22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel22 = null;
            }
            String completionDeepLink2 = restaurantDetailModel22.getCompletionDeepLink();
            RestaurantDetailModel restaurantDetailModel23 = this.restaurantDetailModel;
            if (restaurantDetailModel23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel23 = null;
            }
            Boolean isSignLanguageRequested2 = restaurantDetailModel23.getIsSignLanguageRequested();
            RestaurantDetailModel restaurantDetailModel24 = this.restaurantDetailModel;
            if (restaurantDetailModel24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel24 = null;
            }
            Boolean isWheelchairRequested2 = restaurantDetailModel24.getIsWheelchairRequested();
            RestaurantDetailModel restaurantDetailModel25 = this.restaurantDetailModel;
            if (restaurantDetailModel25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel25 = null;
            }
            CreateDineOrderModel createDineOrderModel = new CreateDineOrderModel(finderItem2, childFinderItem, partySize2, calendarBuildDateTimeCalendar2, searchResultTimeModel3, restaurantDetailModel25.getCategoryMap(), null, farthestReservationId2, originalReservationDateTime, null, originalConfirmationNumber, isPrepaymentRequired, completionDeepLink2, isSignLanguageRequested2, isWheelchairRequested2, product, null, 66112, null);
            if (!searchResultTimeModel3.getUnavailableAddOnIds().isEmpty()) {
                ModifySession modifySession = getModifySession();
                if (modifySession != null && (addOnsModel = modifySession.getAddOnsModel()) != null) {
                    addOnsModel.setUnavailableAddOns(searchResultTimeModel3.getUnavailableAddOnIds());
                }
                this.navigator.toNotSoFastScreen(createDineOrderModel);
                return;
            }
            if (!this.authenticationManager.isUserAuthenticated() || (product != null && !this.authenticationManager.getTrustLevel().isHigh())) {
                this.navigator.toLogIn();
                return;
            }
            this.createOrderRequestLiveData.setValue(createDineOrderModel);
            DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
            RestaurantDetailModel restaurantDetailModel26 = this.restaurantDetailModel;
            if (restaurantDetailModel26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            } else {
                restaurantDetailModel2 = restaurantDetailModel26;
            }
            dineAnalyticsHelper.trackActionRestaurantDetailsSelectBookTime(restaurantDetailModel2, searchResultTimeModel3.getFormattedTime());
        }
    }

    private final ErrorMessage getErrorMessage(Throwable eventThrowable) {
        if (eventThrowable != null) {
            BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
            BookingErrorMessageHandler.BookingFlow bookingFlow = BookingErrorMessageHandler.BookingFlow.NEW_BOOKING_CREATE_ORDER;
            SearchResultTimeModel searchResultTimeModel = this.selectedResultTime;
            ErrorMessage errorMessageProcessError$default = BookingErrorMessageHandler.processError$default(bookingErrorMessageHandler, eventThrowable, bookingFlow, searchResultTimeModel != null ? searchResultTimeModel.getFormattedTime() : null, null, 8, null);
            if (errorMessageProcessError$default != null) {
                return errorMessageProcessError$default;
            }
        }
        return BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_NEW_BOOKING_CREATE_ORDER_ERROR, null, null, 6, null);
    }

    static /* synthetic */ ErrorMessage getErrorMessage$default(DineRestaurantDetailViewModel dineRestaurantDetailViewModel, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        return dineRestaurantDetailViewModel.getErrorMessage(th);
    }

    private final ro.x getFacilityFinderItem() {
        RestaurantDetailModel restaurantDetailModel = this.restaurantDetailModel;
        RestaurantDetailModel restaurantDetailModel2 = null;
        if (restaurantDetailModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel = null;
        }
        if (Intrinsics.areEqual(restaurantDetailModel.getShowViewAvailableOptionsCTA(), Boolean.TRUE)) {
            RestaurantDetailModel restaurantDetailModel3 = this.restaurantDetailModel;
            if (restaurantDetailModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            } else {
                restaurantDetailModel2 = restaurantDetailModel3;
            }
            return restaurantDetailModel2.getFinderItem();
        }
        RestaurantDetailModel restaurantDetailModel4 = this.restaurantDetailModel;
        if (restaurantDetailModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel4 = null;
        }
        ro.x childFinderItem = restaurantDetailModel4.getChildFinderItem();
        if (childFinderItem != null) {
            return childFinderItem;
        }
        RestaurantDetailModel restaurantDetailModel5 = this.restaurantDetailModel;
        if (restaurantDetailModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
        } else {
            restaurantDetailModel2 = restaurantDetailModel5;
        }
        return restaurantDetailModel2.getFinderItem();
    }

    private final String getFacilityNameOrEmpty() {
        String name;
        FacilityModel facilityModel = this.facilityModel;
        return (facilityModel == null || (name = facilityModel.getName()) == null) ? "" : name;
    }

    private final ModifySession getModifySession() {
        return (ModifySession) this.modifySession.getValue();
    }

    private final void handleAgeVerificationFail() {
        this.navigator.toCallForAssistance();
    }

    private final void handleConflictReservation(CreateOrderState.ConflictReservation status) {
        this.navigator.toConflictResolution(status.getModel());
    }

    private final boolean isPrepaymentRequired(String facilityId) {
        Facility facility;
        if (facilityId == null) {
            return false;
        }
        n.e eVarJ = this.syncFacilityManager.j(facilityId);
        if (!eVarJ.isSuccess() || (facility = (Facility) eVarJ.getPayload()) == null) {
            return false;
        }
        return facility.isPrePaid();
    }

    private final List<DineFacilityFacetModel> mapToDineFacilityFacetModels(List<FacilityFacet> facets) {
        List<FacilityFacet> list = facets;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String value = ((FacilityFacet) it.next()).getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            arrayList.add(new DineFacilityFacetModel(value, 0, 2, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModifySession modifySession_delegate$lambda$0(p pVar) {
        ModifySession.ModifySessionProvider modifySessionProvider = (ModifySession.ModifySessionProvider) pVar.c();
        if (modifySessionProvider != null) {
            return modifySessionProvider.getModifySession();
        }
        return null;
    }

    private final void onCreateOrderFinished(CreateOrderState status) {
        if (status instanceof CreateOrderState.Success) {
            createDineOrderSuccess((CreateOrderState.Success) status);
        } else if (status instanceof CreateOrderState.ConflictReservation) {
            handleConflictReservation((CreateOrderState.ConflictReservation) status);
        } else if (status instanceof CreateOrderState.AgeVerificationFail) {
            handleAgeVerificationFail();
        } else if (status instanceof CreateOrderState.ExperienceConflict) {
            this.navigator.toExperienceTypeConflict(ConflictExperienceModelExtKt.toConflictExperienceModel((CreateOrderState.ExperienceConflict) status));
        } else if (!(status instanceof CreateOrderState.FetchProfileFail)) {
            logErrorAndNotifyErrorState(status);
        }
        this.stateLiveData.setValue(RestaurantDetailState.CreateOrderSuccess.INSTANCE);
    }

    @NotNull
    public final r0<CreateDineOrderModel> getCreateOrderRequestLiveData$dine_ui_release() {
        return this.createOrderRequestLiveData;
    }

    @Nullable
    /* JADX INFO: renamed from: getFacilityModel$dine_ui_release, reason: from getter */
    public final FacilityModel getFacilityModel() {
        return this.facilityModel;
    }

    @Nullable
    /* JADX INFO: renamed from: getRestaurantDetailModelWrapper$dine_ui_release, reason: from getter */
    public final RestaurantDetailModelWrapper getRestaurantDetailModelWrapper() {
        return this.restaurantDetailModelWrapper;
    }

    @Nullable
    /* JADX INFO: renamed from: getSelectedProduct$dine_ui_release, reason: from getter */
    public final ExplorerDiningProduct getSelectedProduct() {
        return this.selectedProduct;
    }

    @Nullable
    /* JADX INFO: renamed from: getSelectedResultTime$dine_ui_release, reason: from getter */
    public final SearchResultTimeModel getSelectedResultTime() {
        return this.selectedResultTime;
    }

    @NotNull
    /* JADX INFO: renamed from: getState$dine_ui_release, reason: from getter */
    public final State getState() {
        return this.state;
    }

    @NotNull
    public final SingleLiveEventMediator<RestaurantDetailState> getStateLiveData$dine_ui_release() {
        return this.stateLiveData;
    }

    public final void logErrorAndNotifyErrorState(@Nullable CreateOrderState status) {
        Objects.toString(status);
        RestaurantDetailModel restaurantDetailModel = null;
        ErrorMessage errorMessage$default = getErrorMessage$default(this, null, 1, null);
        if (status != null && (status instanceof CreateOrderState.CreateOrderFail)) {
            errorMessage$default = getErrorMessage(((CreateOrderState.CreateOrderFail) status).getThrowable());
        }
        this.stateLiveData.setValue(new RestaurantDetailState.ServiceError(errorMessage$default.getTitle(), errorMessage$default.getBody()));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String title = errorMessage$default.getTitle();
        String body = errorMessage$default.getBody();
        RestaurantDetailModel restaurantDetailModel2 = this.restaurantDetailModel;
        if (restaurantDetailModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel2 = null;
        }
        Calendar selectedCalendar = restaurantDetailModel2.getSelectedCalendar();
        RestaurantDetailModel restaurantDetailModel3 = this.restaurantDetailModel;
        if (restaurantDetailModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel3 = null;
        }
        DineTime selectedSearchTime = restaurantDetailModel3.getSelectedSearchTime();
        RestaurantDetailModel restaurantDetailModel4 = this.restaurantDetailModel;
        if (restaurantDetailModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
        } else {
            restaurantDetailModel = restaurantDetailModel4;
        }
        dineAnalyticsHelper.trackActionUserAlertForError(title, body, selectedCalendar, selectedSearchTime, restaurantDetailModel.getPartySize());
    }

    @Subscribe
    public final void onListMealPeriodRetrieveEvent(@NotNull DineFacilityManager.ListMealPeriodRetrieveEvent event) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(event, "event");
        RestaurantDetailModel restaurantDetailModel = null;
        if (event.isSuccess()) {
            List<MealPeriod> payload = event.getPayload();
            if (com.disney.wdpro.commons.utils.d.a(payload)) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                Intrinsics.checkNotNull(payload);
                List<MealPeriod> list = payload;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (MealPeriod mealPeriod : list) {
                    String mealType = mealPeriod.getMealType();
                    Intrinsics.checkNotNullExpressionValue(mealType, "getMealType(...)");
                    String experience = mealPeriod.getExperience();
                    Intrinsics.checkNotNullExpressionValue(experience, "getExperience(...)");
                    String mealPeriodPriceRange = DineUtils.getMealPeriodPriceRange(mealPeriod.getPrice());
                    Intrinsics.checkNotNullExpressionValue(mealPeriodPriceRange, "getMealPeriodPriceRange(...)");
                    RestaurantDetailResourceWrapper restaurantDetailResourceWrapper = this.resourceWrapper;
                    String startTime = mealPeriod.getStartTime();
                    Intrinsics.checkNotNullExpressionValue(startTime, "getStartTime(...)");
                    String endTime = mealPeriod.getEndTime();
                    Intrinsics.checkNotNullExpressionValue(endTime, "getEndTime(...)");
                    listEmptyList.add(new MealPeriodModel(mealType, restaurantDetailResourceWrapper.getFormattedMealPeriodSchedule(startTime, endTime), mealPeriodPriceRange, experience));
                }
            }
            List list2 = listEmptyList;
            RestaurantDetailModel restaurantDetailModel2 = this.restaurantDetailModel;
            if (restaurantDetailModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel2 = null;
            }
            FacilityModel facilityModelCreateFacilityModel = createFacilityModel(restaurantDetailModel2);
            this.facilityModel = facilityModelCreateFacilityModel;
            Intrinsics.checkNotNull(facilityModelCreateFacilityModel);
            RestaurantDetailModel restaurantDetailModel3 = this.restaurantDetailModel;
            if (restaurantDetailModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel3 = null;
            }
            ro.x finderItem = restaurantDetailModel3.getFinderItem();
            RestaurantDetailModel restaurantDetailModel4 = this.restaurantDetailModel;
            if (restaurantDetailModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel4 = null;
            }
            ro.x childFinderItem = restaurantDetailModel4.getChildFinderItem();
            RestaurantDetailModel restaurantDetailModel5 = this.restaurantDetailModel;
            if (restaurantDetailModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel5 = null;
            }
            Map<ExplorerDiningProduct, List<SearchResultTimeModel>> searchResultTimeMap = restaurantDetailModel5.getSearchResultTimeMap();
            RestaurantDetailModel restaurantDetailModel6 = this.restaurantDetailModel;
            if (restaurantDetailModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel6 = null;
            }
            List<SearchResultTimeModel> searchResultList = restaurantDetailModel6.getSearchResultList();
            RestaurantDetailModel restaurantDetailModel7 = this.restaurantDetailModel;
            if (restaurantDetailModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            } else {
                restaurantDetailModel = restaurantDetailModel7;
            }
            RestaurantDetailModelWrapper restaurantDetailModelWrapper = new RestaurantDetailModelWrapper(facilityModelCreateFacilityModel, finderItem, childFinderItem, list2, searchResultTimeMap, searchResultList, restaurantDetailModel.getShowViewAvailableOptionsCTA());
            this.restaurantDetailModelWrapper = restaurantDetailModelWrapper;
            SingleLiveEventMediator<RestaurantDetailState> singleLiveEventMediator = this.stateLiveData;
            Intrinsics.checkNotNull(restaurantDetailModelWrapper);
            singleLiveEventMediator.setValue(new RestaurantDetailState.DetailsLoaded(restaurantDetailModelWrapper));
            SearchResultTimeModel searchResultTimeModel = this.selectedResultTime;
            if (Intrinsics.areEqual(this.state, State.LoginSuccess.INSTANCE) && searchResultTimeModel != null) {
                onTimeSliderClick(searchResultTimeModel, this.selectedProduct);
            }
        } else {
            event.getThrowable();
            this.stateLiveData.setValue(RestaurantDetailState.DetailsLoadFailure.INSTANCE);
            if (this.restaurantDetailModel != null) {
                DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
                String genericError = this.resourceWrapper.getGenericError();
                RestaurantDetailModel restaurantDetailModel8 = this.restaurantDetailModel;
                if (restaurantDetailModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                    restaurantDetailModel8 = null;
                }
                Calendar selectedCalendar = restaurantDetailModel8.getSelectedCalendar();
                RestaurantDetailModel restaurantDetailModel9 = this.restaurantDetailModel;
                if (restaurantDetailModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                    restaurantDetailModel9 = null;
                }
                DineTime selectedSearchTime = restaurantDetailModel9.getSelectedSearchTime();
                RestaurantDetailModel restaurantDetailModel10 = this.restaurantDetailModel;
                if (restaurantDetailModel10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                } else {
                    restaurantDetailModel = restaurantDetailModel10;
                }
                dineAnalyticsHelper.trackActionUserAlertForError("", genericError, selectedCalendar, selectedSearchTime, restaurantDetailModel.getPartySize());
            }
        }
        this.state = State.Started.INSTANCE;
    }

    public final void onLoginSuccess() {
        this.state = State.LoginSuccess.INSTANCE;
        onServiceErrorRetry();
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onRestore$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onRestore$dine_ui_release(bundle);
        this.selectedResultTime = (SearchResultTimeModel) bundle.getParcelable(KEY_SELECTED_RESULT_TIME);
        Parcelable parcelable = bundle.getParcelable(KEY_RESTAURANT_DETAIL_MODEL);
        RestaurantDetailModel restaurantDetailModel = parcelable instanceof RestaurantDetailModel ? (RestaurantDetailModel) parcelable : null;
        if (restaurantDetailModel != null) {
            startFlow(restaurantDetailModel);
        }
    }

    @Override // com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel
    public void onSaveInstance$dine_ui_release(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onSaveInstance$dine_ui_release(bundle);
        bundle.putParcelable(KEY_SELECTED_RESULT_TIME, this.selectedResultTime);
        RestaurantDetailModel restaurantDetailModel = this.restaurantDetailModel;
        if (restaurantDetailModel != null) {
            if (restaurantDetailModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel = null;
            }
            bundle.putParcelable(KEY_RESTAURANT_DETAIL_MODEL, restaurantDetailModel);
        }
    }

    public final void onServiceErrorRetry() {
        SearchResultTimeModel searchResultTimeModel = this.selectedResultTime;
        if (searchResultTimeModel != null) {
            onTimeSliderClick(searchResultTimeModel, this.selectedProduct);
        }
    }

    public final void onShowMap() {
        RestaurantDetailModel restaurantDetailModel = null;
        this.dineAnalyticsHelper.trackActionRestaurantDetailsFindOnMap(null, null);
        RestaurantDetailNavigator restaurantDetailNavigator = this.navigator;
        RestaurantDetailModel restaurantDetailModel2 = this.restaurantDetailModel;
        if (restaurantDetailModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
        } else {
            restaurantDetailModel = restaurantDetailModel2;
        }
        restaurantDetailNavigator.toFindOnMap(restaurantDetailModel.getFinderItem());
    }

    public final void onTimeSliderClick(@NotNull SearchResultTimeModel searchResultTimeModel, @Nullable ExplorerDiningProduct product) {
        Intrinsics.checkNotNullParameter(searchResultTimeModel, "searchResultTimeModel");
        this.selectedResultTime = searchResultTimeModel;
        this.selectedProduct = product;
        this.stateLiveData.setValue(RestaurantDetailState.ResultTimeSelected.INSTANCE);
        executeCreateDineOrder(product);
    }

    public final void onViewAvailableOptionsSelected() {
        String id;
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        RestaurantDetailModel restaurantDetailModel = this.restaurantDetailModel;
        RestaurantDetailModel restaurantDetailModel2 = null;
        if (restaurantDetailModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel = null;
        }
        int partySize = restaurantDetailModel.getPartySize();
        RestaurantDetailModel restaurantDetailModel3 = this.restaurantDetailModel;
        if (restaurantDetailModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel3 = null;
        }
        Calendar selectedCalendar = restaurantDetailModel3.getSelectedCalendar();
        RestaurantDetailModel restaurantDetailModel4 = this.restaurantDetailModel;
        if (restaurantDetailModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel4 = null;
        }
        DineTime selectedSearchTime = restaurantDetailModel4.getSelectedSearchTime();
        RestaurantDetailModel restaurantDetailModel5 = this.restaurantDetailModel;
        if (restaurantDetailModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel5 = null;
        }
        ro.x finderItem = restaurantDetailModel5.getFinderItem();
        String name = finderItem != null ? finderItem.getName() : null;
        RestaurantDetailModel restaurantDetailModel6 = this.restaurantDetailModel;
        if (restaurantDetailModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel6 = null;
        }
        ro.x finderItem2 = restaurantDetailModel6.getFinderItem();
        DineAnalyticsHelper.trackActionViewAvailableOptions$default(dineAnalyticsHelper, partySize, selectedCalendar, selectedSearchTime, null, name, finderItem2 != null ? finderItem2.getId() : null, 0, DineAnalyticsHelper.DINE_SEARCH_DINE_PACKAGES_LINK_TYPE_PRIMARY_BUTTON, 72, null);
        x xVar = this.time;
        RestaurantDetailModel restaurantDetailModel7 = this.restaurantDetailModel;
        if (restaurantDetailModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel7 = null;
        }
        String serviceDateWithHyphenCalendar = TimeExtensionsUtil.formatServiceDateWithHyphenCalendar(xVar, restaurantDetailModel7.getSelectedCalendar());
        RestaurantDetailModel restaurantDetailModel8 = this.restaurantDetailModel;
        if (restaurantDetailModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel8 = null;
        }
        ro.x finderItem3 = restaurantDetailModel8.getFinderItem();
        if (finderItem3 == null || (id = finderItem3.getId()) == null) {
            return;
        }
        if (StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            RestaurantDetailNavigator restaurantDetailNavigator = this.navigator;
            RestaurantDetailModel restaurantDetailModel9 = this.restaurantDetailModel;
            if (restaurantDetailModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel9 = null;
            }
            String strValueOf = String.valueOf(restaurantDetailModel9.getPartySize());
            RestaurantDetailModel restaurantDetailModel10 = this.restaurantDetailModel;
            if (restaurantDetailModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            } else {
                restaurantDetailModel2 = restaurantDetailModel10;
            }
            restaurantDetailNavigator.toDinnerShowLanding(id, strValueOf, serviceDateWithHyphenCalendar, restaurantDetailModel2.getSelectedSearchTime());
            return;
        }
        RestaurantDetailNavigator restaurantDetailNavigator2 = this.navigator;
        RestaurantDetailModel restaurantDetailModel11 = this.restaurantDetailModel;
        if (restaurantDetailModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel11 = null;
        }
        String strValueOf2 = String.valueOf(restaurantDetailModel11.getPartySize());
        RestaurantDetailModel restaurantDetailModel12 = this.restaurantDetailModel;
        if (restaurantDetailModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
        } else {
            restaurantDetailModel2 = restaurantDetailModel12;
        }
        DineTime selectedSearchTime2 = restaurantDetailModel2.getSelectedSearchTime();
        Boolean bool = Boolean.FALSE;
        restaurantDetailNavigator2.toAvailableTimes(id, strValueOf2, serviceDateWithHyphenCalendar, selectedSearchTime2, bool, bool);
    }

    public final void onViewMenu() {
        this.stateLiveData.setValue(RestaurantDetailState.ShowMenuHeader.INSTANCE);
        RestaurantDetailNavigator restaurantDetailNavigator = this.navigator;
        String id = getFacilityFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        restaurantDetailNavigator.toViewMenu(new ViewMenuModel(id, getFacilityNameOrEmpty()));
        this.dineAnalyticsHelper.trackActionRestaurantDetailsViewMenu();
    }

    public final void onWayFinding() {
        RestaurantDetailNavigator restaurantDetailNavigator = this.navigator;
        RestaurantDetailModel restaurantDetailModel = this.restaurantDetailModel;
        if (restaurantDetailModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel = null;
        }
        String id = restaurantDetailModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        restaurantDetailNavigator.toWayFinding(id);
    }

    public final void setFacilityModel$dine_ui_release(@Nullable FacilityModel facilityModel) {
        this.facilityModel = facilityModel;
    }

    public final void setRestaurantDetailModelWrapper$dine_ui_release(@Nullable RestaurantDetailModelWrapper restaurantDetailModelWrapper) {
        this.restaurantDetailModelWrapper = restaurantDetailModelWrapper;
    }

    public final void setSelectedProduct$dine_ui_release(@Nullable ExplorerDiningProduct explorerDiningProduct) {
        this.selectedProduct = explorerDiningProduct;
    }

    public final void setSelectedResultTime$dine_ui_release(@Nullable SearchResultTimeModel searchResultTimeModel) {
        this.selectedResultTime = searchResultTimeModel;
    }

    public final void setState$dine_ui_release(@NotNull State state) {
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        this.state = state;
    }

    public final void startFlow(@NotNull RestaurantDetailModel restaurantDetailModel) {
        RestaurantDetailModelWrapper restaurantDetailModelWrapper;
        String id;
        Intrinsics.checkNotNullParameter(restaurantDetailModel, "restaurantDetailModel");
        if (Intrinsics.areEqual(this.state, State.Starting.INSTANCE)) {
            this.restaurantDetailModel = restaurantDetailModel;
            this.stateLiveData.setValue(RestaurantDetailState.InitialLoading.INSTANCE);
            restaurantDetailModel.setPrepaymentRequired(Boolean.valueOf(isPrepaymentRequired(restaurantDetailModel.getFinderItem().getId())));
            DineFacilityManager dineFacilityManager = this.dineFacilityManager;
            ro.x childFinderItem = restaurantDetailModel.getChildFinderItem();
            if (childFinderItem == null || (id = childFinderItem.getId()) == null) {
                id = restaurantDetailModel.getFinderItem().getId();
            }
            dineFacilityManager.retrieveMealPeriodsForDay(id, restaurantDetailModel.getSelectedCalendar());
        } else if (Intrinsics.areEqual(this.state, State.Started.INSTANCE) && (restaurantDetailModelWrapper = this.restaurantDetailModelWrapper) != null) {
            SingleLiveEventMediator<RestaurantDetailState> singleLiveEventMediator = this.stateLiveData;
            Intrinsics.checkNotNull(restaurantDetailModelWrapper);
            singleLiveEventMediator.setValue(new RestaurantDetailState.DetailsLoaded(restaurantDetailModelWrapper));
        }
        WalkUpSearchResultDA.Model walkUpSearchResult = restaurantDetailModel.getWalkUpSearchResult();
        if (walkUpSearchResult != null) {
            this.stateLiveData.setValue(new RestaurantDetailState.ShowWalkUpDetails(walkUpSearchResult));
        } else {
            this.dineAnalyticsHelper.trackStateRestaurantDetailsFromSearch(restaurantDetailModel);
        }
    }
}
