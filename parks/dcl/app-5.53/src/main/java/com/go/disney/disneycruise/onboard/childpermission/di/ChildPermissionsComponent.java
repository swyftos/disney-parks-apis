package com.go.disney.disneycruise.onboard.childpermission.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPrivacyDisclosureActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChildPermissionsComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class})
@ChildPermissionsScope
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/di/ChildPermissionsComponent;", "", "inject", "", "childPermissionsActivity", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPermissionsActivity;", "childPermissionPDFragment", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPermissionPDFragment;", "childPermissionToggleFragment", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPermissionToggleFragment;", "childPrivacyDisclosureActivity", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/ChildPrivacyDisclosureActivity;", "childPrivacyDisclosureFragment", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/fragments/ChildPrivacyDisclosureFragment;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface ChildPermissionsComponent {
    void inject(ChildPermissionPDFragment childPermissionPDFragment);

    void inject(ChildPermissionsActivity childPermissionsActivity);

    void inject(ChildPrivacyDisclosureActivity childPrivacyDisclosureActivity);

    void inject(ChildPermissionToggleFragment childPermissionToggleFragment);

    void inject(ChildPrivacyDisclosureFragment childPrivacyDisclosureFragment);
}
