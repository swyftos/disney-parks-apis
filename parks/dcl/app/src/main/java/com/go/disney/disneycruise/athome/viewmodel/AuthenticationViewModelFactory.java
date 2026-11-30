package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: AuthenticationViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010H\u0016¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "authenticationCallback", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel$AuthenticationCallback;", "<init>", "(Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel$AuthenticationCallback;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AuthenticationViewModel.AuthenticationCallback authenticationCallback;
    private final Navigator navigator;
    private final ProfileConfiguration profileConfiguration;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public AuthenticationViewModelFactory(Navigator navigator, ProfileConfiguration profileConfiguration, AtHomeAnalytics atHomeAnalytics, AuthenticationViewModel.AuthenticationCallback authenticationCallback) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(authenticationCallback, "authenticationCallback");
        this.navigator = navigator;
        this.profileConfiguration = profileConfiguration;
        this.atHomeAnalytics = atHomeAnalytics;
        this.authenticationCallback = authenticationCallback;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(AuthenticationViewModel.class)) {
            return new AuthenticationViewModel(this.navigator, this.profileConfiguration, this.atHomeAnalytics, this.authenticationCallback);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
