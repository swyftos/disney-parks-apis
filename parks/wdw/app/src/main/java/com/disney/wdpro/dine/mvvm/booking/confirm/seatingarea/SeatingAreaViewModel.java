package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.livedata.k;
import com.disney.wdpro.dine.di.DineBookingModule;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSession;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaChartRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaRecyclerModelWrapper;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.adapter.SimpleTextRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.viewmodel.BaseViewModel;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.facility.dto.DscribeMediaDTO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.DiningOrderItem;
import com.squareup.otto.StickyEventBus;
import gp.x;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0004\u0083\u0001\u0086\u0001\u0018\u0000 \u0089\u00012\u00020\u00012\u00020\u0002:\u0002\u0089\u0001Bc\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J/\u0010)\u001a\u0004\u0018\u00010(2\b\u0010%\u001a\u0004\u0018\u00010 2\b\u0010&\u001a\u0004\u0018\u00010 2\b\u0010'\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u0004\u0018\u00010\"2\b\u0010/\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b0\u0010$J\u000f\u00102\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0002012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000201H\u0002¢\u0006\u0004\b6\u00103J!\u0010:\u001a\u0002012\b\u00108\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u00020 H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000201H\u0002¢\u0006\u0004\b<\u00103J\u0017\u0010>\u001a\u0002012\u0006\u00108\u001a\u00020=H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u0002012\u0006\u00108\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\u0002012\b\b\u0002\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u0013\u0010H\u001a\u000201*\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u0002012\u0006\u0010J\u001a\u00020 H\u0002¢\u0006\u0004\bK\u0010LJ\u0013\u0010N\u001a\b\u0012\u0004\u0012\u00020G0M¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u000201¢\u0006\u0004\bP\u00103J\u0017\u0010R\u001a\u0002012\u0006\u0010Q\u001a\u00020 H\u0016¢\u0006\u0004\bR\u0010LJ\u0017\u0010U\u001a\u0002012\b\u0010T\u001a\u0004\u0018\u00010S¢\u0006\u0004\bU\u0010VJ\u0019\u0010Y\u001a\u0002012\b\u00108\u001a\u0004\u0018\u000107H\u0001¢\u0006\u0004\bW\u0010XJ\r\u0010Z\u001a\u000201¢\u0006\u0004\bZ\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010[R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\\R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010]R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010^R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010_R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010`R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010aR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010bR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010cR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010k\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001d0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001d0M8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010OR&\u0010u\u001a\b\u0012\u0004\u0012\u00020t0n8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bu\u0010p\u0012\u0004\bx\u00103\u001a\u0004\bv\u0010wR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u0002070M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010rR \u0010|\u001a\b\u0012\u0004\u0012\u00020{0z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020G0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/BaseViewModel;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryDA$ActionListener;", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "confirmSessionProvider", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreator", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "seatingAreaWrapper", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/facilityui/manager/p;", "syncFacilityManager", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaNavigator;Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;)V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaRecyclerModelWrapper;", "buildSeatingAreaRecyclerModelWrapper", "(Lcom/disney/wdpro/facility/model/Facility;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaRecyclerModelWrapper;", "", "description", "Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "buildSeatingAreaDescriptionModel", "(Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/common/adapter/SimpleTextRecyclerModel;", "chartNote", "chartImageUrl", "chartContentDescription", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaChartRecyclerModel;", "buildSeatingChartRecyclerModel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaChartRecyclerModel;", "", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "buildSeatingCategoryRecyclerModels", "(Lcom/disney/wdpro/facility/model/Facility;)Ljava/util/List;", "disclaimerFooter", "buildSeatingAreaDisclaimerModel", "", "fetchData", "()V", "onFetchSeatingAreaDetails", "(Lcom/disney/wdpro/facility/model/Facility;)V", "executeCreateDineOrder", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "status", com.disney.wdpro.android.mdx.views.c.MESSAGE, "logErrorAndNotifyErrorState", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;Ljava/lang/String;)V", "handleAgeVerificationFail", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;", "handleConflictReservation", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ConflictReservation;)V", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;", "onCreateDineOrderSuccess", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$Success;)V", "", "isBookingServiceError", "showErrorBanner", "(Z)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "sendAsLiveData", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "categoryName", "trackActionSelectSeat", "(Ljava/lang/String;)V", "Landroidx/lifecycle/m0;", "getScreenActionsLiveData", "()Landroidx/lifecycle/m0;", "startFlow", "categoryId", "onCategorySelected", "", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "onCreateOrderFinished$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;)V", "onCreateOrderFinished", "trackSeatSelectState", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaNavigator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/ConfirmSessionProvider;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaWrapper;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultTimeModel", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "availableTime", "Ljava/lang/String;", "offerName", "Landroidx/lifecycle/r0;", "_recyclerModelWrapperLiveData", "Landroidx/lifecycle/r0;", "recyclerModelWrapperLiveData", "Landroidx/lifecycle/m0;", "getRecyclerModelWrapperLiveData", "Ljava/lang/Void;", "orderCreatorRequestLiveData", "getOrderCreatorRequestLiveData$dine_ui_release", "()Landroidx/lifecycle/r0;", "getOrderCreatorRequestLiveData$dine_ui_release$annotations", "orderCreatorLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaState;", "seatingAreaStateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "getSeatingAreaStateLiveData$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lcom/disney/wdpro/commons/livedata/b;", "screenActionsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "com/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel$errorBannerListener$1", "errorBannerListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel$errorBannerListener$1;", "com/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel$bookingServiceErrorBannerListener$1", "bookingServiceErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel$bookingServiceErrorBannerListener$1;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSeatingAreaViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeatingAreaViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n1#2:347\n296#3,2:348\n1915#3:350\n296#3,2:351\n1916#3:353\n*S KotlinDebug\n*F\n+ 1 SeatingAreaViewModel.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/SeatingAreaViewModel\n*L\n114#1:348,2\n175#1:350\n179#1:351,2\n175#1:353\n*E\n"})
public final class SeatingAreaViewModel extends BaseViewModel implements SeatingAreaCategoryDA.ActionListener {

    @NotNull
    public static final String ELIGIBLE = "Eligible";

    @NotNull
    public static final String EM_TAG_START_INDEX = "<em>";

    @NotNull
    public static final String NOTE_INDEX = "Note: ";

    @NotNull
    private final r0<SeatingAreaRecyclerModelWrapper> _recyclerModelWrapperLiveData;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Nullable
    private String availableTime;

    @NotNull
    private final BookingErrorMessageHandler bookingErrorMessageHandler;

    @NotNull
    private final SeatingAreaViewModel$bookingServiceErrorBannerListener$1 bookingServiceErrorBannerListener;

    @NotNull
    private final ConfirmSessionProvider confirmSessionProvider;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;
    private DineConfirmModel dineConfirmModel;

    @NotNull
    private final SeatingAreaViewModel$errorBannerListener$1 errorBannerListener;

    @NotNull
    private final SeatingAreaNavigator navigator;

    @NotNull
    private String offerName;

    @NotNull
    private final OrderCreatorOrchestrator orderCreator;

    @NotNull
    private final m0<CreateOrderState> orderCreatorLiveData;

    @NotNull
    private final r0<Void> orderCreatorRequestLiveData;

    @NotNull
    private final m0<SeatingAreaRecyclerModelWrapper> recyclerModelWrapperLiveData;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ScreenAction> screenActionsLiveData;

    @Nullable
    private SearchResultTimeModel searchResultTimeModel;

    @NotNull
    private final SingleLiveEventMediator<SeatingAreaState> seatingAreaStateLiveData;

    @NotNull
    private final SeatingAreaWrapper seatingAreaWrapper;

    @NotNull
    private final p syncFacilityManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaViewModel$errorBannerListener$1] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaViewModel$bookingServiceErrorBannerListener$1] */
    @Inject
    public SeatingAreaViewModel(@NotNull StickyEventBus stickyEventBus, @NotNull SeatingAreaNavigator seatingAreaNavigator, @NotNull ConfirmSessionProvider confirmSessionProvider, @NotNull OrderCreatorOrchestrator orderCreatorOrchestrator, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull SeatingAreaWrapper seatingAreaWrapper, @NotNull RemoteConfiguration remoteConfiguration, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull AuthenticationManager authenticationManager, @Named(DineBookingModule.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull p pVar, @NotNull BookingErrorMessageHandler bookingErrorMessageHandler) {
        super(stickyEventBus, null, 2, null);
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(seatingAreaNavigator, "navigator");
        Intrinsics.checkNotNullParameter(confirmSessionProvider, "confirmSessionProvider");
        Intrinsics.checkNotNullParameter(orderCreatorOrchestrator, "orderCreator");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(seatingAreaWrapper, "seatingAreaWrapper");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(pVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "bookingErrorMessageHandler");
        this.navigator = seatingAreaNavigator;
        this.confirmSessionProvider = confirmSessionProvider;
        this.orderCreator = orderCreatorOrchestrator;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.seatingAreaWrapper = seatingAreaWrapper;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.authenticationManager = authenticationManager;
        this.syncFacilityManager = pVar;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        this.offerName = "";
        r0<SeatingAreaRecyclerModelWrapper> r0Var = new r0<>();
        this._recyclerModelWrapperLiveData = r0Var;
        this.recyclerModelWrapperLiveData = r0Var;
        r0<Void> r0Var2 = new r0<>();
        this.orderCreatorRequestLiveData = r0Var2;
        m0<CreateOrderState> m0VarC = k.c(r0Var2, new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.c
            public final Object invoke(Object obj) {
                return SeatingAreaViewModel.orderCreatorLiveData$lambda$0(this.a, (Void) obj);
            }
        });
        this.orderCreatorLiveData = m0VarC;
        SingleLiveEventMediator<SeatingAreaState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.seatingAreaStateLiveData = singleLiveEventMediator;
        this.screenActionsLiveData = new com.disney.wdpro.commons.livedata.b<>();
        singleLiveEventMediator.addSource(m0VarC, new SeatingAreaViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.d
            public final Object invoke(Object obj) {
                return SeatingAreaViewModel._init_$lambda$0(this.a, (CreateOrderState) obj);
            }
        }));
        this.errorBannerListener = new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaViewModel$errorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
                this.this$0.navigator.exitFlow();
            }

            public void onErrorBannerRetry(String tag) {
            }
        };
        this.bookingServiceErrorBannerListener = new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaViewModel$bookingServiceErrorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                this.this$0.getSeatingAreaStateLiveData$dine_ui_release().setValue(SeatingAreaState.Loading.INSTANCE);
                this.this$0.executeCreateDineOrder();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(SeatingAreaViewModel seatingAreaViewModel, CreateOrderState createOrderState) {
        seatingAreaViewModel.onCreateOrderFinished$dine_ui_release(createOrderState);
        return Unit.INSTANCE;
    }

    private final SimpleTextRecyclerModel buildSeatingAreaDescriptionModel(String description) {
        if (description != null) {
            return new SimpleTextRecyclerModel(description, null, null, false, null, null, Integer.valueOf(R.dimen.margin_large), null, null, Integer.valueOf(R.style.sb_B2L), 446, null);
        }
        return null;
    }

    private final SimpleTextRecyclerModel buildSeatingAreaDisclaimerModel(String disclaimerFooter) {
        if (disclaimerFooter != null) {
            return new SimpleTextRecyclerModel(disclaimerFooter, null, null, false, null, null, Integer.valueOf(R.dimen.margin_large), null, null, Integer.valueOf(R.style.sb_C2G), 446, null);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    private final SeatingAreaRecyclerModelWrapper buildSeatingAreaRecyclerModelWrapper(Facility facility) {
        List listSplit$default;
        String str;
        String string;
        String str2;
        String str3;
        String strSubstring;
        String str4;
        int iIndexOf$default;
        List listSplit$default2;
        String str5;
        DscribeMediaDTO media;
        DscribeMediaDTO media2;
        Set<String> setKeySet;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        String strSubstring2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        Map<String, List<SearchResultTimeModel>> categoryMap = dineConfirmModel.getCategoryMap();
        this.offerName = String.valueOf((categoryMap == null || (setKeySet = categoryMap.keySet()) == null) ? null : (String) CollectionsKt.firstOrNull(setKeySet));
        Facility.SeatingChart seatingChart = facility.getSeatingChart();
        String description = seatingChart != null ? seatingChart.getDescription() : null;
        Facility.SeatingChart seatingChart2 = facility.getSeatingChart();
        String url = (seatingChart2 == null || (media2 = seatingChart2.getMedia()) == null) ? null : media2.getUrl();
        Facility.SeatingChart seatingChart3 = facility.getSeatingChart();
        String str6 = (seatingChart3 == null || (media = seatingChart3.getMedia()) == null) ? null : media.accessibility;
        if (description == null || description.length() == 0) {
            return new SeatingAreaRecyclerModelWrapper(null, buildSeatingChartRecyclerModel(null, url, str6), buildSeatingCategoryRecyclerModels(facility), null);
        }
        if (description == null || !StringsKt.contains$default(description, NOTE_INDEX, false, 2, (Object) null)) {
            if (description == null || (listSplit$default = StringsKt.split$default(description, new String[]{EM_TAG_START_INDEX}, false, 0, 6, (Object) null)) == null || (str = (String) listSplit$default.get(0)) == null) {
                str2 = null;
            } else {
                string = StringsKt.trim(str).toString();
                str2 = string;
            }
        } else if (description == null || (listSplit$default2 = StringsKt.split$default(description, new String[]{NOTE_INDEX}, false, 0, 6, (Object) null)) == null || (str5 = (String) listSplit$default2.get(0)) == null) {
            str2 = null;
        } else {
            string = StringsKt.trim(str5).toString();
            str2 = string;
        }
        if (description == null || !StringsKt.contains$default(description, EM_TAG_START_INDEX, false, 2, (Object) null) || description == null) {
            str3 = "substring(...)";
            strSubstring = null;
        } else {
            str3 = "substring(...)";
            strSubstring = description.substring(StringsKt.indexOf$default(description, EM_TAG_START_INDEX, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, str3);
        }
        if (description == null || !StringsKt.contains$default(description, NOTE_INDEX, false, 2, (Object) null)) {
            str4 = strSubstring;
        } else {
            if (description != null) {
                str4 = strSubstring;
                iIndexOf$default = StringsKt.indexOf$default(description, EM_TAG_START_INDEX, 0, false, 6, (Object) null);
            } else {
                str4 = strSubstring;
                iIndexOf$default = -1;
            }
            int iIndexOf$default2 = description != null ? StringsKt.indexOf$default(description, NOTE_INDEX, 0, false, 6, (Object) null) : -1;
            if (iIndexOf$default > iIndexOf$default2) {
                if (description != null) {
                    strSubstring2 = description.substring(iIndexOf$default2 + 6, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, str3);
                }
            } else if (description != null) {
                strSubstring2 = description.substring(iIndexOf$default2 + 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, str3);
            }
        }
        return new SeatingAreaRecyclerModelWrapper(buildSeatingAreaDescriptionModel(str2), buildSeatingChartRecyclerModel(strSubstring2, url, str6), buildSeatingCategoryRecyclerModels(facility), buildSeatingAreaDisclaimerModel(str4));
    }

    private final List<SeatingAreaCategoryRecyclerModel> buildSeatingCategoryRecyclerModels(Facility facility) {
        List<Facility.Category> categories;
        SearchResultTimeModel searchResultTimeModel;
        List<SearchResultTimeModel> list;
        Object next;
        Facility.SeatingChart seatingChart = facility.getSeatingChart();
        List pricingGroups = seatingChart != null ? seatingChart.getPricingGroups() : null;
        ArrayList arrayList = new ArrayList();
        Facility.SeatingChart seatingChart2 = facility.getSeatingChart();
        if (seatingChart2 != null && (categories = seatingChart2.getCategories()) != null) {
            for (Facility.Category category : categories) {
                String category2 = category.getCategory();
                Intrinsics.checkNotNullExpressionValue(category2, "getCategory(...)");
                boolean z = false;
                if (StringsKt.contains$default(category2, APCommerceConstants.BLANK_SPACE, false, 2, (Object) null)) {
                    String str = this.offerName;
                    String strSubstring = str.substring(str.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String category3 = category.getCategory();
                    Intrinsics.checkNotNullExpressionValue(category3, "getCategory(...)");
                    String strReplace$default = StringsKt.replace$default(str, strSubstring, (String) new Regex("\\s").split(category3, 0).get(1), false, 4, (Object) null);
                    DineConfirmModel dineConfirmModel = this.dineConfirmModel;
                    if (dineConfirmModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
                        dineConfirmModel = null;
                    }
                    Map<String, List<SearchResultTimeModel>> categoryMap = dineConfirmModel.getCategoryMap();
                    if (categoryMap == null || (list = categoryMap.get(strReplace$default)) == null) {
                        searchResultTimeModel = null;
                    } else {
                        Iterator<T> it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((SearchResultTimeModel) next).getFormattedTime(), this.availableTime));
                        searchResultTimeModel = (SearchResultTimeModel) next;
                    }
                    boolean z2 = searchResultTimeModel != null;
                    String category4 = category.getCategory();
                    Intrinsics.checkNotNullExpressionValue(category4, "getCategory(...)");
                    Map prices = category.getPrices();
                    String eligibility = category.getEligibility();
                    if (eligibility != null && StringsKt.equals(eligibility, ELIGIBLE, true)) {
                        z = true;
                    }
                    arrayList.add(new SeatingAreaCategoryRecyclerModel(category4, pricingGroups, prices, z2, z, category.getTooltip()));
                }
            }
        }
        CollectionsKt.sortWith(arrayList, new SeatingAreaCategoryComparator());
        return arrayList;
    }

    private final SeatingAreaChartRecyclerModel buildSeatingChartRecyclerModel(String chartNote, String chartImageUrl, String chartContentDescription) {
        if (chartImageUrl != null) {
            return new SeatingAreaChartRecyclerModel(chartNote, chartImageUrl, chartContentDescription);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeCreateDineOrder() {
        if (!this.authenticationManager.isUserAuthenticated() || !this.authenticationManager.getTrustLevel().isHigh()) {
            this.navigator.toLogIn();
        } else {
            this.seatingAreaStateLiveData.setValue(SeatingAreaState.Loading.INSTANCE);
            this.orderCreatorRequestLiveData.setValue((Object) null);
        }
    }

    private final void fetchData() {
        p pVar = this.syncFacilityManager;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        p.e eVarB = pVar.b(dineConfirmModel.getFinderItem().getId());
        if (eVarB.isSuccess()) {
            onFetchSeatingAreaDetails((Facility) eVarB.getPayload());
        } else {
            this.seatingAreaStateLiveData.setValue(SeatingAreaState.FetchSeatingAreaDetailsFail.INSTANCE);
            showErrorBanner$default(this, false, 1, null);
        }
    }

    public static /* synthetic */ void getOrderCreatorRequestLiveData$dine_ui_release$annotations() {
    }

    private final void handleAgeVerificationFail() {
        this.navigator.toCallForAssistance();
    }

    private final void handleConflictReservation(CreateOrderState.ConflictReservation status) {
        this.navigator.toConflictResolution(status.getModel());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    private final void logErrorAndNotifyErrorState(CreateOrderState status, String message) {
        ErrorMessage message$default;
        BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
        BookingApiErrorType bookingApiErrorType = BookingApiErrorType.UNKNOWN_DINNER_SHOW_CREATE_ORDER_ERROR;
        ErrorMessage message$default2 = BookingErrorMessageHandler.getMessage$default(bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null);
        this.seatingAreaStateLiveData.setValue(new SeatingAreaState.ServiceError(message$default2.getTitle(), message$default2.getBody()));
        if (status == null || !(status instanceof CreateOrderState.CreateOrderFail)) {
            showErrorBanner(true);
            return;
        }
        Throwable throwable = ((CreateOrderState.CreateOrderFail) status).getThrowable();
        DineConfirmModel dineConfirmModel = null;
        if (throwable != null) {
            BookingErrorMessageHandler bookingErrorMessageHandler2 = this.bookingErrorMessageHandler;
            BookingErrorMessageHandler.BookingFlow bookingFlow = BookingErrorMessageHandler.BookingFlow.DINNER_SHOW_CREATE_ORDER;
            SearchResultTimeModel searchResultTimeModel = this.searchResultTimeModel;
            message$default = BookingErrorMessageHandler.processError$default(bookingErrorMessageHandler2, throwable, bookingFlow, searchResultTimeModel != null ? searchResultTimeModel.getFormattedTime() : null, null, 8, null);
            if (message$default == null) {
                message$default = BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null);
            }
        } else {
            message$default = BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, bookingApiErrorType, null, null, 6, null);
        }
        sendAsLiveData(new ScreenAction.ErrorBannerShow(message$default.getTitle(), message$default.getBody(), false, this.errorBannerListener, false, 16, null));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String title = message$default.getTitle();
        String body = message$default.getBody();
        DineConfirmModel dineConfirmModel2 = this.dineConfirmModel;
        if (dineConfirmModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel2 = null;
        }
        Calendar selectedCalendar = dineConfirmModel2.getSelectedCalendar();
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        TimeIntervalDineTime timeIntervalDineTime = new TimeIntervalDineTime(dineConfirmModel3.getSelectedCalendar());
        DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel = dineConfirmModel4;
        }
        dineAnalyticsHelper.trackActionUserAlertForError(title, body, selectedCalendar, timeIntervalDineTime, dineConfirmModel.getPartySize());
    }

    private final void onCreateDineOrderSuccess(CreateOrderState.Success status) {
        DiningOrderItem item;
        this.seatingAreaStateLiveData.setValue(SeatingAreaState.CreateDineOrderSuccess.INSTANCE);
        ConfirmSession confirmSession = this.confirmSessionProvider.getConfirmSession();
        confirmSession.setDineConfirmModel(status.getModel());
        confirmSession.initAvailableAddOnMapAndProductPriceMap();
        DiningOrder diningOrder = status.getModel().getDiningOrder();
        if (diningOrder != null && (item = diningOrder.getItem()) != null && item.getHasDiningAddOnProducts() && this.appVersionUtils.b(RemoteConfigurationKt.getAsString(this.remoteConfiguration, "minAppDineReservationsEnableAddOns"), false)) {
            this.navigator.toAddOns();
        } else if (Intrinsics.areEqual(status.getModel().getIsPrepaymentRequired(), Boolean.TRUE)) {
            this.navigator.toPartyMix();
        } else {
            this.navigator.toConfirm();
        }
    }

    private final void onFetchSeatingAreaDetails(Facility facility) {
        if ((facility != null ? facility.getSeatingChart() : null) != null) {
            this.seatingAreaStateLiveData.setValue(SeatingAreaState.FetchSeatingAreaDetailsSuccess.INSTANCE);
            this._recyclerModelWrapperLiveData.setValue(buildSeatingAreaRecyclerModelWrapper(facility));
        } else {
            this.seatingAreaStateLiveData.setValue(SeatingAreaState.FetchSeatingAreaDetailsFail.INSTANCE);
            showErrorBanner$default(this, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 orderCreatorLiveData$lambda$0(SeatingAreaViewModel seatingAreaViewModel, Void r26) {
        OrderCreatorOrchestrator orderCreatorOrchestrator = seatingAreaViewModel.orderCreator;
        DineConfirmModel dineConfirmModel = seatingAreaViewModel.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        x finderItem = dineConfirmModel.getFinderItem();
        DineConfirmModel dineConfirmModel3 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        int partySize = dineConfirmModel3.getPartySize();
        DineConfirmModel dineConfirmModel4 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel4 = null;
        }
        Calendar selectedCalendar = dineConfirmModel4.getSelectedCalendar();
        SearchResultTimeModel searchResultTimeModel = seatingAreaViewModel.searchResultTimeModel;
        Intrinsics.checkNotNull(searchResultTimeModel);
        DineConfirmModel dineConfirmModel5 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel5 = null;
        }
        String farthestResortReservationId = dineConfirmModel5.getFarthestResortReservationId();
        DineConfirmModel dineConfirmModel6 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel6 = null;
        }
        Boolean isPrepaymentRequired = dineConfirmModel6.getIsPrepaymentRequired();
        DineConfirmModel dineConfirmModel7 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel7 = null;
        }
        String completionDeepLink = dineConfirmModel7.getCompletionDeepLink();
        DineConfirmModel dineConfirmModel8 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel8 = null;
        }
        Boolean isSignLanguageRequested = dineConfirmModel8.getIsSignLanguageRequested();
        DineConfirmModel dineConfirmModel9 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel9 = null;
        }
        Boolean isWheelchairRequested = dineConfirmModel9.getIsWheelchairRequested();
        DineConfirmModel dineConfirmModel10 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel10 = null;
        }
        Map<String, List<SearchResultTimeModel>> categoryMap = dineConfirmModel10.getCategoryMap();
        DineConfirmModel dineConfirmModel11 = seatingAreaViewModel.dineConfirmModel;
        if (dineConfirmModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel11;
        }
        return orderCreatorOrchestrator.createOrder(new CreateDineOrderModel(finderItem, null, partySize, selectedCalendar, searchResultTimeModel, categoryMap, null, farthestResortReservationId, null, null, null, isPrepaymentRequired, completionDeepLink, isSignLanguageRequested, isWheelchairRequested, dineConfirmModel2.getSelectedProduct(), null, 67392, null));
    }

    private final void sendAsLiveData(ScreenAction screenAction) {
        this.screenActionsLiveData.setValue(screenAction);
    }

    private final void showErrorBanner(boolean isBookingServiceError) {
        ErrorMessage message$default = BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_DINNER_SHOW_CREATE_ORDER_ERROR, null, null, 6, null);
        sendAsLiveData(new ScreenAction.ErrorBannerShow(message$default.getTitle(), message$default.getBody(), false, isBookingServiceError ? this.bookingServiceErrorBannerListener : this.errorBannerListener, false, 16, null));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String title = message$default.getTitle();
        String body = message$default.getBody();
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        Calendar selectedCalendar = dineConfirmModel.getSelectedCalendar();
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        TimeIntervalDineTime timeIntervalDineTime = new TimeIntervalDineTime(dineConfirmModel3.getSelectedCalendar());
        DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel4;
        }
        dineAnalyticsHelper.trackActionUserAlertForError(title, body, selectedCalendar, timeIntervalDineTime, dineConfirmModel2.getPartySize());
    }

    static /* synthetic */ void showErrorBanner$default(SeatingAreaViewModel seatingAreaViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        seatingAreaViewModel.showErrorBanner(z);
    }

    private final void trackActionSelectSeat(String categoryName) {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        String name = dineConfirmModel.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        String id = dineConfirmModel3.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel4;
        }
        dineAnalyticsHelper.trackActionSelectSeat(name, id, dineConfirmModel2.getPartySize(), categoryName);
    }

    @NotNull
    public final r0<Void> getOrderCreatorRequestLiveData$dine_ui_release() {
        return this.orderCreatorRequestLiveData;
    }

    @NotNull
    public final m0<SeatingAreaRecyclerModelWrapper> getRecyclerModelWrapperLiveData() {
        return this.recyclerModelWrapperLiveData;
    }

    @NotNull
    public final m0<ScreenAction> getScreenActionsLiveData() {
        return this.screenActionsLiveData;
    }

    @NotNull
    public final SingleLiveEventMediator<SeatingAreaState> getSeatingAreaStateLiveData$dine_ui_release() {
        return this.seatingAreaStateLiveData;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryDA.ActionListener
    public void onCategorySelected(@NotNull String categoryId) {
        List<SearchResultTimeModel> list;
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        String str = this.offerName;
        String strSubstring = str.substring(str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strReplace$default = StringsKt.replace$default(str, strSubstring, (String) new Regex("\\s").split(categoryId, 0).get(1), false, 4, (Object) null);
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        SearchResultTimeModel searchResultTimeModel = null;
        Object obj = null;
        searchResultTimeModel = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        Map<String, List<SearchResultTimeModel>> categoryMap = dineConfirmModel.getCategoryMap();
        if (categoryMap != null && (list = categoryMap.get(strReplace$default)) != null) {
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((SearchResultTimeModel) obj2).getFormattedTime(), this.availableTime)) {
                    obj = obj2;
                    break;
                }
            }
            searchResultTimeModel = (SearchResultTimeModel) obj;
        }
        this.searchResultTimeModel = searchResultTimeModel;
        executeCreateDineOrder();
        trackActionSelectSeat(categoryId);
    }

    public final void onCreateOrderFinished$dine_ui_release(@Nullable CreateOrderState status) {
        if (status instanceof CreateOrderState.Success) {
            onCreateDineOrderSuccess((CreateOrderState.Success) status);
        } else if (status instanceof CreateOrderState.ConflictReservation) {
            handleConflictReservation((CreateOrderState.ConflictReservation) status);
        } else if (status instanceof CreateOrderState.AgeVerificationFail) {
            handleAgeVerificationFail();
        } else if (!(status instanceof CreateOrderState.FetchProfileFail)) {
            logErrorAndNotifyErrorState(status, "Failure on create order: " + status);
        }
        this.dineAnalyticsHelper.endTimeTrackingAction();
    }

    public final void onLoginResult(@Nullable Integer resultCode) {
        if (resultCode != null && resultCode.intValue() == -1) {
            executeCreateDineOrder();
        } else {
            this.seatingAreaStateLiveData.setValue(SeatingAreaState.FetchSeatingAreaDetailsFail.INSTANCE);
            showErrorBanner$default(this, false, 1, null);
        }
    }

    public final void startFlow() {
        this.dineConfirmModel = this.confirmSessionProvider.getConfirmSession().getDineConfirmModel();
        SimpleDateFormat timeFormatter = this.seatingAreaWrapper.getTimeFormatter();
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        this.availableTime = timeFormatter.format(dineConfirmModel.getSelectedCalendar().getTime());
        if (this.seatingAreaStateLiveData.getValue() == null) {
            this.seatingAreaStateLiveData.setValue(SeatingAreaState.Loading.INSTANCE);
            fetchData();
        }
    }

    public final void trackSeatSelectState() {
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        DineConfirmModel dineConfirmModel = this.dineConfirmModel;
        DineConfirmModel dineConfirmModel2 = null;
        if (dineConfirmModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel = null;
        }
        String name = dineConfirmModel.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        DineConfirmModel dineConfirmModel3 = this.dineConfirmModel;
        if (dineConfirmModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel3 = null;
        }
        String id = dineConfirmModel3.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        DineConfirmModel dineConfirmModel4 = this.dineConfirmModel;
        if (dineConfirmModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
            dineConfirmModel4 = null;
        }
        int partySize = dineConfirmModel4.getPartySize();
        DineConfirmModel dineConfirmModel5 = this.dineConfirmModel;
        if (dineConfirmModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineConfirmModel");
        } else {
            dineConfirmModel2 = dineConfirmModel5;
        }
        dineAnalyticsHelper.trackStateSelectSeat(name, id, dineConfirmModel2.getSelectedCalendar(), partySize);
    }
}
