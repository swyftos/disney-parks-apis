package com.go.disney.disneycruise.onboard.data.childpermission;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsRequest;
import com.go.disney.disneycruise.vo.Resource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: ChildPermissionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;)V", "fetchChildPermissionContent", "Lcom/go/disney/disneycruise/vo/Resource;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setMinorPermissions", "childPermissionsRequest", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChildPermissionManager {
    private final AssemblyServiceApiClient assemblyServiceApiClient;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager$fetchChildPermissionContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChildPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager", f = "ChildPermissionManager.kt", i = {}, l = {17}, m = "fetchChildPermissionContent", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChildPermissionManager.this.fetchChildPermissionContent(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager$setMinorPermissions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChildPermissionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager", f = "ChildPermissionManager.kt", i = {}, l = {DelegateType.HEADER_OPTIONS}, m = "setMinorPermissions", n = {}, s = {})
    static final class C05961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05961(Continuation<? super C05961> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChildPermissionManager.this.setMinorPermissions(null, this);
        }
    }

    @Inject
    public ChildPermissionManager(AssemblyServiceApiClient assemblyServiceApiClient) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchChildPermissionContent(Continuation<? super Resource<Object>> continuation) {
        AnonymousClass1 anonymousClass1;
        Resource resourceError;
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
        Object minorPermissions = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(minorPermissions);
            AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
            anonymousClass1.label = 1;
            minorPermissions = assemblyServiceApiClient.getMinorPermissions(anonymousClass1);
            if (minorPermissions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(minorPermissions);
        }
        Response response = (Response) minorPermissions;
        try {
            if (response.isSuccessful()) {
                resourceError = Resource.success(response.body());
            } else {
                resourceError = Resource.error(null, Boxing.boxInt(response.code()));
            }
            Intrinsics.checkNotNull(resourceError);
            return resourceError;
        } catch (Exception unused) {
            Resource resourceError2 = Resource.error(null, null);
            Intrinsics.checkNotNull(resourceError2);
            return resourceError2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setMinorPermissions(ChildPermissionsRequest childPermissionsRequest, Continuation<? super Resource<Object>> continuation) {
        C05961 c05961;
        Resource resourceError;
        if (continuation instanceof C05961) {
            c05961 = (C05961) continuation;
            int i = c05961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05961.label = i - Integer.MIN_VALUE;
            } else {
                c05961 = new C05961(continuation);
            }
        } else {
            c05961 = new C05961(continuation);
        }
        Object minorPermissions = c05961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05961.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(minorPermissions);
            AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
            c05961.label = 1;
            minorPermissions = assemblyServiceApiClient.setMinorPermissions(childPermissionsRequest, c05961);
            if (minorPermissions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(minorPermissions);
        }
        Response response = (Response) minorPermissions;
        try {
            if (response.isSuccessful() && response.code() == 204) {
                resourceError = Resource.success(response.body());
            } else {
                resourceError = Resource.error(null, Boxing.boxInt(response.code()));
            }
            Intrinsics.checkNotNull(resourceError);
            return resourceError;
        } catch (Exception unused) {
            Resource resourceError2 = Resource.error(null, null);
            Intrinsics.checkNotNull(resourceError2);
            return resourceError2;
        }
    }
}
