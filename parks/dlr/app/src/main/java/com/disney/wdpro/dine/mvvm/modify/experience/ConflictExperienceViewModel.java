package com.disney.wdpro.dine.mvvm.modify.experience;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.dine.model.TimeIntervalDineTime;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderWithConflictState;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel;
import com.disney.wdpro.dine.mvvm.modify.order.ExperienceConflictOrderCreatorOrchestrator;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineAnalyticsHelper;
import java.util.Calendar;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ1\u0010!\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u00101¨\u00062"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "dineAnalyticsHelper", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceNavigator;", "navigator", "Lcom/disney/wdpro/dine/mvvm/modify/order/ExperienceConflictOrderCreatorOrchestrator;", "orderCreator", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceResourceWrapper;", "conflictExperienceResourceWrapper", "<init>", "(Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceNavigator;Lcom/disney/wdpro/dine/mvvm/modify/order/ExperienceConflictOrderCreatorOrchestrator;Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceResourceWrapper;)V", "", "requestCreateOrder", "()V", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceState;", "getConflictExperienceStateLiveData$dine_ui_release", "()Landroidx/lifecycle/m0;", "getConflictExperienceStateLiveData", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "conflictExperienceModel", "initConflictExperienceFlow", "(Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;)V", "onChangeExperienceButtonClicked", "onErrorBannerRetry", "", "alertTitle", "alertMessage", "Ljava/util/Calendar;", "selectedDateTime", "", "partySize", "trackActionUserAlertForError", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;I)V", "Lcom/disney/wdpro/dine/util/DineAnalyticsHelper;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceNavigator;", "Lcom/disney/wdpro/dine/mvvm/modify/order/ExperienceConflictOrderCreatorOrchestrator;", "Lcom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceResourceWrapper;", "Landroidx/lifecycle/p0;", "conflictExperienceStateLiveData", "Landroidx/lifecycle/p0;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createOrderRequestLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "createOrderLiveData", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictExperienceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictExperienceViewModel.kt\ncom/disney/wdpro/dine/mvvm/modify/experience/ConflictExperienceViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class ConflictExperienceViewModel extends r1 {
    private ConflictExperienceModel conflictExperienceModel;

    @NotNull
    private final ConflictExperienceResourceWrapper conflictExperienceResourceWrapper;

    @NotNull
    private final p0<ConflictExperienceState> conflictExperienceStateLiveData;

    @NotNull
    private final m0<CreateOrderWithConflictState> createOrderLiveData;

    @NotNull
    private final r0<CreateDineOrderModel> createOrderRequestLiveData;

    @NotNull
    private final DineAnalyticsHelper dineAnalyticsHelper;

    @NotNull
    private final ConflictExperienceNavigator navigator;

    @NotNull
    private final ExperienceConflictOrderCreatorOrchestrator orderCreator;

    @Inject
    public ConflictExperienceViewModel(@NotNull DineAnalyticsHelper dineAnalyticsHelper, @NotNull ConflictExperienceNavigator conflictExperienceNavigator, @NotNull ExperienceConflictOrderCreatorOrchestrator experienceConflictOrderCreatorOrchestrator, @NotNull ConflictExperienceResourceWrapper conflictExperienceResourceWrapper) {
        Intrinsics.checkNotNullParameter(dineAnalyticsHelper, "dineAnalyticsHelper");
        Intrinsics.checkNotNullParameter(conflictExperienceNavigator, "navigator");
        Intrinsics.checkNotNullParameter(experienceConflictOrderCreatorOrchestrator, "orderCreator");
        Intrinsics.checkNotNullParameter(conflictExperienceResourceWrapper, "conflictExperienceResourceWrapper");
        this.dineAnalyticsHelper = dineAnalyticsHelper;
        this.navigator = conflictExperienceNavigator;
        this.orderCreator = experienceConflictOrderCreatorOrchestrator;
        this.conflictExperienceResourceWrapper = conflictExperienceResourceWrapper;
        p0<ConflictExperienceState> p0Var = new p0<>();
        this.conflictExperienceStateLiveData = p0Var;
        r0<CreateDineOrderModel> r0Var = new r0<>();
        this.createOrderRequestLiveData = r0Var;
        m0<CreateOrderWithConflictState> m0VarI = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.experience.c
            public final Object invoke(Object obj) {
                return ConflictExperienceViewModel.createOrderLiveData$lambda$0(this.a, (CreateDineOrderModel) obj);
            }
        });
        this.createOrderLiveData = m0VarI;
        p0Var.addSource(m0VarI, new ConflictExperienceViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dine.mvvm.modify.experience.d
            public final Object invoke(Object obj) {
                return ConflictExperienceViewModel._init_$lambda$0(this.a, (CreateOrderWithConflictState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ConflictExperienceViewModel conflictExperienceViewModel, CreateOrderWithConflictState createOrderWithConflictState) {
        if (createOrderWithConflictState instanceof CreateOrderWithConflictState.Success) {
            conflictExperienceViewModel.navigator.toConfirm(((CreateOrderWithConflictState.Success) createOrderWithConflictState).getModel(), false);
        } else {
            conflictExperienceViewModel.conflictExperienceStateLiveData.setValue(ConflictExperienceState.OrderCreationFailure.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 createOrderLiveData$lambda$0(ConflictExperienceViewModel conflictExperienceViewModel, CreateDineOrderModel createDineOrderModel) {
        ExperienceConflictOrderCreatorOrchestrator experienceConflictOrderCreatorOrchestrator = conflictExperienceViewModel.orderCreator;
        Intrinsics.checkNotNull(createDineOrderModel);
        return experienceConflictOrderCreatorOrchestrator.createOrderWithExperienceConflict(createDineOrderModel);
    }

    private final void requestCreateOrder() {
        this.conflictExperienceStateLiveData.setValue(ConflictExperienceState.OrderCreationLoading.INSTANCE);
        r0<CreateDineOrderModel> r0Var = this.createOrderRequestLiveData;
        ConflictExperienceModel conflictExperienceModel = this.conflictExperienceModel;
        if (conflictExperienceModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conflictExperienceModel");
            conflictExperienceModel = null;
        }
        r0Var.setValue(conflictExperienceModel.getCreateDineOrderModel());
    }

    @NotNull
    public final m0<ConflictExperienceState> getConflictExperienceStateLiveData$dine_ui_release() {
        return this.conflictExperienceStateLiveData;
    }

    public final void initConflictExperienceFlow(@NotNull ConflictExperienceModel conflictExperienceModel) {
        Intrinsics.checkNotNullParameter(conflictExperienceModel, "conflictExperienceModel");
        this.conflictExperienceModel = conflictExperienceModel;
        CreateDineOrderModel createDineOrderModel = conflictExperienceModel.getCreateDineOrderModel();
        this.dineAnalyticsHelper.trackConflictExperienceState();
        ConflictExperienceResourceWrapper conflictExperienceResourceWrapper = this.conflictExperienceResourceWrapper;
        String name = createDineOrderModel.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.conflictExperienceStateLiveData.setValue(new ConflictExperienceState.StartConflictExperienceFlow(conflictExperienceResourceWrapper.getConflictExperienceMessageSelection(name, createDineOrderModel.getSelectedDateTime()), conflictExperienceModel.getOriginalReservationExperience(), conflictExperienceModel.getNewReservationExperience()));
    }

    public final void onChangeExperienceButtonClicked() {
        ConflictExperienceModel conflictExperienceModel = this.conflictExperienceModel;
        ConflictExperienceModel conflictExperienceModel2 = null;
        if (conflictExperienceModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conflictExperienceModel");
            conflictExperienceModel = null;
        }
        if (conflictExperienceModel.getHasConflict()) {
            ConflictExperienceModel conflictExperienceModel3 = this.conflictExperienceModel;
            if (conflictExperienceModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("conflictExperienceModel");
            } else {
                conflictExperienceModel2 = conflictExperienceModel3;
            }
            ConflictResolutionModel conflictResolutionModel = conflictExperienceModel2.getConflictResolutionModel();
            if (conflictResolutionModel != null) {
                this.navigator.toConflictResolution(conflictResolutionModel);
            }
        } else {
            requestCreateOrder();
        }
        this.dineAnalyticsHelper.trackActionConfirmExperienceChange();
    }

    public final void onErrorBannerRetry() {
        requestCreateOrder();
    }

    public final void trackActionUserAlertForError(@Nullable String alertTitle, @NotNull String alertMessage, @Nullable Calendar selectedDateTime, int partySize) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        if (selectedDateTime != null) {
            this.dineAnalyticsHelper.trackActionUserAlertForError(alertTitle, alertMessage, selectedDateTime, new TimeIntervalDineTime(selectedDateTime), partySize);
        }
    }
}
