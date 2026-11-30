package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionScreenAdapter;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChildPermissionScreenViewRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionScreenViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "<init>", "()V", "getViewType", "", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildPermissionScreenViewRM implements RecyclerViewType, Serializable {
    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return ChildPermissionScreenAdapter.AppPermissionViewType.APP_PERMISSION_EMPTY_VIEW.ordinal();
    }
}
