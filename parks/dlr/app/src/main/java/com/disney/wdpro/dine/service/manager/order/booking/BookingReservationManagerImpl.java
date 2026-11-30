package com.disney.wdpro.dine.service.manager.order.booking;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineConflictReservationItem;
import com.disney.wdpro.dine.mvvm.common.model.ProfileExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.TimeExtensionsUtil;
import com.disney.wdpro.dine.service.manager.DineBookingManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManager;
import com.disney.wdpro.dine.service.manager.DineFacilityManagerImpl;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningOrder;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.p;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001*B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJO\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e26\u0010\u0014\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u0010\"\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130!2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130!2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "dineBookingManager", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "dineFacilityManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/dine/service/manager/DineBookingManager;Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createDineOrderModel", "", "Lkotlin/Function2;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "functions", "foldFunctions", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;[Lkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "successData", "verifyAuthAndFetchProfile", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", "verifyAge", "getMealPeriodForReservation", "getConflictReservations", "callCreateDineOrder", "Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Success;", "buildSuccess", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus$Success;", "Ljava/util/concurrent/Future;", "createDineOrder", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)Ljava/util/concurrent/Future;", "createDineOrderWithConflictingItem", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/dine/service/manager/DineBookingManager;", "Lcom/disney/wdpro/dine/service/manager/DineFacilityManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/commons/x;", "SuccessData", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingReservationManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingReservationManagerImpl.kt\ncom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,161:1\n13471#2,3:162\n*S KotlinDebug\n*F\n+ 1 BookingReservationManagerImpl.kt\ncom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl\n*L\n73#1:162,3\n*E\n"})
public final class BookingReservationManagerImpl implements BookingReservationManager {

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final DineBookingManager dineBookingManager;

    @NotNull
    private final DineFacilityManager dineFacilityManager;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;", "", "selectedMealType", "", "diningOrder", "Lcom/disney/wdpro/service/model/dining/DiningOrder;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningOrder;)V", "getSelectedMealType", "()Ljava/lang/String;", "setSelectedMealType", "(Ljava/lang/String;)V", "getDiningOrder", "()Lcom/disney/wdpro/service/model/dining/DiningOrder;", "setDiningOrder", "(Lcom/disney/wdpro/service/model/dining/DiningOrder;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SuccessData {

        @Nullable
        private DiningOrder diningOrder;

        @NotNull
        private String selectedMealType;

        /* JADX WARN: Illegal instructions before constructor call */
        public SuccessData() {
            String str = null;
            this(str, str, 3, str);
        }

        @Nullable
        public final DiningOrder getDiningOrder() {
            return this.diningOrder;
        }

        @NotNull
        public final String getSelectedMealType() {
            return this.selectedMealType;
        }

        public final void setDiningOrder(@Nullable DiningOrder diningOrder) {
            this.diningOrder = diningOrder;
        }

        public final void setSelectedMealType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.selectedMealType = str;
        }

        public SuccessData(@NotNull String str, @Nullable DiningOrder diningOrder) {
            Intrinsics.checkNotNullParameter(str, "selectedMealType");
            this.selectedMealType = str;
            this.diningOrder = diningOrder;
        }

        public /* synthetic */ SuccessData(String str, DiningOrder diningOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : diningOrder);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrder$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        AnonymousClass1(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "verifyAuthAndFetchProfile", "verifyAuthAndFetchProfile(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).verifyAuthAndFetchProfile(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrder$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        AnonymousClass2(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "verifyAge", "verifyAge(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).verifyAge(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrder$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        AnonymousClass3(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "getMealPeriodForReservation", "getMealPeriodForReservation(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).getMealPeriodForReservation(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrder$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        AnonymousClass4(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "getConflictReservations", "getConflictReservations(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).getConflictReservations(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrder$5, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        AnonymousClass5(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "callCreateDineOrder", "callCreateDineOrder(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).callCreateDineOrder(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrderWithConflictingItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C01991 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        C01991(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "verifyAuthAndFetchProfile", "verifyAuthAndFetchProfile(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).verifyAuthAndFetchProfile(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrderWithConflictingItem$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C02002 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        C02002(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "getMealPeriodForReservation", "getMealPeriodForReservation(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).getMealPeriodForReservation(createDineOrderModel, successData);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManagerImpl$createDineOrderWithConflictingItem$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C02013 extends FunctionReferenceImpl implements Function2<CreateDineOrderModel, SuccessData, BookingReservationStatus> {
        C02013(Object obj) {
            super(2, obj, BookingReservationManagerImpl.class, "callCreateDineOrder", "callCreateDineOrder(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationManagerImpl$SuccessData;)Lcom/disney/wdpro/dine/service/manager/order/booking/BookingReservationStatus;", 0);
        }

        public final BookingReservationStatus invoke(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
            Intrinsics.checkNotNullParameter(createDineOrderModel, "p0");
            Intrinsics.checkNotNullParameter(successData, "p1");
            return ((BookingReservationManagerImpl) ((CallableReference) this).receiver).callCreateDineOrder(createDineOrderModel, successData);
        }
    }

    @Inject
    public BookingReservationManagerImpl(@NotNull ProfileManager profileManager, @NotNull DineBookingManager dineBookingManager, @NotNull DineFacilityManager dineFacilityManager, @NotNull f fVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(dineBookingManager, "dineBookingManager");
        Intrinsics.checkNotNullParameter(dineFacilityManager, "dineFacilityManager");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.profileManager = profileManager;
        this.dineBookingManager = dineBookingManager;
        this.dineFacilityManager = dineFacilityManager;
        this.authenticationManager = fVar;
        this.time = xVar;
    }

    private final BookingReservationStatus.Success buildSuccess(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
        DiningOrder diningOrder = successData.getDiningOrder();
        Intrinsics.checkNotNull(diningOrder);
        return new BookingReservationStatus.Success(createDineOrderModel, diningOrder, successData.getSelectedMealType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookingReservationStatus callCreateDineOrder(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
        DineBookingManager.CreateDiningOrderEvent createDiningOrderEventCreateDiningOrderSync = this.dineBookingManager.createDiningOrderSync(createDineOrderModel.getResultTimeModel().getOfferLink(), createDineOrderModel.getConflictingReservationNumber(), createDineOrderModel.getFarthestResortReservationId(), this.authenticationManager.isUserAuthenticated() ? this.authenticationManager.getUserSwid() : "");
        if (!createDiningOrderEventCreateDiningOrderSync.isSuccess()) {
            return new BookingReservationStatus.CreateOrderFail(createDiningOrderEventCreateDiningOrderSync.getThrowable());
        }
        successData.setDiningOrder(createDiningOrderEventCreateDiningOrderSync.getPayload());
        return BookingReservationStatus.Continue.INSTANCE;
    }

    private final BookingReservationStatus foldFunctions(CreateDineOrderModel createDineOrderModel, Function2<? super CreateDineOrderModel, ? super SuccessData, ? extends BookingReservationStatus>... functions) {
        String str = null;
        SuccessData successData = new SuccessData(str, str, 3, str);
        for (Function2<? super CreateDineOrderModel, ? super SuccessData, ? extends BookingReservationStatus> function2 : functions) {
            BookingReservationStatus bookingReservationStatus = (BookingReservationStatus) function2.invoke(createDineOrderModel, successData);
            if (!(bookingReservationStatus instanceof BookingReservationStatus.Continue)) {
                return bookingReservationStatus;
            }
        }
        return buildSuccess(createDineOrderModel, successData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookingReservationStatus getConflictReservations(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
        DineBookingManager.ConflictReservationItemsEvent conflictReservationItemsSync = this.dineBookingManager.getConflictReservationItemsSync(TimeExtensionsUtil.formatServicesDateCalendar(this.time, createDineOrderModel.getSelectedDateTime()), TimeExtensionsUtil.formatServicesTimeCalendar(this.time, createDineOrderModel.getSelectedDateTime()));
        if (!conflictReservationItemsSync.isSuccess()) {
            return BookingReservationStatus.CheckConflictFail.INSTANCE;
        }
        if (!conflictReservationItemsSync.getPayload().isConflict()) {
            return BookingReservationStatus.Continue.INSTANCE;
        }
        String selectedMealType = successData.getSelectedMealType();
        DineConflictReservationItem payload = conflictReservationItemsSync.getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return new BookingReservationStatus.ConflictReservation(createDineOrderModel, selectedMealType, payload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookingReservationStatus getMealPeriodForReservation(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
        String id;
        String id2 = createDineOrderModel.getFinderItem().getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        if (StringsKt.contains((CharSequence) id2, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            successData.setSelectedMealType(DineFacilityManagerImpl.MEAL_TYPE_DINNER);
            return BookingReservationStatus.Continue.INSTANCE;
        }
        ro.x childFinderItem = createDineOrderModel.getChildFinderItem();
        if (childFinderItem == null || (id = childFinderItem.getId()) == null) {
            id = createDineOrderModel.getFinderItem().getId();
        }
        DineFacilityManager dineFacilityManager = this.dineFacilityManager;
        ExplorerDiningProduct product = createDineOrderModel.getProduct();
        DineFacilityManager.MealPeriodRetrieveEvent mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync = dineFacilityManager.retrieveMealPeriodForFacilityDateTimeMealPeriodIdSync(id, product != null ? product.getId() : null, createDineOrderModel.getSelectedDateTime());
        if (!mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync.isSuccess()) {
            successData.setSelectedMealType(DineFacilityManagerImpl.MEAL_TYPE_SPECIAL);
            return BookingReservationStatus.Continue.INSTANCE;
        }
        MealPeriod payload = mealPeriodRetrieveEventRetrieveMealPeriodForFacilityDateTimeMealPeriodIdSync.getPayload();
        String mealType = payload != null ? payload.getMealType() : null;
        if (mealType == null) {
            mealType = "";
        }
        successData.setSelectedMealType(mealType);
        return BookingReservationStatus.Continue.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookingReservationStatus verifyAge(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
        Profile profile = ProfileExtensionsKt.getProfile(this.profileManager);
        return (profile == null || !profile.isAdult()) ? BookingReservationStatus.AgeVerificationFail.INSTANCE : BookingReservationStatus.Continue.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookingReservationStatus verifyAuthAndFetchProfile(CreateDineOrderModel createDineOrderModel, SuccessData successData) {
        return (ProfileExtensionsKt.getProfile(this.profileManager) == null || !this.authenticationManager.isUserAuthenticated()) ? BookingReservationStatus.FetchProfileFail.INSTANCE : BookingReservationStatus.Continue.INSTANCE;
    }

    @Override // com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManager
    @NotNull
    public Future<BookingReservationStatus> createDineOrder(@NotNull CreateDineOrderModel createDineOrderModel) {
        Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
        p pVarE = i.e(foldFunctions(createDineOrderModel, new AnonymousClass1(this), new AnonymousClass2(this), new AnonymousClass3(this), new AnonymousClass4(this), new AnonymousClass5(this)));
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }

    @Override // com.disney.wdpro.dine.service.manager.order.booking.BookingReservationManager
    @NotNull
    public Future<BookingReservationStatus> createDineOrderWithConflictingItem(@NotNull CreateDineOrderModel createDineOrderModel) {
        Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
        p pVarE = i.e(foldFunctions(createDineOrderModel, new C01991(this), new C02002(this), new C02013(this)));
        Intrinsics.checkNotNullExpressionValue(pVarE, "immediateFuture(...)");
        return pVarE;
    }
}
