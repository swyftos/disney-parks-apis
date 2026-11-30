package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MediatorLiveData;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao;
import com.disney.wdpro.commons.livedata.TransformationsKt;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.model.DisneyUnchartedAdventureLearnMore;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import javax.inject.Named;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import retrofit2.Response;

/* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\u001aJ\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u0012\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\b\u0010!\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0011 \u0014*\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u00100\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/DisneyUnchartedAdventureLearnMoreRepository;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "disneyUnchartedAdventureLearnMoreDao", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDao;", "dclApplicationGlobalActionListener", "Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDao;Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "disneyUnchartedAdventureLearnMoreMediatorLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "disneyUnchartedAdventureLearnMoreFlow", "Lkotlinx/coroutines/flow/Flow;", "kotlin.jvm.PlatformType", "getDisneyUnchartedAdventureLearnMoreFlow", "()Lkotlinx/coroutines/flow/Flow;", "repoScope", "Lkotlinx/coroutines/CoroutineScope;", "fetchScreenContent", "", "fetchScreenContent$disney_dcl_release", "fetchDisneyUnchartedAdventureLearnMoreContent", "handleErrorOnNoData", "saveMoreScreenContent", "disneyUnchartedAdventureLearnMore", "Lcom/go/disney/disneycruise/onboard/model/DisneyUnchartedAdventureLearnMore;", "clearAppData", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDisneyUnchartedAdventureLearnMoreRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUnchartedAdventureLearnMoreRepository.kt\ncom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/DisneyUnchartedAdventureLearnMoreRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
public final class DisneyUnchartedAdventureLearnMoreRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final DclApplicationGlobalActionListener dclApplicationGlobalActionListener;
    private final DisneyUnchartedAdventureLearnMoreDao disneyUnchartedAdventureLearnMoreDao;
    private final Flow<Resource<Template38>> disneyUnchartedAdventureLearnMoreFlow;
    private final MediatorLiveData<Resource<Template38>> disneyUnchartedAdventureLearnMoreMediatorLiveData;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final CoroutineScope repoScope;

    @Inject
    public DisneyUnchartedAdventureLearnMoreRepository(AssemblyServiceApiClient assemblyServiceApiClient, DisneyUnchartedAdventureLearnMoreDao disneyUnchartedAdventureLearnMoreDao, DclApplicationGlobalActionListener dclApplicationGlobalActionListener, NetworkConnectionHelper networkConnectionHelper, @Named("IoDispatcher") CoroutineDispatcher defaultDispatcher) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(disneyUnchartedAdventureLearnMoreDao, "disneyUnchartedAdventureLearnMoreDao");
        Intrinsics.checkNotNullParameter(dclApplicationGlobalActionListener, "dclApplicationGlobalActionListener");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.disneyUnchartedAdventureLearnMoreDao = disneyUnchartedAdventureLearnMoreDao;
        this.dclApplicationGlobalActionListener = dclApplicationGlobalActionListener;
        this.networkConnectionHelper = networkConnectionHelper;
        MediatorLiveData<Resource<Template38>> mediatorLiveData = new MediatorLiveData<>();
        this.disneyUnchartedAdventureLearnMoreMediatorLiveData = mediatorLiveData;
        this.disneyUnchartedAdventureLearnMoreFlow = FlowLiveDataConversions.asFlow(mediatorLiveData);
        this.repoScope = CoroutineScopeKt.CoroutineScope(defaultDispatcher.plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
        fetchScreenContent$disney_dcl_release();
    }

    public final Flow<Resource<Template38>> getDisneyUnchartedAdventureLearnMoreFlow() {
        return this.disneyUnchartedAdventureLearnMoreFlow;
    }

    public final void fetchScreenContent$disney_dcl_release() {
        this.disneyUnchartedAdventureLearnMoreMediatorLiveData.addSource(TransformationsKt.map(this.disneyUnchartedAdventureLearnMoreDao.getDisneyUnchartedAdventureLearnMoreLiveData(), new Function1() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyUnchartedAdventureLearnMoreRepository.fetchScreenContent$lambda$2(this.f$0, (DisneyUnchartedAdventureLearnMore) obj);
            }
        }), new DisneyUnchartedAdventureLearnMoreRepository$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyUnchartedAdventureLearnMoreRepository.fetchScreenContent$lambda$3(this.f$0, (Resource) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Resource fetchScreenContent$lambda$2(DisneyUnchartedAdventureLearnMoreRepository disneyUnchartedAdventureLearnMoreRepository, DisneyUnchartedAdventureLearnMore disneyUnchartedAdventureLearnMore) {
        Resource error;
        if (disneyUnchartedAdventureLearnMore == null) {
            return disneyUnchartedAdventureLearnMoreRepository.networkConnectionHelper.isConnectedToShipNetwork() ? new Resource.Loading() : new Resource.Error("");
        }
        try {
            String json = GsonInstrumentation.toJson(new Gson(), disneyUnchartedAdventureLearnMore);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Template38 pageFromJson = GenericSectionsMapper.getPageFromJson(json);
            if (pageFromJson != null) {
                error = new Resource.Success(pageFromJson);
            } else {
                error = new Resource.Error("");
            }
            return error;
        } catch (Exception unused) {
            return new Resource.Error("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchScreenContent$lambda$3(DisneyUnchartedAdventureLearnMoreRepository disneyUnchartedAdventureLearnMoreRepository, Resource resource) {
        disneyUnchartedAdventureLearnMoreRepository.disneyUnchartedAdventureLearnMoreMediatorLiveData.setValue(resource);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository$fetchDisneyUnchartedAdventureLearnMoreContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository$fetchDisneyUnchartedAdventureLearnMoreContent$1", f = "DisneyUnchartedAdventureLearnMoreRepository.kt", i = {}, l = {82, 87}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyUnchartedAdventureLearnMoreRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r6, r1, r5) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AssemblyServiceApiClient assemblyServiceApiClient = DisneyUnchartedAdventureLearnMoreRepository.this.assemblyServiceApiClient;
                    this.label = 1;
                    obj = assemblyServiceApiClient.getDisneyUnchartedAdventureLearnMore(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                Response response = (Response) obj;
                if (response.isSuccessful()) {
                    DisneyUnchartedAdventureLearnMoreRepository.this.saveMoreScreenContent((DisneyUnchartedAdventureLearnMore) response.body());
                } else if (response.code() != 401) {
                    if (DisneyUnchartedAdventureLearnMoreRepository.this.disneyUnchartedAdventureLearnMoreDao.getDisneyUnchartedAdventureLearnMore() == null) {
                        DisneyUnchartedAdventureLearnMoreRepository.this.handleErrorOnNoData();
                    } else {
                        return Unit.INSTANCE;
                    }
                } else {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C01231 c01231 = new C01231(DisneyUnchartedAdventureLearnMoreRepository.this, null);
                    this.label = 2;
                }
            } catch (Exception unused) {
                DisneyUnchartedAdventureLearnMoreRepository.this.handleErrorOnNoData();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository$fetchDisneyUnchartedAdventureLearnMoreContent$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreRepository.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.DisneyUnchartedAdventureLearnMoreRepository$fetchDisneyUnchartedAdventureLearnMoreContent$1$1", f = "DisneyUnchartedAdventureLearnMoreRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ DisneyUnchartedAdventureLearnMoreRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01231(DisneyUnchartedAdventureLearnMoreRepository disneyUnchartedAdventureLearnMoreRepository, Continuation<? super C01231> continuation) {
                super(2, continuation);
                this.this$0 = disneyUnchartedAdventureLearnMoreRepository;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01231(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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

    public final void fetchDisneyUnchartedAdventureLearnMoreContent() {
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new AnonymousClass1(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleErrorOnNoData() {
        if (this.disneyUnchartedAdventureLearnMoreMediatorLiveData.getValue() instanceof Resource.Success) {
            return;
        }
        this.disneyUnchartedAdventureLearnMoreMediatorLiveData.postValue(new Resource.Error(""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveMoreScreenContent(DisneyUnchartedAdventureLearnMore disneyUnchartedAdventureLearnMore) {
        if (disneyUnchartedAdventureLearnMore != null) {
            this.disneyUnchartedAdventureLearnMoreDao.insert(disneyUnchartedAdventureLearnMore);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAppData() {
        this.dclApplicationGlobalActionListener.clearAppData();
    }
}
