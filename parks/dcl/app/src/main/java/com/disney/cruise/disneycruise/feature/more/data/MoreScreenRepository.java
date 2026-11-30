package com.disney.cruise.disneycruise.feature.more.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.disney.cruise.disneycruise.feature.more.analytics.MoreScreenNewRelicHandler;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao;
import com.disney.wdpro.commons.livedata.TransformationsKt;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template43;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.model.more.MoreScreenContent;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.util.CoroutineDispatcherProvider;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;
import org.bouncycastle.asn1.eac.EACTags;
import org.jivesoftware.smack.sasl.packet.SaslNonza;
import retrofit2.Response;

/* JADX INFO: compiled from: MoreScreenRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0016\u001a\u00020\u0017J$\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u001a\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010&\u001a\u00020\"H\u0002J\u0010\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u001bH\u0002J\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120*J\b\u0010+\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/data/MoreScreenRepository;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "moreScreenDao", "Lcom/disney/cruise/disneycruise/feature/more/data/db/MoreScreenDao;", "dclApplicationGlobalActionListener", "Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;", "moreScreenNewRelicHandler", "Lcom/disney/cruise/disneycruise/feature/more/analytics/MoreScreenNewRelicHandler;", "dispatcherProvider", "Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/disney/cruise/disneycruise/feature/more/data/db/MoreScreenDao;Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;Lcom/disney/cruise/disneycruise/feature/more/analytics/MoreScreenNewRelicHandler;Lcom/go/disney/disneycruise/util/CoroutineDispatcherProvider;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;)V", "moreScreenContentMediatorLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template43;", "repoScope", "Lkotlinx/coroutines/CoroutineScope;", "fetchMoreScreenContent", "", "handleSuccessfulResponse", SaslNonza.Response.ELEMENT, "Lretrofit2/Response;", "Lcom/go/disney/disneycruise/onboard/model/more/MoreScreenContent;", "startTime", "", "(Lretrofit2/Response;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleErrorOnNoData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldIgnoreDaoUpdate", "", "incoming", "mapMoreScreenContentToResource", "content", "publishCachedMoreScreenContent", "saveMoreScreenContent", "moreScreenContent", "getMoreScreenContent", "Landroidx/lifecycle/LiveData;", "clearAppData", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMoreScreenRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreScreenRepository.kt\ncom/disney/cruise/disneycruise/feature/more/data/MoreScreenRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class MoreScreenRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final DclApplicationGlobalActionListener dclApplicationGlobalActionListener;
    private final CoroutineDispatcherProvider dispatcherProvider;
    private final MediatorLiveData<Resource<Template43>> moreScreenContentMediatorLiveData;
    private final MoreScreenDao moreScreenDao;
    private final MoreScreenNewRelicHandler moreScreenNewRelicHandler;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final CoroutineScope repoScope;

    @Inject
    public MoreScreenRepository(AssemblyServiceApiClient assemblyServiceApiClient, MoreScreenDao moreScreenDao, DclApplicationGlobalActionListener dclApplicationGlobalActionListener, MoreScreenNewRelicHandler moreScreenNewRelicHandler, CoroutineDispatcherProvider dispatcherProvider, NetworkConnectionHelper networkConnectionHelper) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(moreScreenDao, "moreScreenDao");
        Intrinsics.checkNotNullParameter(dclApplicationGlobalActionListener, "dclApplicationGlobalActionListener");
        Intrinsics.checkNotNullParameter(moreScreenNewRelicHandler, "moreScreenNewRelicHandler");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.moreScreenDao = moreScreenDao;
        this.dclApplicationGlobalActionListener = dclApplicationGlobalActionListener;
        this.moreScreenNewRelicHandler = moreScreenNewRelicHandler;
        this.dispatcherProvider = dispatcherProvider;
        this.networkConnectionHelper = networkConnectionHelper;
        MediatorLiveData<Resource<Template43>> mediatorLiveData = new MediatorLiveData<>();
        this.moreScreenContentMediatorLiveData = mediatorLiveData;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(dispatcherProvider.getIo().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
        this.repoScope = CoroutineScope;
        mediatorLiveData.setValue(new Resource.Loading());
        mediatorLiveData.addSource(TransformationsKt.map(moreScreenDao.getMoreScreenContentLiveData(), new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenRepository._init_$lambda$0(this.f$0, (MoreScreenContent) obj);
            }
        }), new MoreScreenRepository$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenRepository._init_$lambda$1(this.f$0, (Resource) obj);
            }
        }));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass3(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Resource _init_$lambda$0(MoreScreenRepository moreScreenRepository, MoreScreenContent moreScreenContent) {
        Resource<Template43> resourceMapMoreScreenContentToResource = moreScreenRepository.mapMoreScreenContentToResource(moreScreenContent);
        return resourceMapMoreScreenContentToResource == null ? new Resource.Loading() : resourceMapMoreScreenContentToResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(MoreScreenRepository moreScreenRepository, Resource resource) {
        Intrinsics.checkNotNull(resource);
        if (moreScreenRepository.shouldIgnoreDaoUpdate(resource)) {
            return Unit.INSTANCE;
        }
        moreScreenRepository.moreScreenContentMediatorLiveData.setValue(resource);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$3, reason: invalid class name */
    /* JADX INFO: compiled from: MoreScreenRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$3", f = "MoreScreenRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MoreScreenRepository.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MoreScreenRepository.this.publishCachedMoreScreenContent();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$fetchMoreScreenContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: MoreScreenRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$fetchMoreScreenContent$1", f = "MoreScreenRepository.kt", i = {1}, l = {EACTags.CARDHOLDER_HANDWRITTEN_SIGNATURE, 72, EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY, EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID, EACTags.ANSWER_TO_RESET, 85}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MoreScreenRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0065 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0016, B:12:0x0020, B:25:0x005d, B:27:0x0065, B:30:0x0071, B:32:0x0079, B:35:0x0095, B:22:0x0047), top: B:43:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x0070  */
        /* JADX WARN: Code duplicated, block: B:30:0x0071 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0016, B:12:0x0020, B:25:0x005d, B:27:0x0065, B:30:0x0071, B:32:0x0079, B:35:0x0095, B:22:0x0047), top: B:43:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0079 A[Catch: Exception -> 0x001b, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0016, B:12:0x0020, B:25:0x005d, B:27:0x0065, B:30:0x0071, B:32:0x0079, B:35:0x0095, B:22:0x0047), top: B:43:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0094  */
        /* JADX WARN: Code duplicated, block: B:35:0x0095 A[Catch: Exception -> 0x001b, TRY_LEAVE, TryCatch #0 {Exception -> 0x001b, blocks: (B:7:0x0016, B:12:0x0020, B:25:0x005d, B:27:0x0065, B:30:0x0071, B:32:0x0079, B:35:0x0095, B:22:0x0047), top: B:43:0x0006 }] */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        
            if (r6.handleErrorOnNoData(r5) == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
        
            if (r6.handleErrorOnNoData(r5) == r0) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b2, code lost:
        
            if (r6.handleErrorOnNoData(r5) == r0) goto L40;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long jCurrentTimeMillis;
            Response response;
            CoroutineDispatcher main;
            C01251 c01251;
            MoreScreenRepository moreScreenRepository;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        if (!MoreScreenRepository.this.networkConnectionHelper.isConnectedToShipNetwork()) {
                            MoreScreenRepository moreScreenRepository2 = MoreScreenRepository.this;
                            this.label = 1;
                            break;
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            AssemblyServiceApiClient assemblyServiceApiClient = MoreScreenRepository.this.assemblyServiceApiClient;
                            this.J$0 = jCurrentTimeMillis;
                            this.label = 2;
                            obj = assemblyServiceApiClient.getMoreScreenContent(this);
                            if (obj != coroutine_suspended) {
                                response = (Response) obj;
                                if (response.isSuccessful()) {
                                    moreScreenRepository = MoreScreenRepository.this;
                                    this.label = 3;
                                    if (moreScreenRepository.handleSuccessfulResponse(response, jCurrentTimeMillis, this) == coroutine_suspended) {
                                    }
                                    return Unit.INSTANCE;
                                }
                                if (response.code() == 401) {
                                    main = MoreScreenRepository.this.dispatcherProvider.getMain();
                                    c01251 = new C01251(MoreScreenRepository.this, null);
                                    this.label = 4;
                                    if (BuildersKt.withContext(main, c01251, this) == coroutine_suspended) {
                                    }
                                    return Unit.INSTANCE;
                                }
                                MoreScreenRepository moreScreenRepository3 = MoreScreenRepository.this;
                                this.label = 5;
                                break;
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 2:
                        jCurrentTimeMillis = this.J$0;
                        ResultKt.throwOnFailure(obj);
                        response = (Response) obj;
                        if (response.isSuccessful()) {
                            moreScreenRepository = MoreScreenRepository.this;
                            this.label = 3;
                            if (moreScreenRepository.handleSuccessfulResponse(response, jCurrentTimeMillis, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        if (response.code() == 401) {
                            main = MoreScreenRepository.this.dispatcherProvider.getMain();
                            c01251 = new C01251(MoreScreenRepository.this, null);
                            this.label = 4;
                            if (BuildersKt.withContext(main, c01251, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        MoreScreenRepository moreScreenRepository4 = MoreScreenRepository.this;
                        this.label = 5;
                        break;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e) {
                DLog.e(e, "Exception in requesting more screen content", new Object[0]);
                MoreScreenRepository moreScreenRepository5 = MoreScreenRepository.this;
                this.label = 6;
            }
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$fetchMoreScreenContent$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MoreScreenRepository.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$fetchMoreScreenContent$1$1", f = "MoreScreenRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MoreScreenRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01251(MoreScreenRepository moreScreenRepository, Continuation<? super C01251> continuation) {
                super(2, continuation);
                this.this$0 = moreScreenRepository;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01251(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.clearAppData();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void fetchMoreScreenContent() {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSuccessfulResponse(Response<MoreScreenContent> response, long j, Continuation<? super Unit> continuation) {
        JsonElement moreScreen;
        if (response.code() == 204 && this.moreScreenDao.getMoreScreenContent() == null) {
            Object objHandleErrorOnNoData = handleErrorOnNoData(continuation);
            return objHandleErrorOnNoData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleErrorOnNoData : Unit.INSTANCE;
        }
        MoreScreenNewRelicHandler moreScreenNewRelicHandler = this.moreScreenNewRelicHandler;
        MoreScreenContent moreScreenContentBody = response.body();
        JsonObject asJsonObject = (moreScreenContentBody == null || (moreScreen = moreScreenContentBody.getMoreScreen()) == null) ? null : moreScreen.getAsJsonObject();
        String simpleName = MoreScreenRepository.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        moreScreenNewRelicHandler.trackMoreScreenContents(asJsonObject, simpleName, System.currentTimeMillis() - j);
        MoreScreenContent moreScreenContentBody2 = response.body();
        if (moreScreenContentBody2 != null) {
            saveMoreScreenContent(moreScreenContentBody2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleErrorOnNoData(Continuation<? super Unit> continuation) {
        Object objWithContext;
        return ((this.moreScreenContentMediatorLiveData.getValue() instanceof Resource.Success) || publishCachedMoreScreenContent() || (objWithContext = BuildersKt.withContext(this.dispatcherProvider.getMain(), new AnonymousClass2(null), continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objWithContext;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$handleErrorOnNoData$2, reason: invalid class name */
    /* JADX INFO: compiled from: MoreScreenRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.more.data.MoreScreenRepository$handleErrorOnNoData$2", f = "MoreScreenRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MoreScreenRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!(MoreScreenRepository.this.moreScreenContentMediatorLiveData.getValue() instanceof Resource.Success)) {
                    MoreScreenRepository.this.moreScreenContentMediatorLiveData.setValue(new Resource.Error(""));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean shouldIgnoreDaoUpdate(Resource<Template43> incoming) {
        Resource<Template43> value = this.moreScreenContentMediatorLiveData.getValue();
        if (value == null) {
            return false;
        }
        if (!(value instanceof Resource.Success) || (incoming instanceof Resource.Success)) {
            return (value instanceof Resource.Error) && (incoming instanceof Resource.Loading);
        }
        return true;
    }

    private final Resource<Template43> mapMoreScreenContentToResource(MoreScreenContent content) {
        if (content == null) {
            return null;
        }
        try {
            JsonElement moreScreen = content.getMoreScreen();
            String string = moreScreen != null ? moreScreen.toString() : null;
            if (string == null) {
                string = "";
            }
            Template templateFromJson = GenericSectionsMapper.getTemplateFromJson(string);
            if (templateFromJson != null) {
                Template template = templateFromJson instanceof Template43 ? templateFromJson : null;
                if (template != null) {
                    return new Resource.Success((Template43) template);
                }
            }
            return new Resource.Error("");
        } catch (Exception e) {
            DLog.e(e, "Exception in parsing more screen content", new Object[0]);
            return new Resource.Error("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean publishCachedMoreScreenContent() {
        Resource<Template43> resourceMapMoreScreenContentToResource = mapMoreScreenContentToResource(this.moreScreenDao.getMoreScreenContent());
        if (!(resourceMapMoreScreenContentToResource instanceof Resource.Success)) {
            return false;
        }
        this.moreScreenContentMediatorLiveData.postValue(resourceMapMoreScreenContentToResource);
        return true;
    }

    private final void saveMoreScreenContent(MoreScreenContent moreScreenContent) {
        try {
            this.moreScreenDao.insert(moreScreenContent);
        } catch (Exception e) {
            DLog.e(e, "Exception in inserting more screen content to db", new Object[0]);
        }
    }

    public final LiveData<Resource<Template43>> getMoreScreenContent() {
        return this.moreScreenContentMediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAppData() {
        this.dclApplicationGlobalActionListener.clearAppData();
    }
}
