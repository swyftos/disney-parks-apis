package com.disney.wdpro.dine.mvvm.modify.order;

import android.content.Context;
import androidx.lifecycle.m0;
import com.disney.wdpro.commons.livedata.a;
import com.disney.wdpro.commons.livedata.k;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.model.DineReservationItemPresenter;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderWithConflictState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestratorExtKt;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmConflictingReservationModel;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.modify.order.OrderCreatorOrchestratorModifyFlow;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManager;
import com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationStatus;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.resource.DineDateTimeResourceWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineConflictReservationItemExtKt;
import com.disney.wdpro.service.model.dining.DiningOrder;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a2\u0006\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/order/OrderCreatorOrchestratorModifyFlow;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/mvvm/modify/order/ExperienceConflictOrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManager;", "modifyReservationManager", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "dateTimeResourceWrapper", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "dineCrashHelper", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManager;Lcom/disney/wdpro/dine/host/DineConfiguration;Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;Lcom/disney/wdpro/dine/util/DineCrashHelper;Landroid/content/Context;)V", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$Success;", "status", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "onCreateOrderSuccessWithConflicts", "(Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$Success;Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "onCreateOrderSuccessWithExperienceConflict", "(Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus$Success;)Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "model", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "createOrder", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)Landroidx/lifecycle/m0;", "createOrderWithConflicts", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Landroidx/lifecycle/m0;", "createDineOrderModel", "createOrderWithExperienceConflict", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManager;", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "Lcom/disney/wdpro/dine/util/resource/DineDateTimeResourceWrapper;", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "Landroid/content/Context;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderCreatorOrchestratorModifyFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderCreatorOrchestratorModifyFlow.kt\ncom/disney/wdpro/dine/mvvm/modify/order/OrderCreatorOrchestratorModifyFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
public final class OrderCreatorOrchestratorModifyFlow implements OrderCreatorOrchestrator, ExperienceConflictOrderCreatorOrchestrator {

    @NotNull
    private final Context context;

    @NotNull
    private final DineDateTimeResourceWrapper dateTimeResourceWrapper;

    @NotNull
    private final DineConfiguration dineConfiguration;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final ModifyReservationManager modifyReservationManager;

    @Inject
    public OrderCreatorOrchestratorModifyFlow(@NotNull ModifyReservationManager modifyReservationManager, @NotNull DineConfiguration dineConfiguration, @NotNull DineDateTimeResourceWrapper dineDateTimeResourceWrapper, @NotNull DineCrashHelper dineCrashHelper, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(modifyReservationManager, "modifyReservationManager");
        Intrinsics.checkNotNullParameter(dineConfiguration, "dineConfiguration");
        Intrinsics.checkNotNullParameter(dineDateTimeResourceWrapper, "dateTimeResourceWrapper");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.modifyReservationManager = modifyReservationManager;
        this.dineConfiguration = dineConfiguration;
        this.dateTimeResourceWrapper = dineDateTimeResourceWrapper;
        this.dineCrashHelper = dineCrashHelper;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final CreateOrderState createOrder$lambda$0(CreateDineOrderModel createDineOrderModel, OrderCreatorOrchestratorModifyFlow orderCreatorOrchestratorModifyFlow, t tVar) throws NoWhenBranchMatchedException {
        if (tVar != null) {
            if (tVar.isSuccess()) {
                ModifyReservationStatus modifyReservationStatus = (ModifyReservationStatus) tVar.getPayload();
                if (modifyReservationStatus instanceof ModifyReservationStatus.Success) {
                    ModifyReservationStatus.Success success = (ModifyReservationStatus.Success) modifyReservationStatus;
                    CreateDineOrderModel model = success.getModel();
                    return new CreateOrderState.Success(new DineConfirmModel(success.getDiningOrder(), success.getModel().getFinderItem(), success.getModel().getChildFinderItem() != null ? success.getModel().getFinderItem().getId() : null, model.getPartySize(), model.getSelectedDateTime(), success.getSelectedMealType(), null, createDineOrderModel.getFarthestResortReservationId(), null, Boolean.valueOf(Intrinsics.areEqual(createDineOrderModel.getIsPrepaymentRequired(), Boolean.TRUE) && !success.getDiningOrder().isDiningPlanEligible()), null, createDineOrderModel.getCompletionDeepLink(), createDineOrderModel.getIsSignLanguageRequested(), createDineOrderModel.getIsWheelchairRequested(), null, createDineOrderModel.getProduct(), 17728, null));
                }
                if (modifyReservationStatus instanceof ModifyReservationStatus.ConflictReservation) {
                    ModifyReservationStatus.ConflictReservation conflictReservation = (ModifyReservationStatus.ConflictReservation) modifyReservationStatus;
                    return new CreateOrderState.ConflictReservation(new ConflictResolutionModel(conflictReservation.getModel().getFinderItem(), conflictReservation.getModel().getChildFinderItem(), conflictReservation.getSelectedMealType(), createDineOrderModel.getPartySize(), conflictReservation.getDineConflictReservationItem(), null, createDineOrderModel.getSelectedDateTime(), conflictReservation.getModel().getProduct(), orderCreatorOrchestratorModifyFlow.dineConfiguration.getDiningAssistancePhoneNumber(), createDineOrderModel.getResultTimeModel(), conflictReservation.getModel().getIsPrepaymentRequired(), conflictReservation.getModel().getCompletionDeepLink(), conflictReservation.getModel().getIsSignLanguageRequested(), conflictReservation.getModel().getIsWheelchairRequested(), null, 16416, null));
                }
                if (modifyReservationStatus instanceof ModifyReservationStatus.ExperienceConflict) {
                    ModifyReservationStatus.ExperienceConflict experienceConflict = (ModifyReservationStatus.ExperienceConflict) modifyReservationStatus;
                    CreateDineOrderModel createDineOrderModel2 = experienceConflict.getCreateDineOrderModel();
                    boolean hasConflict = experienceConflict.getHasConflict();
                    return new CreateOrderState.ExperienceConflict(experienceConflict.getOriginalExperienceType(), experienceConflict.getNewExperienceType(), hasConflict, createDineOrderModel2, hasConflict ? new ConflictResolutionModel(createDineOrderModel2.getFinderItem(), createDineOrderModel2.getChildFinderItem(), experienceConflict.getSelectedMealType(), createDineOrderModel2.getPartySize(), experienceConflict.getDineConflictReservationItem(), null, createDineOrderModel2.getSelectedDateTime(), createDineOrderModel2.getProduct(), orderCreatorOrchestratorModifyFlow.dineConfiguration.getDiningAssistancePhoneNumber(), createDineOrderModel2.getResultTimeModel(), createDineOrderModel2.getIsPrepaymentRequired(), createDineOrderModel2.getCompletionDeepLink(), createDineOrderModel2.getIsSignLanguageRequested(), createDineOrderModel2.getIsWheelchairRequested(), null, 16416, null) : null);
                }
                if (modifyReservationStatus instanceof ModifyReservationStatus.CheckConflictFail) {
                    return CreateOrderState.CheckConflictFail.INSTANCE;
                }
                if (modifyReservationStatus instanceof ModifyReservationStatus.CreateOrderFail) {
                    return new CreateOrderState.CreateOrderFail(((ModifyReservationStatus.CreateOrderFail) modifyReservationStatus).getThrowable());
                }
                if (modifyReservationStatus instanceof ModifyReservationStatus.FetchMealPeriodFail) {
                    return CreateOrderState.FetchMealPeriodFail.INSTANCE;
                }
                if (modifyReservationStatus instanceof ModifyReservationStatus.Continue) {
                    return CreateOrderState.Unknown.INSTANCE;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        orderCreatorOrchestratorModifyFlow.dineCrashHelper.recordDineSearchBookingOrderErrorEvent(tVar != null ? tVar.getThrowable() : null, createDineOrderModel, "createOrder", "OrderCreatorOrchestratorBookingFlow");
        return new CreateOrderState.CreateOrderFail(tVar != null ? tVar.getThrowable() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreateOrderWithConflictState createOrderWithConflicts$lambda$0(OrderCreatorOrchestratorModifyFlow orderCreatorOrchestratorModifyFlow, ConflictResolutionModel conflictResolutionModel, t tVar) {
        if (!tVar.isSuccess()) {
            return new CreateOrderWithConflictState.CreateOrderFail(tVar.getThrowable());
        }
        ModifyReservationStatus modifyReservationStatus = (ModifyReservationStatus) tVar.getPayload();
        if (modifyReservationStatus instanceof ModifyReservationStatus.Success) {
            return orderCreatorOrchestratorModifyFlow.onCreateOrderSuccessWithConflicts((ModifyReservationStatus.Success) modifyReservationStatus, conflictResolutionModel);
        }
        return modifyReservationStatus instanceof ModifyReservationStatus.CreateOrderFail ? new CreateOrderWithConflictState.CreateOrderFail(((ModifyReservationStatus.CreateOrderFail) modifyReservationStatus).getThrowable()) : CreateOrderWithConflictState.Unknown.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreateOrderWithConflictState createOrderWithExperienceConflict$lambda$0(OrderCreatorOrchestratorModifyFlow orderCreatorOrchestratorModifyFlow, t tVar) {
        if (!tVar.isSuccess()) {
            return new CreateOrderWithConflictState.CreateOrderFail(tVar.getThrowable());
        }
        ModifyReservationStatus modifyReservationStatus = (ModifyReservationStatus) tVar.getPayload();
        if (modifyReservationStatus instanceof ModifyReservationStatus.Success) {
            return orderCreatorOrchestratorModifyFlow.onCreateOrderSuccessWithExperienceConflict((ModifyReservationStatus.Success) modifyReservationStatus);
        }
        return modifyReservationStatus instanceof ModifyReservationStatus.CreateOrderFail ? new CreateOrderWithConflictState.CreateOrderFail(((ModifyReservationStatus.CreateOrderFail) modifyReservationStatus).getThrowable()) : CreateOrderWithConflictState.Unknown.INSTANCE;
    }

    private final CreateOrderWithConflictState onCreateOrderSuccessWithConflicts(ModifyReservationStatus.Success status, ConflictResolutionModel conflictResolutionModel) {
        List<DineReservationItemPresenter> diningReservationsWithFacilities = conflictResolutionModel.getDineConflictReservationItem().getDiningReservationsWithFacilities();
        boolean z = false;
        DineReservationItemPresenter dineReservationItemPresenter = diningReservationsWithFacilities != null ? diningReservationsWithFacilities.get(0) : null;
        if (dineReservationItemPresenter == null) {
            return CreateOrderWithConflictState.Unknown.INSTANCE;
        }
        DiningOrder diningOrder = status.getDiningOrder();
        x childFinderItem = status.getModel().getChildFinderItem();
        if (childFinderItem == null) {
            childFinderItem = status.getModel().getFinderItem();
        }
        x xVar = childFinderItem;
        String id = status.getModel().getChildFinderItem() != null ? status.getModel().getFinderItem().getId() : null;
        String mealType = conflictResolutionModel.getMealType();
        Calendar selectedDateCalendar = conflictResolutionModel.getSelectedDateCalendar();
        int partySize = conflictResolutionModel.getPartySize();
        DineConfirmConflictingReservationModel dineConflictReservation = OrderCreatorOrchestratorExtKt.toDineConflictReservation(dineReservationItemPresenter, this.dateTimeResourceWrapper, this.context);
        String farthestResortReservationId = conflictResolutionModel.getFarthestResortReservationId();
        if (Intrinsics.areEqual(conflictResolutionModel.getIsPrepaymentRequired(), Boolean.TRUE) && !status.getDiningOrder().isDiningPlanEligible()) {
            z = true;
        }
        return new CreateOrderWithConflictState.Success(new DineConfirmModel(diningOrder, xVar, id, partySize, selectedDateCalendar, mealType, dineConflictReservation, farthestResortReservationId, null, Boolean.valueOf(z), null, status.getModel().getCompletionDeepLink(), status.getModel().getIsSignLanguageRequested(), status.getModel().getIsWheelchairRequested(), null, status.getModel().getProduct(), 17664, null));
    }

    private final CreateOrderWithConflictState onCreateOrderSuccessWithExperienceConflict(ModifyReservationStatus.Success status) {
        CreateDineOrderModel model = status.getModel();
        DiningOrder diningOrder = status.getDiningOrder();
        x childFinderItem = model.getChildFinderItem();
        if (childFinderItem == null) {
            childFinderItem = model.getFinderItem();
        }
        x xVar = childFinderItem;
        String id = model.getChildFinderItem() != null ? model.getFinderItem().getId() : null;
        String selectedMealType = status.getSelectedMealType();
        Calendar selectedDateTime = model.getSelectedDateTime();
        return new CreateOrderWithConflictState.Success(new DineConfirmModel(diningOrder, xVar, id, model.getPartySize(), selectedDateTime, selectedMealType, null, model.getFarthestResortReservationId(), null, Boolean.valueOf(Intrinsics.areEqual(model.getIsPrepaymentRequired(), Boolean.TRUE) && !status.getDiningOrder().isDiningPlanEligible()), null, status.getModel().getCompletionDeepLink(), status.getModel().getIsSignLanguageRequested(), status.getModel().getIsWheelchairRequested(), null, status.getModel().getProduct(), 17728, null));
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator
    @NotNull
    public m0<CreateOrderState> createOrder(@NotNull final CreateDineOrderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return k.b(new a(this.modifyReservationManager.createDineOrder(model)), new Function1() { // from class: ln.c
            public final Object invoke(Object obj) {
                return OrderCreatorOrchestratorModifyFlow.createOrder$lambda$0(model, this, (t) obj);
            }
        });
    }

    @Override // com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator
    @NotNull
    public m0<CreateOrderWithConflictState> createOrderWithConflicts(@NotNull final ConflictResolutionModel conflictResolutionModel) {
        Intrinsics.checkNotNullParameter(conflictResolutionModel, "conflictResolutionModel");
        return k.b(new a(this.modifyReservationManager.createDineOrderWithConflictingItem(new CreateDineOrderModel(conflictResolutionModel.getFinderItem(), conflictResolutionModel.getChildFinderItem(), conflictResolutionModel.getPartySize(), conflictResolutionModel.getSelectedDateCalendar(), conflictResolutionModel.getResultTimeModel(), null, DineConflictReservationItemExtKt.getConfirmationNumberOrNull(conflictResolutionModel.getDineConflictReservationItem()), conflictResolutionModel.getFarthestResortReservationId(), null, null, null, conflictResolutionModel.getIsPrepaymentRequired(), conflictResolutionModel.getCompletionDeepLink(), conflictResolutionModel.getIsSignLanguageRequested(), conflictResolutionModel.getIsWheelchairRequested(), conflictResolutionModel.getProduct(), null, 67360, null))), new Function1() { // from class: ln.b
            public final Object invoke(Object obj) {
                return OrderCreatorOrchestratorModifyFlow.createOrderWithConflicts$lambda$0(this.a, conflictResolutionModel, (t) obj);
            }
        });
    }

    @Override // com.disney.wdpro.dine.mvvm.modify.order.ExperienceConflictOrderCreatorOrchestrator
    @NotNull
    public m0<CreateOrderWithConflictState> createOrderWithExperienceConflict(@NotNull CreateDineOrderModel createDineOrderModel) {
        Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
        return k.b(new a(this.modifyReservationManager.createDineOrderWithConflictingItem(createDineOrderModel)), new Function1() { // from class: ln.a
            public final Object invoke(Object obj) {
                return OrderCreatorOrchestratorModifyFlow.createOrderWithExperienceConflict$lambda$0(this.a, (t) obj);
            }
        });
    }
}
