package com.go.disney.disneycruise.onboard.childpermission.ui.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsRequest;
import com.go.disney.disneycruise.onboard.model.minorpermission.MinorPermissionContentInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: MinorPermissionContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/MinorPermissionContent;", "", "<init>", "()V", "minorPermissionData", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "getMinorPermissionData", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;", "setMinorPermissionData", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/MinorPermissionContentInfo;)V", "childPermissionsRequest", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;", "getChildPermissionsRequest", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;", "setChildPermissionsRequest", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsRequest;)V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MinorPermissionContent {
    public static final MinorPermissionContent INSTANCE = new MinorPermissionContent();
    private static ChildPermissionsRequest childPermissionsRequest;
    private static MinorPermissionContentInfo minorPermissionData;

    private MinorPermissionContent() {
    }

    public final MinorPermissionContentInfo getMinorPermissionData() {
        return minorPermissionData;
    }

    public final void setMinorPermissionData(MinorPermissionContentInfo minorPermissionContentInfo) {
        minorPermissionData = minorPermissionContentInfo;
    }

    public final ChildPermissionsRequest getChildPermissionsRequest() {
        return childPermissionsRequest;
    }

    public final void setChildPermissionsRequest(ChildPermissionsRequest childPermissionsRequest2) {
        childPermissionsRequest = childPermissionsRequest2;
    }
}
