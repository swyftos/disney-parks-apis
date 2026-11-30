package com.disney.cruise.disneycruise.feature.magicband;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.cruise.disneycruise.analytics.Template415Analytics;
import com.disney.cruise.disneycruise.feature.magicband.repositories.MagicBandGuideRepository;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel;
import com.go.disney.disneycruise.common.adapter.LoaderBorderRoundedRM;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.adapter.SmallCardRM;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.utils.DeeplinkUtils;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.MBPlusNewRelicModule;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: MagicBandGuideViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 =2\u00020\u0001:\u0001=B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u0010J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0010J\u0017\u0010$\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020,0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010.R\u001f\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0/8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R\u001e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010.R\u001f\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0/8\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u00103R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/cruise/disneycruise/analytics/Template415Analytics;", "landingAnalytics", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "resourceProvider", "Lcom/disney/cruise/disneycruise/feature/magicband/repositories/MagicBandGuideRepository;", "magicBandGuideRepository", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lkotlinx/coroutines/CoroutineDispatcher;", "defaultDispatcher", "<init>", "(Lcom/disney/cruise/disneycruise/analytics/Template415Analytics;Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/disney/cruise/disneycruise/feature/magicband/repositories/MagicBandGuideRepository;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "setLoadingStateAndCallMagicBandGuide", "()V", "callMagicBandGuide", "fetchLandingPageContent", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", OnBoardMetricsAnalyticsConstants.SECTIONS, "trackNewRelic", "(Ljava/util/List;)V", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "actionEvent", "", "handleAction", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)Ljava/lang/String;", "", "forceLiveCall", "hasSavedState", "retrieveData", "(ZZ)V", "trackStateAnalytics", "onBackPressed", "onActionEvent", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "Lcom/disney/cruise/disneycruise/analytics/Template415Analytics;", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "Lcom/disney/cruise/disneycruise/feature/magicband/repositories/MagicBandGuideRepository;", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/sdui/view/GenericServiceDrivenScreenState;", "_screenStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "screenStateLiveData", "Landroidx/lifecycle/LiveData;", "getScreenStateLiveData", "()Landroidx/lifecycle/LiveData;", "_deepLink", "deepLink", "getDeepLink", "_localAction", "localAction", "getLocalAction", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "template38", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMagicBandGuideViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBandGuideViewModel.kt\ncom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,195:1\n1#2:196\n216#3,2:197\n*S KotlinDebug\n*F\n+ 1 MagicBandGuideViewModel.kt\ncom/disney/cruise/disneycruise/feature/magicband/MagicBandGuideViewModel\n*L\n159#1:197,2\n*E\n"})
public final class MagicBandGuideViewModel extends ViewModel {
    private MutableLiveData<String> _deepLink;
    private MutableLiveData<String> _localAction;
    private MutableLiveData<GenericServiceDrivenScreenState> _screenStateLiveData;
    private final AppMetricsHelper appMetricsHelper;
    private final LiveData<String> deepLink;
    private final CoroutineDispatcher defaultDispatcher;
    private final Template415Analytics landingAnalytics;
    private final LiveData<String> localAction;
    private final MagicBandGuideRepository magicBandGuideRepository;
    private final ResourceProvider resourceProvider;
    private final LiveData<GenericServiceDrivenScreenState> screenStateLiveData;
    private Template38 template38;

    @Inject
    public MagicBandGuideViewModel(Template415Analytics landingAnalytics, ResourceProvider resourceProvider, MagicBandGuideRepository magicBandGuideRepository, AppMetricsHelper appMetricsHelper, @Named("IoDispatcher") CoroutineDispatcher defaultDispatcher) {
        Intrinsics.checkNotNullParameter(landingAnalytics, "landingAnalytics");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(magicBandGuideRepository, "magicBandGuideRepository");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.landingAnalytics = landingAnalytics;
        this.resourceProvider = resourceProvider;
        this.magicBandGuideRepository = magicBandGuideRepository;
        this.appMetricsHelper = appMetricsHelper;
        this.defaultDispatcher = defaultDispatcher;
        MutableLiveData<GenericServiceDrivenScreenState> mutableLiveData = new MutableLiveData<>();
        this._screenStateLiveData = mutableLiveData;
        this.screenStateLiveData = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._deepLink = mutableLiveData2;
        this.deepLink = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this._localAction = mutableLiveData3;
        this.localAction = mutableLiveData3;
    }

    public final LiveData<GenericServiceDrivenScreenState> getScreenStateLiveData() {
        return this.screenStateLiveData;
    }

    public final LiveData<String> getDeepLink() {
        return this.deepLink;
    }

    public final LiveData<String> getLocalAction() {
        return this.localAction;
    }

    public static /* synthetic */ void retrieveData$default(MagicBandGuideViewModel magicBandGuideViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        magicBandGuideViewModel.retrieveData(z, z2);
    }

    public final void retrieveData(boolean forceLiveCall, boolean hasSavedState) {
        if (forceLiveCall) {
            setLoadingStateAndCallMagicBandGuide();
        } else if (hasSavedState) {
            fetchLandingPageContent();
        } else if (this._screenStateLiveData.getValue() == null) {
            setLoadingStateAndCallMagicBandGuide();
        }
    }

    private final void setLoadingStateAndCallMagicBandGuide() {
        this._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Loading(CollectionsKt.listOf(new LoaderBorderRoundedRM(R$string.msg_loading_accessibility_screen))));
        callMagicBandGuide();
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel$callMagicBandGuide$1, reason: invalid class name */
    /* JADX INFO: compiled from: MagicBandGuideViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel$callMagicBandGuide$1", f = "MagicBandGuideViewModel.kt", i = {}, l = {85, 86, 90}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MagicBandGuideViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r6, r2, r5) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r6, r3, r5) == r0) goto L22;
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
                MagicBandGuideRepository magicBandGuideRepository = MagicBandGuideViewModel.this.magicBandGuideRepository;
                this.label = 1;
                obj = magicBandGuideRepository.fetchMagicBandGuideContent(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            if (((Boolean) obj).booleanValue()) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C01241 c01241 = new C01241(MagicBandGuideViewModel.this, null);
                this.label = 2;
            } else {
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(MagicBandGuideViewModel.this, null);
                this.label = 3;
            }
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel$callMagicBandGuide$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MagicBandGuideViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel$callMagicBandGuide$1$1", f = "MagicBandGuideViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MagicBandGuideViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01241(MagicBandGuideViewModel magicBandGuideViewModel, Continuation<? super C01241> continuation) {
                super(2, continuation);
                this.this$0 = magicBandGuideViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01241(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.fetchLandingPageContent();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel$callMagicBandGuide$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: MagicBandGuideViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel$callMagicBandGuide$1$2", f = "MagicBandGuideViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MagicBandGuideViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(MagicBandGuideViewModel magicBandGuideViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = magicBandGuideViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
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
                    String string$default = ResourceProvider.getString$default(this.this$0.resourceProvider, R$string.msg_error_loading_screen, null, 2, null);
                    String string$default2 = ResourceProvider.getString$default(this.this$0.resourceProvider, R$string.warning_icon, null, 2, null);
                    String string$default3 = ResourceProvider.getString$default(this.this$0.resourceProvider, R$string.msg_error_accessibility_screen, null, 2, null);
                    int i = R$dimen.margin_small;
                    this.this$0._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Error(CollectionsKt.listOf(new MessageWithIconViewRM(new MessageWithIcon(string$default, string$default2, string$default3, Boxing.boxInt(R$dimen.margin_xxxlarge), Boxing.boxInt(i), null, null, null, null, Boxing.boxInt(R$drawable.half_stack_background), 480, null)))));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void callMagicBandGuide() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchLandingPageContent() {
        this.magicBandGuideRepository.getMagicBandGuideData(new DatabaseCallback<String>() { // from class: com.disney.cruise.disneycruise.feature.magicband.MagicBandGuideViewModel.fetchLandingPageContent.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(String data) {
                Intrinsics.checkNotNullParameter(data, "data");
                MagicBandGuideViewModel.this.template38 = GenericSectionsMapper.getPageFromJson(data);
                MagicBandGuideViewModel.this.trackStateAnalytics();
                Template38 template38 = MagicBandGuideViewModel.this.template38;
                List listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(template38 != null ? template38.getSections() : null, null, 2, null);
                MagicBandGuideViewModel.this.trackNewRelic(listMapTemplatesListIntoRmsList$default);
                MutableLiveData mutableLiveData = MagicBandGuideViewModel.this._screenStateLiveData;
                Template38 template39 = MagicBandGuideViewModel.this.template38;
                mutableLiveData.setValue(new GenericServiceDrivenScreenState.Success(listMapTemplatesListIntoRmsList$default, template39 != null ? template39.getHeader() : null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackNewRelic(List<? extends RecyclerViewType> sections) {
        ActionEvent action;
        ActionEvent.ActionType actionType;
        String type;
        ActionEvent.ActionType actionType2;
        for (RecyclerViewType recyclerViewType : sections) {
            if (recyclerViewType instanceof SmallCardRM) {
                SmallCardRM smallCardRM = (SmallCardRM) recyclerViewType;
                ActionEvent action2 = smallCardRM.getAction();
                if (((action2 == null || (actionType2 = action2.getActionType()) == null) ? null : actionType2.getType()) == null || ((action = smallCardRM.getAction()) != null && (actionType = action.getActionType()) != null && (type = actionType.getType()) != null && type.length() == 0)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("Type", "Hawkeye_Service");
                    linkedHashMap.put("ErrorDescription", "missing.required.parameters");
                    linkedHashMap.put("TypeValue", "magicBandGuide.sections.sections.action.type");
                    this.appMetricsHelper.recordCustomEvent("DCL_Mobile_Hawkeye", MBPlusNewRelicModule.MB_GUIDE.getValue(), linkedHashMap);
                }
            }
        }
    }

    public final void trackStateAnalytics() {
        Template415 stateAnalytics;
        Template38 template38 = this.template38;
        if (template38 == null || (stateAnalytics = template38.getStateAnalytics()) == null) {
            return;
        }
        this.landingAnalytics.trackAnalytics(stateAnalytics);
    }

    public final void onBackPressed() {
        Template415 dismissAnalytics;
        Template38 template38 = this.template38;
        if (template38 == null || (dismissAnalytics = template38.getDismissAnalytics()) == null) {
            return;
        }
        this.landingAnalytics.trackAnalytics(dismissAnalytics);
    }

    public final void onActionEvent(ActionEvent actionEvent) {
        if (actionEvent != null) {
            if (ActionEvent.ActionType.DEEPLINK == actionEvent.getActionType()) {
                if (StringsKt.contains$default((CharSequence) actionEvent.getDeepLink(), (CharSequence) "nativeVideoPlayer", false, 2, (Object) null)) {
                    HashMap map = new HashMap();
                    map.put("url", actionEvent.getDeepLink());
                    map.put(AtHomeContentViewModel.VIDEO_ANALYTICS_ACTION, actionEvent.getAnalyticsAction());
                    map.put(AtHomeContentViewModel.VIDEO_ANALYTICS_TYPE, actionEvent.getAnalyticsType());
                    Map<String, String> analyticsParams = actionEvent.getAnalyticsParams();
                    if (analyticsParams != null) {
                        for (Map.Entry<String, String> entry : analyticsParams.entrySet()) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                    this._deepLink.setValue(DeeplinkUtils.buildDeepLink(actionEvent.getDeepLink(), map));
                } else {
                    this._deepLink.setValue(actionEvent.getDeepLink());
                }
            } else if (ActionEvent.ActionType.LOCAL_ACTION == actionEvent.getActionType()) {
                this._localAction.setValue(handleAction(actionEvent));
            }
            this._deepLink.setValue(null);
            this._localAction.setValue(null);
            this.landingAnalytics.trackAnalytics(actionEvent);
        }
    }

    private final String handleAction(ActionEvent actionEvent) {
        String deepLink;
        if (actionEvent == null || (deepLink = actionEvent.getDeepLink()) == null) {
            return null;
        }
        return Uri.parse(deepLink).getQueryParameter("url");
    }
}
