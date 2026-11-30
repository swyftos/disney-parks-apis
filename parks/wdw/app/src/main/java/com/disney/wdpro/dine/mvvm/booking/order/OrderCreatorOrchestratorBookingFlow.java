package com.disney.wdpro.dine.mvvm.booking.order;

import android.content.Context;
import androidx.lifecycle.m0;
import com.disney.wdpro.commons.livedata.a;
import com.disney.wdpro.commons.livedata.k;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.model.DineReservationItemPresenter;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.booking.order.OrderCreatorOrchestratorBookingFlow;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderWithConflictState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestratorExtKt;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmConflictingReservationModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManager;
import com.disney.wdpro.dine.service.manager.order.booking.BookingReservationStatus;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineConflictReservationItemExtKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.ProfileExtensionsKt;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningOrder;
import gp.q;
import gp.x;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/order/OrderCreatorOrchestratorBookingFlow;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManager;", "bookingReservationManager", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManager;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Landroid/content/Context;)V", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "model", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Success;", "status", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "onCreateOrderSuccess", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Success;)Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$ConflictReservation;", "onConflictReservation", "(Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$ConflictReservation;)Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "onCreateOrderSuccessWithConflicts", "(Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Success;Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "Landroidx/lifecycle/m0;", "createOrder", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)Landroidx/lifecycle/m0;", "createOrderWithConflicts", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManager;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Landroid/content/Context;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderCreatorOrchestratorBookingFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderCreatorOrchestratorBookingFlow.kt\ncom/disney/wdpro/dine/mvvm/booking/order/OrderCreatorOrchestratorBookingFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class OrderCreatorOrchestratorBookingFlow implements OrderCreatorOrchestrator {

    @NotNull
    private final BookingReservationManager bookingReservationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final ProfileManager profileManager;

    @Inject
    public OrderCreatorOrchestratorBookingFlow(@NotNull BookingReservationManager bookingReservationManager, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull DineConfiguration dineConfiguration, @NotNull DineCrashHelper dineCrashHelper, @NotNull ProfileManager profileManager, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(bookingReservationManager, "bookingReservationManager");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.bookingReservationManager = bookingReservationManager;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        this.dineConfiguration = dineConfiguration;
        this.dineCrashHelper = dineCrashHelper;
        this.profileManager = profileManager;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final CreateOrderState createOrder$lambda$0(OrderCreatorOrchestratorBookingFlow orderCreatorOrchestratorBookingFlow, CreateDineOrderModel createDineOrderModel, t tVar) throws NoWhenBranchMatchedException {
        if (!tVar.isSuccess()) {
            orderCreatorOrchestratorBookingFlow.dineCrashHelper.recordDineSearchBookingOrderErrorEvent(tVar.getThrowable(), createDineOrderModel, "createOrder", "OrderCreatorOrchestratorBookingFlow");
            return new CreateOrderState.CreateOrderFail(tVar.getThrowable());
        }
        BookingReservationStatus bookingReservationStatus = (BookingReservationStatus) tVar.getPayload();
        if (bookingReservationStatus instanceof BookingReservationStatus.Success) {
            return orderCreatorOrchestratorBookingFlow.onCreateOrderSuccess(createDineOrderModel, (BookingReservationStatus.Success) bookingReservationStatus);
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.ConflictReservation) {
            return orderCreatorOrchestratorBookingFlow.onConflictReservation((BookingReservationStatus.ConflictReservation) bookingReservationStatus);
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.FetchProfileFail) {
            return CreateOrderState.FetchProfileFail.INSTANCE;
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.AgeVerificationFail) {
            return CreateOrderState.AgeVerificationFail.INSTANCE;
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.FetchMealPeriodFail) {
            return CreateOrderState.FetchMealPeriodFail.INSTANCE;
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.CheckConflictFail) {
            return CreateOrderState.CheckConflictFail.INSTANCE;
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.CreateOrderFail) {
            return new CreateOrderState.CreateOrderFail(((BookingReservationStatus.CreateOrderFail) bookingReservationStatus).getThrowable());
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.Continue) {
            return CreateOrderState.Unknown.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreateOrderWithConflictState createOrderWithConflicts$lambda$0(OrderCreatorOrchestratorBookingFlow orderCreatorOrchestratorBookingFlow, ConflictResolutionModel conflictResolutionModel, t tVar) {
        if (!tVar.isSuccess()) {
            return CreateOrderWithConflictState.Unknown.INSTANCE;
        }
        BookingReservationStatus bookingReservationStatus = (BookingReservationStatus) tVar.getPayload();
        if (bookingReservationStatus instanceof BookingReservationStatus.Success) {
            return orderCreatorOrchestratorBookingFlow.onCreateOrderSuccessWithConflicts((BookingReservationStatus.Success) bookingReservationStatus, conflictResolutionModel);
        }
        if (bookingReservationStatus instanceof BookingReservationStatus.CreateOrderFail) {
            return new CreateOrderWithConflictState.CreateOrderFail(((BookingReservationStatus.CreateOrderFail) bookingReservationStatus).getThrowable());
        }
        return bookingReservationStatus instanceof BookingReservationStatus.FetchProfileFail ? CreateOrderWithConflictState.FetchProfileFail.INSTANCE : CreateOrderWithConflictState.Unknown.INSTANCE;
    }

    private final CreateOrderState onConflictReservation(BookingReservationStatus.ConflictReservation status) {
        CreateDineOrderModel createDineOrderModel = status.getCreateDineOrderModel();
        x finderItem = createDineOrderModel.getFinderItem();
        x childFinderItem = createDineOrderModel.getChildFinderItem();
        String selectedMealType = status.getSelectedMealType();
        Calendar selectedDateTime = createDineOrderModel.getSelectedDateTime();
        return new CreateOrderState.ConflictReservation(new ConflictResolutionModel(finderItem, childFinderItem, selectedMealType, createDineOrderModel.getPartySize(), status.getDineConflictReservationItem(), createDineOrderModel.getFarthestResortReservationId(), selectedDateTime, createDineOrderModel.getProduct(), this.dineConfiguration.getDiningAssistancePhoneNumber(), createDineOrderModel.getResultTimeModel(), createDineOrderModel.getIsPrepaymentRequired(), createDineOrderModel.getCompletionDeepLink(), createDineOrderModel.getIsSignLanguageRequested(), createDineOrderModel.getIsWheelchairRequested(), createDineOrderModel.getCategoryMap()));
    }

    private final CreateOrderState onCreateOrderSuccess(CreateDineOrderModel model, BookingReservationStatus.Success status) {
        CreateDineOrderModel createDineOrderModel = status.getCreateDineOrderModel();
        DiningOrder diningOrder = status.getDiningOrder();
        Calendar selectedDateTime = createDineOrderModel.getSelectedDateTime();
        x childFinderItem = status.getCreateDineOrderModel().getChildFinderItem();
        if (childFinderItem == null) {
            childFinderItem = status.getCreateDineOrderModel().getFinderItem();
        }
        x xVar = childFinderItem;
        String id = status.getCreateDineOrderModel().getChildFinderItem() != null ? status.getCreateDineOrderModel().getFinderItem().getId() : null;
        int partySize = createDineOrderModel.getPartySize();
        String mealPeriodMealType = status.getMealPeriodMealType();
        q selectedFilter = model.getSelectedFilter();
        return new CreateOrderState.Success(new DineConfirmModel(diningOrder, xVar, id, partySize, selectedDateTime, mealPeriodMealType, null, model.getFarthestResortReservationId(), selectedFilter, Boolean.valueOf(Intrinsics.areEqual(model.getIsPrepaymentRequired(), Boolean.TRUE) && !diningOrder.isDiningPlanEligible()), null, model.getCompletionDeepLink(), model.getIsSignLanguageRequested(), model.getIsWheelchairRequested(), model.getCategoryMap(), model.getProduct(), 1088, null));
    }

    private final CreateOrderWithConflictState onCreateOrderSuccessWithConflicts(BookingReservationStatus.Success status, ConflictResolutionModel conflictResolutionModel) {
        Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
        List<DineReservationItemPresenter> diningReservationsWithFacilities = conflictResolutionModel.getDineConflictReservationItem().getDiningReservationsWithFacilities();
        boolean z = false;
        DineReservationItemPresenter dineReservationItemPresenter = diningReservationsWithFacilities != null ? diningReservationsWithFacilities.get(0) : null;
        if (profile == null || dineReservationItemPresenter == null) {
            return CreateOrderWithConflictState.Unknown.INSTANCE;
        }
        DiningOrder diningOrder = status.getDiningOrder();
        x childFinderItem = status.getCreateDineOrderModel().getChildFinderItem();
        if (childFinderItem == null) {
            childFinderItem = status.getCreateDineOrderModel().getFinderItem();
        }
        x xVar = childFinderItem;
        String id = status.getCreateDineOrderModel().getChildFinderItem() != null ? status.getCreateDineOrderModel().getFinderItem().getId() : null;
        String mealType = conflictResolutionModel.getMealType();
        Calendar selectedDateCalendar = conflictResolutionModel.getSelectedDateCalendar();
        int partySize = conflictResolutionModel.getPartySize();
        DineConfirmConflictingReservationModel dineConflictReservation = OrderCreatorOrchestratorExtKt.toDineConflictReservation(dineReservationItemPresenter, this.dateTimeResourceWrapper, this.context);
        String farthestResortReservationId = conflictResolutionModel.getFarthestResortReservationId();
        if (Intrinsics.areEqual(conflictResolutionModel.getIsPrepaymentRequired(), Boolean.TRUE) && !status.getDiningOrder().isDiningPlanEligible()) {
            z = true;
        }
        return new CreateOrderWithConflictState.Success(new DineConfirmModel(diningOrder, xVar, id, partySize, selectedDateCalendar, mealType, dineConflictReservation, farthestResortReservationId, null, Boolean.valueOf(z), null, conflictResolutionModel.getCompletionDeepLink(), conflictResolutionModel.getIsSignLanguageRequested(), conflictResolutionModel.getIsWheelchairRequested(), conflictResolutionModel.getCategoryMap(), conflictResolutionModel.getProduct(), 1280, null));
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator
    @NotNull
    public m0<CreateOrderState> createOrder(@NotNull final CreateDineOrderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return k.b(new a(this.bookingReservationManager.createDineOrder(model)), new Function1() { // from class: kn.b
            public final Object invoke(Object obj) {
                return OrderCreatorOrchestratorBookingFlow.createOrder$lambda$0(this.a, model, (t) obj);
            }
        });
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator
    @NotNull
    public m0<CreateOrderWithConflictState> createOrderWithConflicts(@NotNull final ConflictResolutionModel conflictResolutionModel) {
        Intrinsics.checkNotNullParameter(conflictResolutionModel, "conflictResolutionModel");
        x finderItem = conflictResolutionModel.getFinderItem();
        x childFinderItem = conflictResolutionModel.getChildFinderItem();
        int partySize = conflictResolutionModel.getPartySize();
        Calendar selectedDateCalendar = conflictResolutionModel.getSelectedDateCalendar();
        SearchResultTimeModel resultTimeModel = conflictResolutionModel.getResultTimeModel();
        String farthestResortReservationId = conflictResolutionModel.getFarthestResortReservationId();
        return k.b(new a(this.bookingReservationManager.createDineOrderWithConflictingItem(new CreateDineOrderModel(finderItem, childFinderItem, partySize, selectedDateCalendar, resultTimeModel, conflictResolutionModel.getCategoryMap(), DineConflictReservationItemExtKt.getConfirmationNumberOrNull(conflictResolutionModel.getDineConflictReservationItem()), farthestResortReservationId, null, null, null, conflictResolutionModel.getIsPrepaymentRequired(), conflictResolutionModel.getCompletionDeepLink(), conflictResolutionModel.getIsSignLanguageRequested(), conflictResolutionModel.getIsWheelchairRequested(), conflictResolutionModel.getProduct(), null, 67328, null))), new Function1() { // from class: kn.a
            public final Object invoke(Object obj) {
                return OrderCreatorOrchestratorBookingFlow.createOrderWithConflicts$lambda$0(this.a, conflictResolutionModel, (t) obj);
            }
        });
    }
}
