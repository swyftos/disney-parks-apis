package com.go.disney.disneycruise.onboard.childpermission.ui.adapter.delegates;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.childpermission.ui.adapter.ChildPermissionToggleAdapter;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsScreen;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildPermissionToggleHeaderRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/adapter/delegates/ChildPermissionToggleHeaderRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "item", "Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;)V", "getItem", "()Lcom/go/disney/disneycruise/onboard/model/minorpermission/ChildPermissionsScreen$Apps;", "getViewType", "", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildPermissionToggleHeaderRM implements RecyclerViewType, Serializable {
    private final ChildPermissionsScreen.Apps item;

    public ChildPermissionToggleHeaderRM(ChildPermissionsScreen.Apps item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
    }

    public final ChildPermissionsScreen.Apps getItem() {
        return this.item;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return ChildPermissionToggleAdapter.ChildPermissionToggleViewType.CHILD_PERMISSION_TOGGLE_HEADER.ordinal();
    }
}
