package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.childpermission.analytics.ChildPermissionAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsScope;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ChildPermissionViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@ChildPermissionsScope
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u001c\u001a\u0002H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001d0 H\u0016¢\u0006\u0002\u0010!R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "application", "Landroid/app/Application;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "acceptanceServiceManager", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "childPermissionAnalytics", "Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "<init>", "(Landroid/app/Application;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "getGuestData", "()Lcom/go/disney/disneycruise/cache/GuestData;", "setGuestData", "(Lcom/go/disney/disneycruise/cache/GuestData;)V", "getAcceptanceServiceManager", "()Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "setAcceptanceServiceManager", "(Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;)V", "getChildPermissionAnalytics", "()Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;", "setChildPermissionAnalytics", "(Lcom/go/disney/disneycruise/onboard/childpermission/analytics/ChildPermissionAnalytics;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildPermissionViewModelFactory implements ViewModelProvider.Factory {
    private AcceptanceServiceManager acceptanceServiceManager;
    private Application application;
    private ChildPermissionAnalytics childPermissionAnalytics;
    private GuestData guestData;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public ChildPermissionViewModelFactory(Application application, GuestData guestData, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionAnalytics childPermissionAnalytics) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(acceptanceServiceManager, "acceptanceServiceManager");
        Intrinsics.checkNotNullParameter(childPermissionAnalytics, "childPermissionAnalytics");
        this.application = application;
        this.guestData = guestData;
        this.acceptanceServiceManager = acceptanceServiceManager;
        this.childPermissionAnalytics = childPermissionAnalytics;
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

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(ChildPermissionViewModel.class)) {
            return new ChildPermissionViewModel(this.application, this.guestData, this.acceptanceServiceManager, this.childPermissionAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
