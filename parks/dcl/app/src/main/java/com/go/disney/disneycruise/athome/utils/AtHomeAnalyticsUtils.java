package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.httpclient.authentication.model.AccessTokenStatus;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u000f\u001a\u0004\u0018\u00010\fJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0007J\u0006\u0010\u0011\u001a\u00020\u0012J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalyticsUtils;", "", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "<init>", "(Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;)V", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lkotlinx/coroutines/CoroutineDispatcher;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "selected", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "reservations", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationDataClass;", "getSelectedReservation", "getReservationsData", "isNotNullOrEmptyReservations", "", "recordLowTrustCheck", "", AnalyticsConstants.LOW_TRUST_NAME, "accessTokenStatus", "Lcom/disney/wdpro/httpclient/authentication/model/AccessTokenStatus;", "defaultDispatcher", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    public AtHomeAnalyticsUtils(ReservationsRepository reservationsRepository, CoroutineDispatcher dispatcher) {
        this(reservationsRepository);
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(dispatcher);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getSelectedReservation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getSelectedReservation$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    static final class C13091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C13091(Continuation<? super C13091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13091 c13091 = AtHomeAnalyticsUtils.this.new C13091(continuation);
            c13091.L$0 = obj;
            return c13091;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AtHomeAnalyticsUtils atHomeAnalyticsUtils;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AtHomeAnalyticsUtils$getSelectedReservation$1$deffered$1(AtHomeAnalyticsUtils.this, null), 3, null);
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
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C13091(null), 3, null);
        return this.selected;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getReservationsData$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeAnalyticsUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$getReservationsData$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AtHomeAnalyticsUtils.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AtHomeAnalyticsUtils atHomeAnalyticsUtils;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AtHomeAnalyticsUtils$getReservationsData$1$deffered$1(AtHomeAnalyticsUtils.this, null), 3, null);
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
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3, null);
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
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.utils.AtHomeAnalyticsUtils$recordLowTrustCheck$1", f = "AtHomeAnalyticsUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AccessTokenStatus $accessTokenStatus;
        final /* synthetic */ AtHomeAnalytics $atHomeAnalytics;
        final /* synthetic */ boolean $isLowTrust;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13101(AtHomeAnalytics atHomeAnalytics, boolean z, AccessTokenStatus accessTokenStatus, Continuation<? super C13101> continuation) {
            super(2, continuation);
            this.$atHomeAnalytics = atHomeAnalytics;
            this.$isLowTrust = z;
            this.$accessTokenStatus = accessTokenStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13101(this.$atHomeAnalytics, this.$isLowTrust, this.$accessTokenStatus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, defaultDispatcher, null, new C13101(atHomeAnalytics, isLowTrust, accessTokenStatus, null), 2, null);
    }
}
