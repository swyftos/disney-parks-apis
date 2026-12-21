package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u000f\u001a\u0004\u0018\u00010\fJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007J\u0006\u0010\u0011\u001a\u00020\u0012J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;", "", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "<init>", "(Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;)V", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lkotlinx/coroutines/CoroutineDispatcher;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "selected", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "reservations", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "getSelectedReservation", "getReservationsData", "isNotNullOrEmptyReservations", "", "recordLowTrustCheck", "", AnalyticsConstants.LOW_TRUST_NAME, "accessTokenStatus", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "defaultDispatcher", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeAnalyticsUtils {
    public static final int $stable = 8;
    private CoroutineScope coroutineScope;
    private ReservationDataClass reservations;
    private final ReservationsRepository reservationsRepository;
    private Item selected;

    @Inject
    public AtHomeAnalyticsUtils(ReservationsRepository reservationsRepository) {
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        this.reservationsRepository = reservationsRepository;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AtHomeAnalyticsUtils(ReservationsRepository reservationsRepository, CoroutineDispatcher coroutineDispatcher) {
        this(reservationsRepository);
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getSelectedReservation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getSelectedReservation$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {DelegateType.SMALL_CARD_CAROUSEL}, m = "invokeSuspend", n = {}, s = {})
    static final class C05071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C05071(Continuation<? super C05071> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05071 c05071 = AtHomeAnalyticsUtils.this.new C05071(continuation);
            c05071.L$0 = obj;
            return c05071;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            AtHomeAnalyticsUtils atHomeAnalyticsUtils;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt.async$default((CoroutineScope) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new AtHomeAnalyticsUtils$getSelectedReservation$1$deffered$1(AtHomeAnalyticsUtils.this, null), 3, (Object) null);
                AtHomeAnalyticsUtils atHomeAnalyticsUtils2 = AtHomeAnalyticsUtils.this;
                this.L$0 = atHomeAnalyticsUtils2;
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                atHomeAnalyticsUtils = atHomeAnalyticsUtils2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                atHomeAnalyticsUtils = (AtHomeAnalyticsUtils) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            atHomeAnalyticsUtils.selected = (Item) obj;
            return Unit.INSTANCE;
        }
    }

    public final Item getSelectedReservation() {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C05071(null), 3, (Object) null);
        return this.selected;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getReservationsData$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getReservationsData$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {DelegateType.UP_COMING_CRUISES_ADD_RESERVATION}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AtHomeAnalyticsUtils.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            AtHomeAnalyticsUtils atHomeAnalyticsUtils;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt.async$default((CoroutineScope) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new AtHomeAnalyticsUtils$getReservationsData$1$deffered$1(AtHomeAnalyticsUtils.this, null), 3, (Object) null);
                AtHomeAnalyticsUtils atHomeAnalyticsUtils2 = AtHomeAnalyticsUtils.this;
                this.L$0 = atHomeAnalyticsUtils2;
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                atHomeAnalyticsUtils = atHomeAnalyticsUtils2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                atHomeAnalyticsUtils = (AtHomeAnalyticsUtils) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            atHomeAnalyticsUtils.reservations = (ReservationDataClass) obj;
            return Unit.INSTANCE;
        }
    }

    public final ReservationDataClass getReservationsData() {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        return this.reservations;
    }

    public final boolean isNotNullOrEmptyReservations() {
        ReservationDataClass reservationDataClass = this.reservations;
        if (reservationDataClass == null) {
            return false;
        }
        Intrinsics.checkNotNull(reservationDataClass);
        List<Item> items = reservationDataClass.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        return !items.isEmpty();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$recordLowTrustCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$recordLowTrustCheck$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C05081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AccessTokenStatus $accessTokenStatus;
        final /* synthetic */ AtHomeAnalytics $atHomeAnalytics;
        final /* synthetic */ boolean $isLowTrust;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05081(AtHomeAnalytics atHomeAnalytics, boolean z, AccessTokenStatus accessTokenStatus, Continuation<? super C05081> continuation) {
            super(2, continuation);
            this.$atHomeAnalytics = atHomeAnalytics;
            this.$isLowTrust = z;
            this.$accessTokenStatus = accessTokenStatus;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05081(this.$atHomeAnalytics, this.$isLowTrust, this.$accessTokenStatus, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$atHomeAnalytics.recordLowTrustCheck(this.$isLowTrust, this.$accessTokenStatus);
            return Unit.INSTANCE;
        }
    }

    public final void recordLowTrustCheck(boolean isLowTrust, AccessTokenStatus accessTokenStatus, CoroutineDispatcher defaultDispatcher, AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        BuildersKt.launch$default(this.coroutineScope, defaultDispatcher, (CoroutineStart) null, new C05081(atHomeAnalytics, isLowTrust, accessTokenStatus, null), 2, (Object) null);
    }
}
