package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsScope;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ChildPermissionToggleViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@ChildPermissionsScope
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u0010\u001a\u0002H\u0011\"\b\b\u0000\u0010\u0011*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0014H\u0016¢\u0006\u0002\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionToggleViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "childPermissionManager", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "childPermissionAnalytics", "Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", "getChildPermissionManager", "()Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "setChildPermissionManager", "(Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;)V", "getChildPermissionAnalytics", "()Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "setChildPermissionAnalytics", "(Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildPermissionToggleViewModelFactory implements ViewModelProvider.Factory {
    private ChildPermissionAnalytics childPermissionAnalytics;
    private ChildPermissionManager childPermissionManager;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public ChildPermissionToggleViewModelFactory(ChildPermissionManager childPermissionManager, ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(childPermissionManager, "childPermissionManager");
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "childPermissionAnalytics");
        this.childPermissionManager = childPermissionManager;
        this.childPermissionAnalytics = childPermissionAnalytics;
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

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(ChildPermissionToggleViewModel.class)) {
            return new ChildPermissionToggleViewModel(this.childPermissionManager, this.childPermissionAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
