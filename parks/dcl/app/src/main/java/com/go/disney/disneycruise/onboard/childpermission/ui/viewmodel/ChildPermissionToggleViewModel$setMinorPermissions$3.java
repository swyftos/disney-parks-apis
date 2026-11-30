package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: ChildPermissionToggleViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel", f = "ChildPermissionToggleViewModel.kt", i = {0, 0}, l = {EACTags.ELEMENT_LIST}, m = "setMinorPermissions$dcl_onboard_child_permissions_release", n = {"this", "childPermissionsRequest"}, s = {"L$0", "L$1"})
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

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.setMinorPermissions$dcl_onboard_child_permissions_release(null, this);
    }
}
