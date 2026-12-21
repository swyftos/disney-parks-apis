package com.disney.cruise.disneycruise.viewmodels.mble;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclBaseApplication;
import com.disney.cruise.disneycruise.activities.mble.ui.state.MBlePageScreenState;
import com.disney.cruise.disneycruise.analytics.mble.MBleAnalytics;
import com.disney.cruise.disneycruise.di.DclAppComponent;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.repositories.mble.usecase.GetMBleTemplate42Usecase;
import com.disney.cruise.disneycruise.vmtm.MagicBLEEventLogger;
import com.disney.id.android.Guest;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.common.model.sdui.templates.Template441;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.mble.di.component.MbleComponent;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: MBleLandingViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002noB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000f¢\u0006\u0004\b%\u0010$J)\u0010)\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00122\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120'¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00122\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120'¢\u0006\u0004\b+\u0010*J\u0015\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u0012¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u000f¢\u0006\u0004\b3\u0010$J\r\u00104\u001a\u00020\u000f¢\u0006\u0004\b4\u0010$J\r\u00105\u001a\u00020\u000f¢\u0006\u0004\b5\u0010$J\r\u00106\u001a\u00020\u000f¢\u0006\u0004\b6\u0010$J\r\u00107\u001a\u00020\u000f¢\u0006\u0004\b7\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020@0C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001e\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010BR\u001f\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120C8\u0006¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010GR$\u0010K\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010R\u001a\u0004\u0018\u00010Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010X\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bX\u0010Z\"\u0004\b[\u0010/R$\u0010\\\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010\u0014\"\u0004\b_\u00102R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010m¨\u0006p"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/mble/MBleLandingViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroid/app/Application;", "application", "Lcom/disney/cruise/disneycruise/repositories/mble/usecase/GetMBleTemplate42Usecase;", "getMBleTemplate42Usecase", "Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalytics;", "analytics", "Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;", "magicBLEEventLogger", "<init>", "(Landroid/app/Application;Lcom/disney/cruise/disneycruise/repositories/mble/usecase/GetMBleTemplate42Usecase;Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalytics;Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;)V", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "resource", "", "onSuccess", "(Lcom/go/disney/disneycruise/data/model/Resource;)V", "", "getCompletedImageUrl", "()Ljava/lang/String;", "componentKey", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "assignHeader", "(Ljava/lang/String;)Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template441;", "template441", "assign203Theme", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template441;Ljava/lang/String;)Lcom/go/disney/disneycruise/common/model/sdui/templates/Template441;", "headerComponentKey", "", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template;", "templates", "mapTemplatesListIntoRmsList", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "onActionEvent", "()V", "turnOnMble", "value", "", Guest.DATA, "trackMBleState", "(Ljava/lang/String;Ljava/util/Map;)V", "trackMBleAction", "", "granted", "logPermissionEvent", "(Z)V", InAppMessageBase.MESSAGE, "logCustomMagicBLEEvent", "(Ljava/lang/String;)V", "logPermissionRequestInitiated", "logUserAcceptedPermissions", "logUserRejectedPermissions", "logMagicBLEFlowStarted", "logFlowClosed", "Landroid/app/Application;", "Lcom/disney/cruise/disneycruise/repositories/mble/usecase/GetMBleTemplate42Usecase;", "Lcom/disney/cruise/disneycruise/analytics/mble/MBleAnalytics;", "Lcom/disney/cruise/disneycruise/vmtm/MagicBLEEventLogger;", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "mbleCoreManager", "Lcom/disney/wdpro/mblecore/manager/MbleCoreManager;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/activities/mble/ui/state/MBlePageScreenState;", "_screenStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "screenStateLiveData", "Landroidx/lifecycle/LiveData;", "getScreenStateLiveData", "()Landroidx/lifecycle/LiveData;", "_deepLink", "deepLink", "getDeepLink", "template42", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "getTemplate42", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "setTemplate42", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;)V", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "getActionEvent", "()Lcom/go/disney/disneycruise/common/model/ActionEvent;", "setActionEvent", "(Lcom/go/disney/disneycruise/common/model/ActionEvent;)V", "isCompleted", "Z", "()Z", "setCompleted", "completedImgUrl", "Ljava/lang/String;", "getCompletedImgUrl", "setCompletedImgUrl", "", "turnOnCounter", "I", "getTurnOnCounter", "()I", "setTurnOnCounter", "(I)V", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "setRemoteConfig", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "ViewStatus", "ImageStatus", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMBleLandingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MBleLandingViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/mble/MBleLandingViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n295#2,2:243\n1863#2,2:246\n1#3:245\n*S KotlinDebug\n*F\n+ 1 MBleLandingViewModel.kt\ncom/disney/cruise/disneycruise/viewmodels/mble/MBleLandingViewModel\n*L\n141#1:243,2\n169#1:246,2\n*E\n"})
public final class MBleLandingViewModel extends ViewModel {
    private MutableLiveData<String> _deepLink;
    private MutableLiveData<MBlePageScreenState> _screenStateLiveData;
    private ActionEvent actionEvent;
    private final MBleAnalytics analytics;
    private final Application application;
    private String completedImgUrl;
    private final LiveData<String> deepLink;
    private final GetMBleTemplate42Usecase getMBleTemplate42Usecase;
    private boolean isCompleted;
    private final MagicBLEEventLogger magicBLEEventLogger;
    private final MbleCoreManager mbleCoreManager;
    private RemoteConfig remoteConfig;
    private final LiveData<MBlePageScreenState> screenStateLiveData;
    private Template42 template42;
    private int turnOnCounter;

    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public MBleLandingViewModel(Application application, GetMBleTemplate42Usecase getMBleTemplate42Usecase, MBleAnalytics mBleAnalytics, MagicBLEEventLogger magicBLEEventLogger) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(getMBleTemplate42Usecase, "getMBleTemplate42Usecase");
        Intrinsics.checkNotNullParameter(mBleAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(magicBLEEventLogger, "magicBLEEventLogger");
        this.application = application;
        this.getMBleTemplate42Usecase = getMBleTemplate42Usecase;
        this.analytics = mBleAnalytics;
        this.magicBLEEventLogger = magicBLEEventLogger;
        MutableLiveData<MBlePageScreenState> mutableLiveData = new MutableLiveData<>();
        this._screenStateLiveData = mutableLiveData;
        this.screenStateLiveData = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._deepLink = mutableLiveData2;
        this.deepLink = mutableLiveData2;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.di.DclAppComponentProvider");
        DclAppComponent dclAppComponent = ((DclAppComponentProvider) application).getDclAppComponent();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclBaseApplication");
        MbleComponent mbleComponentProvideMbleComponent = ((DclBaseApplication) application).provideMbleComponent();
        Intrinsics.checkNotNullExpressionValue(mbleComponentProvideMbleComponent, "provideMbleComponent(...)");
        this.mbleCoreManager = dclAppComponent.provideMbleCoreManager();
        this.remoteConfig = mbleComponentProvideMbleComponent.getRemoteConfig();
        this._screenStateLiveData.setValue(new MBlePageScreenState.Loading(null, 1, null));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final LiveData<MBlePageScreenState> getScreenStateLiveData() {
        return this.screenStateLiveData;
    }

    public final Template42 getTemplate42() {
        return this.template42;
    }

    public final ActionEvent getActionEvent() {
        return this.actionEvent;
    }

    public final void setActionEvent(ActionEvent actionEvent) {
        this.actionEvent = actionEvent;
    }

    /* JADX INFO: renamed from: isCompleted, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    public final void setCompleted(boolean z) {
        this.isCompleted = z;
    }

    public final String getCompletedImgUrl() {
        return this.completedImgUrl;
    }

    public final int getTurnOnCounter() {
        return this.turnOnCounter;
    }

    public final void setTurnOnCounter(int i) {
        this.turnOnCounter = i;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: MBleLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel$1", f = "MBleLandingViewModel.kt", i = {}, l = {55, 55}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MBleLandingViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (((kotlinx.coroutines.flow.Flow) r5).collect(r1, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GetMBleTemplate42Usecase getMBleTemplate42Usecase = MBleLandingViewModel.this.getMBleTemplate42Usecase;
                this.label = 1;
                obj = getMBleTemplate42Usecase.invoke(this);
                if (obj != coroutine_suspended) {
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
            final MBleLandingViewModel mBleLandingViewModel = MBleLandingViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel.1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Resource<Template42>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Resource<Template42> resource, Continuation<? super Unit> continuation) {
                    if (resource instanceof Resource.Error) {
                        mBleLandingViewModel._screenStateLiveData.setValue(new MBlePageScreenState.Error(null, 1, null));
                        return Unit.INSTANCE;
                    }
                    if (resource instanceof Resource.Success) {
                        mBleLandingViewModel.onSuccess(resource);
                        return Unit.INSTANCE;
                    }
                    if (resource instanceof Resource.Loading) {
                        mBleLandingViewModel._screenStateLiveData.setValue(new MBlePageScreenState.Loading(null, 1, null));
                        return Unit.INSTANCE;
                    }
                    mBleLandingViewModel._screenStateLiveData.setValue(new MBlePageScreenState.Error(null, 1, null));
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel$onActionEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MBleLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.mble.MBleLandingViewModel$onActionEvent$1", f = "MBleLandingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C03141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C03141(Continuation<? super C03141> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03141 c03141 = MBleLandingViewModel.this.new C03141(continuation);
            c03141.L$0 = obj;
            return c03141;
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
            if (MBleLandingViewModel.this.getActionEvent() == null) {
                MBleLandingViewModel.this._screenStateLiveData.setValue(new MBlePageScreenState.Error(null, 1, null));
            } else {
                MBleLandingViewModel mBleLandingViewModel = MBleLandingViewModel.this;
                if (mBleLandingViewModel.getTemplate42() == null) {
                    mBleLandingViewModel._screenStateLiveData.setValue(new MBlePageScreenState.Error(null, 1, null));
                } else {
                    String value = ViewStatus.COMPLETED_VIEW.getValue();
                    ImageStatus imageStatus = ImageStatus.COMPLETED_IMAGE;
                    String value2 = imageStatus.getValue();
                    Template42 template42 = mBleLandingViewModel.getTemplate42();
                    List listMapTemplatesListIntoRmsList = mBleLandingViewModel.mapTemplatesListIntoRmsList(value, value2, template42 != null ? template42.getSections() : null);
                    Template42 template43 = mBleLandingViewModel.getTemplate42();
                    Template415 stateAnalytics = template43 != null ? template43.getStateAnalytics() : null;
                    Template42 template44 = mBleLandingViewModel.getTemplate42();
                    Template415 dismissAnalytics = template44 != null ? template44.getDismissAnalytics() : null;
                    mBleLandingViewModel.setTurnOnCounter(0);
                    mBleLandingViewModel.turnOnMble();
                    mBleLandingViewModel.setCompleted(true);
                    mBleLandingViewModel._screenStateLiveData.postValue(new MBlePageScreenState.Completed(listMapTemplatesListIntoRmsList, mBleLandingViewModel.assignHeader(imageStatus.getValue()), null, stateAnalytics, dismissAnalytics));
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void onActionEvent() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03141(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSuccess(Resource<Template42> resource) {
        this.template42 = (Template42) resource.getData();
        this.completedImgUrl = getCompletedImageUrl();
        Template42 template42 = this.template42;
        if (template42 != null) {
            try {
                String value = ViewStatus.CONTINUE_VIEW.getValue();
                ImageStatus imageStatus = ImageStatus.CONTINUE_IMAGE;
                this._screenStateLiveData.postValue(new MBlePageScreenState.Success(mapTemplatesListIntoRmsList(value, imageStatus.getValue(), template42.getSections()), assignHeader(imageStatus.getValue()), null, template42.getStateAnalytics(), template42.getDismissAnalytics()));
                return;
            } catch (Exception unused) {
                this._screenStateLiveData.setValue(new MBlePageScreenState.Error(null, 1, null));
                return;
            }
        }
        this._screenStateLiveData.setValue(new MBlePageScreenState.Error(null, 1, null));
    }

    private final String getCompletedImageUrl() {
        List sections;
        Object next;
        Media media;
        Template42 template42 = this.template42;
        if (template42 != null && (sections = template42.getSections()) != null) {
            Iterator it = sections.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Template template = (Template) next;
                if ((template instanceof Template210) && Intrinsics.areEqual(template.getComponentKey(), ImageStatus.COMPLETED_IMAGE.getValue())) {
                    break;
                }
            }
            Template210 template210 = (Template) next;
            if (template210 != null && (media = template210.getMedia()) != null) {
                return media.getMediaPath();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Template210 assignHeader(String componentKey) {
        List sections;
        Template42 template42 = this.template42;
        Object obj = null;
        if (template42 != null && (sections = template42.getSections()) != null) {
            for (Object obj2 : sections) {
                Template template = (Template) obj2;
                if ((template instanceof Template210) && Intrinsics.areEqual(template.getComponentKey(), componentKey)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (Template) obj;
        }
        return (Template210) obj;
    }

    private final Template441 assign203Theme(Template441 template441, String componentKey) {
        template441.getCta().setTheme(componentKey);
        return template441;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Template> mapTemplatesListIntoRmsList(String componentKey, String headerComponentKey, List<? extends Template> templates) {
        ArrayList arrayList = new ArrayList();
        if (templates != null) {
            try {
                for (Template template : templates) {
                    if (template instanceof Template441) {
                        if (Intrinsics.areEqual(template.getComponentKey(), componentKey)) {
                            assign203Theme((Template441) template, componentKey);
                            arrayList.add(template);
                        }
                    } else if ((template instanceof Template210) && Intrinsics.areEqual(template.getComponentKey(), headerComponentKey)) {
                        arrayList.add(template);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public final void turnOnMble() {
        this.remoteConfig.setMbleDidCallTurnOnByCTA(Boolean.TRUE);
        MbleCoreManager.turnOn$default(this.mbleCoreManager, (Integer) null, 1, (Object) null);
        this.turnOnCounter++;
    }

    public final void trackMBleState(String value, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        this.analytics.trackState(value, data);
    }

    public final void trackMBleAction(String value, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(data, Guest.DATA);
        this.analytics.trackAction(value, data);
    }

    public final void logPermissionEvent(boolean granted) {
        MagicBLEEventLogger.logPermissionEvent$default(this.magicBLEEventLogger, granted, null, 2, null);
    }

    public final void logCustomMagicBLEEvent(String message) {
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        this.magicBLEEventLogger.logCustomMagicBLEEvent(message);
    }

    public final void logPermissionRequestInitiated() {
        this.magicBLEEventLogger.logPermissionRequestInitiated();
    }

    public final void logUserAcceptedPermissions() {
        this.magicBLEEventLogger.logUserAcceptedPermissions();
    }

    public final void logUserRejectedPermissions() {
        this.magicBLEEventLogger.logUserRejectedPermissions();
    }

    public final void logMagicBLEFlowStarted() {
        this.magicBLEEventLogger.logMagicBLEFlowStarted();
    }

    public final void logFlowClosed() {
        this.magicBLEEventLogger.logFlowClosed();
    }

    /* JADX INFO: compiled from: MBleLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/mble/MBleLandingViewModel$ViewStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CONTINUE_VIEW", "COMPLETED_VIEW", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum ViewStatus {
        CONTINUE_VIEW("continueView"),
        COMPLETED_VIEW("completedView");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        ViewStatus(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MBleLandingViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/mble/MBleLandingViewModel$ImageStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CONTINUE_IMAGE", "COMPLETED_IMAGE", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum ImageStatus {
        CONTINUE_IMAGE("initialHeaderImage"),
        COMPLETED_IMAGE("completedHeaderImage");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        ImageStatus(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }
}
