package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChildPermissionToggleViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel", f = "ChildPermissionToggleViewModel.kt", i = {0, 0}, l = {65}, m = "setMinorPermissions$dcl_onboard_child_permissions_release", n = {"this", "childPermissionsRequest"}, s = {"L$0", "L$1"})
final class ChildPermissionToggleViewModel$setMinorPermissions$3 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChildPermissionToggleViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChildPermissionToggleViewModel$setMinorPermissions$3(ChildPermissionToggleViewModel childPermissionToggleViewModel, Continuation<? super ChildPermissionToggleViewModel$setMinorPermissions$3> continuation) {
        super(continuation);
        this.this$0 = childPermissionToggleViewModel;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.setMinorPermissions$dcl_onboard_child_permissions_release(null, this);
    }
}
