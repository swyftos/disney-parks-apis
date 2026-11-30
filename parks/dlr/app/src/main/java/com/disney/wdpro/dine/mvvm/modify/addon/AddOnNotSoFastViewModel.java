package com.disney.wdpro.dine.mvvm.modify.addon;

import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import com.disney.wdpro.dine.mvvm.common.flow.OrderCreatorOrchestrator;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationActivityResources;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModelExtKt;
import com.disney.wdpro.dine.mvvm.modify.model.ModifySession;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.service.business.dining.DineAvailabilityOffer;
import com.disney.wdpro.service.business.dining.Warning;
import com.disney.wdpro.service.utils.Currency;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004*\u0001M\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u0016*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0!¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020$0!¢\u0006\u0004\b%\u0010#J\u0015\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b.\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R(\u00105\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b:\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010)R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001e0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020$0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020&0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00140!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "orderCreator", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityResources;", "modifyReservationActivityResources", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "modifySessionProvider", "<init>", "(Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastNavigator;Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityResources;Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "buildModels", "()Ljava/util/List;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "state", "", "showErrorBannerServiceError", "(Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;)V", "", "eventThrowable", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getErrorMessage", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "sendAsLiveData", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "Landroidx/lifecycle/m0;", "getScreenActionsLiveData", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastState;", "getStateLiveData", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "model", "startFlow", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)V", "", "isModifyFlow", "onContinueButtonClicked", "(Z)V", "onCreateOrder$dine_ui_release", "onCreateOrder", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastNavigator;", "Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/mvvm/modify/ModifyReservationActivityResources;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getCreateDineOrderModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "setCreateDineOrderModel", "getCreateDineOrderModel$annotations", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession$delegate", "Lkotlin/Lazy;", "getModifySession", "()Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "modifySession", "Lcom/disney/wdpro/commons/livedata/b;", "screenActionsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "stateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Landroidx/lifecycle/r0;", "createOrderRequestLiveData", "Landroidx/lifecycle/r0;", "createOrderLiveData", "Landroidx/lifecycle/m0;", "com/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastViewModel$errorBannerListener$1", "errorBannerListener", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastViewModel$errorBannerListener$1;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnNotSoFastViewModel extends r1 {

    @NotNull
    private final BookingErrorMessageHandler bookingErrorMessageHandler;
    public CreateDineOrderModel createDineOrderModel;

    @NotNull
    private final m0<CreateOrderState> createOrderLiveData;

    @NotNull
    private final r0<CreateDineOrderModel> createOrderRequestLiveData;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final AddOnNotSoFastViewModel$errorBannerListener$1 errorBannerListener;

    @NotNull
    private final ModifyReservationActivityResources modifyReservationActivityResources;

    /* JADX INFO: renamed from: modifySession$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modifySession;

    @NotNull
    private final AddOnNotSoFastNavigator navigator;

    @NotNull
    private final OrderCreatorOrchestrator orderCreator;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ScreenAction> screenActionsLiveData;

    @NotNull
    private final SingleLiveEventMediator<AddOnNotSoFastState> stateLiveData;

    /* JADX WARN: Type inference failed for: r2v5, types: [com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastViewModel$errorBannerListener$1] */
    @Inject
    public AddOnNotSoFastViewModel(@NotNull AddOnNotSoFastNavigator addOnNotSoFastNavigator, @NotNull OrderCreatorOrchestrator orderCreatorOrchestrator, @NotNull ModifyReservationActivityResources modifyReservationActivityResources, @NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull BookingErrorMessageHandler bookingErrorMessageHandler, @NotNull final ModifySession.ModifySessionProvider modifySessionProvider) {
        Intrinsics.checkNotNullParameter(addOnNotSoFastNavigator, "navigator");
        Intrinsics.checkNotNullParameter(orderCreatorOrchestrator, "orderCreator");
        Intrinsics.checkNotNullParameter(modifyReservationActivityResources, "modifyReservationActivityResources");
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "bookingErrorMessageHandler");
        Intrinsics.checkNotNullParameter(modifySessionProvider, "modifySessionProvider");
        this.navigator = addOnNotSoFastNavigator;
        this.orderCreator = orderCreatorOrchestrator;
        this.modifyReservationActivityResources = modifyReservationActivityResources;
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
        this.modifySession = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.c
            public final Object invoke() {
                return modifySessionProvider.getModifySession();
            }
        });
        this.screenActionsLiveData = new com.disney.wdpro.commons.livedata.b<>();
        SingleLiveEventMediator<AddOnNotSoFastState> singleLiveEventMediator = new SingleLiveEventMediator<>();
        this.stateLiveData = singleLiveEventMediator;
        r0<CreateDineOrderModel> r0Var = new r0<>();
        this.createOrderRequestLiveData = r0Var;
        m0<CreateOrderState> m0VarI = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.d
            public final Object invoke(Object obj) {
                return AddOnNotSoFastViewModel.createOrderLiveData$lambda$0(this.a, (CreateDineOrderModel) obj);
            }
        });
        this.createOrderLiveData = m0VarI;
        singleLiveEventMediator.addSource(m0VarI, new AddOnNotSoFastViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.e
            public final Object invoke(Object obj) {
                return AddOnNotSoFastViewModel._init_$lambda$0(this.a, (CreateOrderState) obj);
            }
        }));
        this.errorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastViewModel$errorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
                this.this$0.dineAnalyticsHelper.trackActionBack();
            }

            public void onErrorBannerRetry(String tag) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(AddOnNotSoFastViewModel addOnNotSoFastViewModel, CreateOrderState createOrderState) {
        addOnNotSoFastViewModel.onCreateOrder$dine_ui_release(createOrderState);
        return Unit.INSTANCE;
    }

    private final List<g> buildModels() {
        List<g> notSoFastUiModels;
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        return (addOnsModel == null || (notSoFastUiModels = addOnsModel.toNotSoFastUiModels(this.modifyReservationActivityResources)) == null) ? CollectionsKt.emptyList() : notSoFastUiModels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 createOrderLiveData$lambda$0(AddOnNotSoFastViewModel addOnNotSoFastViewModel, CreateDineOrderModel createDineOrderModel) {
        OrderCreatorOrchestrator orderCreatorOrchestrator = addOnNotSoFastViewModel.orderCreator;
        Intrinsics.checkNotNull(createDineOrderModel);
        return orderCreatorOrchestrator.createOrder(createDineOrderModel);
    }

    public static /* synthetic */ void getCreateDineOrderModel$annotations() {
    }

    private final ErrorMessage getErrorMessage(Throwable eventThrowable) {
        ErrorMessage errorMessageProcessError$default;
        return (eventThrowable == null || (errorMessageProcessError$default = BookingErrorMessageHandler.processError$default(this.bookingErrorMessageHandler, eventThrowable, BookingErrorMessageHandler.BookingFlow.MODS_CREATE_ORDER, getCreateDineOrderModel().getResultTimeModel().getFormattedTime(), null, 8, null)) == null) ? BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR, null, null, 6, null) : errorMessageProcessError$default;
    }

    private final ModifySession getModifySession() {
        return (ModifySession) this.modifySession.getValue();
    }

    private final void sendAsLiveData(ScreenAction screenAction) {
        this.screenActionsLiveData.setValue(screenAction);
    }

    private final void showErrorBannerServiceError(CreateOrderState state) {
        ErrorMessage message$default = (state == null || !(state instanceof CreateOrderState.CreateOrderFail)) ? BookingErrorMessageHandler.getMessage$default(this.bookingErrorMessageHandler, BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR, null, null, 6, null) : getErrorMessage(((CreateOrderState.CreateOrderFail) state).getThrowable());
        sendAsLiveData(new ScreenAction.ErrorBannerShow(message$default.getTitle(), message$default.getBody(), false, null, false, 28, null));
        if (this.createDineOrderModel != null) {
            this.dineAnalyticsHelper.trackActionUserAlertForError(message$default.getTitle(), message$default.getBody(), getCreateDineOrderModel().getSelectedDateTime(), new TimeIntervalDineTime(getCreateDineOrderModel().getSelectedDateTime()), getCreateDineOrderModel().getPartySize());
        }
    }

    @NotNull
    public final CreateDineOrderModel getCreateDineOrderModel() {
        CreateDineOrderModel createDineOrderModel = this.createDineOrderModel;
        if (createDineOrderModel != null) {
            return createDineOrderModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createDineOrderModel");
        return null;
    }

    @NotNull
    public final m0<ScreenAction> getScreenActionsLiveData() {
        return this.screenActionsLiveData;
    }

    @NotNull
    public final m0<AddOnNotSoFastState> getStateLiveData() {
        return this.stateLiveData;
    }

    public final void onContinueButtonClicked(boolean isModifyFlow) {
        List<Triple<String, Integer, Currency>> listEmptyList;
        this.stateLiveData.setValue(AddOnNotSoFastState.ShowLoader.INSTANCE);
        this.createOrderRequestLiveData.setValue(getCreateDineOrderModel());
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String id = getModifySession().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = getModifySession().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        if (addOnsModel == null || (listEmptyList = addOnsModel.toAnalyticsProductList(true)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        dineAnalyticsHelper.trackActionNotSoFastContinue(isModifyFlow, id, name, listEmptyList);
    }

    public final void onCreateOrder$dine_ui_release(@Nullable CreateOrderState state) {
        this.stateLiveData.setValue(AddOnNotSoFastState.HideLoader.INSTANCE);
        if (state instanceof CreateOrderState.Success) {
            this.navigator.toConfirm(((CreateOrderState.Success) state).getModel(), false);
            return;
        }
        if (state instanceof CreateOrderState.ConflictReservation) {
            this.navigator.toConflictResolution(((CreateOrderState.ConflictReservation) state).getModel());
        } else if (state instanceof CreateOrderState.ExperienceConflict) {
            this.navigator.toExperienceTypeConflict(ConflictExperienceModelExtKt.toConflictExperienceModel((CreateOrderState.ExperienceConflict) state));
        } else {
            showErrorBannerServiceError(state);
        }
    }

    public final void setCreateDineOrderModel(@NotNull CreateDineOrderModel createDineOrderModel) {
        Intrinsics.checkNotNullParameter(createDineOrderModel, "<set-?>");
        this.createDineOrderModel = createDineOrderModel;
    }

    public final void startFlow(@NotNull CreateDineOrderModel model) {
        List<Triple<String, Integer, Currency>> listEmptyList;
        DineAvailabilityOffer.ExistingDiningReservation.AddOns existingAddOns;
        Intrinsics.checkNotNullParameter(model, "model");
        setCreateDineOrderModel(model);
        sendAsLiveData(new ScreenAction.UpdateModels(buildModels()));
        DineAnalyticsHelper dineAnalyticsHelper = this.dineAnalyticsHelper;
        String notSoFastTitle = this.modifyReservationActivityResources.getNotSoFastTitle();
        ModifyFlowAddOnsModel addOnsModel = getModifySession().getAddOnsModel();
        String warningMealPeriodRuleTitle = ((addOnsModel == null || (existingAddOns = addOnsModel.getExistingAddOns()) == null) ? null : existingAddOns.getWarning()) == Warning.INELIGIBLE ? this.modifyReservationActivityResources.getWarningMealPeriodRuleTitle() : this.modifyReservationActivityResources.getWarningSameDayRuleTitle();
        String id = getModifySession().getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = getModifySession().getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        ModifyFlowAddOnsModel addOnsModel2 = getModifySession().getAddOnsModel();
        if (addOnsModel2 == null || (listEmptyList = addOnsModel2.toAnalyticsProductList(false)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<Triple<String, Integer, Currency>> list = listEmptyList;
        ModifyFlowAddOnsModel addOnsModel3 = getModifySession().getAddOnsModel();
        dineAnalyticsHelper.trackStateNotSoFast(notSoFastTitle, warningMealPeriodRuleTitle, id, name, list, addOnsModel3 != null && addOnsModel3.isWarningTimeFrame());
    }
}
