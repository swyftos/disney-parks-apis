package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.MinorPermissionContent;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.model.AcceptanceResponse;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ChildPermissionBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0006J\u0016\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010#J\b\u0010$\u001a\u0004\u0018\u00010%R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR(\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionBaseViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "childPermissionViewStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "getChildPermissionViewStateLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "acceptanceResourceLiveData", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/vo/Resource;", "", "getAcceptanceResourceLiveData", "()Landroidx/lifecycle/LiveData;", "setAcceptanceResourceLiveData", "(Landroidx/lifecycle/LiveData;)V", "acceptanceResponseList", "", "Lcom/go/disney/disneycruise/onboard/model/AcceptanceResponse;", "getAcceptanceResponseList", "()Ljava/util/List;", "setAcceptanceResponseList", "(Ljava/util/List;)V", "childPermissionResource", "getChildPermissionProcessViewState", "setChildPermissionProcessViewState", "", "childPermissionProcessViewState", "getUserAcceptance", "acceptanceServiceManager", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "childPermissionManager", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "fetchChildPermission", "(Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAcceptanceState", "", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionBaseViewModel.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionBaseViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public class ChildPermissionBaseViewModel extends ViewModel {
    private LiveData<Resource<Object>> acceptanceResourceLiveData;
    private List<AcceptanceResponse> acceptanceResponseList;
    private Resource<Object> childPermissionResource;
    private final MediatorLiveData<ChildPermissionProcessViewState> childPermissionViewStateLiveData = new MediatorLiveData<>();

    /* JADX INFO: compiled from: ChildPermissionBaseViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Status.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionBaseViewModel$fetchChildPermission$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChildPermissionBaseViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionBaseViewModel", f = "ChildPermissionBaseViewModel.kt", i = {0}, l = {68}, m = "fetchChildPermission", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChildPermissionBaseViewModel.this.fetchChildPermission(null, this);
        }
    }

    public final MediatorLiveData<ChildPermissionProcessViewState> getChildPermissionViewStateLiveData() {
        return this.childPermissionViewStateLiveData;
    }

    public final LiveData<Resource<Object>> getAcceptanceResourceLiveData() {
        return this.acceptanceResourceLiveData;
    }

    public final void setAcceptanceResourceLiveData(LiveData<Resource<Object>> liveData) {
        this.acceptanceResourceLiveData = liveData;
    }

    public final List<AcceptanceResponse> getAcceptanceResponseList() {
        return this.acceptanceResponseList;
    }

    public final void setAcceptanceResponseList(List<AcceptanceResponse> list) {
        this.acceptanceResponseList = list;
    }

    public final LiveData<ChildPermissionProcessViewState> getChildPermissionProcessViewState() {
        return this.childPermissionViewStateLiveData;
    }

    public final void setChildPermissionProcessViewState(ChildPermissionProcessViewState childPermissionProcessViewState) {
        Intrinsics.checkNotNullParameter(childPermissionProcessViewState, "childPermissionProcessViewState");
        this.childPermissionViewStateLiveData.setValue(childPermissionProcessViewState);
    }

    public final void getUserAcceptance(AcceptanceServiceManager acceptanceServiceManager, final ChildPermissionManager childPermissionManager) {
        MediatorLiveData<ChildPermissionProcessViewState> mediatorLiveData;
        Intrinsics.checkNotNullParameter(acceptanceServiceManager, "acceptanceServiceManager");
        Intrinsics.checkNotNullParameter(childPermissionManager, "childPermissionManager");
        LiveData<Resource<Object>> userAcceptance = acceptanceServiceManager.getUserAcceptance(AcceptanceServiceManager.ACCEPTANCE_NAME_FOR_CHILD_PRIVACY);
        this.acceptanceResourceLiveData = userAcceptance;
        if (userAcceptance == null || (mediatorLiveData = this.childPermissionViewStateLiveData) == null) {
            return;
        }
        mediatorLiveData.addSource(userAcceptance, new ChildPermissionBaseViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionBaseViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ChildPermissionBaseViewModel.getUserAcceptance$lambda$1$lambda$0(this.f$0, childPermissionManager, (Resource) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getUserAcceptance$lambda$1$lambda$0(ChildPermissionBaseViewModel childPermissionBaseViewModel, ChildPermissionManager childPermissionManager, Resource resource) {
        MediatorLiveData<ChildPermissionProcessViewState> mediatorLiveData;
        if (resource != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[resource.status.ordinal()];
            if (i == 1) {
                childPermissionBaseViewModel.acceptanceResponseList = (List) resource.data;
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(childPermissionBaseViewModel), (CoroutineContext) null, (CoroutineStart) null, new ChildPermissionBaseViewModel$getUserAcceptance$1$1$1(childPermissionBaseViewModel, childPermissionManager, null), 3, (Object) null);
            } else if (i == 2 && (mediatorLiveData = childPermissionBaseViewModel.childPermissionViewStateLiveData) != null) {
                mediatorLiveData.setValue(ChildPermissionProcessViewState.GeneralError.INSTANCE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchChildPermission(ChildPermissionManager childPermissionManager, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ChildPermissionBaseViewModel childPermissionBaseViewModel;
        Exception e;
        Object obj;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFetchChildPermissionContent = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchChildPermissionContent);
            try {
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = this;
                anonymousClass1.label = 1;
                objFetchChildPermissionContent = childPermissionManager.fetchChildPermissionContent(anonymousClass1);
                if (objFetchChildPermissionContent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                childPermissionBaseViewModel = this;
            } catch (Exception e2) {
                childPermissionBaseViewModel = this;
                e = e2;
                e.printStackTrace();
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ChildPermissionBaseViewModel) anonymousClass1.L$1;
            childPermissionBaseViewModel = (ChildPermissionBaseViewModel) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objFetchChildPermissionContent);
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        }
        this.childPermissionResource = (Resource) objFetchChildPermissionContent;
        MediatorLiveData<ChildPermissionProcessViewState> mediatorLiveData = childPermissionBaseViewModel.childPermissionViewStateLiveData;
        if (mediatorLiveData != null) {
            Resource<Object> resource = childPermissionBaseViewModel.childPermissionResource;
            Status status = resource != null ? resource.status : null;
            if ((status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) == 1) {
                MinorPermissionContent minorPermissionContent = MinorPermissionContent.INSTANCE;
                Resource<Object> resource2 = childPermissionBaseViewModel.childPermissionResource;
                Object obj2 = resource2 != null ? resource2.data : null;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo");
                minorPermissionContent.setMinorPermissionData((MinorPermissionContentInfo) obj2);
                obj = ChildPermissionProcessViewState.Success.INSTANCE;
            } else {
                obj = ChildPermissionProcessViewState.GeneralError.INSTANCE;
            }
            mediatorLiveData.setValue(obj);
        }
        return Unit.INSTANCE;
    }

    public final String checkAcceptanceState() {
        Object next;
        List<AcceptanceResponse> list = this.acceptanceResponseList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AcceptanceResponse) next).getAcceptanceName(), AcceptanceServiceManager.ACCEPTANCE_NAME_FOR_CHILD_PRIVACY));
            AcceptanceResponse acceptanceResponse = (AcceptanceResponse) next;
            if (acceptanceResponse != null) {
                return acceptanceResponse.getAcceptanceState();
            }
        }
        return null;
    }
}
