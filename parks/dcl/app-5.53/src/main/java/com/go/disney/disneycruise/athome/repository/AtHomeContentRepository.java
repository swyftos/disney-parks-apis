package com.go.disney.disneycruise.athome.repository;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsLocalDataSource;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.contentpage.data.ContentRemoteSource;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.gson.JsonParseException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AtHomeContentRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/repository/AtHomeContentRepository;", "Lcom/go/disney/disneycruise/contentpage/data/ContentRepository;", "remoteSource", "Lcom/go/disney/disneycruise/contentpage/data/ContentRemoteSource;", "reservationsLocalDataSource", "Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;", "dispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "settings", "Lcom/go/disney/disneycruise/athome/profile/settings/Settings;", "<init>", "(Lcom/go/disney/disneycruise/contentpage/data/ContentRemoteSource;Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsLocalDataSource;Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/athome/profile/settings/Settings;)V", "getContentPage", "Lkotlinx/coroutines/flow/Flow;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "contentId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalJsonResource", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomeContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeContentRepository.kt\ncom/go/disney/disneycruise/athome/repository/AtHomeContentRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class AtHomeContentRepository implements ContentRepository {
    public static final String AT_HOME_CONTENT_REPOSITORY_KEY = "AtHomeContentRepository";
    private final CoroutineDispatcherProvider dispatcherProvider;
    private final ContentRemoteSource remoteSource;
    private final ReservationsLocalDataSource reservationsLocalDataSource;
    private final ResourceProvider resourceProvider;
    private final Settings settings;
    public static final int $stable = 8;

    public AtHomeContentRepository(ContentRemoteSource contentRemoteSource, ReservationsLocalDataSource reservationsLocalDataSource, CoroutineDispatcherProvider coroutineDispatcherProvider, ResourceProvider resourceProvider, Settings settings) {
        Intrinsics.checkNotNullParameter(contentRemoteSource, "remoteSource");
        Intrinsics.checkNotNullParameter(reservationsLocalDataSource, "reservationsLocalDataSource");
        Intrinsics.checkNotNullParameter(coroutineDispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.remoteSource = contentRemoteSource;
        this.reservationsLocalDataSource = reservationsLocalDataSource;
        this.dispatcherProvider = coroutineDispatcherProvider;
        this.resourceProvider = resourceProvider;
        this.settings = settings;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.repository.AtHomeContentRepository$getContentPage$2, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeContentRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.repository.AtHomeContentRepository$getContentPage$2", f = "AtHomeContentRepository.kt", i = {0, 1, 2}, l = {DelegateType.CONNECT_TO_NETWORK, DelegateType.NO_RESERVATION, DelegateType.SMALL_CARD_CAROUSEL}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Resource<? extends Template42>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $contentId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$contentId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AtHomeContentRepository.this.new AnonymousClass2(this.$contentId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(FlowCollector<? super Resource<Template42>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
        
            if (r1.emit((com.go.disney.disneycruise.data.model.Resource) r8, r7) == r0) goto L26;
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
                ReservationsLocalDataSource reservationsLocalDataSource = AtHomeContentRepository.this.reservationsLocalDataSource;
                this.L$0 = flowCollector2;
                this.label = 1;
                Object selectedReservation = reservationsLocalDataSource.getSelectedReservation(this);
                if (selectedReservation != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    obj = selectedReservation;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = flowCollector;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            Item item = (Item) obj;
            String confirmationNumber = item != null ? item.getConfirmationNumber() : null;
            if (confirmationNumber != null) {
                AtHomeContentRepository atHomeContentRepository = AtHomeContentRepository.this;
                String str = this.$contentId;
                ContentRemoteSource contentRemoteSource = atHomeContentRepository.remoteSource;
                this.L$0 = flowCollector;
                this.label = 2;
                obj = contentRemoteSource.getContentPage(str, confirmationNumber, this);
                if (obj != coroutine_suspended) {
                    this.L$0 = flowCollector;
                    this.label = 3;
                }
                return coroutine_suspended;
            }
            new Resource.Error(null, 1, null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.go.disney.disneycruise.contentpage.data.ContentRepository
    public Object getContentPage(String str, Continuation<? super Flow<? extends Resource<Template42>>> continuation) {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(str, null)), this.dispatcherProvider.getIo());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
    private final Resource<Template42> getLocalJsonResource(String contentId) throws JsonParseException {
        try {
            Template templateFromJson = GenericSectionsMapper.getTemplateFromJson(this.resourceProvider.loadJsonFromFile(contentId));
            if (templateFromJson == null || !(templateFromJson instanceof Template42)) {
                templateFromJson = null;
            }
            Intrinsics.checkNotNull(templateFromJson, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.sdui.templates.Template42");
            return new Resource.Success((Template42) templateFromJson);
        } catch (Exception unused) {
            return new Resource.Error(null, 1, null);
        }
    }
}
