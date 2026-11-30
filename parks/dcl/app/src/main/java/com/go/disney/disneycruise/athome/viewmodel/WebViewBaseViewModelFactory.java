package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: WebViewBaseViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012H\u0016¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "userMinimumProfileProvider", "Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;", "authTokenStore", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "responseErrorHelper", "Lcom/go/disney/disneycruise/util/ResponseErrorHelper;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/util/ResponseErrorHelper;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewBaseViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AuthTokenStore authTokenStore;
    private final AuthenticationManager authenticationManager;
    private final ResponseErrorHelper responseErrorHelper;
    private final UserMinimumProfileProvider userMinimumProfileProvider;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public WebViewBaseViewModelFactory(AuthenticationManager authenticationManager, UserMinimumProfileProvider userMinimumProfileProvider, AuthTokenStore authTokenStore, AtHomeAnalytics atHomeAnalytics, ResponseErrorHelper responseErrorHelper) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(userMinimumProfileProvider, "userMinimumProfileProvider");
        Intrinsics.checkNotNullParameter(authTokenStore, "authTokenStore");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(responseErrorHelper, "responseErrorHelper");
        this.authenticationManager = authenticationManager;
        this.userMinimumProfileProvider = userMinimumProfileProvider;
        this.authTokenStore = authTokenStore;
        this.atHomeAnalytics = atHomeAnalytics;
        this.responseErrorHelper = responseErrorHelper;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(WebViewBaseViewModel.class)) {
            return new WebViewBaseViewModel(this.authenticationManager, this.userMinimumProfileProvider, this.authTokenStore, this.atHomeAnalytics, this.responseErrorHelper, null, 32, null);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
