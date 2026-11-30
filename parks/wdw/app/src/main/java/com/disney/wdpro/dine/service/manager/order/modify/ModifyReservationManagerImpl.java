package com.disney.wdpro.dine.service.manager.order.modify;

import com.disney.wdpro.dine.model.DineConflictReservationItem;
import com.disney.wdpro.dine.model.DineReservationItemPresenter;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.model.PaymentSession;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.p;
import gp.x;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001dB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016JM\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u001026\u0010\u0013\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u00150\u0014\"\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0\u0015H\u0002¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0016H\u0002J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0016H\u0002J\u0018\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManager;", "dineBookingManager", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineFacilityManager", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "dineCrashHelper", "Lcom/disney/wdpro/dine/util/DineCrashHelper;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;Lcom/disney/wdpro/dine/util/DineCrashHelper;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "createDineOrder", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "model", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createDineOrderWithConflictingItem", "foldFunctions", "functions", "", "Lkotlin/Function2;", "Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl$SuccessData;", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;[Lkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", "getMealPeriodForReservation", "createDineOrderModel", "successData", "getConflictReservations", "callCreateOrder", "SuccessData", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyReservationManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyReservationManagerImpl.kt\ncom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n13471#2,3:131\n777#3:134\n873#3,2:135\n*S KotlinDebug\n*F\n+ 1 ModifyReservationManagerImpl.kt\ncom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl\n*L\n42#1:131,3\n80#1:134\n80#1:135,2\n*E\n"})
public final class ModifyReservationManagerImpl implements ModifyReservationManager {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineCrashHelper dineCrashHelper;

    @NotNull
    private final DineFacilityManager dineFacilityManager;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl$SuccessData;", "", "selectedMealType", "", "diningOrder", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "paymentSession", "Lcom/disney/wdpro/service/model/PaymentSession;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningOrder;Lcom/disney/wdpro/service/model/PaymentSession;)V", "getSelectedMealType", "()Ljava/lang/String;", "setSelectedMealType", "(Ljava/lang/String;)V", "getDiningOrder", "()Lcom/disney/wdpro/service/model/dining/DiningOrder;", "setDiningOrder", "(Lcom/disney/wdpro/service/model/dining/DiningOrder;)V", "getPaymentSession", "()Lcom/disney/wdpro/service/model/PaymentSession;", "setPaymentSession", "(Lcom/disney/wdpro/service/model/PaymentSession;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SuccessData {

        @Nullable
        private DiningOrder diningOrder;

        @Nullable
        private PaymentSession paymentSession;

        @NotNull
        private String selectedMealType;

        public SuccessData() {
            this(null, null, null, 7, null);
        }

        @Nullable
        public final DiningOrder getDiningOrder() {
            return this.diningOrder;
        }

        @Nullable
        public final PaymentSession getPaymentSession() {
            return this.paymentSession;
        }

        @NotNull
        public final String getSelectedMealType() {
            return this.selectedMealType;
        }

        public final void setDiningOrder(@Nullable DiningOrder diningOrder) {
            this.diningOrder = diningOrder;
        }

        public final void setPaymentSession(@Nullable PaymentSession paymentSession) {
            this.paymentSession = paymentSession;
        }

        public final void setSelectedMealType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.selectedMealType = str;
        }

        public SuccessData(@NotNull String str, @Nullable DiningOrder diningOrder, @Nullable PaymentSession paymentSession) {
            Intrinsics.checkNotNullParameter(str, "selectedMealType");
            this.selectedMealType = str;
            this.diningOrder = diningOrder;
            this.paymentSession = paymentSession;
        }

        public /* synthetic */ SuccessData(String str, DiningOrder diningOrder, PaymentSession paymentSession, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : diningOrder, (i & 4) != 0 ? null : paymentSession);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManagerImpl$createDineOrder$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, ModifyReservationStatus> {
        AnonymousClass1(Object obj) {
            super(2, obj, ModifyReservationManagerImpl.class, "getMealPeriodForReservation", "getMealPeriodForReservation(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", 0);
        }

        public final ModifyReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((ModifyReservationManagerImpl) ((CallableReference) this).receiver).getMealPeriodForReservation(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManagerImpl$createDineOrder$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, ModifyReservationStatus> {
        AnonymousClass2(Object obj) {
            super(2, obj, ModifyReservationManagerImpl.class, "getConflictReservations", "getConflictReservations(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", 0);
        }

        public final ModifyReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((ModifyReservationManagerImpl) ((CallableReference) this).receiver).getConflictReservations(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManagerImpl$createDineOrder$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, ModifyReservationStatus> {
        AnonymousClass3(Object obj) {
            super(2, obj, ModifyReservationManagerImpl.class, "callCreateOrder", "callCreateOrder(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", 0);
        }

        public final ModifyReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((ModifyReservationManagerImpl) ((CallableReference) this).receiver).callCreateOrder(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManagerImpl$createDineOrderWithConflictingItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01451 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, ModifyReservationStatus> {
        C01451(Object obj) {
            super(2, obj, ModifyReservationManagerImpl.class, "getMealPeriodForReservation", "getMealPeriodForReservation(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", 0);
        }

        public final ModifyReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((ModifyReservationManagerImpl) ((CallableReference) this).receiver).getMealPeriodForReservation(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManagerImpl$createDineOrderWithConflictingItem$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01462 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, ModifyReservationStatus> {
        C01462(Object obj) {
            super(2, obj, ModifyReservationManagerImpl.class, "callCreateOrder", "callCreateOrder(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/modify/ModifyReservationStatus;", 0);
        }

        public final ModifyReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((ModifyReservationManagerImpl) ((CallableReference) this).receiver).callCreateOrder(createDineOrderModel, successData);
        }
    }

    @Inject
    public ModifyReservationManagerImpl(@NotNull DineBookingManager dineBookingManager, @NotNull DineFacilityManager dineFacilityManager, @NotNull DineCrashHelper dineCrashHelper, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(dineFacilityManager, "dineFacilityManager");
        Intrinsics.checkNotNullParameter(dineCrashHelper, "dineCrashHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.dineBookingManager = dineBookingManager;
        this.dineFacilityManager = dineFacilityManager;
        this.dineCrashHelper = dineCrashHelper;
        this.authenticationManager = authenticationManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModifyReservationStatus callCreateOrder(CreateDineOrderModel model, SuccessData successData) {
        DineBookingManager.CreateDiningOrderEvent createDiningOrderEventCreateDiningOrderSync = this.dineBookingManager.createDiningOrderSync(model.getResultTimeModel().getOfferLink(), model.getConflictingReservationNumber(), model.getFarthestResortReservationId(), this.authenticationManager.isUserAuthenticated() ? this.authenticationManager.getUserSwid() : "");
        if (!createDiningOrderEventCreateDiningOrderSync.isSuccess()) {
            return new ModifyReservationStatus.CreateOrderFail(createDiningOrderEventCreateDiningOrderSync.getThrowable());
        }
        successData.setDiningOrder(createDiningOrderEventCreateDiningOrderSync.getPayload());
        return ModifyReservationStatus.Continue.INSTANCE;
    }

    private final ModifyReservationStatus foldFunctions(CreateDineOrderModel model, Function2<? super CreateDineOrderModel, ? super SuccessData, ? extends ModifyReservationStatus>... functions) {
        SuccessData successData = new SuccessData(null, null, null, 7, null);
        for (Function2<? super CreateDineOrderModel, ? super SuccessData, ? extends ModifyReservationStatus> function2 : functions) {
            ModifyReservationStatus modifyReservationStatus = (ModifyReservationStatus) function2.invoke(model, successData);
            if (!(modifyReservationStatus instanceof ModifyReservationStatus.Continue)) {
                return modifyReservationStatus;
            }
        }
        DiningOrder diningOrder = successData.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        return new ModifyReservationStatus.Success(model, diningOrder, successData.getSelectedMealType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:65:0x00d6  */
    public final ModifyReservationStatus getConflictReservations(CreateDineOrderModel model, SuccessData successData) {
        String id;
        ArrayList arrayList;
        boolean z;
        x childFinderItem = model.getChildFinderItem();
        if (childFinderItem == null || (id = childFinderItem.getId()) == null) {
            id = model.getFinderItem().getId();
        }
        String str = id;
        DineBookingManager dineBookingManager = this.dineBookingManager;
        ExplorerDiningProduct modsOriginalProduct = model.getModsOriginalProduct();
        String id2 = modsOriginalProduct != null ? modsOriginalProduct.getId() : null;
        ExplorerDiningProduct product = model.getProduct();
        DineBookingManager.DineGeneralReservationConflictEvent generalReservationConflictsSync = dineBookingManager.getGeneralReservationConflictsSync(str, id2, product != null ? product.getId() : null, model.getOriginalReservationDateTime(), model.getSelectedDateTime());
        if (generalReservationConflictsSync == null || !generalReservationConflictsSync.isSuccess()) {
            return ModifyReservationStatus.CheckConflictFail.INSTANCE;
        }
        DineConflictReservationItem conflictReservationItem = generalReservationConflictsSync.getConflictReservationItem();
        if (conflictReservationItem == null) {
            return ModifyReservationStatus.CheckConflictFail.INSTANCE;
        }
        List<DineReservationItemPresenter> diningReservationsWithFacilities = conflictReservationItem.getDiningReservationsWithFacilities();
        if (diningReservationsWithFacilities != null) {
            arrayList = new ArrayList();
            for (Object obj : diningReservationsWithFacilities) {
                DiningItem diningItem = ((DineReservationItemPresenter) obj).getDiningItem();
                if (!StringsKt.equals$default(diningItem != null ? diningItem.getConfirmationNumber() : null, model.getOriginalConfirmationNumber(), false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        MealPeriod originalMealPeriod = generalReservationConflictsSync.getOriginalMealPeriod();
        String experience = originalMealPeriod != null ? originalMealPeriod.getExperience() : null;
        MealPeriod newMealPeriod = generalReservationConflictsSync.getNewMealPeriod();
        String experience2 = newMealPeriod != null ? newMealPeriod.getExperience() : null;
        boolean z2 = (experience == null || experience.length() == 0 || experience2 == null || experience2.length() == 0 || Intrinsics.areEqual(experience, experience2)) ? false : true;
        if (!conflictReservationItem.isConflict()) {
            z = false;
        } else if (arrayList != null ? !arrayList.isEmpty() : false) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            Intrinsics.checkNotNull(experience);
            Intrinsics.checkNotNull(experience2);
            String mealType = newMealPeriod.getMealType();
            return new ModifyReservationStatus.ExperienceConflict(model, experience, experience2, z, conflictReservationItem, mealType == null ? "" : mealType);
        }
        if (!z) {
            return ModifyReservationStatus.Continue.INSTANCE;
        }
        String mealType2 = newMealPeriod != null ? newMealPeriod.getMealType() : null;
        return new ModifyReservationStatus.ConflictReservation(model, conflictReservationItem, mealType2 != null ? mealType2 : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModifyReservationStatus getMealPeriodForReservation(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
        String id;
        String id2 = createDineOrderModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        if (StringsKt.contains(id2, "Dinner-Show", true)) {
            return ModifyReservationStatus.Continue.INSTANCE;
        }
        x childFinderItem = createDineOrderModel.getChildFinderItem();
        if (childFinderItem == null || (id = childFinderItem.getId()) == null) {
            id = createDineOrderModel.getFinderItem().getId();
        }
        DineFacilityManager dineFacilityManager = this.dineFacilityManager;
        ExplorerDiningProduct product = createDineOrderModel.getProduct();
        DineFacilityManager.MealPeriodRetrieveEvent mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync = dineFacilityManager.retrieveMealPeriodForFacilityDateTimeMealPeriodIdSync(id, product != null ? product.getId() : null, createDineOrderModel.getSelectedDateTime());
        if (!mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync.isSuccess()) {
            return ModifyReservationStatus.FetchMealPeriodFail.INSTANCE;
        }
        MealPeriod payload = mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync.getPayload();
        String mealType = payload != null ? payload.getMealType() : null;
        if (mealType == null) {
            mealType = "";
        }
        successData.setSelectedMealType(mealType);
        return ModifyReservationStatus.Continue.INSTANCE;
    }

    @Override // com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManager
    @NotNull
    public Future<ModifyReservationStatus> createDineOrder(@NotNull CreateDineOrderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        p pVarE = i.e(foldFunctions(model, new AnonymousClass1(this), new AnonymousClass2(this), new AnonymousClass3(this)));
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }

    @Override // com.disney.wdpro.dine.service.manager.order.modify.ModifyReservationManager
    @NotNull
    public Future<ModifyReservationStatus> createDineOrderWithConflictingItem(@NotNull CreateDineOrderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        p pVarE = i.e(foldFunctions(model, new C01451(this), new C01462(this)));
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }
}
