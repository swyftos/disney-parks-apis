package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.MinorPermissionContent;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyDisclosure;
import com.go.disney.disneycruise.onboard.model.minorpermission.PrivacyInterstitialScreen;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChildPermissionViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001=B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0086@¢\u0006\u0002\u00102J\r\u00103\u001a\u00020/H\u0000¢\u0006\u0002\b4J\r\u00105\u001a\u00020/H\u0000¢\u0006\u0002\b6J\r\u00107\u001a\u00020/H\u0000¢\u0006\u0002\b8J\r\u00109\u001a\u00020/H\u0000¢\u0006\u0002\b:J\r\u0010;\u001a\u00020/H\u0000¢\u0006\u0002\b<R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006>"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModel;", "Landroidx/lifecycle/ViewModel;", "application", "Landroid/app/Application;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "acceptanceServiceManager", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "childPermissionAnalytics", "Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "setGuestData", "(Lcom/go/disney/disneycruise/cache/GuestData;)V", "getAcceptanceServiceManager", "()Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "setAcceptanceServiceManager", "(Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;)V", "getChildPermissionAnalytics", "()Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "setChildPermissionAnalytics", "(Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", "childPermissionResponse", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "getChildPermissionResponse", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "acceptanceResourceLiveData", "Lcom/go/disney/disneycruise/vo/Resource;", "", "getAcceptanceResourceLiveData", "()Lcom/go/disney/disneycruise/vo/Resource;", "setAcceptanceResourceLiveData", "(Lcom/go/disney/disneycruise/vo/Resource;)V", "acceptanceProcessViewStateLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModel$AcceptanceProcessViewState;", "getAcceptanceProcessViewStateLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "setAcceptanceProcessViewStateLiveData", "(Landroidx/lifecycle/MediatorLiveData;)V", "setUserAcceptance", "", "acceptanceState", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackStateAnalytics", "trackStateAnalytics$dcl_onboard_child_permissions_release", "trackActionSetAppPermissionsCta", "trackActionSetAppPermissionsCta$dcl_onboard_child_permissions_release", "trackActionSkipForNowCta", "trackActionSkipForNowCta$dcl_onboard_child_permissions_release", "trackActionPrivacyPolicyLinkButton", "trackActionPrivacyPolicyLinkButton$dcl_onboard_child_permissions_release", "trackActionChildrenOnlinePrivacyPolicyLinkButton", "trackActionChildrenOnlinePrivacyPolicyLinkButton$dcl_onboard_child_permissions_release", "AcceptanceProcessViewState", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChildPermissionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChildPermissionViewModel.kt\ncom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class ChildPermissionViewModel extends ViewModel {
    private MediatorLiveData<AcceptanceProcessViewState> acceptanceProcessViewStateLiveData;
    private Resource<Object> acceptanceResourceLiveData;
    private AcceptanceServiceManager acceptanceServiceManager;
    private Application application;
    private ChildPermissionAnalytics childPermissionAnalytics;
    private final MinorPermissionContentInfo childPermissionResponse;
    private GuestData guestData;

    /* JADX INFO: compiled from: ChildPermissionViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModel$AcceptanceProcessViewState;", "", "<init>", "(Ljava/lang/String;I)V", AnalyticsConstants.ACCOUNT_ACTIVITY_SUCCESS_STATE, "UNAUTHORIZED_ERROR", "GENERAL_ERROR", "INTERNAL_SERVER_ERROR", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum AcceptanceProcessViewState {
        SUCCESS,
        UNAUTHORIZED_ERROR,
        GENERAL_ERROR,
        INTERNAL_SERVER_ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AcceptanceProcessViewState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ChildPermissionViewModel.kt */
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

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionViewModel$setUserAcceptance$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChildPermissionViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionViewModel", f = "ChildPermissionViewModel.kt", i = {0}, l = {DelegateType.HEALTH_FORM}, m = "setUserAcceptance", n = {"this"}, s = {"L$0"})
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
            return ChildPermissionViewModel.this.setUserAcceptance(null, this);
        }
    }

    public final Application getApplication() {
        return this.application;
    }

    public final void setApplication(Application application) {
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        this.application = application;
    }

    public final GuestData getGuestData() {
        return this.guestData;
    }

    public final void setGuestData(GuestData guestData) {
        Intrinsics.checkNotNullParameter(guestData, "<set-?>");
        this.guestData = guestData;
    }

    public final AcceptanceServiceManager getAcceptanceServiceManager() {
        return this.acceptanceServiceManager;
    }

    public final void setAcceptanceServiceManager(AcceptanceServiceManager acceptanceServiceManager) {
        Intrinsics.checkNotNullParameter(acceptanceServiceManager, "<set-?>");
        this.acceptanceServiceManager = acceptanceServiceManager;
    }

    public final ChildPermissionAnalytics getChildPermissionAnalytics() {
        return this.childPermissionAnalytics;
    }

    public final void setChildPermissionAnalytics(ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "<set-?>");
        this.childPermissionAnalytics = childPermissionAnalytics;
    }

    @Inject
    public ChildPermissionViewModel(Application application, GuestData guestData, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(acceptanceServiceManager, "acceptanceServiceManager");
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "childPermissionAnalytics");
        this.application = application;
        this.guestData = guestData;
        this.acceptanceServiceManager = acceptanceServiceManager;
        this.childPermissionAnalytics = childPermissionAnalytics;
        this.childPermissionResponse = MinorPermissionContent.INSTANCE.getMinorPermissionData();
        this.acceptanceProcessViewStateLiveData = new MediatorLiveData<>();
    }

    public final MinorPermissionContentInfo getChildPermissionResponse() {
        return this.childPermissionResponse;
    }

    public final Resource<Object> getAcceptanceResourceLiveData() {
        return this.acceptanceResourceLiveData;
    }

    public final void setAcceptanceResourceLiveData(Resource<Object> resource) {
        this.acceptanceResourceLiveData = resource;
    }

    public final MediatorLiveData<AcceptanceProcessViewState> getAcceptanceProcessViewStateLiveData() {
        return this.acceptanceProcessViewStateLiveData;
    }

    public final void setAcceptanceProcessViewStateLiveData(MediatorLiveData<AcceptanceProcessViewState> mediatorLiveData) {
        this.acceptanceProcessViewStateLiveData = mediatorLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setUserAcceptance(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ChildPermissionViewModel childPermissionViewModel;
        Exception e;
        Resource<Object> resource;
        Resource<Object> resource2;
        MediatorLiveData<AcceptanceProcessViewState> mediatorLiveData;
        Status status;
        int i;
        MediatorLiveData<AcceptanceProcessViewState> mediatorLiveData2;
        Resource<Object> resource3;
        MediatorLiveData<AcceptanceProcessViewState> mediatorLiveData3;
        Resource<Object> resource4;
        MediatorLiveData<AcceptanceProcessViewState> mediatorLiveData4;
        Object obj;
        MediatorLiveData<AcceptanceProcessViewState> mediatorLiveData5;
        Object obj2;
        MediatorLiveData<AcceptanceProcessViewState> mediatorLiveData6;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object userAcceptance = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(userAcceptance);
            try {
                AcceptanceServiceManager acceptanceServiceManager = this.acceptanceServiceManager;
                if (acceptanceServiceManager != null) {
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = this;
                    anonymousClass1.label = 1;
                    userAcceptance = acceptanceServiceManager.setUserAcceptance(str, anonymousClass1);
                    if (userAcceptance == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    childPermissionViewModel = this;
                } else {
                    childPermissionViewModel = this;
                    resource = null;
                }
                this.acceptanceResourceLiveData = resource;
            } catch (Exception e2) {
                childPermissionViewModel = this;
                e = e2;
                e.printStackTrace();
            }
            resource2 = childPermissionViewModel.acceptanceResourceLiveData;
            if (resource2 != null) {
                if (resource2 != null) {
                    status = resource2.status;
                } else {
                    status = null;
                }
                if (status == null) {
                    i = -1;
                } else {
                    i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
                }
                if (i != 1) {
                    mediatorLiveData2 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                    if (mediatorLiveData2 != null) {
                        mediatorLiveData2.setValue(AcceptanceProcessViewState.SUCCESS);
                    }
                } else if (i == 2) {
                    resource3 = childPermissionViewModel.acceptanceResourceLiveData;
                    if ((resource3 != null ? resource3.data : null) instanceof Integer) {
                        mediatorLiveData3 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                        if (mediatorLiveData3 != null) {
                            mediatorLiveData3.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                        }
                    } else if (resource3 != null) {
                        obj2 = resource3.data;
                        if ((obj2 instanceof Integer) && 401 == ((Number) obj2).intValue()) {
                            mediatorLiveData6 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                            if (mediatorLiveData6 != null) {
                                mediatorLiveData6.setValue(AcceptanceProcessViewState.UNAUTHORIZED_ERROR);
                            }
                        } else {
                            resource4 = childPermissionViewModel.acceptanceResourceLiveData;
                            if (resource4 != null) {
                                obj = resource4.data;
                                if ((obj instanceof Integer) && 500 == ((Number) obj).intValue()) {
                                    mediatorLiveData5 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                                    if (mediatorLiveData5 != null) {
                                        mediatorLiveData5.setValue(AcceptanceProcessViewState.INTERNAL_SERVER_ERROR);
                                    }
                                } else {
                                    mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                                    if (mediatorLiveData4 != null) {
                                        mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                                    }
                                }
                            } else {
                                mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                                if (mediatorLiveData4 != null) {
                                    mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                                }
                            }
                        }
                    } else {
                        resource4 = childPermissionViewModel.acceptanceResourceLiveData;
                        if (resource4 != null) {
                            obj = resource4.data;
                            if (obj instanceof Integer) {
                                mediatorLiveData5 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                                if (mediatorLiveData5 != null) {
                                    mediatorLiveData5.setValue(AcceptanceProcessViewState.INTERNAL_SERVER_ERROR);
                                }
                            } else {
                                mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                                if (mediatorLiveData4 != null) {
                                    mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                                }
                            }
                        } else {
                            mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                            if (mediatorLiveData4 != null) {
                                mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                            }
                        }
                    }
                }
            } else {
                mediatorLiveData = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                if (mediatorLiveData != null) {
                    mediatorLiveData.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (ChildPermissionViewModel) anonymousClass1.L$1;
        childPermissionViewModel = (ChildPermissionViewModel) anonymousClass1.L$0;
        try {
            ResultKt.throwOnFailure(userAcceptance);
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
        }
        resource = (Resource) userAcceptance;
        this.acceptanceResourceLiveData = resource;
        resource2 = childPermissionViewModel.acceptanceResourceLiveData;
        if (resource2 != null) {
            if (resource2 != null) {
                status = resource2.status;
            } else {
                status = null;
            }
            if (status == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
            }
            if (i != 1) {
                mediatorLiveData2 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                if (mediatorLiveData2 != null) {
                    mediatorLiveData2.setValue(AcceptanceProcessViewState.SUCCESS);
                }
            } else if (i == 2) {
                resource3 = childPermissionViewModel.acceptanceResourceLiveData;
                if ((resource3 != null ? resource3.data : null) instanceof Integer) {
                    mediatorLiveData3 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                    if (mediatorLiveData3 != null) {
                        mediatorLiveData3.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                    }
                } else if (resource3 != null) {
                    obj2 = resource3.data;
                    if (obj2 instanceof Integer) {
                        mediatorLiveData6 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                        if (mediatorLiveData6 != null) {
                            mediatorLiveData6.setValue(AcceptanceProcessViewState.UNAUTHORIZED_ERROR);
                        }
                    } else {
                        resource4 = childPermissionViewModel.acceptanceResourceLiveData;
                        if (resource4 != null) {
                            obj = resource4.data;
                            if (obj instanceof Integer) {
                                mediatorLiveData5 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                                if (mediatorLiveData5 != null) {
                                    mediatorLiveData5.setValue(AcceptanceProcessViewState.INTERNAL_SERVER_ERROR);
                                }
                            } else {
                                mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                                if (mediatorLiveData4 != null) {
                                    mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                                }
                            }
                        } else {
                            mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                            if (mediatorLiveData4 != null) {
                                mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                            }
                        }
                    }
                } else {
                    resource4 = childPermissionViewModel.acceptanceResourceLiveData;
                    if (resource4 != null) {
                        obj = resource4.data;
                        if (obj instanceof Integer) {
                            mediatorLiveData5 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                            if (mediatorLiveData5 != null) {
                                mediatorLiveData5.setValue(AcceptanceProcessViewState.INTERNAL_SERVER_ERROR);
                            }
                        } else {
                            mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                            if (mediatorLiveData4 != null) {
                                mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                            }
                        }
                    } else {
                        mediatorLiveData4 = childPermissionViewModel.acceptanceProcessViewStateLiveData;
                        if (mediatorLiveData4 != null) {
                            mediatorLiveData4.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
                        }
                    }
                }
            }
        } else {
            mediatorLiveData = childPermissionViewModel.acceptanceProcessViewStateLiveData;
            if (mediatorLiveData != null) {
                mediatorLiveData.setValue(AcceptanceProcessViewState.GENERAL_ERROR);
            }
        }
        return Unit.INSTANCE;
    }

    public final void trackStateAnalytics$dcl_onboard_child_permissions_release() {
        PrivacyInterstitialScreen privacyInterstitialScreen;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (privacyInterstitialScreen = minorPermissionContentInfo.getPrivacyInterstitialScreen()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(privacyInterstitialScreen.getStateAnalytics());
    }

    public final void trackActionSetAppPermissionsCta$dcl_onboard_child_permissions_release() {
        PrivacyInterstitialScreen privacyInterstitialScreen;
        PrivacyInterstitialScreen.Footer footer;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        Analytics mobileAnalytics;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (privacyInterstitialScreen = minorPermissionContentInfo.getPrivacyInterstitialScreen()) == null || (footer = privacyInterstitialScreen.getFooter()) == null || (ctas = footer.getCtas()) == null || (assemblyButtonModel = ctas.get("setPermissionsButton")) == null || (mobileAnalytics = assemblyButtonModel.getMobileAnalytics()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(mobileAnalytics);
    }

    public final void trackActionSkipForNowCta$dcl_onboard_child_permissions_release() {
        PrivacyInterstitialScreen privacyInterstitialScreen;
        PrivacyInterstitialScreen.Footer footer;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        Analytics mobileAnalytics;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (privacyInterstitialScreen = minorPermissionContentInfo.getPrivacyInterstitialScreen()) == null || (footer = privacyInterstitialScreen.getFooter()) == null || (ctas = footer.getCtas()) == null || (assemblyButtonModel = ctas.get("skipForNowLink")) == null || (mobileAnalytics = assemblyButtonModel.getMobileAnalytics()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(mobileAnalytics);
    }

    public final void trackActionPrivacyPolicyLinkButton$dcl_onboard_child_permissions_release() {
        PrivacyDisclosure privacyDisclosure;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        String action;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (privacyDisclosure = minorPermissionContentInfo.getPrivacyDisclosure()) == null || (ctas = privacyDisclosure.getCtas()) == null || (assemblyButtonModel = ctas.get("privacyPolicy")) == null || (action = assemblyButtonModel.getAction()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(action);
    }

    public final void trackActionChildrenOnlinePrivacyPolicyLinkButton$dcl_onboard_child_permissions_release() {
        PrivacyDisclosure privacyDisclosure;
        Map<String, AssemblyButtonModel> ctas;
        AssemblyButtonModel assemblyButtonModel;
        String action;
        MinorPermissionContentInfo minorPermissionContentInfo = this.childPermissionResponse;
        if (minorPermissionContentInfo == null || (privacyDisclosure = minorPermissionContentInfo.getPrivacyDisclosure()) == null || (ctas = privacyDisclosure.getCtas()) == null || (assemblyButtonModel = ctas.get("childrensOnlinePrivacyPolicy")) == null || (action = assemblyButtonModel.getAction()) == null) {
            return;
        }
        this.childPermissionAnalytics.trackAnalytics(action);
    }
}
