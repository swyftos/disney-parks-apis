package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.SingleLiveEvent;
import com.go.disney.disneycruise.athome.analytics.AtHomeMagicBandGuideAnalytics;
import com.go.disney.disneycruise.athome.repository.AtHomeMagicBandGuideRepository;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.AtHomeMagicBandGuideViewState;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.MBGuideError;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.MBGuideLoading;
import com.go.disney.disneycruise.athome.viewmodel.viewstate.MBGuideSuccess;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.sdui.templates.Template421;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.deeplink.manager.ActionManager;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.sdui.viewmodel.GenericServiceDrivenViewModel;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.google.gson.JsonElement;
import javax.inject.Inject;
import javax.inject.Named;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: AtHomeMagicBandGuideViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandGuideViewModel;", "Lcom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel;", "magicBandGuideRepository", "Lcom/go/disney/disneycruise/athome/repository/AtHomeMagicBandGuideRepository;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "atHomeMagicBandGuideAnalytics", "Lcom/go/disney/disneycruise/athome/analytics/AtHomeMagicBandGuideAnalytics;", "actionManager", "Lcom/go/disney/disneycruise/deeplink/manager/ActionManager;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "<init>", "(Lcom/go/disney/disneycruise/athome/repository/AtHomeMagicBandGuideRepository;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/athome/analytics/AtHomeMagicBandGuideAnalytics;Lcom/go/disney/disneycruise/deeplink/manager/ActionManager;Lcom/go/disney/disneycruise/navigation/DclRouter;)V", "_magicBandHalfStackAction", "Lcom/go/disney/disneycruise/athome/SingleLiveEvent;", "", "magicBandHalfStackAction", "Lkotlinx/coroutines/flow/Flow;", "getMagicBandHalfStackAction", "()Lkotlinx/coroutines/flow/Flow;", "_mbGuideViewState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/go/disney/disneycruise/athome/viewmodel/viewstate/AtHomeMagicBandGuideViewState;", "mbGuideViewState", "getMbGuideViewState", "fetchMagicBandGuide", "", "onClickManageHalfStack", "getTemplate421", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template421;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AtHomeMagicBandGuideViewModel extends GenericServiceDrivenViewModel {
    public static final int $stable = 8;
    private final SingleLiveEvent<String> _magicBandHalfStackAction;
    private final MutableStateFlow<AtHomeMagicBandGuideViewState> _mbGuideViewState;
    private final AtHomeMagicBandGuideAnalytics atHomeMagicBandGuideAnalytics;
    private final AtHomeMagicBandGuideRepository magicBandGuideRepository;
    private final Flow<String> magicBandHalfStackAction;
    private final Flow<AtHomeMagicBandGuideViewState> mbGuideViewState;
    private final ResourceProvider resourceProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AtHomeMagicBandGuideViewModel(AtHomeMagicBandGuideRepository magicBandGuideRepository, ResourceProvider resourceProvider, AtHomeMagicBandGuideAnalytics atHomeMagicBandGuideAnalytics, ActionManager actionManager, @Named(Constants.AT_HOME_DCL_ROUTER) DclRouter dclRouter) {
        super(atHomeMagicBandGuideAnalytics, actionManager, dclRouter);
        Intrinsics.checkNotNullParameter(magicBandGuideRepository, "magicBandGuideRepository");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(atHomeMagicBandGuideAnalytics, "atHomeMagicBandGuideAnalytics");
        Intrinsics.checkNotNullParameter(actionManager, "actionManager");
        Intrinsics.checkNotNullParameter(dclRouter, "dclRouter");
        this.magicBandGuideRepository = magicBandGuideRepository;
        this.resourceProvider = resourceProvider;
        this.atHomeMagicBandGuideAnalytics = atHomeMagicBandGuideAnalytics;
        SingleLiveEvent<String> singleLiveEvent = new SingleLiveEvent<>();
        this._magicBandHalfStackAction = singleLiveEvent;
        this.magicBandHalfStackAction = FlowLiveDataConversions.asFlow(singleLiveEvent);
        MutableStateFlow<AtHomeMagicBandGuideViewState> MutableStateFlow = StateFlowKt.MutableStateFlow(MBGuideLoading.INSTANCE);
        this._mbGuideViewState = MutableStateFlow;
        this.mbGuideViewState = MutableStateFlow;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        fetchMagicBandGuide();
    }

    public final Flow<String> getMagicBandHalfStackAction() {
        return this.magicBandHalfStackAction;
    }

    public final Flow<AtHomeMagicBandGuideViewState> getMbGuideViewState() {
        return this.mbGuideViewState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeMagicBandGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel$1", f = "AtHomeMagicBandGuideViewModel.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeMagicBandGuideViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AtHomeMagicBandGuideViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAtHomeMagicBandGuideViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeMagicBandGuideViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/AtHomeMagicBandGuideViewModel$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
        static final class C01511<T> implements FlowCollector {
            final /* synthetic */ AtHomeMagicBandGuideViewModel this$0;

            C01511(AtHomeMagicBandGuideViewModel atHomeMagicBandGuideViewModel) {
                this.this$0 = atHomeMagicBandGuideViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
            
                if (r5.emit(r6, r0) == r1) goto L27;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
            
                if (r6.emit(r7, r0) == r1) goto L27;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Resource<? extends JsonElement> resource, Continuation<? super Unit> continuation) {
                AtHomeMagicBandGuideViewModel$1$1$emit$1 atHomeMagicBandGuideViewModel$1$1$emit$1;
                if (continuation instanceof AtHomeMagicBandGuideViewModel$1$1$emit$1) {
                    atHomeMagicBandGuideViewModel$1$1$emit$1 = (AtHomeMagicBandGuideViewModel$1$1$emit$1) continuation;
                    int i = atHomeMagicBandGuideViewModel$1$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        atHomeMagicBandGuideViewModel$1$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        atHomeMagicBandGuideViewModel$1$1$emit$1 = new AtHomeMagicBandGuideViewModel$1$1$emit$1(this, continuation);
                    }
                } else {
                    atHomeMagicBandGuideViewModel$1$1$emit$1 = new AtHomeMagicBandGuideViewModel$1$1$emit$1(this, continuation);
                }
                Object obj = atHomeMagicBandGuideViewModel$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = atHomeMagicBandGuideViewModel$1$1$emit$1.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (resource instanceof Resource.Success) {
                        this.this$0.init(String.valueOf(((Resource.Success) resource).getData()));
                        MutableStateFlow mutableStateFlow = this.this$0._mbGuideViewState;
                        MBGuideSuccess mBGuideSuccess = MBGuideSuccess.INSTANCE;
                        atHomeMagicBandGuideViewModel$1$1$emit$1.label = 1;
                    } else if (resource instanceof Resource.Error) {
                        MutableStateFlow mutableStateFlow2 = this.this$0._mbGuideViewState;
                        MBGuideError mBGuideError = MBGuideError.INSTANCE;
                        atHomeMagicBandGuideViewModel$1$1$emit$1.L$0 = this;
                        atHomeMagicBandGuideViewModel$1$1$emit$1.label = 2;
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (C01511) atHomeMagicBandGuideViewModel$1$1$emit$1.L$0;
                ResultKt.throwOnFailure(obj);
                Template421 template421 = this.this$0.getTemplate421();
                if (template421 != null) {
                    this.this$0.setErrorState(template421);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((Resource<? extends JsonElement>) obj, (Continuation<? super Unit>) continuation);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Resource<JsonElement>> magicBandGuideFlow = AtHomeMagicBandGuideViewModel.this.magicBandGuideRepository.getMagicBandGuideFlow();
                C01511 c01511 = new C01511(AtHomeMagicBandGuideViewModel.this);
                this.label = 1;
                if (magicBandGuideFlow.collect(c01511, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel$fetchMagicBandGuide$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AtHomeMagicBandGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeMagicBandGuideViewModel$fetchMagicBandGuide$1", f = "AtHomeMagicBandGuideViewModel.kt", i = {}, l = {EACTags.MESSAGE_REFERENCE, 72}, m = "invokeSuspend", n = {}, s = {})
    static final class C13151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13151(Continuation<? super C13151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeMagicBandGuideViewModel.this.new C13151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r5.fetchMagicBandGuide(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = AtHomeMagicBandGuideViewModel.this._mbGuideViewState;
                MBGuideLoading mBGuideLoading = MBGuideLoading.INSTANCE;
                this.label = 1;
                if (mutableStateFlow.emit(mBGuideLoading, this) != coroutine_suspended) {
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
            AtHomeMagicBandGuideRepository atHomeMagicBandGuideRepository = AtHomeMagicBandGuideViewModel.this.magicBandGuideRepository;
            this.label = 2;
        }
    }

    public final void fetchMagicBandGuide() {
        showLoadingState();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C13151(null), 3, null);
    }

    public final void onClickManageHalfStack() {
        this._magicBandHalfStackAction.setValue("magic-bands/halfstack");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Template421 getTemplate421() {
        return GenericSectionsMapperUtilsKt.buildTemplate421(new MessageWithIconViewRM(new MessageWithIcon(ResourceProvider.getString$default(this.resourceProvider, R$string.guide_screen_page_error_message, null, 2, null), ResourceProvider.getString$default(this.resourceProvider, R$string.dcl_logo_error_icon, null, 2, null), null, Integer.valueOf(R$dimen.margin40), null, null, null, Integer.valueOf(R$dimen.font_size_30), null, null, 884, null)));
    }
}
