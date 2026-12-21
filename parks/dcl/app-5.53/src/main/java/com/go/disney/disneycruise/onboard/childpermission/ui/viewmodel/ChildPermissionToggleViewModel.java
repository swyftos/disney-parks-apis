package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalyticsConstants;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.MinorPermissionContent;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsRequest;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsScreen;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPermissionToggleViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 @2\u00020\u0001:\u0001@B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!J\b\u0010\"\u001a\u0004\u0018\u00010#J\u0010\u0010$\u001a\u00020%H\u0080@¢\u0006\u0004\b&\u0010'J\u000e\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020*J\u0018\u0010$\u001a\u00020%2\u0006\u0010)\u001a\u00020*H\u0080@¢\u0006\u0004\b&\u0010+J\u0010\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020.H\u0002J\r\u0010/\u001a\u00020%H\u0000¢\u0006\u0002\b0J\r\u00101\u001a\u00020%H\u0000¢\u0006\u0002\b2J\u0015\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020#H\u0000¢\u0006\u0002\b5J\r\u00106\u001a\u00020%H\u0000¢\u0006\u0002\b7J\r\u00108\u001a\u00020%H\u0000¢\u0006\u0002\b9J\r\u0010:\u001a\u00020%H\u0000¢\u0006\u0002\b;J\b\u0010<\u001a\u00020%H\u0002J\b\u0010=\u001a\u00020%H\u0002J\b\u0010>\u001a\u00020%H\u0002J\b\u0010?\u001a\u00020%H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModel;", "Landroidx/lifecycle/ViewModel;", "childPermissionManager", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "childPermissionAnalytics", "Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", "getChildPermissionManager", "()Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "setChildPermissionManager", "(Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;)V", "getChildPermissionAnalytics", "()Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "setChildPermissionAnalytics", "(Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", "childPermissionResponse", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "getChildPermissionResponse", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "setChildPermissionResponse", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;)V", "permissionsResourceLiveData", "Lcom/go/disney/disneycruise/vo/Resource;", "", "getPermissionsResourceLiveData$dcl_onboard_child_permissions_release", "()Lcom/go/disney/disneycruise/vo/Resource;", "setPermissionsResourceLiveData$dcl_onboard_child_permissions_release", "(Lcom/go/disney/disneycruise/vo/Resource;)V", "childPermissionToggleViewStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "getChildPermissionProcessViewState", "Landroidx/lifecycle/LiveData;", "getChildPermissionsAppData", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "setMinorPermissions", "", "setMinorPermissions$dcl_onboard_child_permissions_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doneCTATrackAction", "childPermissionsRequest", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChildPermissionRequest", "childPermissionsScreen", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen;", "trackStateAnalytics", "trackStateAnalytics$dcl_onboard_child_permissions_release", "skipForNowAction", "skipForNowAction$dcl_onboard_child_permissions_release", "privacyDisclosure", "item", "privacyDisclosure$dcl_onboard_child_permissions_release", "onSkipCancel", "onSkipCancel$dcl_onboard_child_permissions_release", "onSkipConfirm", "onSkipConfirm$dcl_onboard_child_permissions_release", "childPermissionConnectionErrorAction", "childPermissionConnectionErrorAction$dcl_onboard_child_permissions_release", "childPermissionServiceErrorAction", "doneCTAActionToggleOffAll", "doneCTAActionToggleOnAll", "doneCTAActionToggleOn", "Companion", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nChildPermissionToggleViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionToggleViewModel.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n1#2:182\n1863#3:183\n774#3:184\n865#3,2:185\n1864#3:187\n*S KotlinDebug\n*F\n+ 1 ChildPermissionToggleViewModel.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModel\n*L\n50#1:183\n51#1:184\n51#1:185,2\n50#1:187\n*E\n"})
public final class ChildPermissionToggleViewModel extends ViewModel {
    public static final String KEY_APP_NAME = "navigator";
    private ChildPermissionAnalytics childPermissionAnalytics;
    private ChildPermissionManager childPermissionManager;
    private MinorPermissionContentInfo childPermissionResponse;
    private final MediatorLiveData<ChildPermissionProcessViewState> childPermissionToggleViewStateLiveData;
    private Resource<Object> permissionsResourceLiveData;

    /* JADX INFO: compiled from: ChildPermissionToggleViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final ChildPermissionManager getChildPermissionManager() {
        return this.childPermissionManager;
    }

    public final void setChildPermissionManager(ChildPermissionManager childPermissionManager) {
        Intrinsics.checkNotNullParameter(childPermissionManager, "<set-?>");
        this.childPermissionManager = childPermissionManager;
    }

    public final ChildPermissionAnalytics getChildPermissionAnalytics() {
        return this.childPermissionAnalytics;
    }

    public final void setChildPermissionAnalytics(ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "<set-?>");
        this.childPermissionAnalytics = childPermissionAnalytics;
    }

    @Inject
    public ChildPermissionToggleViewModel(ChildPermissionManager childPermissionManager, ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(childPermissionManager, "childPermissionManager");
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "childPermissionAnalytics");
        this.childPermissionManager = childPermissionManager;
        this.childPermissionAnalytics = childPermissionAnalytics;
        this.childPermissionResponse = MinorPermissionContent.INSTANCE.getMinorPermissionData();
        this.childPermissionToggleViewStateLiveData = new MediatorLiveData<>();
    }

    public final MinorPermissionContentInfo getChildPermissionResponse() {
        return this.childPermissionResponse;
    }

    public final void setChildPermissionResponse(MinorPermissionContentInfo minorPermissionContentInfo) {
        this.childPermissionResponse = minorPermissionContentInfo;
    }

    public final Resource<Object> getPermissionsResourceLiveData$dcl_onboard_child_permissions_release() {
        return this.permissionsResourceLiveData;
    }

    public final void setPermissionsResourceLiveData$dcl_onboard_child_permissions_release(Resource<Object> resource) {
        this.permissionsResourceLiveData = resource;
    }

    public final LiveData<ChildPermissionProcessViewState> getChildPermissionProcessViewState() {
        return this.childPermissionToggleViewStateLiveData;
    }

    public final ChildPermissionsScreen.Apps getChildPermissionsAppData() {
        ChildPermissionsScreen childPermissionsScreen;
        List<ChildPermissionsScreen.Apps> apps;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        Object obj = null;
        if (minorPermissionContentInfo == null || (childPermissionsScreen = minorPermissionContentInfo.getChildPermissionsScreen()) == null || (apps = childPermissionsScreen.getApps()) == null) {
            return null;
        }
        for (Object obj2 : apps) {
            if (Intrinsics.areEqual(((ChildPermissionsScreen.Apps) obj2).getAppName(), KEY_APP_NAME)) {
                obj = obj2;
                break;
            }
        }
        return (ChildPermissionsScreen.Apps) obj;
    }

    public final Object setMinorPermissions$dcl_onboard_child_permissions_release(Continuation<? super Unit> continuation) {
        ChildPermissionsScreen childPermissionsScreen;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo != null && (childPermissionsScreen = minorPermissionContentInfo.getChildPermissionsScreen()) != null) {
            doneCTATrackAction(getChildPermissionRequest(childPermissionsScreen));
            Object minorPermissions$dcl_onboard_child_permissions_release = setMinorPermissions$dcl_onboard_child_permissions_release(getChildPermissionRequest(childPermissionsScreen), continuation);
            if (minorPermissions$dcl_onboard_child_permissions_release == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return minorPermissions$dcl_onboard_child_permissions_release;
            }
        }
        return Unit.INSTANCE;
    }

    public final void doneCTATrackAction(ChildPermissionsRequest childPermissionsRequest) {
        Intrinsics.checkNotNullParameter(childPermissionsRequest, "childPermissionsRequest");
        for (ChildPermissionsRequest.Apps apps : childPermissionsRequest.getApps()) {
            List<ChildPermissionsRequest.Apps.Guests> guests = apps.getGuests();
            ArrayList arrayList = new ArrayList();
            for (Object obj : guests) {
                if (((ChildPermissionsRequest.Apps.Guests) obj).getCapabilities().getCanAccessApp()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == apps.getGuests().size()) {
                doneCTAActionToggleOnAll();
            } else if (!arrayList.isEmpty() && arrayList.size() < apps.getGuests().size()) {
                doneCTAActionToggleOn();
            } else {
                doneCTAActionToggleOffAll();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setMinorPermissions$dcl_onboard_child_permissions_release(ChildPermissionsRequest childPermissionsRequest, Continuation<? super Unit> continuation) {
        ChildPermissionToggleViewModel$setMinorPermissions$3 childPermissionToggleViewModel$setMinorPermissions$3;
        ChildPermissionToggleViewModel childPermissionToggleViewModel;
        Exception e;
        Object obj;
        if (continuation instanceof ChildPermissionToggleViewModel$setMinorPermissions$3) {
            childPermissionToggleViewModel$setMinorPermissions$3 = (ChildPermissionToggleViewModel$setMinorPermissions$3) continuation;
            int i = childPermissionToggleViewModel$setMinorPermissions$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                childPermissionToggleViewModel$setMinorPermissions$3.label = i - Integer.MIN_VALUE;
            } else {
                childPermissionToggleViewModel$setMinorPermissions$3 = new ChildPermissionToggleViewModel$setMinorPermissions$3(this, continuation);
            }
        } else {
            childPermissionToggleViewModel$setMinorPermissions$3 = new ChildPermissionToggleViewModel$setMinorPermissions$3(this, continuation);
        }
        Object minorPermissions = childPermissionToggleViewModel$setMinorPermissions$3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = childPermissionToggleViewModel$setMinorPermissions$3.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(minorPermissions);
            try {
                this.childPermissionToggleViewStateLiveData.setValue(ChildPermissionProcessViewState.Loading.INSTANCE);
                ChildPermissionManager childPermissionManager = this.childPermissionManager;
                childPermissionToggleViewModel$setMinorPermissions$3.L$0 = this;
                childPermissionToggleViewModel$setMinorPermissions$3.L$1 = childPermissionsRequest;
                childPermissionToggleViewModel$setMinorPermissions$3.L$2 = this;
                childPermissionToggleViewModel$setMinorPermissions$3.label = 1;
                minorPermissions = childPermissionManager.setMinorPermissions(childPermissionsRequest, childPermissionToggleViewModel$setMinorPermissions$3);
                if (minorPermissions == coroutine_suspended) {
                    return coroutine_suspended;
                }
                childPermissionToggleViewModel = this;
            } catch (Exception e2) {
                childPermissionToggleViewModel = this;
                e = e2;
                e.printStackTrace();
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ChildPermissionToggleViewModel) childPermissionToggleViewModel$setMinorPermissions$3.L$2;
            childPermissionsRequest = (ChildPermissionsRequest) childPermissionToggleViewModel$setMinorPermissions$3.L$1;
            childPermissionToggleViewModel = (ChildPermissionToggleViewModel) childPermissionToggleViewModel$setMinorPermissions$3.L$0;
            try {
                ResultKt.throwOnFailure(minorPermissions);
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        }
        this.permissionsResourceLiveData = (Resource) minorPermissions;
        MediatorLiveData<ChildPermissionProcessViewState> mediatorLiveData = childPermissionToggleViewModel.childPermissionToggleViewStateLiveData;
        Resource<Object> resource = childPermissionToggleViewModel.permissionsResourceLiveData;
        if (resource != null) {
            Status status = resource != null ? resource.status : null;
            if ((status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) == 1) {
                MinorPermissionContent.INSTANCE.setChildPermissionsRequest(childPermissionsRequest);
                obj = ChildPermissionProcessViewState.Success.INSTANCE;
            } else {
                childPermissionToggleViewModel.childPermissionServiceErrorAction();
                obj = ChildPermissionProcessViewState.GeneralError.INSTANCE;
            }
        } else {
            childPermissionToggleViewModel.childPermissionServiceErrorAction();
            obj = ChildPermissionProcessViewState.GeneralError.INSTANCE;
        }
        mediatorLiveData.setValue(obj);
        return Unit.INSTANCE;
    }

    private final ChildPermissionsRequest getChildPermissionRequest(ChildPermissionsScreen childPermissionsScreen) {
        Object objFromJson = GsonInstrumentation.fromJson(new Gson(), GsonInstrumentation.toJson(new Gson(), childPermissionsScreen), ChildPermissionsRequest.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (ChildPermissionsRequest) objFromJson;
    }

    public final void trackStateAnalytics$dcl_onboard_child_permissions_release() {
        ChildPermissionsScreen childPermissionsScreen;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (childPermissionsScreen = minorPermissionContentInfo.getChildPermissionsScreen()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(childPermissionsScreen.getStateAnalytics());
    }

    public final void skipForNowAction$dcl_onboard_child_permissions_release() {
        ChildPermissionsScreen childPermissionsScreen;
        ChildPermissionsScreen.Footer footer;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        Analytics mobileAnalytics;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (childPermissionsScreen = minorPermissionContentInfo.getChildPermissionsScreen()) == null || (footer = childPermissionsScreen.getFooter()) == null || (ctas = footer.getCtas()) == null || (assemblyButtonModel = ctas.get("skipForNowLink")) == null || (mobileAnalytics = assemblyButtonModel.getMobileAnalytics()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(mobileAnalytics);
    }

    public final void privacyDisclosure$dcl_onboard_child_permissions_release(ChildPermissionsScreen.Apps item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Analytics mobileAnalytics = item.getPrivacyDisclosureLink().getMobileAnalytics();
        if (mobileAnalytics != null) {
            this.childPermissionAnalytics.trackAnalytics(mobileAnalytics);
        }
    }

    public final void onSkipCancel$dcl_onboard_child_permissions_release() {
        ChildPermissionsScreen childPermissionsScreen;
        AlertMessageModel skipAlertMessage;
        Map<String, AssemblyButtonModel> buttons;
        AssemblyButtonModel assemblyButtonModel;
        Analytics mobileAnalytics;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (childPermissionsScreen = minorPermissionContentInfo.getChildPermissionsScreen()) == null || (skipAlertMessage = childPermissionsScreen.getSkipAlertMessage()) == null || (buttons = skipAlertMessage.getButtons()) == null || (assemblyButtonModel = buttons.get("ctaCancelButton")) == null || (mobileAnalytics = assemblyButtonModel.getMobileAnalytics()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(mobileAnalytics);
    }

    public final void onSkipConfirm$dcl_onboard_child_permissions_release() {
        ChildPermissionsScreen childPermissionsScreen;
        AlertMessageModel skipAlertMessage;
        Map<String, AssemblyButtonModel> buttons;
        AssemblyButtonModel assemblyButtonModel;
        Analytics mobileAnalytics;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (childPermissionsScreen = minorPermissionContentInfo.getChildPermissionsScreen()) == null || (skipAlertMessage = childPermissionsScreen.getSkipAlertMessage()) == null || (buttons = skipAlertMessage.getButtons()) == null || (assemblyButtonModel = buttons.get("ctaSkipButton")) == null || (mobileAnalytics = assemblyButtonModel.getMobileAnalytics()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(mobileAnalytics);
    }

    public final void childPermissionConnectionErrorAction$dcl_onboard_child_permissions_release() {
        ChildPermissionAnalytics childPermissionAnalytics = this.childPermissionAnalytics;
        childPermissionAnalytics.trackAction(ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS_CONNECTION_ERROR, childPermissionAnalytics.contextData(AnalyticsConstants.LINK_CATEGORY_KEY, ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS));
    }

    private final void childPermissionServiceErrorAction() {
        ChildPermissionAnalytics childPermissionAnalytics = this.childPermissionAnalytics;
        childPermissionAnalytics.trackAction(ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS_SERVICE_ERROR, childPermissionAnalytics.contextData(AnalyticsConstants.LINK_CATEGORY_KEY, ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS));
    }

    private final void doneCTAActionToggleOffAll() {
        ChildPermissionAnalytics childPermissionAnalytics = this.childPermissionAnalytics;
        childPermissionAnalytics.trackAction(ChildPermissionAnalyticsConstants.TOGGLE_OFF_ALL, childPermissionAnalytics.contextData(AnalyticsConstants.LINK_CATEGORY_KEY, ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS));
    }

    private final void doneCTAActionToggleOnAll() {
        ChildPermissionAnalytics childPermissionAnalytics = this.childPermissionAnalytics;
        childPermissionAnalytics.trackAction(ChildPermissionAnalyticsConstants.TOGGLE_ON_ALL, childPermissionAnalytics.contextData(AnalyticsConstants.LINK_CATEGORY_KEY, ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS));
    }

    private final void doneCTAActionToggleOn() {
        ChildPermissionAnalytics childPermissionAnalytics = this.childPermissionAnalytics;
        childPermissionAnalytics.trackAction(ChildPermissionAnalyticsConstants.TOGGLE_ON, childPermissionAnalytics.contextData(AnalyticsConstants.LINK_CATEGORY_KEY, ChildPermissionAnalyticsConstants.CHILD_PERMISSIONS));
    }
}
