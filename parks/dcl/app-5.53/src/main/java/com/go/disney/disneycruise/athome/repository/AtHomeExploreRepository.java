package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.common.model.sdui.templates.Template44;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.explore.data.ExploreRemoteSource;
import com.go.disney.disneycruise.explore.data.ExploreRepository;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AtHomeExploreRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fH\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/repository/AtHomeExploreRepository;", "Lcom/go/disney/disneycruise/explore/data/ExploreRepository;", "remoteSource", "Lcom/go/disney/disneycruise/explore/data/ExploreRemoteSource;", "reservationsLocalDataSource", "Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;", "dispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "settings", "Lcom/go/disney/disneycruise/athome/profile/settings/Settings;", "<init>", "(Lcom/go/disney/disneycruise/explore/data/ExploreRemoteSource;Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/athome/profile/settings/Settings;)V", "getExploreHome", "Lkotlinx/coroutines/flow/Flow;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template44;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AtHomeExploreRepository implements ExploreRepository {
    public static final String AT_HOME_EXPLORE_REPOSITORY_KEY = "AtHomeExploreRepository";
    private final CoroutineDispatcherProvider dispatcherProvider;
    private final ExploreRemoteSource remoteSource;
    private final ReservationsLocalDataSource reservationsLocalDataSource;
    private final ResourceProvider resourceProvider;
    private final Settings settings;
    public static final int $stable = 8;

    public AtHomeExploreRepository(ExploreRemoteSource exploreRemoteSource, ReservationsLocalDataSource reservationsLocalDataSource, CoroutineDispatcherProvider coroutineDispatcherProvider, ResourceProvider resourceProvider, Settings settings) {
        Intrinsics.checkNotNullParameter(exploreRemoteSource, "remoteSource");
        Intrinsics.checkNotNullParameter(reservationsLocalDataSource, "reservationsLocalDataSource");
        Intrinsics.checkNotNullParameter(coroutineDispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.remoteSource = exploreRemoteSource;
        this.reservationsLocalDataSource = reservationsLocalDataSource;
        this.dispatcherProvider = coroutineDispatcherProvider;
        this.resourceProvider = resourceProvider;
        this.settings = settings;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.repository.AtHomeExploreRepository$getExploreHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeExploreRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template44;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.repository.AtHomeExploreRepository$getExploreHome$2", f = "AtHomeExploreRepository.kt", i = {0, 1}, l = {DelegateType.CONNECT_TO_NETWORK, DelegateType.KEEP_UP_TO_DATE, DelegateType.NO_RESERVATION}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Resource<? extends Template44>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AtHomeExploreRepository.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(FlowCollector<? super Resource<Template44>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
        
            if (r1.emit((com.go.disney.disneycruise.data.model.Resource) r8, r7) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                ReservationsLocalDataSource reservationsLocalDataSource = AtHomeExploreRepository.this.reservationsLocalDataSource;
                this.L$0 = flowCollector2;
                this.label = 1;
                Object selectedReservationShipName = reservationsLocalDataSource.getSelectedReservationShipName(this);
                if (selectedReservationShipName != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    obj = selectedReservationShipName;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String lowerCase = StringsKt.substringAfter$default((String) obj, " ", (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            ExploreRemoteSource exploreRemoteSource = AtHomeExploreRepository.this.remoteSource;
            this.L$0 = flowCollector;
            this.label = 2;
            obj = exploreRemoteSource.getExploreHome(lowerCase, this);
            if (obj != coroutine_suspended) {
                this.L$0 = null;
                this.label = 3;
            }
            return coroutine_suspended;
        }
    }

    @Override // com.go.disney.disneycruise.explore.data.ExploreRepository
    public Object getExploreHome(Continuation<? super Flow<? extends Resource<Template44>>> continuation) {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(null)), this.dispatcherProvider.getIo());
    }
}
