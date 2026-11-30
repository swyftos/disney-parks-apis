package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.athome.analytics.BottomNavigationAnalytics;
import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AtHomeFoundationActivityViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeFoundationActivityViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "bottomNavigationAnalytics", "Lcom/go/disney/disneycruise/athome/analytics/BottomNavigationAnalytics;", "authTokenStore", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/athome/analytics/BottomNavigationAnalytics;Lcom/go/disney/disneycruise/athome/hybrid/plugin/AuthTokenStore;Lkotlinx/coroutines/CoroutineDispatcher;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AtHomeFoundationActivityViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final AuthTokenStore authTokenStore;
    private final BottomNavigationAnalytics bottomNavigationAnalytics;
    private final CoroutineDispatcher dispatcher;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public AtHomeFoundationActivityViewModelFactory(BottomNavigationAnalytics bottomNavigationAnalytics, AuthTokenStore authTokenStore, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(bottomNavigationAnalytics, "bottomNavigationAnalytics");
        Intrinsics.checkNotNullParameter(authTokenStore, "authTokenStore");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.bottomNavigationAnalytics = bottomNavigationAnalytics;
        this.authTokenStore = authTokenStore;
        this.dispatcher = dispatcher;
    }

    public /* synthetic */ AtHomeFoundationActivityViewModelFactory(BottomNavigationAnalytics bottomNavigationAnalytics, AuthTokenStore authTokenStore, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bottomNavigationAnalytics, authTokenStore, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(AtHomeFoundationActivityViewModel.class)) {
            return new AtHomeFoundationActivityViewModel(this.bottomNavigationAnalytics, this.authTokenStore, this.dispatcher);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
